---
"java-slack-sdk": patch
---

The async client rate limiter now gives [`agents.sessions.setStatus`](https://docs.slack.dev/reference/methods/agents.sessions.setStatus) the same 60 requests per minute limit as `assistant.threads.setStatus`, instead of the shared `Tier3` limit of 50.
