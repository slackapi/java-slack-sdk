---
"java-slack-sdk": minor
---

The [`user_guest_status_changed`](https://docs.slack.dev/reference/events/user_guest_status_changed) event adds `UserGuestStatusChangedEvent`, so Bolt apps can listen for it with `app.event(UserGuestStatusChangedEvent.class, ...)` when a user becomes a guest, changes guest type, or stops being a guest.
