# java-slack-sdk

## 1.58.0

### Minor Changes

- fbe59cf: [`admin.conversations.search`](https://docs.slack.dev/reference/methods/admin.conversations.search) returns `isDiscoverable` on each conversation.
- b259061: [`agents.conversations.setProperties`](https://docs.slack.dev/reference/methods/agents.conversations.setProperties) adds `prStatus` to the code channel properties, and [`conversations.info`](https://docs.slack.dev/reference/methods/conversations.info) returns it.
- 2e309dd: [`agents.conversations.setView`](https://docs.slack.dev/reference/methods/agents.conversations.setView) adds `fileId` to show an uploaded HTML file and `listId` to pin a Slack List.
- ea28690: The [`app_context_changed`](https://docs.slack.dev/reference/events/app_context_changed) event adds `AppContextChangedEvent`, so Bolt apps can listen for it with `app.event(AppContextChangedEvent.class, ...)`. `MessageEvent` adds `appContext` and `AppHomeOpenedEvent` adds `context`, the [app context](https://docs.slack.dev/changelog/2026/07/02/app-context) Slack includes in `message.im` and `app_home_opened` events for apps that subscribe to `app_context_changed`.
- b0e40a8: The Audit Logs API `Actions` constants add the `a2a_agent_enabled`, `a2a_agent_disabled`, `mcp_slack_delete_developer_app_tool_called`, `mcp_slack_find_salesforce_channel_tool_called` and `mcp_slack_find_salesforce_record_tool_called` [actions](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference#actions).
- fbe59cf: The Audit Logs API `Actions` constants add the `user_passkeys_removed_sso_required`, `user_passkeys_removed_grid_migration`, `mcp_slack_follow_thread_tool_called` and `pref.slackbot_ai_all_conversations_instructions_changed` [actions](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference#actions).
- 358c93e: The Audit Logs API `Actions` constants add the `mcp_slack_list_workspaces_tool_called` [action](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference#actions).
- 83d3f2d: The Audit Logs API `Actions` constants add the `mcp_slack_create_todo_tool_called` and `mcp_slack_update_todo_tool_called` [actions](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference#actions).
- a6a3ffe: [`bookmarks.list`](https://docs.slack.dev/reference/methods/bookmarks.list) adds the `includeFolders` option to list bookmark folders.
- a5013ad: [`chat.startStream`](https://docs.slack.dev/reference/methods/chat.startStream) adds `taskDisplayMode` to show streamed tasks as a `timeline` or a `plan`.
- d5bd5ce: [`chat.startStream`](https://docs.slack.dev/reference/methods/chat.startStream), [`chat.appendStream`](https://docs.slack.dev/reference/methods/chat.appendStream) and [`chat.stopStream`](https://docs.slack.dev/reference/methods/chat.stopStream) add `chunks`, with models for markdown text, task update, plan update and blocks chunks.
- 2086a8f: [`assistant.threads.setStatus`](https://docs.slack.dev/reference/methods/assistant.threads.setStatus) and [`assistant.threads.setTitle`](https://docs.slack.dev/reference/methods/assistant.threads.setTitle) are marked as deprecated in favor of [`agents.sessions.setStatus`](https://docs.slack.dev/reference/methods/agents.sessions.setStatus) and [`agents.sessions.rename`](https://docs.slack.dev/reference/methods/agents.sessions.rename), and the deprecated `stars.*` methods and constants now point to the [`todos.*`](https://docs.slack.dev/changelog/2026/12/07/todos-api) methods.
- 7458b94: The retired `workflows.stepCompleted`, `workflows.stepFailed` and `workflows.updateStep` methods and the `allowMessageDeletion` team preference are marked as deprecated.
- fc79824: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add the `agent_view`, `assistant_view` and `code_channels` features and `app_home.agent_tasks_enabled`.
- 1614b29: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add `app_directory` and `compliance`.
- 9f70bf6: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add `datastores` and `outgoing_domains`.
- 0d6fa39: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add `events`, the message metadata events an app declares.
- d412e47: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add `external_auth_providers` with OAuth 2.0 provider options.
- 483f52f: The [app manifest](https://docs.slack.dev/reference/app-manifest) params model adds `scope_groups` and `use_app_aware_redirect_callback` to external auth provider options.
- 4ec2e13: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add `settings.is_hosted` and `settings.siws_links`.
- 74f3940: The `AppManifestParams` [app manifest](https://docs.slack.dev/reference/app-manifest) settings add `incoming_webhooks`.
- d5fd67e: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add `mcp_servers`, and [`apps.manifest.create`](https://docs.slack.dev/reference/methods/apps.manifest.create) and [`apps.manifest.update`](https://docs.slack.dev/reference/methods/apps.manifest.update) can send `settings.is_mcp_enabled`.
- 2f13aa1: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add `settings.event_subscriptions.metadata_subscriptions`.
- 828baa9: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add optional bot and user scopes and enterprise managed auth support, and [`apps.manifest.create`](https://docs.slack.dev/reference/methods/apps.manifest.create) and [`apps.manifest.update`](https://docs.slack.dev/reference/methods/apps.manifest.update) can send `pkce_enabled` and `app_level_token_rotation_enabled`.
- 6f9412d: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add the `rich_previews` and `search` features.
- d54d7f7: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add `types`, and `AppManifestParams` function parameters add the `name` and `is_required` that `AppManifest` already had.
- 7abbdb1: The [app manifest](https://docs.slack.dev/reference/app-manifest) models add `workflows`, with each workflow's steps and suggested triggers.
- 88b83b5: [`oauth.v2.access`](https://docs.slack.dev/reference/methods/oauth.v2.access) adds the `codeVerifier` option and accepts a request without `clientSecret`, so a public client can exchange a code with [PKCE](https://docs.slack.dev/authentication/using-pkce).
- 893a2bb: Adds the [`todos.create`](https://docs.slack.dev/reference/methods/todos.create) method.
- 23adfca: Adds the [`todos.list`](https://docs.slack.dev/reference/methods/todos.list) method.
- af3709b: Adds the [`todos.update`](https://docs.slack.dev/reference/methods/todos.update) method.

### Patch Changes

- 912d3d4: The async client rate limiter now gives [`agents.sessions.setStatus`](https://docs.slack.dev/reference/methods/agents.sessions.setStatus) the same 60 requests per minute limit as `assistant.threads.setStatus`, instead of the shared `Tier3` limit of 50.
- 1032a49: `AmazonS3InstallationService#deleteAll` now deletes only the given team's installer and bot objects, and no longer also deletes those of teams whose IDs start with the same characters.
- a43fb59: Bolt no longer logs verification tokens or request bodies when it rejects a request, handles an `ssl_check` or can't parse a request.
- 25a1c82: `DetailedLoggingListener` now redacts `client_secret` and `token` in debug logs of request bodies, as it already did for `refresh_token`.
- bb21253: `ResponsePrettyPrintingListener` now redacts tokens, secrets and the incoming webhook URL in logged API responses, and `TeamIdCache` logs only the token type prefix.
