---
"java-slack-sdk": patch
---

`DetailedLoggingListener` now redacts webhook paths on the request URL line and in the `Location` response header for `hooks.slack.com` and `hooks.slack-gov.com`, unless `libraryMaintainerMode` is enabled
