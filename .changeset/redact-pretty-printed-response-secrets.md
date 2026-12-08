---
"java-slack-sdk": patch
---

`ResponsePrettyPrintingListener` now redacts tokens, secrets and the incoming webhook URL in logged API responses, and `TeamIdCache` logs only the token type prefix.
