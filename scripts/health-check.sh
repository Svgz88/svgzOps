#!/usr/bin/env bash
set -euo pipefail

url="$1"
status=$(curl --silent --output /dev/null --write-out "%{http_code}" "$url" || true)

echo "Status: $status"
