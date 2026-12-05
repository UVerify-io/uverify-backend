#!/usr/bin/env bash
# Usage: osv-audit.sh <osv-scanner "scan source" arguments...>
# Fails only on findings with a CVSS score of 7.0 or higher, because OSV-Scanner has no severity threshold of its own.
set -euo pipefail

osv_scanner_image=ghcr.io/google/osv-scanner:v2.7.1
report=$(mktemp)

scanner_status=0
docker run --rm -v "$PWD:/src" -w /src "$osv_scanner_image" scan source --format json "$@" > "$report" || scanner_status=$?
# Exit code 1 only means "findings exist". Those are filtered by severity below, every other non-zero code is a scanner error.
if [ "$scanner_status" -gt 1 ]; then
  echo "::error::osv-scanner exited with code $scanner_status"
  exit "$scanner_status"
fi

high_severity_findings=$(jq -r '
  .results[]?.packages[]? | .package as $package | .groups[]?
  | select((.max_severity // "") != "" and (.max_severity | tonumber) >= 7)
  | "\($package.name)@\($package.version): \(.ids | join(", ")) (CVSS \(.max_severity))"
' "$report")

if [ -n "$high_severity_findings" ]; then
  while IFS= read -r finding; do
    echo "::error::$finding"
  done <<< "$high_severity_findings"
  exit 1
fi

echo "No high or critical vulnerabilities found."
