---
"java-slack-sdk": minor
---

The [`managed_app_deleted`](https://docs.slack.dev/reference/events/managed_app_deleted) event adds `ManagedAppDeletedEvent`, so manager apps built with Bolt can listen for it with `app.event(ManagedAppDeletedEvent.class, ...)` and clean up resources for the deleted app.
