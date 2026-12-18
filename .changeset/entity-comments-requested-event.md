---
"java-slack-sdk": minor
---

The [`entity_comments_requested`](https://docs.slack.dev/reference/events/entity_comments_requested) event adds `EntityCommentsRequestedEvent`, so Bolt apps can listen for it with `app.event(EntityCommentsRequestedEvent.class, ...)` and respond with the comments using the [`entity.presentComments`](https://docs.slack.dev/reference/methods/entity.presentComments) method.
