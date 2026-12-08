#!/bin/bash
set -euo pipefail

npx changeset version
npm install --package-lock-only
./scripts/set_version.sh "$(jq -r .version package.json)"
