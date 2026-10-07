#!/usr/bin/env bash
set -uo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR/.." || { echo "Kunde inte backa till rotmappen"; exit 1; }

fail=0

# Färger för snyggare GitHub Actions-loggar
GREEN='\033[0;32m'
RED='\033[0;31m'
NC='\033[0m' # No Color

check() {
  local name="$1"
  shift

  # Skapa en temporär fil för att fånga eventuella felmeddelanden
  local tmp_err
  tmp_err=$(mktemp)

  # Kör kommandot men spara bara felmeddelanden (stderr) i vår temporära fil
  if "$@" 2>"$tmp_err"; then
    printf "  [ ${GREEN}ok${NC} ]   %s\n" "$name"
  else
    printf "  [ ${RED}FAIL${NC} ] %s\n" "$name"
    # Om kommandot skrev ut ett felmeddelande, visa det för utvecklaren
    if [ -s "$tmp_err" ]; then
      sed 's/^/         / ' "$tmp_err" >&2
    fi
    fail=1
  fi
  rm -f "$tmp_err"
}

echo "==> Checking the repo..."
check "README.md exists"         test -f README.md
check ".gitignore exists"        test -f .gitignore
check "build.sh is executable"   test -x scripts/build.sh
check "README.md has a heading"  grep -q "^# " README.md

# Här kan du enkelt trycka in din shellcheck-kontroll också!
# check "Shellcheck scripts"     shellcheck scripts/*.sh

exit "$fail"
