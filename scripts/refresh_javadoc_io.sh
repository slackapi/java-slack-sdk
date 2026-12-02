#!/bin/bash
set -uo pipefail

version=${1:-}
if [[ "$version" == "" ]]; then
  echo "Give a released version to refresh on javadoc.io (e.g., 1.56.0)"
  exit 1
fi

group_id="com.slack.api"
central_url="https://repo1.maven.org/maven2/com/slack/api"
javadoc_io_url="https://javadoc.io"
poll_seconds=60
central_deadline=$((SECONDS + 3600))
sync_attempts=5

cookies=$(mktemp)
trap 'rm -f "$cookies"' EXIT

published_modules() {
  sed -n 's:^ *<module>\(.*\)</module> *$:\1:p' "$(dirname "$0")/../pom.xml" | grep -v -- '-examples$'
}

is_on_central() {
  local metadata
  metadata=$(curl -fsS "$central_url/$1/maven-metadata.xml") || return 1
  [[ "$metadata" == *"<version>$version</version>"* ]]
}

wait_for_central() {
  until is_on_central "$1"; do
    if ((SECONDS >= central_deadline)); then
      return 1
    fi
    sleep "$poll_seconds"
  done
}

versions_page() {
  curl -fsS -b "$cookies" -c "$cookies" "$javadoc_io_url/versions/$group_id/$1"
}

csrf_token() {
  local after_name=${1#*name=\"csrfToken\" value=\"}
  echo "${after_name%%\"*}"
}

version_status() {
  local page=$1
  local after_row=${page#*"<td>$version</td>"}
  if [[ "$after_row" == "$page" ]]; then
    return
  fi
  local after_title=${after_row#*title=\"}
  echo "${after_title%%\"*}"
}

submit() {
  local module=$1 action=$2 token=$3
  shift 3
  curl -fsS -o /dev/null -b "$cookies" -c "$cookies" \
    --data-urlencode "csrfToken=$token" "$@" \
    "$javadoc_io_url/versions/$group_id/$module/$action"
}

current_status() {
  local page
  page=$(versions_page "$1") || return 1
  version_status "$page"
}

sync_from_central() {
  local module=$1 page status attempt
  for ((attempt = 1; attempt <= sync_attempts; attempt++)); do
    page=$(versions_page "$module") || return 1
    submit "$module" sync "$(csrf_token "$page")" || return 1
    status=$(current_status "$module") || return 1
    if [[ "$status" != "" ]]; then
      echo "$status"
      return
    fi
    sleep "$poll_seconds"
  done
  return 1
}

upload() {
  local module=$1 page
  page=$(versions_page "$module") || return 1
  submit "$module" upload "$(csrf_token "$page")" --data-urlencode "versionId=$version" || return 1
  current_status "$module"
}

refresh() {
  local module=$1 status
  wait_for_central "$module" || { echo "$version is not on Maven Central"; return 1; }
  status=$(current_status "$module") || { echo "javadoc.io versions page is unreachable"; return 1; }
  if [[ "$status" == "" ]]; then
    status=$(sync_from_central "$module") || { echo "javadoc.io did not discover $version"; return 1; }
  fi
  if [[ "$status" == "DISCOVERED" ]]; then
    status=$(upload "$module") || { echo "javadoc.io upload request failed"; return 1; }
  fi
  if [[ "$status" == "DISCOVERED" ]]; then
    echo "javadoc.io did not accept the upload"
    return 1
  fi
  echo "$status"
}

latest_title() {
  local page
  page=$(curl -fsSL "$javadoc_io_url/doc/$group_id/$1/latest/index.html") || return
  local after_open=${page#*<title>}
  echo "${after_open%%</title>*}"
}

failures=0
for module in $(published_modules); do
  if result=$(refresh "$module"); then
    echo "ok     $module: $result, latest is \"$(latest_title "$module")\""
  else
    echo "failed $module: $result"
    failures=$((failures + 1))
  fi
done

if ((failures > 0)); then
  echo "$failures module(s) failed; upload $version by hand at $javadoc_io_url/versions/$group_id/<module>"
  exit 1
fi
