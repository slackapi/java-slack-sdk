---
"java-slack-sdk": minor
---

Marks the `teamId` argument of the [`admin.users.session.invalidate`](https://docs.slack.dev/reference/methods/admin.users.session.invalidate) method as deprecated, since the reference no longer lists `team_id` and requires `user_id` instead. Callers that set `teamId` get a compiler warning, and it is still sent.
