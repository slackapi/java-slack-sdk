---
"java-slack-sdk": minor
---

The [`app_context_changed`](https://docs.slack.dev/reference/events/app_context_changed) event adds `AppContextChangedEvent`, so Bolt apps can listen for it with `app.event(AppContextChangedEvent.class, ...)`. `MessageEvent` adds `appContext` and `AppHomeOpenedEvent` adds `context`, the [app context](https://docs.slack.dev/changelog/2026/07/02/app-context) Slack includes in `message.im` and `app_home_opened` events for apps that subscribe to `app_context_changed`.
