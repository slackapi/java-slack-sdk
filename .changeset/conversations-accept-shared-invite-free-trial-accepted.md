---
"java-slack-sdk": minor
---

Adds the `freeTrialAccepted` argument to the [`conversations.acceptSharedInvite`](https://docs.slack.dev/reference/methods/conversations.acceptSharedInvite) method, named for the `free_trial_accepted` argument it sends, and marks `freeTrialAccept` as deprecated. `freeTrialAccept` still sends `free_trial_accepted` when `freeTrialAccepted` isn't set.
