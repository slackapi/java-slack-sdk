---
"java-slack-sdk": minor
---

Marks `headers` on the `AppManifest.McpServer` and `AppManifestParams.McpServer` models as deprecated, since the [app manifest reference](https://docs.slack.dev/reference/app-manifest) no longer lists `mcp_servers.<server_key>.headers`. Callers that set `headers` get a compiler warning, and it is still sent.
