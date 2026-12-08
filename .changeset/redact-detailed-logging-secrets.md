---
"java-slack-sdk": patch
---

`DetailedLoggingListener` now redacts `client_secret` and `token` in debug logs of request bodies, as it already did for `refresh_token`.
