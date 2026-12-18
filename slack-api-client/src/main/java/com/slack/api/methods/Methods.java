package com.slack.api.methods;

/**
 * The comprehensive list of Slack API methods.
 *
 * @see <a href="https://docs.slack.dev/reference/methods">Slack API Methods</a>
 */
public class Methods {

    private Methods() {
    }

    public static final String ADMIN_ANALYTICS_GET_FILE = "admin.analytics.getFile";

    // ------------------------------
    // admin.analytics.channels
    // ------------------------------

    public static final String ADMIN_ANALYTICS_CHANNELS_ACTIVITY = "admin.analytics.channels.activity";
    public static final String ADMIN_ANALYTICS_CHANNELS_METADATA = "admin.analytics.channels.metadata";

    // ------------------------------
    // admin.analytics.members
    // ------------------------------

    public static final String ADMIN_ANALYTICS_MEMBERS_ACTIVITY = "admin.analytics.members.activity";
    public static final String ADMIN_ANALYTICS_MEMBERS_METADATA = "admin.analytics.members.metadata";

    // ------------------------------
    // admin.analytics.messages
    // ------------------------------

    public static final String ADMIN_ANALYTICS_MESSAGES_ACTIVITY = "admin.analytics.messages.activity";
    public static final String ADMIN_ANALYTICS_MESSAGES_METADATA = "admin.analytics.messages.metadata";

    // ------------------------------
    // admin.analytics.slackbot
    // ------------------------------

    public static final String ADMIN_ANALYTICS_SLACKBOT_SKILLS = "admin.analytics.slackbot.skills";
    public static final String ADMIN_ANALYTICS_SLACKBOT_TOOLS = "admin.analytics.slackbot.tools";

    // ------------------------------
    // admin.apps
    // ------------------------------

    public static final String ADMIN_APPS_APPROVE = "admin.apps.approve";
    public static final String ADMIN_APPS_CLEAR_RESOLUTION = "admin.apps.clearResolution";
    public static final String ADMIN_APPS_RESTRICT = "admin.apps.restrict";
    public static final String ADMIN_APPS_APPROVED_LIST = "admin.apps.approved.list";
    public static final String ADMIN_APPS_RESTRICTED_LIST = "admin.apps.restricted.list";
    public static final String ADMIN_APPS_UNINSTALL = "admin.apps.uninstall";
    public static final String ADMIN_APPS_ACTIVITIES_LIST = "admin.apps.activities.list";
    public static final String ADMIN_APPS_CONFIG_LOOKUP = "admin.apps.config.lookup";
    public static final String ADMIN_APPS_CONFIG_SET = "admin.apps.config.set";

    // ------------------------------
    // admin.apps.mcp.servers
    // ------------------------------

    public static final String ADMIN_APPS_MCP_SERVERS_LIST = "admin.apps.mcp.servers.list";
    public static final String ADMIN_APPS_MCP_SERVERS_PERMISSIONS_LIST = "admin.apps.mcp.servers.permissions.list";
    public static final String ADMIN_APPS_MCP_SERVERS_PERMISSIONS_SET = "admin.apps.mcp.servers.permissions.set";

    // ------------------------------
    // admin.apps.permissions
    // ------------------------------

    public static final String ADMIN_APPS_PERMISSIONS_ADD = "admin.apps.permissions.add";
    public static final String ADMIN_APPS_PERMISSIONS_LIST = "admin.apps.permissions.list";
    public static final String ADMIN_APPS_PERMISSIONS_REMOVE = "admin.apps.permissions.remove";
    public static final String ADMIN_APPS_PERMISSIONS_SET = "admin.apps.permissions.set";

    // ------------------------------
    // admin.apps.requests
    // ------------------------------

    public static final String ADMIN_APPS_REQUESTS_LIST = "admin.apps.requests.list";
    public static final String ADMIN_APPS_REQUESTS_CANCEL = "admin.apps.requests.cancel";

    // ------------------------------
    // admin.audit.anomaly.allow
    // ------------------------------

    public static final String ADMIN_AUDIT_ANOMALY_ALLOW_GET_ITEM = "admin.audit.anomaly.allow.getItem";
    public static final String ADMIN_AUDIT_ANOMALY_ALLOW_UPDATE_ITEM = "admin.audit.anomaly.allow.updateItem";

    // ------------------------------
    // admin.auth.policy
    // ------------------------------

    public static final String ADMIN_AUTH_POLICY_ASSIGN_ENTITIES = "admin.auth.policy.assignEntities";
    public static final String ADMIN_AUTH_POLICY_GET_ENTITIES = "admin.auth.policy.getEntities";
    public static final String ADMIN_AUTH_POLICY_REMOVE_ENTITIES = "admin.auth.policy.removeEntities";

    // ------------------------------
    // admin.barriers
    // ------------------------------

    public static final String ADMIN_BARRIERS_CREATE = "admin.barriers.create";
    public static final String ADMIN_BARRIERS_DELETE = "admin.barriers.delete";
    public static final String ADMIN_BARRIERS_LIST = "admin.barriers.list";
    public static final String ADMIN_BARRIERS_UPDATE = "admin.barriers.update";

    // ------------------------------
    // admin.conversations
    // ------------------------------

    public static final String ADMIN_CONVERSATIONS_SET_TEAMS = "admin.conversations.setTeams";
    public static final String ADMIN_CONVERSATIONS_ARCHIVE = "admin.conversations.archive";
    public static final String ADMIN_CONVERSATIONS_CONVERT_TO_PRIVATE = "admin.conversations.convertToPrivate";
    public static final String ADMIN_CONVERSATIONS_CREATE = "admin.conversations.create";
    public static final String ADMIN_CONVERSATIONS_CREATE_FOR_OBJECTS = "admin.conversations.createForObjects";
    public static final String ADMIN_CONVERSATIONS_DELETE = "admin.conversations.delete";
    public static final String ADMIN_CONVERSATIONS_DISCONNECT_SHARED = "admin.conversations.disconnectShared";
    public static final String ADMIN_CONVERSATIONS_GET_CONVERSATION_PREFS = "admin.conversations.getConversationPrefs";
    public static final String ADMIN_CONVERSATIONS_GET_TEAMS = "admin.conversations.getTeams";
    public static final String ADMIN_CONVERSATIONS_INVITE = "admin.conversations.invite";
    public static final String ADMIN_CONVERSATIONS_KICK = "admin.conversations.kick";
    public static final String ADMIN_CONVERSATIONS_LINK_OBJECTS = "admin.conversations.linkObjects";
    public static final String ADMIN_CONVERSATIONS_RENAME = "admin.conversations.rename";
    public static final String ADMIN_CONVERSATIONS_SEARCH = "admin.conversations.search";
    public static final String ADMIN_CONVERSATIONS_SET_CONVERSATION_PREFS = "admin.conversations.setConversationPrefs";
    public static final String ADMIN_CONVERSATIONS_UNARCHIVE = "admin.conversations.unarchive";
    public static final String ADMIN_CONVERSATIONS_UNLINK_OBJECTS = "admin.conversations.unlinkObjects";
    public static final String ADMIN_CONVERSATIONS_GET_CUSTOM_RETENTION = "admin.conversations.getCustomRetention";
    public static final String ADMIN_CONVERSATIONS_REMOVE_CUSTOM_RETENTION = "admin.conversations.removeCustomRetention";
    public static final String ADMIN_CONVERSATIONS_SET_CUSTOM_RETENTION = "admin.conversations.setCustomRetention";

    public static final String ADMIN_CONVERSATIONS_BULK_ARCHIVE = "admin.conversations.bulkArchive";
    public static final String ADMIN_CONVERSATIONS_BULK_DELETE = "admin.conversations.bulkDelete";
    public static final String ADMIN_CONVERSATIONS_BULK_MOVE = "admin.conversations.bulkMove";
    public static final String ADMIN_CONVERSATIONS_BULK_SET_EXCLUDE_FROM_SLACK_AI = "admin.conversations.bulkSetExcludeFromSlackAi";
    public static final String ADMIN_CONVERSATIONS_BULK_SET_PROPERTIES = "admin.conversations.bulkSetProperties";
    public static final String ADMIN_CONVERSATIONS_CONVERT_TO_PUBLIC = "admin.conversations.convertToPublic";
    public static final String ADMIN_CONVERSATIONS_LOOKUP = "admin.conversations.lookup";

    // ------------------------------
    // admin.conversations.ekm
    // ------------------------------

    public static final String ADMIN_CONVERSATIONS_EKM_LIST_ORIGINAL_CONNECTED_CHANNEL_INFO = "admin.conversations.ekm.listOriginalConnectedChannelInfo";

    // ------------------------------
    // admin.conversations.restrictAccess
    // ------------------------------

    public static final String ADMIN_CONVERSATIONS_RESTRICT_ACCESS_ADD_GROUP = "admin.conversations.restrictAccess.addGroup";
    public static final String ADMIN_CONVERSATIONS_RESTRICT_ACCESS_LIST_GROUPS = "admin.conversations.restrictAccess.listGroups";
    public static final String ADMIN_CONVERSATIONS_RESTRICT_ACCESS_REMOVE_GROUP = "admin.conversations.restrictAccess.removeGroup";

    // ------------------------------
    // admin.conversations.whitelist
    // ------------------------------

    @Deprecated // use admin.conversations.restrictAccess.addGroups instead
    public static final String ADMIN_CONVERSATIONS_WHITELIST_ADD = "admin.conversations.whitelist.add";
    @Deprecated // use admin.conversations.restrictAccess.listGroups instead
    public static final String ADMIN_CONVERSATIONS_WHITELIST_LIST_GROUPS_LINKED_TO_CHANNEL = "admin.conversations.whitelist.listGroupsLinkedToChannel";
    @Deprecated // use admin.conversations.restrictAccess.removeGroup instead
    public static final String ADMIN_CONVERSATIONS_WHITELIST_REMOVE = "admin.conversations.whitelist.remove";

    // ------------------------------
    // admin.emoji
    // ------------------------------

    public static final String ADMIN_EMOJI_ADD = "admin.emoji.add";
    public static final String ADMIN_EMOJI_ADD_ALIAS = "admin.emoji.addAlias";
    public static final String ADMIN_EMOJI_LIST = "admin.emoji.list";
    public static final String ADMIN_EMOJI_REMOVE = "admin.emoji.remove";
    public static final String ADMIN_EMOJI_RENAME = "admin.emoji.rename";

    // ------------------------------
    // admin.functions
    // ------------------------------

    public static final String ADMIN_FUNCTIONS_LIST = "admin.functions.list";
    public static final String ADMIN_FUNCTIONS_PERMISSIONS_LOOKUP = "admin.functions.permissions.lookup";
    public static final String ADMIN_FUNCTIONS_PERMISSIONS_SET = "admin.functions.permissions.set";

    // ------------------------------
    // admin.inviteRequests
    // ------------------------------

    public static final String ADMIN_INVITE_REQUESTS_APPROVE = "admin.inviteRequests.approve";
    public static final String ADMIN_INVITE_REQUESTS_DENY = "admin.inviteRequests.deny";
    public static final String ADMIN_INVITE_REQUESTS_LIST = "admin.inviteRequests.list";
    public static final String ADMIN_INVITE_REQUESTS_APPROVED_LIST = "admin.inviteRequests.approved.list";
    public static final String ADMIN_INVITE_REQUESTS_DENIED_LIST = "admin.inviteRequests.denied.list";

    // ------------------------------
    // admin.roles
    // ------------------------------

    public static final String ADMIN_ROLES_LIST_ASSIGNMENTS = "admin.roles.listAssignments";
    public static final String ADMIN_ROLES_ADD_ASSIGNMENTS = "admin.roles.addAssignments";
    public static final String ADMIN_ROLES_REMOVE_ASSIGNMENTS = "admin.roles.removeAssignments";

    // ------------------------------
    // admin.slackbot.skills
    // ------------------------------

    public static final String ADMIN_SLACKBOT_SKILLS_LIST = "admin.slackbot.skills.list";
    public static final String ADMIN_SLACKBOT_SKILLS_PUBLISH = "admin.slackbot.skills.publish";
    public static final String ADMIN_SLACKBOT_SKILLS_SET_AUTO_ENABLED = "admin.slackbot.skills.setAutoEnabled";
    public static final String ADMIN_SLACKBOT_SKILLS_UNPUBLISH = "admin.slackbot.skills.unpublish";

    // ------------------------------
    // admin.teams.admins
    // ------------------------------

    public static final String ADMIN_TEAMS_ADMINS_LIST = "admin.teams.admins.list";

    // ------------------------------
    // admin.teams
    // ------------------------------

    public static final String ADMIN_TEAMS_CREATE = "admin.teams.create";
    public static final String ADMIN_TEAMS_LIST = "admin.teams.list";

    // ------------------------------
    // admin.teams.owners
    // ------------------------------

    public static final String ADMIN_TEAMS_OWNERS_LIST = "admin.teams.owners.list";

    // ------------------------------
    // admin.teams.settings
    // ------------------------------

    public static final String ADMIN_TEAMS_SETTINGS_INFO = "admin.teams.settings.info";
    public static final String ADMIN_TEAMS_SETTINGS_SET_DEFAULT_CHANNELS = "admin.teams.settings.setDefaultChannels";
    public static final String ADMIN_TEAMS_SETTINGS_SET_DESCRIPTION = "admin.teams.settings.setDescription";
    public static final String ADMIN_TEAMS_SETTINGS_SET_DISCOVERABILITY = "admin.teams.settings.setDiscoverability";
    public static final String ADMIN_TEAMS_SETTINGS_SET_ICON = "admin.teams.settings.setIcon";
    public static final String ADMIN_TEAMS_SETTINGS_SET_NAME = "admin.teams.settings.setName";

    // ------------------------------
    // admin.usergroups
    // ------------------------------

    public static final String ADMIN_USERGROUPS_ADD_CHANNELS = "admin.usergroups.addChannels";
    public static final String ADMIN_USERGROUPS_ADD_TEAMS = "admin.usergroups.addTeams";
    public static final String ADMIN_USERGROUPS_ADD_USERS = "admin.usergroups.addUsers";
    public static final String ADMIN_USERGROUPS_CREATE = "admin.usergroups.create";
    public static final String ADMIN_USERGROUPS_FETCH = "admin.usergroups.fetch";
    public static final String ADMIN_USERGROUPS_LIST_CHANNELS = "admin.usergroups.listChannels";
    public static final String ADMIN_USERGROUPS_REMOVE_CHANNELS = "admin.usergroups.removeChannels";
    public static final String ADMIN_USERGROUPS_REMOVE_TEAMS = "admin.usergroups.removeTeams";
    public static final String ADMIN_USERGROUPS_REMOVE_USERS = "admin.usergroups.removeUsers";
    public static final String ADMIN_USERGROUPS_UPDATE = "admin.usergroups.update";
    public static final String ADMIN_USERGROUPS_UPLOAD_USERS = "admin.usergroups.uploadUsers";

    // ------------------------------
    // admin.users
    // ------------------------------

    public static final String ADMIN_USERS_ASSIGN = "admin.users.assign";
    public static final String ADMIN_USERS_DEACTIVATE = "admin.users.deactivate";
    public static final String ADMIN_USERS_GET_EXPIRATION= "admin.users.getExpiration";
    public static final String ADMIN_USERS_INVITE = "admin.users.invite";
    public static final String ADMIN_USERS_LIST = "admin.users.list";
    public static final String ADMIN_USERS_REMOVE = "admin.users.remove";
    public static final String ADMIN_USERS_SET_ADMIN = "admin.users.setAdmin";
    public static final String ADMIN_USERS_SET_EXPIRATION = "admin.users.setExpiration";
    public static final String ADMIN_USERS_SET_OWNER = "admin.users.setOwner";
    public static final String ADMIN_USERS_SET_REGULAR = "admin.users.setRegular";

    // ------------------------------
    // admin.users.access
    // ------------------------------

    public static final String ADMIN_USERS_ACCESS_PAUSE = "admin.users.access.pause";
    public static final String ADMIN_USERS_ACCESS_RESUME = "admin.users.access.resume";

    // ------------------------------
    // admin.users.unsupportedVersions
    // ------------------------------

    public static final String ADMIN_USERS_UNSUPPORTED_VERSIONS_EXPORT = "admin.users.unsupportedVersions.export";

    // ------------------------------
    // admin.users.session
    // ------------------------------

    public static final String ADMIN_USERS_SESSION_INVALIDATE = "admin.users.session.invalidate";
    public static final String ADMIN_USERS_SESSION_LIST = "admin.users.session.list";
    public static final String ADMIN_USERS_SESSION_RESET = "admin.users.session.reset";
    public static final String ADMIN_USERS_SESSION_RESET_BULK = "admin.users.session.resetBulk";
    public static final String ADMIN_USERS_SESSION_SET_SETTINGS = "admin.users.session.setSettings";
    public static final String ADMIN_USERS_SESSION_GET_SETTINGS = "admin.users.session.getSettings";
    public static final String ADMIN_USERS_SESSION_CLEAR_SETTINGS = "admin.users.session.clearSettings";

    // ------------------------------
    // admin.workflows
    // ------------------------------

    public static final String ADMIN_WORKFLOWS_COLLABORATORS_ADD = "admin.workflows.collaborators.add";
    public static final String ADMIN_WORKFLOWS_COLLABORATORS_REMOVE = "admin.workflows.collaborators.remove";
    public static final String ADMIN_WORKFLOWS_PERMISSIONS_LOOKUP = "admin.workflows.permissions.lookup";
    public static final String ADMIN_WORKFLOWS_SEARCH = "admin.workflows.search";
    public static final String ADMIN_WORKFLOWS_UNPUBLISH = "admin.workflows.unpublish";

    // ------------------------------
    // admin.workflows.triggers.types.permissions
    // ------------------------------

    public static final String ADMIN_WORKFLOWS_TRIGGERS_TYPES_PERMISSIONS_LOOKUP = "admin.workflows.triggers.types.permissions.lookup";
    public static final String ADMIN_WORKFLOWS_TRIGGERS_TYPES_PERMISSIONS_SET = "admin.workflows.triggers.types.permissions.set";

    // ------------------------------
    // agents.conversations
    // ------------------------------

    public static final String AGENTS_CONVERSATIONS_ARCHIVE = "agents.conversations.archive";
    public static final String AGENTS_CONVERSATIONS_CREATE = "agents.conversations.create";
    public static final String AGENTS_CONVERSATIONS_GET_CANVAS = "agents.conversations.getCanvas";
    public static final String AGENTS_CONVERSATIONS_LIST_VIEWS = "agents.conversations.listViews";
    public static final String AGENTS_CONVERSATIONS_REMOVE_VIEW = "agents.conversations.removeView";
    public static final String AGENTS_CONVERSATIONS_SET_CANVAS_CONTENT = "agents.conversations.setCanvasContent";
    public static final String AGENTS_CONVERSATIONS_SET_COMMANDS = "agents.conversations.setCommands";
    public static final String AGENTS_CONVERSATIONS_SET_PROPERTIES = "agents.conversations.setProperties";
    public static final String AGENTS_CONVERSATIONS_SET_VIEW = "agents.conversations.setView";

    // ------------------------------
    // agents.sessions
    // ------------------------------

    public static final String AGENTS_SESSIONS_RENAME = "agents.sessions.rename";
    public static final String AGENTS_SESSIONS_SET_STATUS = "agents.sessions.setStatus";

    // ------------------------------
    // api
    // ------------------------------

    public static final String API_TEST = "api.test";

    // ------------------------------
    // apps
    // ------------------------------

    public static final String APPS_CONNECT_MANAGER = "apps.connectManager";
    public static final String APPS_DISCONNECT_MANAGER = "apps.disconnectManager";
    public static final String APPS_MANAGED_INSTALL = "apps.managedInstall";
    public static final String APPS_UNINSTALL = "apps.uninstall";

    // ------------------------------
    // apps.auth.external
    // ------------------------------

    public static final String APPS_AUTH_EXTERNAL_DELETE = "apps.auth.external.delete";
    public static final String APPS_AUTH_EXTERNAL_GET = "apps.auth.external.get";

    // ------------------------------
    // apps.collaborators
    // ------------------------------

    public static final String APPS_COLLABORATORS_ADD = "apps.collaborators.add";
    public static final String APPS_COLLABORATORS_LIST = "apps.collaborators.list";
    public static final String APPS_COLLABORATORS_REMOVE = "apps.collaborators.remove";

    // ------------------------------
    // apps.connections
    // ------------------------------

    public static final String APPS_CONNECTIONS_OPEN = "apps.connections.open";

    // ------------------------------
    // apps.user.connection
    // ------------------------------

    public static final String APPS_USER_CONNECTION_BULK_UPDATE = "apps.user.connection.bulkUpdate";
    public static final String APPS_USER_CONNECTION_REQUEST_AUTH = "apps.user.connection.requestAuth";
    public static final String APPS_USER_CONNECTION_UPDATE = "apps.user.connection.update";

    // ------------------------------
    // apps.icon
    // ------------------------------

    public static final String APPS_ICON_SET = "apps.icon.set";

    // ------------------------------
    // apps.managed.permissions
    // ------------------------------

    public static final String APPS_MANAGED_PERMISSIONS_SET = "apps.managed.permissions.set";

    // ------------------------------
    // apps.managed.teamAccess
    // ------------------------------

    public static final String APPS_MANAGED_TEAM_ACCESS_REVOKE = "apps.managed.teamAccess.revoke";

    // ------------------------------
    // apps.manifest
    // ------------------------------

    public static final String APPS_MANIFEST_CREATE = "apps.manifest.create";
    public static final String APPS_MANIFEST_DELETE = "apps.manifest.delete";
    public static final String APPS_MANIFEST_EXPORT = "apps.manifest.export";
    public static final String APPS_MANIFEST_UPDATE = "apps.manifest.update";
    public static final String APPS_MANIFEST_VALIDATE = "apps.manifest.validate";
    public static final String TOOLING_TOKENS_ROTATE = "tooling.tokens.rotate";

    // ------------------------------
    // apps.event.authorizations
    // ------------------------------

    public static final String APPS_EVENT_AUTHORIZATIONS_LIST = "apps.event.authorizations.list";

    // ------------------------------
    // apps.permissions
    // ------------------------------

    // Developer preview has ended
    // This feature was exclusive to our workspace apps developer preview.
    // The preview has now ended, but fan-favorite features such as token rotation
    // and the Conversations API will become available to classic Slack apps over
    // the coming months.

    @Deprecated
    public static final String APPS_PERMISSIONS_INFO = "apps.permissions.info";
    @Deprecated
    public static final String APPS_PERMISSIONS_REQUEST = "apps.permissions.request";
    @Deprecated
    public static final String APPS_PERMISSIONS_RESOURCES_LIST = "apps.permissions.resources.list";
    @Deprecated
    public static final String APPS_PERMISSIONS_SCOPES_LIST = "apps.permissions.scopes.list";
    @Deprecated
    public static final String APPS_PERMISSIONS_USERS_LIST = "apps.permissions.users.list";
    @Deprecated
    public static final String APPS_PERMISSIONS_USERS_REQUEST = "apps.permissions.users.request";

    // ------------------------------
    // assistant.search
    // ------------------------------

    public static final String ASSISTANT_SEARCH_CONTEXT = "assistant.search.context";
    public static final String ASSISTANT_SEARCH_INFO = "assistant.search.info";

    // ------------------------------
    // assistant.threads
    // ------------------------------

    /**
     * @deprecated Use {@link #AGENTS_SESSIONS_SET_STATUS} instead: https://docs.slack.dev/ai/migrating-to-agent-messaging#migration-replace
     */
    @Deprecated
    public static final String ASSISTANT_THREADS_SET_STATUS = "assistant.threads.setStatus";
    public static final String ASSISTANT_THREADS_SET_SUGGESTED_PROMPTS = "assistant.threads.setSuggestedPrompts";
    /**
     * @deprecated Use {@link #AGENTS_SESSIONS_RENAME} instead: https://docs.slack.dev/ai/migrating-to-agent-messaging#migration-replace
     */
    @Deprecated
    public static final String ASSISTANT_THREADS_SET_TITLE = "assistant.threads.setTitle";

    // ------------------------------
    // auth
    // ------------------------------

    public static final String AUTH_REVOKE = "auth.revoke";
    public static final String AUTH_TEST = "auth.test";

    // ------------------------------
    // auth.teams
    // ------------------------------

    public static final String AUTH_TEAMS_LIST = "auth.teams.list";

    // ------------------------------
    // blocks
    // ------------------------------

    public static final String BLOCKS_VALIDATE = "blocks.validate";

    // ------------------------------
    // bookmarks
    // ------------------------------

    public static final String BOOKMARKS_ADD = "bookmarks.add";
    public static final String BOOKMARKS_EDIT = "bookmarks.edit";
    public static final String BOOKMARKS_LIST = "bookmarks.list";
    public static final String BOOKMARKS_REMOVE = "bookmarks.remove";

    // ------------------------------
    // bots
    // ------------------------------

    public static final String BOTS_INFO = "bots.info";

    // ------------------------------
    // calls
    // ------------------------------

    public static final String CALLS_ADD = "calls.add";
    public static final String CALLS_END = "calls.end";
    public static final String CALLS_INFO = "calls.info";
    public static final String CALLS_UPDATE = "calls.update";

    // ------------------------------
    // calls.participants
    // ------------------------------

    public static final String CALLS_PARTICIPANTS_ADD = "calls.participants.add";
    public static final String CALLS_PARTICIPANTS_REMOVE = "calls.participants.remove";

    // ------------------------------
    // canvases
    // ------------------------------

    public static final String CANVASES_ACCESS_DELETE = "canvases.access.delete";
    public static final String CANVASES_ACCESS_SET = "canvases.access.set";
    public static final String CANVASES_CREATE = "canvases.create";
    public static final String CANVASES_DELETE = "canvases.delete";
    public static final String CANVASES_EDIT = "canvases.edit";
    public static final String CANVASES_GET_CONTENT = "canvases.getContent";
    public static final String CANVASES_SECTIONS_LOOKUP = "canvases.sections.lookup";

    // ------------------------------
    // channels
    // ------------------------------

    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_ARCHIVE = "channels.archive";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_CREATE = "channels.create";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_HISTORY = "channels.history";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_INFO = "channels.info";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_INVITE = "channels.invite";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_JOIN = "channels.join";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_KICK = "channels.kick";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_LEAVE = "channels.leave";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_LIST = "channels.list";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_MARK = "channels.mark";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_RENAME = "channels.rename";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_REPLIES = "channels.replies";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_SET_PURPOSE = "channels.setPurpose";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_SET_TOPIC = "channels.setTopic";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String CHANNELS_UNARCHIVE = "channels.unarchive";

    // ------------------------------
    // chat
    // ------------------------------

    public static final String CHAT_APPEND_STREAM = "chat.appendStream";
    public static final String CHAT_DELETE = "chat.delete";
    public static final String CHAT_DELETE_SCHEDULED_MESSAGE = "chat.deleteScheduledMessage";
    public static final String CHAT_GET_PERMALINK = "chat.getPermalink";
    public static final String CHAT_ME_MESSAGE = "chat.meMessage";
    public static final String CHAT_POST_EPHEMERAL = "chat.postEphemeral";
    public static final String CHAT_POST_MESSAGE = "chat.postMessage";
    public static final String CHAT_SCHEDULE_MESSAGE = "chat.scheduleMessage";
    public static final String CHAT_START_STREAM = "chat.startStream";
    public static final String CHAT_STOP_STREAM = "chat.stopStream";
    public static final String CHAT_UNFURL = "chat.unfurl";
    public static final String CHAT_UPDATE = "chat.update";

    // ------------------------------
    // chat.scheduledMessages
    // ------------------------------

    public static final String CHAT_SCHEDULED_MESSAGES_LIST = "chat.scheduledMessages.list";

    // ------------------------------
    // conversations
    // ------------------------------

    public static final String CONVERSATIONS_ARCHIVE = "conversations.archive";
    public static final String CONVERSATIONS_CLOSE = "conversations.close";
    public static final String CONVERSATIONS_CREATE = "conversations.create";
    public static final String CONVERSATIONS_HISTORY = "conversations.history";
    public static final String CONVERSATIONS_INFO = "conversations.info";
    public static final String CONVERSATIONS_INVITE = "conversations.invite";
    public static final String CONVERSATIONS_JOIN = "conversations.join";
    public static final String CONVERSATIONS_KICK = "conversations.kick";
    public static final String CONVERSATIONS_LEAVE = "conversations.leave";
    public static final String CONVERSATIONS_LIST = "conversations.list";
    public static final String CONVERSATIONS_MARK = "conversations.mark";
    public static final String CONVERSATIONS_MEMBERS = "conversations.members";
    public static final String CONVERSATIONS_OPEN = "conversations.open";
    public static final String CONVERSATIONS_RENAME = "conversations.rename";
    public static final String CONVERSATIONS_REPLIES = "conversations.replies";
    public static final String CONVERSATIONS_SET_PURPOSE = "conversations.setPurpose";
    public static final String CONVERSATIONS_SET_TOPIC = "conversations.setTopic";
    public static final String CONVERSATIONS_UNARCHIVE = "conversations.unarchive";

    // Slack Connect APIs
    public static final String CONVERSATIONS_INVITE_SHARED = "conversations.inviteShared";
    public static final String CONVERSATIONS_ACCEPT_SHARED_INVITE = "conversations.acceptSharedInvite";
    public static final String CONVERSATIONS_APPROVE_SHARED_INVITE = "conversations.approveSharedInvite";
    public static final String CONVERSATIONS_DECLINE_SHARED_INVITE = "conversations.declineSharedInvite";
    public static final String CONVERSATIONS_LIST_CONNECT_INVITES = "conversations.listConnectInvites";

    public static final String CONVERSATIONS_CANVASES_CREATE = "conversations.canvases.create";
    public static final String CONVERSATIONS_EXTERNAL_INVITE_PERMISSIONS_SET = "conversations.externalInvitePermissions.set";

    public static final String CONVERSATIONS_REQUEST_SHARED_INVITE_APPROVE = "conversations.requestSharedInvite.approve";
    public static final String CONVERSATIONS_REQUEST_SHARED_INVITE_DENY = "conversations.requestSharedInvite.deny";
    public static final String CONVERSATIONS_REQUEST_SHARED_INVITE_LIST = "conversations.requestSharedInvite.list";

    // ------------------------------
    // dialog
    // ------------------------------

    public static final String DIALOG_OPEN = "dialog.open";

    // ------------------------------
    // dnd
    // ------------------------------

    public static final String DND_END_DND = "dnd.endDnd";
    public static final String DND_END_SNOOZE = "dnd.endSnooze";
    public static final String DND_INFO = "dnd.info";
    public static final String DND_SET_SNOOZE = "dnd.setSnooze";
    public static final String DND_TEAM_INFO = "dnd.teamInfo";

    // ------------------------------
    // emoji
    // ------------------------------

    public static final String EMOJI_LIST = "emoji.list";

    // ------------------------------
    // entity
    // ------------------------------

    public static final String ENTITY_ACKNOWLEDGE_COMMENT_ACTION = "entity.acknowledgeCommentAction";
    public static final String ENTITY_PRESENT_COMMENTS = "entity.presentComments";
    public static final String ENTITY_PRESENT_DETAILS = "entity.presentDetails";

    // ------------------------------
    // files.comments
    // ------------------------------

    @Deprecated // https://docs.slack.dev/changelog/2018-05-file-threads-soon-tread
    public static final String FILES_COMMENTS_ADD = "files.comments.add";
    @Deprecated // https://docs.slack.dev/changelog/2018-05-file-threads-soon-tread
    public static final String FILES_COMMENTS_DELETE = "files.comments.delete";
    @Deprecated // https://docs.slack.dev/changelog/2018-05-file-threads-soon-tread
    public static final String FILES_COMMENTS_EDIT = "files.comments.edit";

    // ------------------------------
    // files
    // ------------------------------

    public static final String FILES_DELETE = "files.delete";
    public static final String FILES_INFO = "files.info";
    public static final String FILES_LIST = "files.list";
    public static final String FILES_REVOKE_PUBLIC_URL = "files.revokePublicURL";
    public static final String FILES_SHARED_PUBLIC_URL = "files.sharedPublicURL";
    @Deprecated // https://docs.slack.dev/changelog/2024-04-a-better-way-to-upload-files-is-here-to-stay
    public static final String FILES_UPLOAD = "files.upload";

    public static final String FILES_GET_UPLOAD_URL_EXTERNAL = "files.getUploadURLExternal";

    public static final String FILES_COMPLETE_UPLOAD_EXTERNAL = "files.completeUploadExternal";

    // ------------------------------
    // files.remote
    // https://docs.slack.dev/messaging/working-with-files#remote
    // ------------------------------

    public static final String FILES_REMOTE_ADD = "files.remote.add";
    public static final String FILES_REMOTE_INFO = "files.remote.info";
    public static final String FILES_REMOTE_LIST = "files.remote.list";
    public static final String FILES_REMOTE_REMOVE = "files.remote.remove";
    public static final String FILES_REMOTE_SHARE = "files.remote.share";
    public static final String FILES_REMOTE_UPDATE = "files.remote.update";

    // ------------------------------
    // functions
    // ------------------------------

    public static final String FUNCTIONS_COMPLETE_SUCCESS = "functions.completeSuccess";
    public static final String FUNCTIONS_COMPLETE_ERROR = "functions.completeError";

    // ------------------------------
    // functions.distributions.permissions
    // ------------------------------

    public static final String FUNCTIONS_DISTRIBUTIONS_PERMISSIONS_ADD = "functions.distributions.permissions.add";
    public static final String FUNCTIONS_DISTRIBUTIONS_PERMISSIONS_LIST = "functions.distributions.permissions.list";
    public static final String FUNCTIONS_DISTRIBUTIONS_PERMISSIONS_REMOVE = "functions.distributions.permissions.remove";
    public static final String FUNCTIONS_DISTRIBUTIONS_PERMISSIONS_SET = "functions.distributions.permissions.set";

    // ------------------------------
    // functions.workflows.steps
    // ------------------------------

    public static final String FUNCTIONS_WORKFLOWS_STEPS_LIST = "functions.workflows.steps.list";
    public static final String FUNCTIONS_WORKFLOWS_STEPS_RESPONSES_EXPORT = "functions.workflows.steps.responses.export";

    // ------------------------------
    // groups
    // ------------------------------

    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_ARCHIVE = "groups.archive";
    @Deprecated // https://github.com/slackapi/slack-api-specs/issues/12
    public static final String GROUPS_CLOSE = "groups.close";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_CREATE = "groups.create";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_CREATE_CHILD = "groups.createChild";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_HISTORY = "groups.history";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_INFO = "groups.info";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_INVITE = "groups.invite";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_KICK = "groups.kick";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_LEAVE = "groups.leave";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_LIST = "groups.list";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_MARK = "groups.mark";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_OPEN = "groups.open";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_RENAME = "groups.rename";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_SET_PURPOSE = "groups.setPurpose";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_SET_TOPIC = "groups.setTopic";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_UNARCHIVE = "groups.unarchive";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String GROUPS_REPLIES = "groups.replies";

    // ------------------------------
    // im
    // ------------------------------

    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String IM_CLOSE = "im.close";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String IM_HISTORY = "im.history";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String IM_LIST = "im.list";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String IM_MARK = "im.mark";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String IM_OPEN = "im.open";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String IM_REPLIES = "im.replies";

    // ------------------------------
    // migration
    // ------------------------------

    public static final String MIGRATION_EXCHANGE = "migration.exchange";

    // ------------------------------
    // mpim
    // ------------------------------

    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String MPIM_CLOSE = "mpim.close";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String MPIM_HISTORY = "mpim.history";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String MPIM_LIST = "mpim.list";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String MPIM_MARK = "mpim.mark";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String MPIM_OPEN = "mpim.open";
    @Deprecated // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    public static final String MPIM_REPLIES = "mpim.replies";

    // ------------------------------
    // oauth
    // ------------------------------

    public static final String OAUTH_ACCESS = "oauth.access";
    public static final String OAUTH_V2_ACCESS = "oauth.v2.access";
    public static final String OAUTH_V2_BEGIN_SHORT_TOKEN_ROTATION = "oauth.v2.beginShortTokenRotation";
    public static final String OAUTH_V2_COMPLETE_SHORT_TOKEN_ROTATION = "oauth.v2.completeShortTokenRotation";
    public static final String OAUTH_V2_EXCHANGE = "oauth.v2.exchange";
    public static final String OAUTH_V2_USER_ACCESS = "oauth.v2.user.access";
    public static final String OAUTH_TOKEN = "oauth.token";

    // ------------------------------
    // openid.connect
    // ------------------------------

    public static final String OPENID_CONNECT_TOKEN = "openid.connect.token";
    public static final String OPENID_CONNECT_USER_INFO = "openid.connect.userInfo";

    // ------------------------------
    // pins
    // ------------------------------

    public static final String PINS_ADD = "pins.add";
    public static final String PINS_LIST = "pins.list";
    public static final String PINS_REMOVE = "pins.remove";

    // ------------------------------
    // reactions
    // ------------------------------

    public static final String REACTIONS_ADD = "reactions.add";
    public static final String REACTIONS_GET = "reactions.get";
    public static final String REACTIONS_LIST = "reactions.list";
    public static final String REACTIONS_REMOVE = "reactions.remove";

    // ------------------------------
    // reminders
    // ------------------------------

    public static final String REMINDERS_ADD = "reminders.add";
    public static final String REMINDERS_COMPLETE = "reminders.complete";
    public static final String REMINDERS_DELETE = "reminders.delete";
    public static final String REMINDERS_INFO = "reminders.info";
    public static final String REMINDERS_LIST = "reminders.list";

    // ------------------------------
    // rtm
    // ------------------------------

    @Deprecated // https://docs.slack.dev/changelog/2024-09-legacy-custom-bots-classic-apps-deprecation
    public static final String RTM_CONNECT = "rtm.connect";
    @Deprecated // https://docs.slack.dev/changelog/2021-10-rtm-start-to-stop
    public static final String RTM_START = "rtm.start";

    // ------------------------------
    // search
    // ------------------------------

    public static final String SEARCH_ALL = "search.all";
    public static final String SEARCH_FILES = "search.files";
    public static final String SEARCH_MESSAGES = "search.messages";

    // ------------------------------
    // slackLists
    // ------------------------------

    public static final String SLACKLISTS_ACCESS_DELETE = "slackLists.access.delete";
    public static final String SLACKLISTS_ACCESS_SET = "slackLists.access.set";
    public static final String SLACKLISTS_CREATE = "slackLists.create";
    public static final String SLACKLISTS_DOWNLOAD_GET = "slackLists.download.get";
    public static final String SLACKLISTS_DOWNLOAD_START = "slackLists.download.start";
    public static final String SLACKLISTS_ITEMS_CREATE = "slackLists.items.create";
    public static final String SLACKLISTS_ITEMS_DELETE = "slackLists.items.delete";
    public static final String SLACKLISTS_ITEMS_DELETE_MULTIPLE = "slackLists.items.deleteMultiple";
    public static final String SLACKLISTS_ITEMS_INFO = "slackLists.items.info";
    public static final String SLACKLISTS_ITEMS_LIST = "slackLists.items.list";
    public static final String SLACKLISTS_ITEMS_UPDATE = "slackLists.items.update";
    public static final String SLACKLISTS_UPDATE = "slackLists.update";

    // ------------------------------
    // slackbot.feedback
    // ------------------------------

    public static final String SLACKBOT_FEEDBACK_LIST = "slackbot.feedback.list";

    // ------------------------------
    // slackbot.skillSets
    // ------------------------------

    public static final String SLACKBOT_SKILL_SETS_CREATE = "slackbot.skillSets.create";
    public static final String SLACKBOT_SKILL_SETS_DELETE = "slackbot.skillSets.delete";
    public static final String SLACKBOT_SKILL_SETS_INFO = "slackbot.skillSets.info";
    public static final String SLACKBOT_SKILL_SETS_ITEMS_ADD = "slackbot.skillSets.items.add";
    public static final String SLACKBOT_SKILL_SETS_ITEMS_REMOVE = "slackbot.skillSets.items.remove";
    public static final String SLACKBOT_SKILL_SETS_LIBRARY_ADD = "slackbot.skillSets.library.add";
    public static final String SLACKBOT_SKILL_SETS_LIBRARY_REMOVE = "slackbot.skillSets.library.remove";
    public static final String SLACKBOT_SKILL_SETS_LIST = "slackbot.skillSets.list";
    public static final String SLACKBOT_SKILL_SETS_UPDATE = "slackbot.skillSets.update";

    // ------------------------------
    // slackbot.skills
    // ------------------------------

    public static final String SLACKBOT_SKILLS_CREATE = "slackbot.skills.create";
    public static final String SLACKBOT_SKILLS_DELETE = "slackbot.skills.delete";
    public static final String SLACKBOT_SKILLS_INFO = "slackbot.skills.info";
    public static final String SLACKBOT_SKILLS_LIBRARY_ADD = "slackbot.skills.library.add";
    public static final String SLACKBOT_SKILLS_LIBRARY_REMOVE = "slackbot.skills.library.remove";
    public static final String SLACKBOT_SKILLS_LIST = "slackbot.skills.list";
    public static final String SLACKBOT_SKILLS_UPDATE = "slackbot.skills.update";

    // ------------------------------
    // slackbot.traces
    // ------------------------------

    public static final String SLACKBOT_TRACES_LIST = "slackbot.traces.list";

    // ------------------------------
    // stars
    // ------------------------------

    /**
     * @deprecated Stars can no longer be viewed or interacted with by end-users: https://docs.slack.dev/changelog/2023-07-its-later-already-for-stars-and-reminders
     * Use {@link #TODOS_CREATE} instead.
     */
    @Deprecated
    public static final String STARS_ADD = "stars.add";
    /**
     * @deprecated Stars can no longer be viewed or interacted with by end-users: https://docs.slack.dev/changelog/2023-07-its-later-already-for-stars-and-reminders
     * Use {@link #TODOS_LIST} instead.
     */
    @Deprecated
    public static final String STARS_LIST = "stars.list";
    /**
     * @deprecated Stars can no longer be viewed or interacted with by end-users: https://docs.slack.dev/changelog/2023-07-its-later-already-for-stars-and-reminders
     * Use {@link #TODOS_UPDATE} to mark a to-do completed instead.
     */
    @Deprecated
    public static final String STARS_REMOVE = "stars.remove";
    // ------------------------------
    // team
    // ------------------------------

    public static final String TEAM_ACCESS_LOGS = "team.accessLogs";
    public static final String TEAM_BILLABLE_INFO = "team.billableInfo";
    public static final String TEAM_INFO = "team.info";
    public static final String TEAM_INTEGRATION_LOGS = "team.integrationLogs";
    public static final String TEAM_BILLING_INFO = "team.billing.info";
    public static final String TEAM_PREFERENCES_LIST = "team.preferences.list";

    public static final String TEAM_EXTERNAL_TEAMS_LIST = "team.externalTeams.list";
    public static final String TEAM_EXTERNAL_TEAMS_DISCONNECT = "team.externalTeams.disconnect";

    // ------------------------------
    // team.profile
    // ------------------------------

    public static final String TEAM_PROFILE_GET = "team.profile.get";

    // ------------------------------
    // todos
    // ------------------------------

    public static final String TODOS_CREATE = "todos.create";
    public static final String TODOS_LIST = "todos.list";
    public static final String TODOS_UPDATE = "todos.update";

    // ------------------------------
    // usergroups
    // ------------------------------

    public static final String USERGROUPS_CREATE = "usergroups.create";
    public static final String USERGROUPS_DISABLE = "usergroups.disable";
    public static final String USERGROUPS_ENABLE = "usergroups.enable";
    public static final String USERGROUPS_LIST = "usergroups.list";
    public static final String USERGROUPS_UPDATE = "usergroups.update";

    // ------------------------------
    // usergroups.users
    // ------------------------------

    public static final String USERGROUPS_USERS_LIST = "usergroups.users.list";
    public static final String USERGROUPS_USERS_UPDATE = "usergroups.users.update";

    // ------------------------------
    // users
    // ------------------------------

    public static final String USERS_CONVERSATIONS = "users.conversations";
    public static final String USERS_DELETE_PHOTO = "users.deletePhoto";
    public static final String USERS_GET_PRESENCE = "users.getPresence";
    public static final String USERS_IDENTITY = "users.identity";
    public static final String USERS_INFO = "users.info";
    public static final String USERS_LIST = "users.list";
    public static final String USERS_LOOKUP_BY_EMAIL = "users.lookupByEmail";
    public static final String USERS_SET_ACTIVE = "users.setActive";
    public static final String USERS_SET_PHOTO = "users.setPhoto";
    public static final String USERS_SET_PRESENCE = "users.setPresence";
    public static final String USERS_DISCOVERABLE_CONTACTS_LOOKUP = "users.discoverableContacts.lookup";

    // ------------------------------
    // users.profile
    // ------------------------------

    public static final String USERS_PROFILE_GET = "users.profile.get";
    public static final String USERS_PROFILE_SET = "users.profile.set";

    // ------------------------------
    // views
    // https://docs.slack.dev/surfaces/modals
    // ------------------------------

    public static final String VIEWS_OPEN = "views.open";
    public static final String VIEWS_PUSH = "views.push";
    public static final String VIEWS_UPDATE = "views.update";

    // https://docs.slack.dev/surfaces
    public static final String VIEWS_PUBLISH = "views.publish";

    // ------------------------------
    // workflows
    // ------------------------------
    public static final String WORKFLOWS_FEATURED_ADD = "workflows.featured.add";
    public static final String WORKFLOWS_FEATURED_LIST = "workflows.featured.list";
    public static final String WORKFLOWS_FEATURED_REMOVE = "workflows.featured.remove";
    public static final String WORKFLOWS_FEATURED_SET = "workflows.featured.set";
    /**
     * @deprecated Steps from Apps retired in September 2024: https://docs.slack.dev/changelog/2023-08-workflow-steps-from-apps-step-back
     * Use new custom steps instead: https://docs.slack.dev/workflows/workflow-steps
     */
    @Deprecated
    public static final String WORKFLOWS_STEP_COMPLETED = "workflows.stepCompleted";
    /**
     * @deprecated Steps from Apps retired in September 2024: https://docs.slack.dev/changelog/2023-08-workflow-steps-from-apps-step-back
     * Use new custom steps instead: https://docs.slack.dev/workflows/workflow-steps
     */
    @Deprecated
    public static final String WORKFLOWS_STEP_FAILED = "workflows.stepFailed";
    public static final String WORKFLOWS_TRIGGERS_PERMISSIONS_ADD = "workflows.triggers.permissions.add";
    public static final String WORKFLOWS_TRIGGERS_PERMISSIONS_LIST = "workflows.triggers.permissions.list";
    public static final String WORKFLOWS_TRIGGERS_PERMISSIONS_REMOVE = "workflows.triggers.permissions.remove";
    public static final String WORKFLOWS_TRIGGERS_PERMISSIONS_SET = "workflows.triggers.permissions.set";
    /**
     * @deprecated Steps from Apps retired in September 2024: https://docs.slack.dev/changelog/2023-08-workflow-steps-from-apps-step-back
     * Use new custom steps instead: https://docs.slack.dev/workflows/workflow-steps
     */
    @Deprecated
    public static final String WORKFLOWS_UPDATE_STEP = "workflows.updateStep";
}
