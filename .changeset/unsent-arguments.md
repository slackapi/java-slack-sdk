---
"java-slack-sdk": patch
---

Sends the `cursor` argument of the [`team.externalTeams.list`](https://docs.slack.dev/reference/methods/team.externalTeams.list) method and the `appId` argument of the [`team.integrationLogs`](https://docs.slack.dev/reference/methods/team.integrationLogs) method, which were never sent, sends `freeTrialAccept` as `free_trial_accepted` in the [`conversations.acceptSharedInvite`](https://docs.slack.dev/reference/methods/conversations.acceptSharedInvite) method, so a request that sets it to `true` now uses the workspace's free trial, and joins the `collaboratorIds` of the [`admin.workflows.search`](https://docs.slack.dev/reference/methods/admin.workflows.search) method with commas instead of sending the list's `toString()`.
