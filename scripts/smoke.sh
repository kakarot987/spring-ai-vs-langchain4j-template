#!/usr/bin/env bash
set -euo pipefail
BASE_URL="${BASE_URL:-http://localhost:8080}"

printf 'Available frameworks:\n'
curl --fail-with-body -sS "$BASE_URL/api/frameworks"
printf '\n\nSpring AI:\n'
curl --fail-with-body -sS -X POST "$BASE_URL/api/spring-ai/ask" \
  -H 'Content-Type: application/json' \
  -d '{"question":"Explain dependency injection in one sentence."}'
printf '\n\nLangChain4j:\n'
curl --fail-with-body -sS -X POST "$BASE_URL/api/langchain4j/ask" \
  -H 'Content-Type: application/json' \
  -d '{"question":"Explain dependency injection in one sentence."}'
printf '\n'
