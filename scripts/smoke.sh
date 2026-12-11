#!/usr/bin/env bash
set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"

printf 'Health check:\n'
curl --fail-with-body -sS "${BASE_URL}/actuator/health"
printf '\n\nChat response:\n'
curl --fail-with-body -sS -X POST "${BASE_URL}/api/v1/chat" \
  -H 'Content-Type: application/json' \
  -d '{"message":"Explain dependency injection in one sentence."}'
printf '\n'
