#!/bin/bash
set -euo pipefail

version=$(jq -r .version package.json)
next="${version%.*}.$((${version##*.} + 1))-SNAPSHOT"
./scripts/set_version.sh "${next}" >&2
echo "${next}"
