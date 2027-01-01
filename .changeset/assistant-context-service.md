---
"java-slack-sdk": patch
---

The `Assistant` middleware now reads and saves the thread context with the bot token of each request. Until now, it used the token of the first request for all workspaces.
