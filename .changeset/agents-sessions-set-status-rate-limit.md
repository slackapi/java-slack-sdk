---
"java-slack-sdk": patch
---

The async client rate limiter now treats [`agents.sessions.setStatus`](https://docs.slack.dev/reference/methods/agents.sessions.setStatus) like `assistant.threads.setStatus`, allowing 60 requests per minute per channel instead of the shared `Tier3` limit.
