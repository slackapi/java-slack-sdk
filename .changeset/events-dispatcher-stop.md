---
"java-slack-sdk": patch
---

Stopping an `EventsDispatcher`, or an `App` with a registered `EventHandler`, now ends its event loop thread. Until now, the thread kept a CPU core busy.
