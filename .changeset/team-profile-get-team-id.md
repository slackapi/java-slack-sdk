---
"java-slack-sdk": patch
---

Marks the `teamId` argument of the [`team.profile.get`](https://docs.slack.dev/reference/methods/team.profile.get) method as deprecated, since the reference doesn't list `team_id`. Callers that set `teamId` get a compiler warning, and it is still sent.
