---
"java-slack-sdk": minor
---

[`oauth.v2.access`](https://docs.slack.dev/reference/methods/oauth.v2.access) adds the `codeVerifier` option and accepts a request without `clientSecret`, so a public client can exchange a code with [PKCE](https://docs.slack.dev/authentication/using-pkce).
