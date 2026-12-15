---
"java-slack-sdk": minor
---

The Audit Logs API [`logs`](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference) entry `details` add `installMethod`, `isReinstall` and `tokenType` for the `child_app_auto_installed` action and `denialReason` for the `child_app_auto_install_denied` action, and read `botScopes` sent as one comma-separated string.
