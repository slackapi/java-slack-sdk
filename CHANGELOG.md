# java-slack-sdk

## 1.62.0

### Minor Changes

- 3f6ed8e: The Audit Logs API `Actions` constants add the `child_app_pending_credentials_promoted`, `mcp_slack_search_user_groups_tool_called`, `pref.slack_connect_allowed_partner_orgs`, `pref.slackbot_ai_in_channels_slack_connect_enabled_changed` and `workflow_v2_owner_transferred` [actions](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference#actions).
- 30ec11f: The Audit Logs API `Actions` constants add the `mcp_slack_invite_to_channel_tool_called` [action](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference#actions).
- d0cb445: The [`entity_comments_requested`](https://docs.slack.dev/reference/events/entity_comments_requested) event adds `EntityCommentsRequestedEvent`, so Bolt apps can listen for it with `app.event(EntityCommentsRequestedEvent.class, ...)` and respond with the comments using the [`entity.presentComments`](https://docs.slack.dev/reference/methods/entity.presentComments) method.
- 30ec11f: The `File` model adds `isTranscriptionRegionSupported`, and `File.Transcription` adds `displayError`, on the files that methods like [`files.info`](https://docs.slack.dev/reference/methods/files.info) and [`conversations.history`](https://docs.slack.dev/reference/methods/conversations.history) return.
- 98f6f04: The [`managed_app_deleted`](https://docs.slack.dev/reference/events/managed_app_deleted) event adds `ManagedAppDeletedEvent`, so manager apps built with Bolt can listen for it with `app.event(ManagedAppDeletedEvent.class, ...)` and clean up resources for the deleted app.
- b29dfa3: The [`user_guest_status_changed`](https://docs.slack.dev/reference/events/user_guest_status_changed) event adds `UserGuestStatusChangedEvent`, so Bolt apps can listen for it with `app.event(UserGuestStatusChangedEvent.class, ...)` when a user becomes a guest, changes guest type, or stops being a guest.

### Patch Changes

- 5b677b4: The default OAuth success page now sends an organization-wide install to the app's `manage/integrations/profile/<APP_ID>/workspaces/add` page, the path the [developing for Enterprise organizations](https://docs.slack.dev/enterprise/developing-for-enterprise-orgs) guide uses, in place of the older `manage/organization/apps/profile` path, which reaches the same page through an extra redirect.
- 267e891: `OAuthStateService#extractStateFromSession` now returns the whole state cookie value, so a custom state value that contains `=` characters, like base64 padding, passes the browser session check instead of being cut at its first `=`, and an empty state cookie fails the check instead of throwing an `ArrayIndexOutOfBoundsException`.

## 1.61.0

### Minor Changes

- c3cbfbe: Adds the [`admin.analytics.members.activity`](https://docs.slack.dev/reference/methods/admin.analytics.members.activity) method.
- ae3736d: Adds the [`admin.analytics.members.metadata`](https://docs.slack.dev/reference/methods/admin.analytics.members.metadata) method.
- 57d376a: Adds the [`admin.analytics.messages.activity`](https://docs.slack.dev/reference/methods/admin.analytics.messages.activity) method.
- e0ccc22: Adds the [`admin.analytics.messages.metadata`](https://docs.slack.dev/reference/methods/admin.analytics.messages.metadata) method.
- 33b13a3: Adds the [`admin.apps.permissions.add`](https://docs.slack.dev/reference/methods/admin.apps.permissions.add) method.
- 8593e26: Adds the [`admin.apps.permissions.list`](https://docs.slack.dev/reference/methods/admin.apps.permissions.list) method.
- 92f7313: Adds the [`admin.apps.permissions.remove`](https://docs.slack.dev/reference/methods/admin.apps.permissions.remove) method.
- 720b4db: Adds the [`admin.apps.permissions.set`](https://docs.slack.dev/reference/methods/admin.apps.permissions.set) method.
- d9d36d2: Adds missing arguments to the [`admin.apps.approve`](https://docs.slack.dev/reference/methods/admin.apps.approve), [`admin.apps.config.lookup`](https://docs.slack.dev/reference/methods/admin.apps.config.lookup), [`admin.apps.config.set`](https://docs.slack.dev/reference/methods/admin.apps.config.set), [`admin.apps.requests.list`](https://docs.slack.dev/reference/methods/admin.apps.requests.list), [`admin.conversations.convertToPrivate`](https://docs.slack.dev/reference/methods/admin.conversations.convertToPrivate), [`admin.conversations.search`](https://docs.slack.dev/reference/methods/admin.conversations.search), [`admin.functions.list`](https://docs.slack.dev/reference/methods/admin.functions.list), [`admin.slackbot.skills.list`](https://docs.slack.dev/reference/methods/admin.slackbot.skills.list), [`admin.users.list`](https://docs.slack.dev/reference/methods/admin.users.list), [`admin.users.session.invalidate`](https://docs.slack.dev/reference/methods/admin.users.session.invalidate) and [`admin.workflows.search`](https://docs.slack.dev/reference/methods/admin.workflows.search) methods.
- 79b4160: Adds the [`admin.audit.anomaly.allow.getItem`](https://docs.slack.dev/reference/methods/admin.audit.anomaly.allow.getItem) method.
- 7aef1e1: Adds the [`admin.audit.anomaly.allow.updateItem`](https://docs.slack.dev/reference/methods/admin.audit.anomaly.allow.updateItem) method.
- fc4e802: Adds the [`admin.conversations.bulkSetExcludeFromSlackAi`](https://docs.slack.dev/reference/methods/admin.conversations.bulkSetExcludeFromSlackAi) method.
- 57334ea: Adds the [`admin.conversations.bulkSetProperties`](https://docs.slack.dev/reference/methods/admin.conversations.bulkSetProperties) method.
- 79ffd37: Adds the [`admin.conversations.kick`](https://docs.slack.dev/reference/methods/admin.conversations.kick) method.
- db6933b: Adds the [`admin.usergroups.addUsers`](https://docs.slack.dev/reference/methods/admin.usergroups.addUsers) method.
- 2a391ac: Adds the [`admin.usergroups.create`](https://docs.slack.dev/reference/methods/admin.usergroups.create) method.
- 7f3e035: Adds the [`admin.usergroups.fetch`](https://docs.slack.dev/reference/methods/admin.usergroups.fetch) method.
- f3177f1: Adds the [`admin.usergroups.removeTeams`](https://docs.slack.dev/reference/methods/admin.usergroups.removeTeams) method.
- 6a92980: Adds the [`admin.usergroups.removeUsers`](https://docs.slack.dev/reference/methods/admin.usergroups.removeUsers) method.
- 23936a3: Adds the [`admin.usergroups.update`](https://docs.slack.dev/reference/methods/admin.usergroups.update) method.
- 7fa6ac0: Adds the [`admin.usergroups.uploadUsers`](https://docs.slack.dev/reference/methods/admin.usergroups.uploadUsers) method.
- ffd146e: Adds the [`admin.users.access.pause`](https://docs.slack.dev/reference/methods/admin.users.access.pause) method.
- c6a85a7: Adds the [`admin.users.access.resume`](https://docs.slack.dev/reference/methods/admin.users.access.resume) method.
- d107f75: Adds the [`admin.users.deactivate`](https://docs.slack.dev/reference/methods/admin.users.deactivate) method.
- ad3ae26: Marks the `teamId` argument of the [`admin.users.session.invalidate`](https://docs.slack.dev/reference/methods/admin.users.session.invalidate) method as deprecated, since the reference no longer lists `team_id` and requires `user_id` instead. Callers that set `teamId` get a compiler warning, and it is still sent.
- 36efad6: Adds the `title` and `status` arguments to the [`agents.conversations.setProperties`](https://docs.slack.dev/reference/methods/agents.conversations.setProperties) method.
- e7a1b95: Adds the `userIds` and `usergroupIds` arguments to the [`apps.managed.permissions.set`](https://docs.slack.dev/reference/methods/apps.managed.permissions.set) method and the `teamId` argument to the [`apps.manifest.create`](https://docs.slack.dev/reference/methods/apps.manifest.create) method.
- 4dc1218: The Audit Logs API `Actions` constants add the `agent_action_audit_log_export_completed`, `agent_action_audit_log_export_started`, `mcp_slack_edit_draft_message_tool_called`, `mcp_slack_submit_workflow_step_tool_called` and `pref.extended_log_retention_changed` [actions](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference#actions).
- 0818454: Adds the `currentDraftLastUpdatedTs` and `unfurlAppLinks` arguments to the [`chat.postMessage`](https://docs.slack.dev/reference/methods/chat.postMessage) method.
- 673a485: Adds the `freeTrialAccepted` argument to the [`conversations.acceptSharedInvite`](https://docs.slack.dev/reference/methods/conversations.acceptSharedInvite) method, named for the `free_trial_accepted` argument it sends, and marks `freeTrialAccept` as deprecated. `freeTrialAccept` still sends `free_trial_accepted` when `freeTrialAccepted` isn't set.
- cc2b6b0: Adds the `preventCreation` argument to the [`conversations.open`](https://docs.slack.dev/reference/methods/conversations.open) method.
- 619cd28: Adds the `username`, `iconUrl` and `iconEmoji` arguments to the [`files.completeUploadExternal`](https://docs.slack.dev/reference/methods/files.completeUploadExternal) method, the `cursor` and `limit` arguments to the [`files.info`](https://docs.slack.dev/reference/methods/files.info) method, and the `file` argument to the [`files.remote.update`](https://docs.slack.dev/reference/methods/files.remote.update) method.
- f2fbca4: Adds the `iconEmoji`, `iconUrl` and `username` arguments to `filesUploadV2`, which passes them to the [`files.completeUploadExternal`](https://docs.slack.dev/reference/methods/files.completeUploadExternal) method.
- 40e6bd9: Adds the `show_search_input` field to `StaticSelectElement`, the [`static_select`](https://docs.slack.dev/reference/block-kit/block-elements/select-menu-element#static_select) element, so a menu can keep its search input, with a matching `showSearchInput` function in the Kotlin builder.
- e8cf33b: Adds the `format`, `includeThreads` and `includeAttachments` arguments to the [`slackLists.download.start`](https://docs.slack.dev/reference/methods/slackLists.download.start) and [`slackLists.download.get`](https://docs.slack.dev/reference/methods/slackLists.download.get) methods, the `includeArchived` argument to `slackLists.download.get`, and the `viewId` argument to the [`slackLists.items.list`](https://docs.slack.dev/reference/methods/slackLists.items.list) method.
- 6385e83: Adds the `customCategoryId` argument to the [`slackbot.skills.create`](https://docs.slack.dev/reference/methods/slackbot.skills.create), [`slackbot.skills.list`](https://docs.slack.dev/reference/methods/slackbot.skills.list) and [`slackbot.skills.update`](https://docs.slack.dev/reference/methods/slackbot.skills.update) methods, and the `appId` argument to `slackbot.skills.list`, [`slackbot.skills.library.add`](https://docs.slack.dev/reference/methods/slackbot.skills.library.add) and [`slackbot.skills.library.remove`](https://docs.slack.dev/reference/methods/slackbot.skills.library.remove).
- 575d1d9: Marks the `teamId` argument of the [`team.profile.get`](https://docs.slack.dev/reference/methods/team.profile.get) method as deprecated, since the reference doesn't list `team_id`. Callers that set `teamId` get a compiler warning, and it is still sent.
- 58a9bf3: Adds the `additionalChannels` and `enableSection` arguments to the [`usergroups.create`](https://docs.slack.dev/reference/methods/usergroups.create) and [`usergroups.update`](https://docs.slack.dev/reference/methods/usergroups.update) methods, and the `additionalChannels` and `isShared` arguments to the [`usergroups.users.update`](https://docs.slack.dev/reference/methods/usergroups.users.update) method.
- 21ba0ae: Adds the `excludeMuted` argument to the [`users.conversations`](https://docs.slack.dev/reference/methods/users.conversations) method.

### Patch Changes

- ffd0757: Matches the `channel_ids` description of the [`admin.analytics.channels.activity`](https://docs.slack.dev/reference/methods/admin.analytics.channels.activity) method to the reference: IDs that are not channels of the organization or workspace are left out of the results, and `invalid_arguments` returns only when none of the IDs is one.
- b859fe3: Matches the argument descriptions of the [`chat.delete`](https://docs.slack.dev/reference/methods/chat.delete), [`chat.postEphemeral`](https://docs.slack.dev/reference/methods/chat.postEphemeral), [`chat.postMessage`](https://docs.slack.dev/reference/methods/chat.postMessage), [`chat.scheduleMessage`](https://docs.slack.dev/reference/methods/chat.scheduleMessage), [`chat.scheduledMessages.list`](https://docs.slack.dev/reference/methods/chat.scheduledMessages.list), [`chat.startStream`](https://docs.slack.dev/reference/methods/chat.startStream), [`chat.stopStream`](https://docs.slack.dev/reference/methods/chat.stopStream), [`chat.unfurl`](https://docs.slack.dev/reference/methods/chat.unfurl) and [`chat.update`](https://docs.slack.dev/reference/methods/chat.update) methods to the reference.
- 1c8eac9: Sends the `channelId` argument of the [`conversations.requestSharedInvite.approve`](https://docs.slack.dev/reference/methods/conversations.requestSharedInvite.approve) method as `channel_id` instead of `team_id`, so a request that sets it now invites the external user to that channel instead of the one on the requested invite.
- 69b1000: Matches the `LayoutItem` `block` description to the [`layout`](https://docs.slack.dev/reference/block-kit/blocks/layout-block) block reference, which states the 15 child block limit on its own instead of as a result of the allowed child block types.
- 61f4fb9: Notes in the `SlackIconObject` description that a [`task_card`](https://docs.slack.dev/reference/block-kit/blocks/task-card-block) block takes one in its `icon` field, matching the [Slack icon object](https://docs.slack.dev/reference/block-kit/composition-objects/slack-icon-object) reference.
- 14b8b2b: Sends the `cursor` argument of the [`team.externalTeams.list`](https://docs.slack.dev/reference/methods/team.externalTeams.list) method and the `appId` argument of the [`team.integrationLogs`](https://docs.slack.dev/reference/methods/team.integrationLogs) method, which were never sent, sends `freeTrialAccept` as `free_trial_accepted` in the [`conversations.acceptSharedInvite`](https://docs.slack.dev/reference/methods/conversations.acceptSharedInvite) method, so a request that sets it to `true` now uses the workspace's free trial, and joins the `collaboratorIds` of the [`admin.workflows.search`](https://docs.slack.dev/reference/methods/admin.workflows.search) method with commas instead of sending the list's `toString()`.

## 1.60.0

### Minor Changes

- db5dd00: Adds the [`admin.analytics.channels.activity`](https://docs.slack.dev/reference/methods/admin.analytics.channels.activity) method.
- b90b614: Adds the [`admin.analytics.channels.metadata`](https://docs.slack.dev/reference/methods/admin.analytics.channels.metadata) method.
- cbe1e34: Adds the [`admin.analytics.slackbot.skills`](https://docs.slack.dev/reference/methods/admin.analytics.slackbot.skills) method.
- e4cb4e5: Adds the [`admin.analytics.slackbot.tools`](https://docs.slack.dev/reference/methods/admin.analytics.slackbot.tools) method.
- 72f0665: Adds the [`apps.collaborators.add`](https://docs.slack.dev/reference/methods/apps.collaborators.add) method.
- 0ad8d71: Adds the [`apps.collaborators.list`](https://docs.slack.dev/reference/methods/apps.collaborators.list) method.
- d1e45ef: Adds the [`apps.collaborators.remove`](https://docs.slack.dev/reference/methods/apps.collaborators.remove) method.
- dc15e69: Adds the [`apps.connectManager`](https://docs.slack.dev/reference/methods/apps.connectManager) method.
- ecf7c3e: Adds the [`apps.disconnectManager`](https://docs.slack.dev/reference/methods/apps.disconnectManager) method.
- 6fe1bdb: Adds the [`apps.managedInstall`](https://docs.slack.dev/reference/methods/apps.managedInstall) method.
- cb25cba: Adds the [`apps.managed.teamAccess.revoke`](https://docs.slack.dev/reference/methods/apps.managed.teamAccess.revoke) method.
- 712c6f5: The Audit Logs API [`logs`](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference) entry `details` add `installMethod`, `isReinstall` and `tokenType` for the `child_app_auto_installed` action and `denialReason` for the `child_app_auto_install_denied` action, `orgIds` and `teamIds` for the `workflow_trigger_permission_added` and `workflow_trigger_permission_removed` actions, and read `botScopes` sent as one comma-separated string.
- 712c6f5: The Audit Logs API `Actions` constants add the `pref.default_group_channel_membership_mode`, `pref.slackbot_ai_previews_enabled_changed`, `slack_ai_skill_set_unverified` and `slack_ai_skill_set_verified` [actions](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference#actions).
- 66c5b44: The Audit Logs API `Actions` constants add the `mcp_slack_connect_workflow_account_tool_called`, `mcp_slack_get_current_user_tool_called`, `mcp_slack_read_draft_and_scheduled_messages_tool_called`, `mcp_slack_search_marketplace_apps_tool_called` and `mcp_slack_share_canvas_tool_called` [actions](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference#actions).
- 8ffd016: The Audit Logs API `Actions` constants add the `premium_api_usage_export_started` and `pref.slackbot_channel_connector_app_ids` [actions](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference#actions).
- 66b46d5: Adds the [`functions.distributions.permissions.add`](https://docs.slack.dev/reference/methods/functions.distributions.permissions.add) method.
- 1c820f6: Adds the [`functions.distributions.permissions.list`](https://docs.slack.dev/reference/methods/functions.distributions.permissions.list) method.
- 8edda56: Adds the [`functions.distributions.permissions.remove`](https://docs.slack.dev/reference/methods/functions.distributions.permissions.remove) method.
- bd08d56: Adds the [`functions.distributions.permissions.set`](https://docs.slack.dev/reference/methods/functions.distributions.permissions.set) method.
- c471fa8: Adds the [`functions.workflows.steps.list`](https://docs.slack.dev/reference/methods/functions.workflows.steps.list) method.
- 7e60455: Adds the [`functions.workflows.steps.responses.export`](https://docs.slack.dev/reference/methods/functions.workflows.steps.responses.export) method.
- 277e3e2: The `AppManifest` and `AppManifestParams` [app manifest](https://docs.slack.dev/reference/app-manifest) settings add `managed_app_settings`.
- 2b59674: Adds the [`citation`](https://docs.slack.dev/reference/block-kit/block-elements/citation-element) rich text element as `RichTextSectionElement.Citation`.
- eb583ae: Adds the [`file`](https://docs.slack.dev/reference/block-kit/block-elements/file-element) rich text element as `RichTextSectionElement.File`.
- e36acec: Adds the [`list_record`](https://docs.slack.dev/reference/block-kit/block-elements/list-record-element) rich text element as `RichTextSectionElement.ListRecord`.
- c771c07: Adds the [`salesforce_data_field`](https://docs.slack.dev/reference/block-kit/block-elements/salesforce-data-field-element) rich text element as `RichTextSectionElement.SalesforceDataField`.
- 66c5b44: The [Slackbot skills](https://docs.slack.dev/ai/slackbot-skills) `Skill` model adds `agentAppId`.
- 731b09f: Adds the [`tag`](https://docs.slack.dev/reference/block-kit/block-elements/tag-element) rich text element as `RichTextSectionElement.Tag`.
- 7df709f: Adds the [`workflows.triggers.permissions.add`](https://docs.slack.dev/reference/methods/workflows.triggers.permissions.add) method.
- 9f7330a: Adds the [`workflows.triggers.permissions.list`](https://docs.slack.dev/reference/methods/workflows.triggers.permissions.list) method.
- e0d8e04: Adds the [`workflows.triggers.permissions.remove`](https://docs.slack.dev/reference/methods/workflows.triggers.permissions.remove) method.
- e6340cb: Adds the [`workflows.triggers.permissions.set`](https://docs.slack.dev/reference/methods/workflows.triggers.permissions.set) method.

## 1.59.0

### Minor Changes

- 789776d: Adds the [`admin.conversations.createForObjects`](https://docs.slack.dev/reference/methods/admin.conversations.createForObjects) method.
- 3d4ba06: Adds the [`admin.conversations.linkObjects`](https://docs.slack.dev/reference/methods/admin.conversations.linkObjects) method.
- 2bf982b: Adds the [`admin.conversations.unlinkObjects`](https://docs.slack.dev/reference/methods/admin.conversations.unlinkObjects) method.
- 83453c6: Adds the [`apps.auth.external.delete`](https://docs.slack.dev/reference/methods/apps.auth.external.delete) method.
- 6fda427: Adds the [`apps.auth.external.get`](https://docs.slack.dev/reference/methods/apps.auth.external.get) method.
- e471c89: The Audit Logs API `Actions` constants add the `agent_dm_access_added`, `agent_dm_access_expired`, `agent_dm_access_extended`, `agent_dm_access_removed`, `calendar_account_connected`, `calendar_account_disconnected`, `calendar_delegated_calendar_accessed`, `calendar_event_created`, `calendar_event_deleted`, `calendar_event_rsvp_updated`, `calendar_event_updated`, `calendar_subscription_added`, `calendar_subscription_removed`, `child_app_credentials_rotated`, `child_app_previous_credentials_revoked`, `mcp_slack_create_salesforce_channel_tool_called`, `mcp_slack_search_salesforce_records_tool_called`, `mcp_slack_update_developer_app_tool_called`, `pref.canvas_export_google_docs_enabled`, `pref.canvas_export_microsoft_word_enabled`, `pref.default_group_channel_mode` and `pref.mcp_link_user_trusted_hosts_enabled` [actions](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference#actions).
- e471c89: The Audit Logs API [`logs`](https://docs.slack.dev/reference/audit-logs-api/methods-actions-reference) entry `details` add `since`, `until`, `itemCount`, `spanCount` and `isFirstPage` for the `slackbot_feedback_listed` and `slackbot_traces_listed` actions, and `userScopesAdded` for the `app_manifest_updated` action.
- 77d73e0: Adds the [`attachment_mention`](https://docs.slack.dev/reference/block-kit/block-elements/attachment-mention-element) rich text element as `RichTextSectionElement.AttachmentMention`.
- 2ca7ec8: Adds the documented [`canvas`](https://docs.slack.dev/reference/block-kit/block-elements/canvas-element) rich text element fields to `RichTextSectionElement.Canvas`: `label`, `hide_title`, `section_id`, `style`, `text`, `url` and `is_skill_invocation`.
- 688cd9a: Adds the [`canvas_message_unfurl`](https://docs.slack.dev/reference/block-kit/block-elements/canvas-message-unfurl-element) rich text element as `RichTextSectionElement.CanvasMessageUnfurl`.
- c314c6a: Adds the [`canvas_user_mention`](https://docs.slack.dev/reference/block-kit/block-elements/canvas-user-mention-element) rich text element as `RichTextSectionElement.CanvasUserMention`.
- c78c536: Adds the [`data_visualization`](https://docs.slack.dev/reference/block-kit/blocks/data-visualization-block) block as `DataVisualizationBlock`, with the chart's segments, series, data points and axis config.
- e844c8d: Adds the [`layout`](https://docs.slack.dev/reference/block-kit/blocks/layout-block) block as `LayoutGridBlock`, with its layout rows and layout items.
- 29a8674: Adds the [`message_mention`](https://docs.slack.dev/reference/block-kit/block-elements/message-mention-element) rich text element as `RichTextSectionElement.MessageMention`.
- 41fd526: `OptionObject.description` accepts a `mrkdwn` text object for [checkboxes](https://docs.slack.dev/reference/block-kit/block-elements/checkboxes-element) and [radio buttons](https://docs.slack.dev/reference/block-kit/block-elements/radio-button-group-element) options, as the [option object](https://docs.slack.dev/reference/block-kit/composition-objects/option-object) allows. The new `getDescriptionTextObject()` returns a `TextObject` (a `MarkdownTextObject` for `mrkdwn`), and `getDescription()` is deprecated: it still returns a `PlainTextObject`, with a `mrkdwn` description's text but not its formatting.
- 3ed477d: Adds the `language` field to `RichTextPreformattedElement`, the [`rich_text_preformatted`](https://docs.slack.dev/reference/block-kit/block-elements/rich-text-preformatted-element) element, for syntax highlighting, with a matching `language` function in the Kotlin builder.
- a3a4b7a: Adds the [`work_object_mention`](https://docs.slack.dev/reference/block-kit/block-elements/work-object-mention-element) rich text element as `RichTextSectionElement.WorkObjectMention`.
- 95bce5b: Adds the [`workflow_mention`](https://docs.slack.dev/reference/block-kit/block-elements/workflow-mention-element) rich text element as `RichTextSectionElement.WorkflowMention`.
- 50dab13: Adds the [`oauth.v2.beginShortTokenRotation`](https://docs.slack.dev/reference/methods/oauth.v2.beginShortTokenRotation) method.
- c511067: Adds the [`oauth.v2.completeShortTokenRotation`](https://docs.slack.dev/reference/methods/oauth.v2.completeShortTokenRotation) method.
- 15c3aa1: Adds the [`slackbot.feedback.list`](https://docs.slack.dev/reference/methods/slackbot.feedback.list) method.
- 33817af: Adds the [`slackbot.traces.list`](https://docs.slack.dev/reference/methods/slackbot.traces.list) method.

### Patch Changes

- cff4f70: Matches the `AuthProviderBlock` and `AppsUserConnectionRequestAuthRequest.PrimaryProvider` field descriptions to the [`auth_provider`](https://docs.slack.dev/reference/block-kit/blocks/auth-provider-block) block reference, where the **Connect** and **Disconnect** buttons use the fixed `auth_provider_connect` and `auth_provider_disconnect` action IDs and send the provider as their `value`.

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
