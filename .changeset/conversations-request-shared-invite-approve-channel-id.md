---
"java-slack-sdk": patch
---

Sends the `channelId` argument of the [`conversations.requestSharedInvite.approve`](https://docs.slack.dev/reference/methods/conversations.requestSharedInvite.approve) method as `channel_id` instead of `team_id`, so a request that sets it now invites the external user to that channel instead of the one on the requested invite.
