#!/usr/bin/env bash
# Re-runs only the scenarios listed in target/rerun.txt (written by Cucumber's rerun plugin).
# Pass the same profile you used first, for example: scripts/rerun-failed.sh -Plab
set -euo pipefail

rerun_file="target/rerun.txt"
if [[ ! -s "${rerun_file}" ]]; then
  echo "Nothing to re-run: ${rerun_file} is missing or empty."
  exit 0
fi

# The rerun file holds one feature (with line numbers) per line; Cucumber wants a comma-separated list.
features="$(tr -s '[:space:]' ',' < "${rerun_file}" | sed 's/,$//')"
cp "${rerun_file}" target/rerun-previous.txt
mvn --batch-mode --no-transfer-progress verify "-Dcucumber.features=${features}" "$@"
