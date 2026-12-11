# Company adoption checklist

## Create your own service
- [ ] Rename Maven group/artifact/version, Java packages and application name.
- [ ] Confirm Java, Spring Boot, Spring AI and licensing policies.
- [ ] Install company-approved secrets and model-provider settings.
- [ ] Confirm no credential-like strings or customer data are committed.

## Before production
- [ ] Add authentication and tenant authorization.
- [ ] Add per-user rate limiting, token budgets, cost controls and quotas.
- [ ] Review sensitive-data handling, retention, prompt injection and moderation.
- [ ] Add provider timeouts, bounded retries, error mapping and backpressure.
- [ ] Add traces, latency, token/cost metrics with secret/prompt redaction.
- [ ] Restrict actuator access and approve infrastructure/network policy.
- [ ] Add real integration tests, vulnerability scanning and protected-branch CI.
- [ ] Verify Docker and deployment against your organization's policy.

## Governance
- [ ] Rotate any genuine secrets exposed in original repository Git history.
- [ ] Review and merge starter changes onto the intended template's default branch.
- [ ] Enable Template repository in Settings only after review.
- [ ] Verify creating a fresh repository with Use this template works.
