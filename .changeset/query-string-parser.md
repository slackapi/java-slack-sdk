---
"java-slack-sdk": patch
---

A request URL with a query parameter that has no `=`, such as `?foo`, no longer fails with a `StringIndexOutOfBoundsException`.
