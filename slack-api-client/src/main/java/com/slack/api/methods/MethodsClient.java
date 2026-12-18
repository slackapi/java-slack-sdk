package com.slack.api.methods;

import com.slack.api.RequestConfigurator;
import com.slack.api.methods.request.admin.analytics.AdminAnalyticsGetFileRequest;
import com.slack.api.methods.request.admin.analytics.channels.AdminAnalyticsChannelsActivityRequest;
import com.slack.api.methods.request.admin.analytics.channels.AdminAnalyticsChannelsMetadataRequest;
import com.slack.api.methods.request.admin.analytics.members.AdminAnalyticsMembersActivityRequest;
import com.slack.api.methods.request.admin.analytics.members.AdminAnalyticsMembersMetadataRequest;
import com.slack.api.methods.request.admin.analytics.messages.AdminAnalyticsMessagesActivityRequest;
import com.slack.api.methods.request.admin.analytics.messages.AdminAnalyticsMessagesMetadataRequest;
import com.slack.api.methods.request.admin.analytics.slackbot.AdminAnalyticsSlackbotSkillsRequest;
import com.slack.api.methods.request.admin.analytics.slackbot.AdminAnalyticsSlackbotToolsRequest;
import com.slack.api.methods.request.admin.apps.*;
import com.slack.api.methods.request.admin.apps.mcp.servers.AdminAppsMcpServersListRequest;
import com.slack.api.methods.request.admin.apps.mcp.servers.permissions.AdminAppsMcpServersPermissionsListRequest;
import com.slack.api.methods.request.admin.apps.mcp.servers.permissions.AdminAppsMcpServersPermissionsSetRequest;
import com.slack.api.methods.request.admin.apps.permissions.AdminAppsPermissionsAddRequest;
import com.slack.api.methods.request.admin.apps.permissions.AdminAppsPermissionsListRequest;
import com.slack.api.methods.request.admin.apps.permissions.AdminAppsPermissionsRemoveRequest;
import com.slack.api.methods.request.admin.apps.permissions.AdminAppsPermissionsSetRequest;
import com.slack.api.methods.request.admin.audit.anomaly.allow.AdminAuditAnomalyAllowGetItemRequest;
import com.slack.api.methods.request.admin.audit.anomaly.allow.AdminAuditAnomalyAllowUpdateItemRequest;
import com.slack.api.methods.request.admin.auth.policy.AdminAuthPolicyAssignEntitiesRequest;
import com.slack.api.methods.request.admin.auth.policy.AdminAuthPolicyGetEntitiesRequest;
import com.slack.api.methods.request.admin.auth.policy.AdminAuthPolicyRemoveEntitiesRequest;
import com.slack.api.methods.request.admin.barriers.AdminBarriersCreateRequest;
import com.slack.api.methods.request.admin.barriers.AdminBarriersDeleteRequest;
import com.slack.api.methods.request.admin.barriers.AdminBarriersListRequest;
import com.slack.api.methods.request.admin.barriers.AdminBarriersUpdateRequest;
import com.slack.api.methods.request.admin.conversations.*;
import com.slack.api.methods.request.admin.conversations.ekm.AdminConversationsEkmListOriginalConnectedChannelInfoRequest;
import com.slack.api.methods.request.admin.conversations.restrict_access.AdminConversationsRestrictAccessAddGroupRequest;
import com.slack.api.methods.request.admin.conversations.restrict_access.AdminConversationsRestrictAccessListGroupsRequest;
import com.slack.api.methods.request.admin.conversations.restrict_access.AdminConversationsRestrictAccessRemoveGroupRequest;
import com.slack.api.methods.request.admin.conversations.whitelist.AdminConversationsWhitelistAddRequest;
import com.slack.api.methods.request.admin.conversations.whitelist.AdminConversationsWhitelistListGroupsLinkedToChannelRequest;
import com.slack.api.methods.request.admin.conversations.whitelist.AdminConversationsWhitelistRemoveRequest;
import com.slack.api.methods.request.admin.emoji.*;
import com.slack.api.methods.request.admin.functions.AdminFunctionsListRequest;
import com.slack.api.methods.request.admin.functions.AdminFunctionsPermissionsLookupRequest;
import com.slack.api.methods.request.admin.functions.AdminFunctionsPermissionsSetRequest;
import com.slack.api.methods.request.admin.invite_requests.*;
import com.slack.api.methods.request.admin.roles.AdminRolesAddAssignmentsRequest;
import com.slack.api.methods.request.admin.roles.AdminRolesListAssignmentsRequest;
import com.slack.api.methods.request.admin.roles.AdminRolesRemoveAssignmentsRequest;
import com.slack.api.methods.request.admin.slackbot.skills.AdminSlackbotSkillsListRequest;
import com.slack.api.methods.request.admin.slackbot.skills.AdminSlackbotSkillsPublishRequest;
import com.slack.api.methods.request.admin.slackbot.skills.AdminSlackbotSkillsSetAutoEnabledRequest;
import com.slack.api.methods.request.admin.slackbot.skills.AdminSlackbotSkillsUnpublishRequest;
import com.slack.api.methods.request.admin.teams.AdminTeamsAdminsListRequest;
import com.slack.api.methods.request.admin.teams.AdminTeamsCreateRequest;
import com.slack.api.methods.request.admin.teams.AdminTeamsListRequest;
import com.slack.api.methods.request.admin.teams.owners.AdminTeamsOwnersListRequest;
import com.slack.api.methods.request.admin.teams.settings.*;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsAddChannelsRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsAddTeamsRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsAddUsersRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsCreateRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsFetchRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsListChannelsRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsRemoveChannelsRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsRemoveTeamsRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsRemoveUsersRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsUpdateRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsUploadUsersRequest;
import com.slack.api.methods.request.admin.users.*;
import com.slack.api.methods.request.admin.users.access.AdminUsersAccessPauseRequest;
import com.slack.api.methods.request.admin.users.access.AdminUsersAccessResumeRequest;
import com.slack.api.methods.request.admin.users.unsupported_versions.AdminUsersUnsupportedVersionsExportRequest;
import com.slack.api.methods.request.admin.workflows.*;
import com.slack.api.methods.request.admin.workflows.triggers.types.permissions.AdminWorkflowsTriggersTypesPermissionsLookupRequest;
import com.slack.api.methods.request.admin.workflows.triggers.types.permissions.AdminWorkflowsTriggersTypesPermissionsSetRequest;
import com.slack.api.methods.request.agents.conversations.AgentsConversationsArchiveRequest;
import com.slack.api.methods.request.agents.conversations.AgentsConversationsCreateRequest;
import com.slack.api.methods.request.agents.conversations.AgentsConversationsGetCanvasRequest;
import com.slack.api.methods.request.agents.conversations.AgentsConversationsListViewsRequest;
import com.slack.api.methods.request.agents.conversations.AgentsConversationsRemoveViewRequest;
import com.slack.api.methods.request.agents.conversations.AgentsConversationsSetCanvasContentRequest;
import com.slack.api.methods.request.agents.conversations.AgentsConversationsSetCommandsRequest;
import com.slack.api.methods.request.agents.conversations.AgentsConversationsSetPropertiesRequest;
import com.slack.api.methods.request.agents.conversations.AgentsConversationsSetViewRequest;
import com.slack.api.methods.request.agents.sessions.AgentsSessionsRenameRequest;
import com.slack.api.methods.request.agents.sessions.AgentsSessionsSetStatusRequest;
import com.slack.api.methods.request.api.ApiTestRequest;
import com.slack.api.methods.request.apps.AppsConnectManagerRequest;
import com.slack.api.methods.request.apps.AppsDisconnectManagerRequest;
import com.slack.api.methods.request.apps.AppsManagedInstallRequest;
import com.slack.api.methods.request.apps.AppsUninstallRequest;
import com.slack.api.methods.request.apps.auth.external.AppsAuthExternalDeleteRequest;
import com.slack.api.methods.request.apps.auth.external.AppsAuthExternalGetRequest;
import com.slack.api.methods.request.apps.collaborators.AppsCollaboratorsAddRequest;
import com.slack.api.methods.request.apps.collaborators.AppsCollaboratorsListRequest;
import com.slack.api.methods.request.apps.collaborators.AppsCollaboratorsRemoveRequest;
import com.slack.api.methods.request.apps.connections.AppsConnectionsOpenRequest;
import com.slack.api.methods.request.apps.event.authorizations.AppsEventAuthorizationsListRequest;
import com.slack.api.methods.request.apps.icon.AppsIconSetRequest;
import com.slack.api.methods.request.apps.managed.permissions.AppsManagedPermissionsSetRequest;
import com.slack.api.methods.request.apps.managed.team_access.AppsManagedTeamAccessRevokeRequest;
import com.slack.api.methods.request.apps.user.connection.AppsUserConnectionBulkUpdateRequest;
import com.slack.api.methods.request.apps.user.connection.AppsUserConnectionRequestAuthRequest;
import com.slack.api.methods.request.apps.user.connection.AppsUserConnectionUpdateRequest;
import com.slack.api.methods.request.apps.manifest.*;
import com.slack.api.methods.request.apps.permissions.AppsPermissionsInfoRequest;
import com.slack.api.methods.request.apps.permissions.AppsPermissionsRequestRequest;
import com.slack.api.methods.request.apps.permissions.resources.AppsPermissionsResourcesListRequest;
import com.slack.api.methods.request.apps.permissions.scopes.AppsPermissionsScopesListRequest;
import com.slack.api.methods.request.apps.permissions.users.AppsPermissionsUsersListRequest;
import com.slack.api.methods.request.apps.permissions.users.AppsPermissionsUsersRequestRequest;
import com.slack.api.methods.request.assistant.search.AssistantSearchContextRequest;
import com.slack.api.methods.request.assistant.search.AssistantSearchInfoRequest;
import com.slack.api.methods.request.assistant.threads.AssistantThreadsSetStatusRequest;
import com.slack.api.methods.request.assistant.threads.AssistantThreadsSetSuggestedPromptsRequest;
import com.slack.api.methods.request.assistant.threads.AssistantThreadsSetTitleRequest;
import com.slack.api.methods.request.auth.AuthRevokeRequest;
import com.slack.api.methods.request.auth.AuthTestRequest;
import com.slack.api.methods.request.auth.teams.AuthTeamsListRequest;
import com.slack.api.methods.request.blocks.BlocksValidateRequest;
import com.slack.api.methods.request.bookmarks.BookmarksAddRequest;
import com.slack.api.methods.request.bookmarks.BookmarksEditRequest;
import com.slack.api.methods.request.bookmarks.BookmarksListRequest;
import com.slack.api.methods.request.bookmarks.BookmarksRemoveRequest;
import com.slack.api.methods.request.bots.BotsInfoRequest;
import com.slack.api.methods.request.calls.CallsAddRequest;
import com.slack.api.methods.request.calls.CallsEndRequest;
import com.slack.api.methods.request.calls.CallsInfoRequest;
import com.slack.api.methods.request.calls.CallsUpdateRequest;
import com.slack.api.methods.request.calls.participants.CallsParticipantsAddRequest;
import com.slack.api.methods.request.calls.participants.CallsParticipantsRemoveRequest;
import com.slack.api.methods.request.canvases.CanvasesCreateRequest;
import com.slack.api.methods.request.canvases.CanvasesDeleteRequest;
import com.slack.api.methods.request.canvases.CanvasesEditRequest;
import com.slack.api.methods.request.canvases.CanvasesGetContentRequest;
import com.slack.api.methods.request.canvases.access.CanvasesAccessDeleteRequest;
import com.slack.api.methods.request.canvases.access.CanvasesAccessSetRequest;
import com.slack.api.methods.request.canvases.sections.CanvasesSectionsLookupRequest;
import com.slack.api.methods.request.channels.*;
import com.slack.api.methods.request.chat.*;
import com.slack.api.methods.request.chat.scheduled_messages.ChatScheduledMessagesListRequest;
import com.slack.api.methods.request.conversations.*;
import com.slack.api.methods.request.conversations.canvases.ConversationsCanvasesCreateRequest;
import com.slack.api.methods.request.conversations.request_shared_invite.ConversationsRequestSharedInviteApproveRequest;
import com.slack.api.methods.request.conversations.request_shared_invite.ConversationsRequestSharedInviteDenyRequest;
import com.slack.api.methods.request.conversations.request_shared_invite.ConversationsRequestSharedInviteListRequest;
import com.slack.api.methods.request.dialog.DialogOpenRequest;
import com.slack.api.methods.request.dnd.*;
import com.slack.api.methods.request.emoji.EmojiListRequest;
import com.slack.api.methods.request.entity.EntityAcknowledgeCommentActionRequest;
import com.slack.api.methods.request.entity.EntityPresentCommentsRequest;
import com.slack.api.methods.request.entity.EntityPresentDetailsRequest;
import com.slack.api.methods.request.files.*;
import com.slack.api.methods.request.files.comments.FilesCommentsAddRequest;
import com.slack.api.methods.request.files.comments.FilesCommentsDeleteRequest;
import com.slack.api.methods.request.files.comments.FilesCommentsEditRequest;
import com.slack.api.methods.request.files.remote.*;
import com.slack.api.methods.request.functions.FunctionsCompleteErrorRequest;
import com.slack.api.methods.request.functions.FunctionsCompleteSuccessRequest;
import com.slack.api.methods.request.functions.distributions.permissions.FunctionsDistributionsPermissionsAddRequest;
import com.slack.api.methods.request.functions.distributions.permissions.FunctionsDistributionsPermissionsListRequest;
import com.slack.api.methods.request.functions.distributions.permissions.FunctionsDistributionsPermissionsRemoveRequest;
import com.slack.api.methods.request.functions.distributions.permissions.FunctionsDistributionsPermissionsSetRequest;
import com.slack.api.methods.request.functions.workflows.steps.FunctionsWorkflowsStepsListRequest;
import com.slack.api.methods.request.functions.workflows.steps.responses.FunctionsWorkflowsStepsResponsesExportRequest;
import com.slack.api.methods.request.groups.*;
import com.slack.api.methods.request.im.*;
import com.slack.api.methods.request.migration.MigrationExchangeRequest;
import com.slack.api.methods.request.mpim.*;
import com.slack.api.methods.request.oauth.OAuthAccessRequest;
import com.slack.api.methods.request.oauth.OAuthTokenRequest;
import com.slack.api.methods.request.oauth.OAuthV2AccessRequest;
import com.slack.api.methods.request.oauth.OAuthV2BeginShortTokenRotationRequest;
import com.slack.api.methods.request.oauth.OAuthV2CompleteShortTokenRotationRequest;
import com.slack.api.methods.request.oauth.OAuthV2ExchangeRequest;
import com.slack.api.methods.request.oauth.OAuthV2UserAccessRequest;
import com.slack.api.methods.request.openid.connect.OpenIDConnectTokenRequest;
import com.slack.api.methods.request.openid.connect.OpenIDConnectUserInfoRequest;
import com.slack.api.methods.request.pins.PinsAddRequest;
import com.slack.api.methods.request.pins.PinsListRequest;
import com.slack.api.methods.request.pins.PinsRemoveRequest;
import com.slack.api.methods.request.reactions.ReactionsAddRequest;
import com.slack.api.methods.request.reactions.ReactionsGetRequest;
import com.slack.api.methods.request.reactions.ReactionsListRequest;
import com.slack.api.methods.request.reactions.ReactionsRemoveRequest;
import com.slack.api.methods.request.reminders.*;
import com.slack.api.methods.request.rtm.RTMConnectRequest;
import com.slack.api.methods.request.rtm.RTMStartRequest;
import com.slack.api.methods.request.search.SearchAllRequest;
import com.slack.api.methods.request.search.SearchFilesRequest;
import com.slack.api.methods.request.search.SearchMessagesRequest;
import com.slack.api.methods.request.stars.StarsAddRequest;
import com.slack.api.methods.request.stars.StarsListRequest;
import com.slack.api.methods.request.stars.StarsRemoveRequest;
import com.slack.api.methods.request.slack_lists.SlackListsAccessDeleteRequest;
import com.slack.api.methods.request.slack_lists.SlackListsAccessSetRequest;
import com.slack.api.methods.request.slack_lists.SlackListsCreateRequest;
import com.slack.api.methods.request.slack_lists.SlackListsDownloadGetRequest;
import com.slack.api.methods.request.slack_lists.SlackListsDownloadStartRequest;
import com.slack.api.methods.request.slack_lists.SlackListsItemsCreateRequest;
import com.slack.api.methods.request.slack_lists.SlackListsItemsDeleteRequest;
import com.slack.api.methods.request.slack_lists.SlackListsItemsDeleteMultipleRequest;
import com.slack.api.methods.request.slack_lists.SlackListsItemsInfoRequest;
import com.slack.api.methods.request.slack_lists.SlackListsItemsListRequest;
import com.slack.api.methods.request.slack_lists.SlackListsItemsUpdateRequest;
import com.slack.api.methods.request.slack_lists.SlackListsUpdateRequest;
import com.slack.api.methods.request.slackbot.feedback.SlackbotFeedbackListRequest;
import com.slack.api.methods.request.slackbot.skill_sets.SlackbotSkillSetsCreateRequest;
import com.slack.api.methods.request.slackbot.skill_sets.SlackbotSkillSetsDeleteRequest;
import com.slack.api.methods.request.slackbot.skill_sets.SlackbotSkillSetsInfoRequest;
import com.slack.api.methods.request.slackbot.skill_sets.items.SlackbotSkillSetsItemsAddRequest;
import com.slack.api.methods.request.slackbot.skill_sets.items.SlackbotSkillSetsItemsRemoveRequest;
import com.slack.api.methods.request.slackbot.skill_sets.library.SlackbotSkillSetsLibraryAddRequest;
import com.slack.api.methods.request.slackbot.skill_sets.library.SlackbotSkillSetsLibraryRemoveRequest;
import com.slack.api.methods.request.slackbot.skill_sets.SlackbotSkillSetsListRequest;
import com.slack.api.methods.request.slackbot.skill_sets.SlackbotSkillSetsUpdateRequest;
import com.slack.api.methods.request.slackbot.skills.SlackbotSkillsCreateRequest;
import com.slack.api.methods.request.slackbot.skills.SlackbotSkillsDeleteRequest;
import com.slack.api.methods.request.slackbot.skills.SlackbotSkillsInfoRequest;
import com.slack.api.methods.request.slackbot.skills.SlackbotSkillsListRequest;
import com.slack.api.methods.request.slackbot.skills.SlackbotSkillsUpdateRequest;
import com.slack.api.methods.request.slackbot.skills.library.SlackbotSkillsLibraryAddRequest;
import com.slack.api.methods.request.slackbot.skills.library.SlackbotSkillsLibraryRemoveRequest;
import com.slack.api.methods.request.slackbot.traces.SlackbotTracesListRequest;
import com.slack.api.methods.request.team.*;
import com.slack.api.methods.request.team.external_teams.TeamExternalTeamsDisconnectRequest;
import com.slack.api.methods.request.team.external_teams.TeamExternalTeamsListRequest;
import com.slack.api.methods.request.team.profile.TeamProfileGetRequest;
import com.slack.api.methods.request.todos.TodosCreateRequest;
import com.slack.api.methods.request.todos.TodosListRequest;
import com.slack.api.methods.request.todos.TodosUpdateRequest;
import com.slack.api.methods.request.tooling.tokens.ToolingTokensRotateRequest;
import com.slack.api.methods.request.usergroups.*;
import com.slack.api.methods.request.usergroups.users.UsergroupsUsersListRequest;
import com.slack.api.methods.request.usergroups.users.UsergroupsUsersUpdateRequest;
import com.slack.api.methods.request.users.*;
import com.slack.api.methods.request.users.discoverable_contacts.UsersDiscoverableContactsLookupRequest;
import com.slack.api.methods.request.users.profile.UsersProfileGetRequest;
import com.slack.api.methods.request.users.profile.UsersProfileSetRequest;
import com.slack.api.methods.request.views.ViewsOpenRequest;
import com.slack.api.methods.request.views.ViewsPublishRequest;
import com.slack.api.methods.request.views.ViewsPushRequest;
import com.slack.api.methods.request.views.ViewsUpdateRequest;
import com.slack.api.methods.request.workflows.WorkflowsFeaturedAddRequest;
import com.slack.api.methods.request.workflows.WorkflowsFeaturedListRequest;
import com.slack.api.methods.request.workflows.WorkflowsFeaturedRemoveRequest;
import com.slack.api.methods.request.workflows.WorkflowsFeaturedSetRequest;
import com.slack.api.methods.request.workflows.WorkflowsStepCompletedRequest;
import com.slack.api.methods.request.workflows.WorkflowsStepFailedRequest;
import com.slack.api.methods.request.workflows.WorkflowsUpdateStepRequest;
import com.slack.api.methods.request.workflows.triggers.permissions.WorkflowsTriggersPermissionsAddRequest;
import com.slack.api.methods.request.workflows.triggers.permissions.WorkflowsTriggersPermissionsListRequest;
import com.slack.api.methods.request.workflows.triggers.permissions.WorkflowsTriggersPermissionsRemoveRequest;
import com.slack.api.methods.request.workflows.triggers.permissions.WorkflowsTriggersPermissionsSetRequest;
import com.slack.api.methods.response.admin.analytics.AdminAnalyticsGetFileResponse;
import com.slack.api.methods.response.admin.analytics.channels.AdminAnalyticsChannelsActivityResponse;
import com.slack.api.methods.response.admin.analytics.channels.AdminAnalyticsChannelsMetadataResponse;
import com.slack.api.methods.response.admin.analytics.members.AdminAnalyticsMembersActivityResponse;
import com.slack.api.methods.response.admin.analytics.members.AdminAnalyticsMembersMetadataResponse;
import com.slack.api.methods.response.admin.analytics.messages.AdminAnalyticsMessagesActivityResponse;
import com.slack.api.methods.response.admin.analytics.messages.AdminAnalyticsMessagesMetadataResponse;
import com.slack.api.methods.response.admin.analytics.slackbot.AdminAnalyticsSlackbotSkillsResponse;
import com.slack.api.methods.response.admin.analytics.slackbot.AdminAnalyticsSlackbotToolsResponse;
import com.slack.api.methods.response.admin.apps.*;
import com.slack.api.methods.response.admin.apps.mcp.servers.AdminAppsMcpServersListResponse;
import com.slack.api.methods.response.admin.apps.mcp.servers.permissions.AdminAppsMcpServersPermissionsListResponse;
import com.slack.api.methods.response.admin.apps.mcp.servers.permissions.AdminAppsMcpServersPermissionsSetResponse;
import com.slack.api.methods.response.admin.apps.permissions.AdminAppsPermissionsAddResponse;
import com.slack.api.methods.response.admin.apps.permissions.AdminAppsPermissionsListResponse;
import com.slack.api.methods.response.admin.apps.permissions.AdminAppsPermissionsRemoveResponse;
import com.slack.api.methods.response.admin.apps.permissions.AdminAppsPermissionsSetResponse;
import com.slack.api.methods.response.admin.audit.anomaly.allow.AdminAuditAnomalyAllowGetItemResponse;
import com.slack.api.methods.response.admin.audit.anomaly.allow.AdminAuditAnomalyAllowUpdateItemResponse;
import com.slack.api.methods.response.admin.auth.policy.AdminAuthPolicyAssignEntitiesResponse;
import com.slack.api.methods.response.admin.auth.policy.AdminAuthPolicyGetEntitiesResponse;
import com.slack.api.methods.response.admin.auth.policy.AdminAuthPolicyRemoveEntitiesResponse;
import com.slack.api.methods.response.admin.barriers.AdminBarriersCreateResponse;
import com.slack.api.methods.response.admin.barriers.AdminBarriersDeleteResponse;
import com.slack.api.methods.response.admin.barriers.AdminBarriersListResponse;
import com.slack.api.methods.response.admin.barriers.AdminBarriersUpdateResponse;
import com.slack.api.methods.response.admin.conversations.*;
import com.slack.api.methods.response.admin.conversations.ekm.AdminConversationsEkmListOriginalConnectedChannelInfoResponse;
import com.slack.api.methods.response.admin.conversations.restrict_access.AdminConversationsRestrictAccessAddGroupResponse;
import com.slack.api.methods.response.admin.conversations.restrict_access.AdminConversationsRestrictAccessListGroupsResponse;
import com.slack.api.methods.response.admin.conversations.restrict_access.AdminConversationsRestrictAccessRemoveGroupResponse;
import com.slack.api.methods.response.admin.conversations.whitelist.AdminConversationsWhitelistAddResponse;
import com.slack.api.methods.response.admin.conversations.whitelist.AdminConversationsWhitelistListGroupsLinkedToChannelResponse;
import com.slack.api.methods.response.admin.conversations.whitelist.AdminConversationsWhitelistRemoveResponse;
import com.slack.api.methods.response.admin.emoji.*;
import com.slack.api.methods.response.admin.functions.AdminFunctionsListResponse;
import com.slack.api.methods.response.admin.functions.AdminFunctionsPermissionsLookupResponse;
import com.slack.api.methods.response.admin.functions.AdminFunctionsPermissionsSetResponse;
import com.slack.api.methods.response.admin.invite_requests.*;
import com.slack.api.methods.response.admin.roles.AdminRolesAddAssignmentsResponse;
import com.slack.api.methods.response.admin.roles.AdminRolesListAssignmentsResponse;
import com.slack.api.methods.response.admin.roles.AdminRolesRemoveAssignmentsResponse;
import com.slack.api.methods.response.admin.slackbot.skills.AdminSlackbotSkillsListResponse;
import com.slack.api.methods.response.admin.slackbot.skills.AdminSlackbotSkillsPublishResponse;
import com.slack.api.methods.response.admin.slackbot.skills.AdminSlackbotSkillsSetAutoEnabledResponse;
import com.slack.api.methods.response.admin.slackbot.skills.AdminSlackbotSkillsUnpublishResponse;
import com.slack.api.methods.response.admin.teams.AdminTeamsAdminsListResponse;
import com.slack.api.methods.response.admin.teams.AdminTeamsCreateResponse;
import com.slack.api.methods.response.admin.teams.AdminTeamsListResponse;
import com.slack.api.methods.response.admin.teams.owners.AdminTeamsOwnersListResponse;
import com.slack.api.methods.response.admin.teams.settings.*;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsAddChannelsResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsAddTeamsResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsAddUsersResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsCreateResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsFetchResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsListChannelsResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsRemoveChannelsResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsRemoveTeamsResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsRemoveUsersResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsUpdateResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsUploadUsersResponse;
import com.slack.api.methods.response.admin.users.*;
import com.slack.api.methods.response.admin.users.access.AdminUsersAccessPauseResponse;
import com.slack.api.methods.response.admin.users.access.AdminUsersAccessResumeResponse;
import com.slack.api.methods.response.admin.users.unsupported_versions.AdminUsersUnsupportedVersionsExportResponse;
import com.slack.api.methods.response.admin.workflows.*;
import com.slack.api.methods.response.admin.workflows.triggers.types.permissions.AdminWorkflowsTriggersTypesPermissionsLookupResponse;
import com.slack.api.methods.response.admin.workflows.triggers.types.permissions.AdminWorkflowsTriggersTypesPermissionsSetResponse;
import com.slack.api.methods.response.agents.conversations.AgentsConversationsArchiveResponse;
import com.slack.api.methods.response.agents.conversations.AgentsConversationsCreateResponse;
import com.slack.api.methods.response.agents.conversations.AgentsConversationsGetCanvasResponse;
import com.slack.api.methods.response.agents.conversations.AgentsConversationsListViewsResponse;
import com.slack.api.methods.response.agents.conversations.AgentsConversationsRemoveViewResponse;
import com.slack.api.methods.response.agents.conversations.AgentsConversationsSetCanvasContentResponse;
import com.slack.api.methods.response.agents.conversations.AgentsConversationsSetCommandsResponse;
import com.slack.api.methods.response.agents.conversations.AgentsConversationsSetPropertiesResponse;
import com.slack.api.methods.response.agents.conversations.AgentsConversationsSetViewResponse;
import com.slack.api.methods.response.agents.sessions.AgentsSessionsRenameResponse;
import com.slack.api.methods.response.agents.sessions.AgentsSessionsSetStatusResponse;
import com.slack.api.methods.response.api.ApiTestResponse;
import com.slack.api.methods.response.apps.AppsConnectManagerResponse;
import com.slack.api.methods.response.apps.AppsDisconnectManagerResponse;
import com.slack.api.methods.response.apps.AppsManagedInstallResponse;
import com.slack.api.methods.response.apps.AppsUninstallResponse;
import com.slack.api.methods.response.apps.auth.external.AppsAuthExternalDeleteResponse;
import com.slack.api.methods.response.apps.auth.external.AppsAuthExternalGetResponse;
import com.slack.api.methods.response.apps.collaborators.AppsCollaboratorsAddResponse;
import com.slack.api.methods.response.apps.collaborators.AppsCollaboratorsListResponse;
import com.slack.api.methods.response.apps.collaborators.AppsCollaboratorsRemoveResponse;
import com.slack.api.methods.response.apps.connections.AppsConnectionsOpenResponse;
import com.slack.api.methods.response.apps.event.authorizations.AppsEventAuthorizationsListResponse;
import com.slack.api.methods.response.apps.icon.AppsIconSetResponse;
import com.slack.api.methods.response.apps.managed.permissions.AppsManagedPermissionsSetResponse;
import com.slack.api.methods.response.apps.managed.team_access.AppsManagedTeamAccessRevokeResponse;
import com.slack.api.methods.response.apps.user.connection.AppsUserConnectionBulkUpdateResponse;
import com.slack.api.methods.response.apps.user.connection.AppsUserConnectionRequestAuthResponse;
import com.slack.api.methods.response.apps.user.connection.AppsUserConnectionUpdateResponse;
import com.slack.api.methods.response.apps.manifest.*;
import com.slack.api.methods.response.apps.permissions.AppsPermissionsInfoResponse;
import com.slack.api.methods.response.apps.permissions.AppsPermissionsRequestResponse;
import com.slack.api.methods.response.apps.permissions.resources.AppsPermissionsResourcesListResponse;
import com.slack.api.methods.response.apps.permissions.scopes.AppsPermissionsScopesListResponse;
import com.slack.api.methods.response.apps.permissions.users.AppsPermissionsUsersListResponse;
import com.slack.api.methods.response.apps.permissions.users.AppsPermissionsUsersRequestResponse;
import com.slack.api.methods.response.asssistant.search.AssistantSearchContextResponse;
import com.slack.api.methods.response.asssistant.search.AssistantSearchInfoResponse;
import com.slack.api.methods.response.asssistant.threads.AssistantThreadsSetStatusResponse;
import com.slack.api.methods.response.asssistant.threads.AssistantThreadsSetSuggestedPromptsResponse;
import com.slack.api.methods.response.asssistant.threads.AssistantThreadsSetTitleResponse;
import com.slack.api.methods.response.auth.AuthRevokeResponse;
import com.slack.api.methods.response.auth.AuthTestResponse;
import com.slack.api.methods.response.auth.teams.AuthTeamsListResponse;
import com.slack.api.methods.response.blocks.BlocksValidateResponse;
import com.slack.api.methods.response.bookmarks.BookmarksAddResponse;
import com.slack.api.methods.response.bookmarks.BookmarksEditResponse;
import com.slack.api.methods.response.bookmarks.BookmarksListResponse;
import com.slack.api.methods.response.bookmarks.BookmarksRemoveResponse;
import com.slack.api.methods.response.bots.BotsInfoResponse;
import com.slack.api.methods.response.calls.CallsAddResponse;
import com.slack.api.methods.response.calls.CallsEndResponse;
import com.slack.api.methods.response.calls.CallsInfoResponse;
import com.slack.api.methods.response.calls.CallsUpdateResponse;
import com.slack.api.methods.response.calls.participants.CallsParticipantsAddResponse;
import com.slack.api.methods.response.calls.participants.CallsParticipantsRemoveResponse;
import com.slack.api.methods.response.canvases.CanvasesCreateResponse;
import com.slack.api.methods.response.canvases.CanvasesDeleteResponse;
import com.slack.api.methods.response.canvases.CanvasesEditResponse;
import com.slack.api.methods.response.canvases.CanvasesGetContentResponse;
import com.slack.api.methods.response.canvases.access.CanvasesAccessDeleteResponse;
import com.slack.api.methods.response.canvases.access.CanvasesAccessSetResponse;
import com.slack.api.methods.response.canvases.sections.CanvasesSectionsLookupResponse;
import com.slack.api.methods.response.channels.*;
import com.slack.api.methods.response.chat.*;
import com.slack.api.methods.response.chat.scheduled_messages.ChatScheduledMessagesListResponse;
import com.slack.api.methods.response.conversations.*;
import com.slack.api.methods.response.conversations.canvases.ConversationsCanvasesCreateResponse;
import com.slack.api.methods.response.conversations.request_shared_invite.ConversationsRequestSharedInviteApproveResponse;
import com.slack.api.methods.response.conversations.request_shared_invite.ConversationsRequestSharedInviteDenyResponse;
import com.slack.api.methods.response.conversations.request_shared_invite.ConversationsRequestSharedInviteListResponse;
import com.slack.api.methods.response.dialog.DialogOpenResponse;
import com.slack.api.methods.response.dnd.*;
import com.slack.api.methods.response.emoji.EmojiListResponse;
import com.slack.api.methods.response.files.*;
import com.slack.api.methods.response.files.comments.FilesCommentsAddResponse;
import com.slack.api.methods.response.files.comments.FilesCommentsDeleteResponse;
import com.slack.api.methods.response.files.comments.FilesCommentsEditResponse;
import com.slack.api.methods.response.files.remote.*;
import com.slack.api.methods.response.functions.FunctionsCompleteErrorResponse;
import com.slack.api.methods.response.functions.FunctionsCompleteSuccessResponse;
import com.slack.api.methods.response.functions.distributions.permissions.FunctionsDistributionsPermissionsAddResponse;
import com.slack.api.methods.response.functions.distributions.permissions.FunctionsDistributionsPermissionsListResponse;
import com.slack.api.methods.response.functions.distributions.permissions.FunctionsDistributionsPermissionsRemoveResponse;
import com.slack.api.methods.response.functions.distributions.permissions.FunctionsDistributionsPermissionsSetResponse;
import com.slack.api.methods.response.functions.workflows.steps.FunctionsWorkflowsStepsListResponse;
import com.slack.api.methods.response.functions.workflows.steps.responses.FunctionsWorkflowsStepsResponsesExportResponse;
import com.slack.api.methods.response.groups.*;
import com.slack.api.methods.response.im.*;
import com.slack.api.methods.response.migration.MigrationExchangeResponse;
import com.slack.api.methods.response.mpim.*;
import com.slack.api.methods.response.oauth.OAuthAccessResponse;
import com.slack.api.methods.response.oauth.OAuthTokenResponse;
import com.slack.api.methods.response.oauth.OAuthV2AccessResponse;
import com.slack.api.methods.response.oauth.OAuthV2BeginShortTokenRotationResponse;
import com.slack.api.methods.response.oauth.OAuthV2CompleteShortTokenRotationResponse;
import com.slack.api.methods.response.oauth.OAuthV2ExchangeResponse;
import com.slack.api.methods.response.oauth.OAuthV2UserAccessResponse;
import com.slack.api.methods.response.openid.connect.OpenIDConnectTokenResponse;
import com.slack.api.methods.response.openid.connect.OpenIDConnectUserInfoResponse;
import com.slack.api.methods.response.pins.PinsAddResponse;
import com.slack.api.methods.response.pins.PinsListResponse;
import com.slack.api.methods.response.pins.PinsRemoveResponse;
import com.slack.api.methods.response.reactions.ReactionsAddResponse;
import com.slack.api.methods.response.reactions.ReactionsGetResponse;
import com.slack.api.methods.response.reactions.ReactionsListResponse;
import com.slack.api.methods.response.reactions.ReactionsRemoveResponse;
import com.slack.api.methods.response.reminders.*;
import com.slack.api.methods.response.rtm.RTMConnectResponse;
import com.slack.api.methods.response.rtm.RTMStartResponse;
import com.slack.api.methods.response.search.SearchAllResponse;
import com.slack.api.methods.response.search.SearchFilesResponse;
import com.slack.api.methods.response.search.SearchMessagesResponse;
import com.slack.api.methods.response.slack_lists.SlackListsAccessDeleteResponse;
import com.slack.api.methods.response.slack_lists.SlackListsAccessSetResponse;
import com.slack.api.methods.response.slack_lists.SlackListsCreateResponse;
import com.slack.api.methods.response.slack_lists.SlackListsDownloadGetResponse;
import com.slack.api.methods.response.slack_lists.SlackListsDownloadStartResponse;
import com.slack.api.methods.response.slack_lists.SlackListsItemsCreateResponse;
import com.slack.api.methods.response.slack_lists.SlackListsItemsDeleteResponse;
import com.slack.api.methods.response.slack_lists.SlackListsItemsDeleteMultipleResponse;
import com.slack.api.methods.response.slack_lists.SlackListsItemsInfoResponse;
import com.slack.api.methods.response.slack_lists.SlackListsItemsListResponse;
import com.slack.api.methods.response.slack_lists.SlackListsItemsUpdateResponse;
import com.slack.api.methods.response.slack_lists.SlackListsUpdateResponse;
import com.slack.api.methods.response.slackbot.feedback.SlackbotFeedbackListResponse;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsCreateResponse;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsDeleteResponse;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsInfoResponse;
import com.slack.api.methods.response.slackbot.skill_sets.items.SlackbotSkillSetsItemsAddResponse;
import com.slack.api.methods.response.slackbot.skill_sets.items.SlackbotSkillSetsItemsRemoveResponse;
import com.slack.api.methods.response.slackbot.skill_sets.library.SlackbotSkillSetsLibraryAddResponse;
import com.slack.api.methods.response.slackbot.skill_sets.library.SlackbotSkillSetsLibraryRemoveResponse;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsListResponse;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsUpdateResponse;
import com.slack.api.methods.response.slackbot.skills.SlackbotSkillsCreateResponse;
import com.slack.api.methods.response.slackbot.skills.SlackbotSkillsDeleteResponse;
import com.slack.api.methods.response.slackbot.skills.SlackbotSkillsInfoResponse;
import com.slack.api.methods.response.slackbot.skills.SlackbotSkillsListResponse;
import com.slack.api.methods.response.slackbot.skills.SlackbotSkillsUpdateResponse;
import com.slack.api.methods.response.slackbot.skills.library.SlackbotSkillsLibraryAddResponse;
import com.slack.api.methods.response.slackbot.skills.library.SlackbotSkillsLibraryRemoveResponse;
import com.slack.api.methods.response.slackbot.traces.SlackbotTracesListResponse;
import com.slack.api.methods.response.stars.StarsAddResponse;
import com.slack.api.methods.response.stars.StarsListResponse;
import com.slack.api.methods.response.stars.StarsRemoveResponse;
import com.slack.api.methods.response.team.*;
import com.slack.api.methods.response.team.external_teams.TeamExternalTeamsDisconnectResponse;
import com.slack.api.methods.response.team.external_teams.TeamExternalTeamsListResponse;
import com.slack.api.methods.response.team.profile.TeamProfileGetResponse;
import com.slack.api.methods.response.todos.TodosCreateResponse;
import com.slack.api.methods.response.todos.TodosListResponse;
import com.slack.api.methods.response.todos.TodosUpdateResponse;
import com.slack.api.methods.response.tooling.tokens.ToolingTokensRotateResponse;
import com.slack.api.methods.response.usergroups.*;
import com.slack.api.methods.response.usergroups.users.UsergroupsUsersListResponse;
import com.slack.api.methods.response.usergroups.users.UsergroupsUsersUpdateResponse;
import com.slack.api.methods.response.users.UsersLookupByEmailResponse;
import com.slack.api.methods.response.users.*;
import com.slack.api.methods.response.users.discoverable_contacts.UsersDiscoverableContactsLookupResponse;
import com.slack.api.methods.response.users.profile.UsersProfileGetResponse;
import com.slack.api.methods.response.users.profile.UsersProfileSetResponse;
import com.slack.api.methods.response.views.ViewsOpenResponse;
import com.slack.api.methods.response.views.ViewsPublishResponse;
import com.slack.api.methods.response.views.ViewsPushResponse;
import com.slack.api.methods.response.views.ViewsUpdateResponse;
import com.slack.api.methods.response.workflows.WorkflowsFeaturedAddResponse;
import com.slack.api.methods.response.workflows.WorkflowsFeaturedListResponse;
import com.slack.api.methods.response.workflows.WorkflowsFeaturedRemoveResponse;
import com.slack.api.methods.response.workflows.WorkflowsFeaturedSetResponse;
import com.slack.api.methods.response.workflows.WorkflowsStepCompletedResponse;
import com.slack.api.methods.response.workflows.WorkflowsStepFailedResponse;
import com.slack.api.methods.response.workflows.WorkflowsUpdateStepResponse;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsAddResponse;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsListResponse;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsRemoveResponse;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsSetResponse;
import com.slack.api.methods.response.entity.EntityAcknowledgeCommentActionResponse;
import com.slack.api.methods.response.entity.EntityPresentCommentsResponse;
import com.slack.api.methods.response.entity.EntityPresentDetailsResponse;
import com.slack.api.util.http.SlackHttpClient;
import okhttp3.FormBody;
import okhttp3.MultipartBody;
import okhttp3.Response;

import java.io.IOException;

/**
 * Slack API Methods client.
 * <p>
 *
 * @see <a href="https://docs.slack.dev/reference/methods">Slack API Methods</a>
 */
public interface MethodsClient {

    String ENDPOINT_URL_PREFIX = "https://slack.com/api/";

    SlackHttpClient getSlackHttpClient();

    String getEndpointUrlPrefix();

    void setEndpointUrlPrefix(String endpointUrlPrefix);

    // ----------------------------------------------
    // OkHttp layer methods
    // ----------------------------------------------

    Response runPostForm(
            FormBody.Builder form,
            String endpoint) throws IOException;

    Response runPostFormWithToken(
            FormBody.Builder form,
            String endpoint,
            String token) throws IOException;

    Response runPostMultipart(
            MultipartBody.Builder form,
            String endpoint,
            String token) throws IOException;

    // ----------------------------------------------
    // Methods to send requests and parse responses
    // ----------------------------------------------

    <T extends SlackApiTextResponse> T postFormAndParseResponse(
            RequestConfigurator<FormBody.Builder> form,
            String methodName,
            Class<T> clazz) throws IOException, SlackApiException;

    <T extends SlackApiTextResponse> T postFormWithTokenAndParseResponse(
            RequestConfigurator<FormBody.Builder> form,
            String methodName,
            String token,
            Class<T> clazz) throws IOException, SlackApiException;

    <T extends SlackApiTextResponse> T postFormWithAuthorizationHeaderAndParseResponse(
            RequestConfigurator<FormBody.Builder> form,
            String endpoint,
            String authorizationHeader,
            Class<T> clazz) throws IOException, SlackApiException;

    // ------------------------------
    // admin.analytics
    // ------------------------------

    AdminAnalyticsGetFileResponse adminAnalyticsGetFile(AdminAnalyticsGetFileRequest req)
            throws IOException, SlackApiException;

    AdminAnalyticsGetFileResponse adminAnalyticsGetFile(
            RequestConfigurator<AdminAnalyticsGetFileRequest.AdminAnalyticsGetFileRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.analytics.channels
    // ------------------------------

    AdminAnalyticsChannelsActivityResponse adminAnalyticsChannelsActivity(AdminAnalyticsChannelsActivityRequest req) throws IOException, SlackApiException;

    AdminAnalyticsChannelsActivityResponse adminAnalyticsChannelsActivity(RequestConfigurator<AdminAnalyticsChannelsActivityRequest.AdminAnalyticsChannelsActivityRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAnalyticsChannelsMetadataResponse adminAnalyticsChannelsMetadata(AdminAnalyticsChannelsMetadataRequest req) throws IOException, SlackApiException;

    AdminAnalyticsChannelsMetadataResponse adminAnalyticsChannelsMetadata(RequestConfigurator<AdminAnalyticsChannelsMetadataRequest.AdminAnalyticsChannelsMetadataRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.analytics.members
    // ------------------------------

    AdminAnalyticsMembersActivityResponse adminAnalyticsMembersActivity(AdminAnalyticsMembersActivityRequest req) throws IOException, SlackApiException;

    AdminAnalyticsMembersActivityResponse adminAnalyticsMembersActivity(RequestConfigurator<AdminAnalyticsMembersActivityRequest.AdminAnalyticsMembersActivityRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAnalyticsMembersMetadataResponse adminAnalyticsMembersMetadata(AdminAnalyticsMembersMetadataRequest req) throws IOException, SlackApiException;

    AdminAnalyticsMembersMetadataResponse adminAnalyticsMembersMetadata(RequestConfigurator<AdminAnalyticsMembersMetadataRequest.AdminAnalyticsMembersMetadataRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.analytics.messages
    // ------------------------------

    AdminAnalyticsMessagesActivityResponse adminAnalyticsMessagesActivity(AdminAnalyticsMessagesActivityRequest req) throws IOException, SlackApiException;

    AdminAnalyticsMessagesActivityResponse adminAnalyticsMessagesActivity(RequestConfigurator<AdminAnalyticsMessagesActivityRequest.AdminAnalyticsMessagesActivityRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAnalyticsMessagesMetadataResponse adminAnalyticsMessagesMetadata(AdminAnalyticsMessagesMetadataRequest req) throws IOException, SlackApiException;

    AdminAnalyticsMessagesMetadataResponse adminAnalyticsMessagesMetadata(RequestConfigurator<AdminAnalyticsMessagesMetadataRequest.AdminAnalyticsMessagesMetadataRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.analytics.slackbot
    // ------------------------------

    AdminAnalyticsSlackbotSkillsResponse adminAnalyticsSlackbotSkills(AdminAnalyticsSlackbotSkillsRequest req) throws IOException, SlackApiException;

    AdminAnalyticsSlackbotSkillsResponse adminAnalyticsSlackbotSkills(RequestConfigurator<AdminAnalyticsSlackbotSkillsRequest.AdminAnalyticsSlackbotSkillsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAnalyticsSlackbotToolsResponse adminAnalyticsSlackbotTools(AdminAnalyticsSlackbotToolsRequest req) throws IOException, SlackApiException;

    AdminAnalyticsSlackbotToolsResponse adminAnalyticsSlackbotTools(RequestConfigurator<AdminAnalyticsSlackbotToolsRequest.AdminAnalyticsSlackbotToolsRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.apps
    // ------------------------------

    AdminAppsApproveResponse adminAppsApprove(AdminAppsApproveRequest req) throws IOException, SlackApiException;

    AdminAppsApproveResponse adminAppsApprove(
            RequestConfigurator<AdminAppsApproveRequest.AdminAppsApproveRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsRestrictResponse adminAppsRestrict(AdminAppsRestrictRequest req) throws IOException, SlackApiException;

    AdminAppsRestrictResponse adminAppsRestrict(
            RequestConfigurator<AdminAppsRestrictRequest.AdminAppsRestrictRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsApprovedListResponse adminAppsApprovedList(AdminAppsApprovedListRequest req)
            throws IOException, SlackApiException;

    AdminAppsApprovedListResponse adminAppsApprovedList(
            RequestConfigurator<AdminAppsApprovedListRequest.AdminAppsApprovedListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsRestrictedListResponse adminAppsRestrictedList(AdminAppsRestrictedListRequest req)
            throws IOException, SlackApiException;

    AdminAppsRestrictedListResponse adminAppsRestrictedList(
            RequestConfigurator<AdminAppsRestrictedListRequest.AdminAppsRestrictedListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsClearResolutionResponse adminAppsClearResolution(AdminAppsClearResolutionRequest req)
            throws IOException, SlackApiException;

    AdminAppsClearResolutionResponse adminAppsClearResolution(
            RequestConfigurator<AdminAppsClearResolutionRequest.AdminAppsClearResolutionRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsUninstallResponse adminAppsUninstall(AdminAppsUninstallRequest req) throws IOException, SlackApiException;

    AdminAppsUninstallResponse adminAppsUninstall(
            RequestConfigurator<AdminAppsUninstallRequest.AdminAppsUninstallRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsActivitiesListResponse adminAppsActivitiesList(AdminAppsActivitiesListRequest req)
            throws IOException, SlackApiException;

    AdminAppsActivitiesListResponse adminAppsActivitiesList(
            RequestConfigurator<AdminAppsActivitiesListRequest.AdminAppsActivitiesListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsConfigLookupResponse adminAppsConfigLookup(AdminAppsConfigLookupRequest req)
            throws IOException, SlackApiException;

    AdminAppsConfigLookupResponse adminAppsConfigLookup(
            RequestConfigurator<AdminAppsConfigLookupRequest.AdminAppsConfigLookupRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsConfigSetResponse adminAppsConfigSet(AdminAppsConfigSetRequest req) throws IOException, SlackApiException;

    AdminAppsConfigSetResponse adminAppsConfigSet(
            RequestConfigurator<AdminAppsConfigSetRequest.AdminAppsConfigSetRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.apps.mcp.servers
    // ------------------------------

    AdminAppsMcpServersListResponse adminAppsMcpServersList(AdminAppsMcpServersListRequest req) throws IOException, SlackApiException;

    AdminAppsMcpServersListResponse adminAppsMcpServersList(RequestConfigurator<AdminAppsMcpServersListRequest.AdminAppsMcpServersListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsMcpServersPermissionsListResponse adminAppsMcpServersPermissionsList(AdminAppsMcpServersPermissionsListRequest req) throws IOException, SlackApiException;

    AdminAppsMcpServersPermissionsListResponse adminAppsMcpServersPermissionsList(RequestConfigurator<AdminAppsMcpServersPermissionsListRequest.AdminAppsMcpServersPermissionsListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsMcpServersPermissionsSetResponse adminAppsMcpServersPermissionsSet(AdminAppsMcpServersPermissionsSetRequest req) throws IOException, SlackApiException;

    AdminAppsMcpServersPermissionsSetResponse adminAppsMcpServersPermissionsSet(RequestConfigurator<AdminAppsMcpServersPermissionsSetRequest.AdminAppsMcpServersPermissionsSetRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.apps.permissions
    // ------------------------------

    AdminAppsPermissionsAddResponse adminAppsPermissionsAdd(AdminAppsPermissionsAddRequest req) throws IOException, SlackApiException;

    AdminAppsPermissionsAddResponse adminAppsPermissionsAdd(RequestConfigurator<AdminAppsPermissionsAddRequest.AdminAppsPermissionsAddRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsPermissionsListResponse adminAppsPermissionsList(AdminAppsPermissionsListRequest req) throws IOException, SlackApiException;

    AdminAppsPermissionsListResponse adminAppsPermissionsList(RequestConfigurator<AdminAppsPermissionsListRequest.AdminAppsPermissionsListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsPermissionsRemoveResponse adminAppsPermissionsRemove(AdminAppsPermissionsRemoveRequest req) throws IOException, SlackApiException;

    AdminAppsPermissionsRemoveResponse adminAppsPermissionsRemove(RequestConfigurator<AdminAppsPermissionsRemoveRequest.AdminAppsPermissionsRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsPermissionsSetResponse adminAppsPermissionsSet(AdminAppsPermissionsSetRequest req) throws IOException, SlackApiException;

    AdminAppsPermissionsSetResponse adminAppsPermissionsSet(RequestConfigurator<AdminAppsPermissionsSetRequest.AdminAppsPermissionsSetRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.apps.requests
    // ------------------------------

    AdminAppsRequestsCancelResponse adminAppsRequestsCancel(AdminAppsRequestsCancelRequest req)
            throws IOException, SlackApiException;

    AdminAppsRequestsCancelResponse adminAppsRequestsCancel(
            RequestConfigurator<AdminAppsRequestsCancelRequest.AdminAppsRequestsCancelRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAppsRequestsListResponse adminAppsRequestsList(AdminAppsRequestsListRequest req)
            throws IOException, SlackApiException;

    AdminAppsRequestsListResponse adminAppsRequestsList(
            RequestConfigurator<AdminAppsRequestsListRequest.AdminAppsRequestsListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.audit.anomaly.allow
    // ------------------------------

    AdminAuditAnomalyAllowGetItemResponse adminAuditAnomalyAllowGetItem(AdminAuditAnomalyAllowGetItemRequest req)
            throws IOException, SlackApiException;

    AdminAuditAnomalyAllowGetItemResponse adminAuditAnomalyAllowGetItem(
            RequestConfigurator<AdminAuditAnomalyAllowGetItemRequest.AdminAuditAnomalyAllowGetItemRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAuditAnomalyAllowUpdateItemResponse adminAuditAnomalyAllowUpdateItem(AdminAuditAnomalyAllowUpdateItemRequest req)
            throws IOException, SlackApiException;

    AdminAuditAnomalyAllowUpdateItemResponse adminAuditAnomalyAllowUpdateItem(
            RequestConfigurator<AdminAuditAnomalyAllowUpdateItemRequest.AdminAuditAnomalyAllowUpdateItemRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.auth.policy
    // ------------------------------

    AdminAuthPolicyAssignEntitiesResponse adminAuthPolicyAssignEntities(AdminAuthPolicyAssignEntitiesRequest req)
            throws IOException, SlackApiException;

    AdminAuthPolicyAssignEntitiesResponse adminAuthPolicyAssignEntities(
            RequestConfigurator<AdminAuthPolicyAssignEntitiesRequest.AdminAuthPolicyAssignEntitiesRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAuthPolicyGetEntitiesResponse adminAuthPolicyGetEntities(AdminAuthPolicyGetEntitiesRequest req)
            throws IOException, SlackApiException;

    AdminAuthPolicyGetEntitiesResponse adminAuthPolicyGetEntities(
            RequestConfigurator<AdminAuthPolicyGetEntitiesRequest.AdminAuthPolicyGetEntitiesRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminAuthPolicyRemoveEntitiesResponse adminAuthPolicyRemoveEntities(AdminAuthPolicyRemoveEntitiesRequest req)
            throws IOException, SlackApiException;

    AdminAuthPolicyRemoveEntitiesResponse adminAuthPolicyRemoveEntities(
            RequestConfigurator<AdminAuthPolicyRemoveEntitiesRequest.AdminAuthPolicyRemoveEntitiesRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.barriers
    // ------------------------------

    AdminBarriersCreateResponse adminBarriersCreate(AdminBarriersCreateRequest req)
            throws IOException, SlackApiException;

    AdminBarriersCreateResponse adminBarriersCreate(
            RequestConfigurator<AdminBarriersCreateRequest.AdminBarriersCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminBarriersDeleteResponse adminBarriersDelete(AdminBarriersDeleteRequest req)
            throws IOException, SlackApiException;

    AdminBarriersDeleteResponse adminBarriersDelete(
            RequestConfigurator<AdminBarriersDeleteRequest.AdminBarriersDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminBarriersListResponse adminBarriersList(AdminBarriersListRequest req) throws IOException, SlackApiException;

    AdminBarriersListResponse adminBarriersList(
            RequestConfigurator<AdminBarriersListRequest.AdminBarriersListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminBarriersUpdateResponse adminBarriersUpdate(AdminBarriersUpdateRequest req)
            throws IOException, SlackApiException;

    AdminBarriersUpdateResponse adminBarriersUpdate(
            RequestConfigurator<AdminBarriersUpdateRequest.AdminBarriersUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.conversations
    // ------------------------------

    AdminConversationsSetTeamsResponse adminConversationsSetTeams(AdminConversationsSetTeamsRequest req)
            throws IOException, SlackApiException;

    AdminConversationsSetTeamsResponse adminConversationsSetTeams(
            RequestConfigurator<AdminConversationsSetTeamsRequest.AdminConversationsSetTeamsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsArchiveResponse adminConversationsArchive(AdminConversationsArchiveRequest req)
            throws IOException, SlackApiException;

    AdminConversationsArchiveResponse adminConversationsArchive(
            RequestConfigurator<AdminConversationsArchiveRequest.AdminConversationsArchiveRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsConvertToPrivateResponse adminConversationsConvertToPrivate(
            AdminConversationsConvertToPrivateRequest req) throws IOException, SlackApiException;

    AdminConversationsConvertToPrivateResponse adminConversationsConvertToPrivate(
            RequestConfigurator<AdminConversationsConvertToPrivateRequest.AdminConversationsConvertToPrivateRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsCreateResponse adminConversationsCreate(AdminConversationsCreateRequest req)
            throws IOException, SlackApiException;

    AdminConversationsCreateResponse adminConversationsCreate(
            RequestConfigurator<AdminConversationsCreateRequest.AdminConversationsCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsCreateForObjectsResponse adminConversationsCreateForObjects(AdminConversationsCreateForObjectsRequest req)
            throws IOException, SlackApiException;

    AdminConversationsCreateForObjectsResponse adminConversationsCreateForObjects(
            RequestConfigurator<AdminConversationsCreateForObjectsRequest.AdminConversationsCreateForObjectsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsDeleteResponse adminConversationsDelete(AdminConversationsDeleteRequest req)
            throws IOException, SlackApiException;

    AdminConversationsDeleteResponse adminConversationsDelete(
            RequestConfigurator<AdminConversationsDeleteRequest.AdminConversationsDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsDisconnectSharedResponse adminConversationsDisconnectShared(
            AdminConversationsDisconnectSharedRequest req) throws IOException, SlackApiException;

    AdminConversationsDisconnectSharedResponse adminConversationsDisconnectShared(
            RequestConfigurator<AdminConversationsDisconnectSharedRequest.AdminConversationsDisconnectSharedRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsGetConversationPrefsResponse adminConversationsGetConversationPrefs(
            AdminConversationsGetConversationPrefsRequest req) throws IOException, SlackApiException;

    AdminConversationsGetConversationPrefsResponse adminConversationsGetConversationPrefs(
            RequestConfigurator<AdminConversationsGetConversationPrefsRequest.AdminConversationsGetConversationPrefsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsGetTeamsResponse adminConversationsGetTeams(AdminConversationsGetTeamsRequest req)
            throws IOException, SlackApiException;

    AdminConversationsGetTeamsResponse adminConversationsGetTeams(
            RequestConfigurator<AdminConversationsGetTeamsRequest.AdminConversationsGetTeamsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsInviteResponse adminConversationsInvite(AdminConversationsInviteRequest req)
            throws IOException, SlackApiException;

    AdminConversationsInviteResponse adminConversationsInvite(
            RequestConfigurator<AdminConversationsInviteRequest.AdminConversationsInviteRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsKickResponse adminConversationsKick(AdminConversationsKickRequest req)
            throws IOException, SlackApiException;

    AdminConversationsKickResponse adminConversationsKick(
            RequestConfigurator<AdminConversationsKickRequest.AdminConversationsKickRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsLinkObjectsResponse adminConversationsLinkObjects(AdminConversationsLinkObjectsRequest req)
            throws IOException, SlackApiException;

    AdminConversationsLinkObjectsResponse adminConversationsLinkObjects(
            RequestConfigurator<AdminConversationsLinkObjectsRequest.AdminConversationsLinkObjectsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsRenameResponse adminConversationsRename(AdminConversationsRenameRequest req)
            throws IOException, SlackApiException;

    AdminConversationsRenameResponse adminConversationsRename(
            RequestConfigurator<AdminConversationsRenameRequest.AdminConversationsRenameRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsSearchResponse adminConversationsSearch(AdminConversationsSearchRequest req)
            throws IOException, SlackApiException;

    AdminConversationsSearchResponse adminConversationsSearch(
            RequestConfigurator<AdminConversationsSearchRequest.AdminConversationsSearchRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsSetConversationPrefsResponse adminConversationsSetConversationPrefs(
            AdminConversationsSetConversationPrefsRequest req) throws IOException, SlackApiException;

    AdminConversationsSetConversationPrefsResponse adminConversationsSetConversationPrefs(
            RequestConfigurator<AdminConversationsSetConversationPrefsRequest.AdminConversationsSetConversationPrefsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsUnarchiveResponse adminConversationsUnarchive(AdminConversationsUnarchiveRequest req)
            throws IOException, SlackApiException;

    AdminConversationsUnarchiveResponse adminConversationsUnarchive(
            RequestConfigurator<AdminConversationsUnarchiveRequest.AdminConversationsUnarchiveRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsUnlinkObjectsResponse adminConversationsUnlinkObjects(AdminConversationsUnlinkObjectsRequest req)
            throws IOException, SlackApiException;

    AdminConversationsUnlinkObjectsResponse adminConversationsUnlinkObjects(
            RequestConfigurator<AdminConversationsUnlinkObjectsRequest.AdminConversationsUnlinkObjectsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsGetCustomRetentionResponse adminConversationsGetCustomRetention(
            RequestConfigurator<AdminConversationsGetCustomRetentionRequest.AdminConversationsGetCustomRetentionRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsGetCustomRetentionResponse adminConversationsGetCustomRetention(
            AdminConversationsGetCustomRetentionRequest req) throws IOException, SlackApiException;

    AdminConversationsRemoveCustomRetentionResponse adminConversationsRemoveCustomRetention(
            AdminConversationsRemoveCustomRetentionRequest req) throws IOException, SlackApiException;

    AdminConversationsRemoveCustomRetentionResponse adminConversationsRemoveCustomRetention(
            RequestConfigurator<AdminConversationsRemoveCustomRetentionRequest.AdminConversationsRemoveCustomRetentionRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsSetCustomRetentionResponse adminConversationsSetCustomRetention(
            AdminConversationsSetCustomRetentionRequest req) throws IOException, SlackApiException;

    AdminConversationsSetCustomRetentionResponse adminConversationsSetCustomRetention(
            RequestConfigurator<AdminConversationsSetCustomRetentionRequest.AdminConversationsSetCustomRetentionRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsBulkArchiveResponse adminConversationsBulkArchive(AdminConversationsBulkArchiveRequest req)
            throws IOException, SlackApiException;

    AdminConversationsBulkArchiveResponse adminConversationsBulkArchive(
            RequestConfigurator<AdminConversationsBulkArchiveRequest.AdminConversationsBulkArchiveRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsBulkDeleteResponse adminConversationsBulkDelete(AdminConversationsBulkDeleteRequest req)
            throws IOException, SlackApiException;

    AdminConversationsBulkDeleteResponse adminConversationsBulkDelete(
            RequestConfigurator<AdminConversationsBulkDeleteRequest.AdminConversationsBulkDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsBulkMoveResponse adminConversationsBulkMove(AdminConversationsBulkMoveRequest req)
            throws IOException, SlackApiException;

    AdminConversationsBulkMoveResponse adminConversationsBulkMove(
            RequestConfigurator<AdminConversationsBulkMoveRequest.AdminConversationsBulkMoveRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsBulkSetExcludeFromSlackAiResponse adminConversationsBulkSetExcludeFromSlackAi(AdminConversationsBulkSetExcludeFromSlackAiRequest req)
            throws IOException, SlackApiException;

    AdminConversationsBulkSetExcludeFromSlackAiResponse adminConversationsBulkSetExcludeFromSlackAi(
            RequestConfigurator<AdminConversationsBulkSetExcludeFromSlackAiRequest.AdminConversationsBulkSetExcludeFromSlackAiRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsBulkSetPropertiesResponse adminConversationsBulkSetProperties(AdminConversationsBulkSetPropertiesRequest req)
            throws IOException, SlackApiException;

    AdminConversationsBulkSetPropertiesResponse adminConversationsBulkSetProperties(
            RequestConfigurator<AdminConversationsBulkSetPropertiesRequest.AdminConversationsBulkSetPropertiesRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsConvertToPublicResponse adminConversationsConvertToPublic(
            AdminConversationsConvertToPublicRequest req) throws IOException, SlackApiException;

    AdminConversationsConvertToPublicResponse adminConversationsConvertToPublic(
            RequestConfigurator<AdminConversationsConvertToPublicRequest.AdminConversationsConvertToPublicRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsLookupResponse adminConversationsLookup(AdminConversationsLookupRequest req)
            throws IOException, SlackApiException;

    AdminConversationsLookupResponse adminConversationsLookup(
            RequestConfigurator<AdminConversationsLookupRequest.AdminConversationsLookupRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.conversations.ekm
    // ------------------------------

    AdminConversationsEkmListOriginalConnectedChannelInfoResponse adminConversationsEkmListOriginalConnectedChannelInfo(
            AdminConversationsEkmListOriginalConnectedChannelInfoRequest req) throws IOException, SlackApiException;

    AdminConversationsEkmListOriginalConnectedChannelInfoResponse adminConversationsEkmListOriginalConnectedChannelInfo(
            RequestConfigurator<AdminConversationsEkmListOriginalConnectedChannelInfoRequest.AdminConversationsEkmListOriginalConnectedChannelInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.conversations.restrictAccess
    // ------------------------------

    AdminConversationsRestrictAccessAddGroupResponse adminConversationsRestrictAccessAddGroup(
            AdminConversationsRestrictAccessAddGroupRequest req) throws IOException, SlackApiException;

    AdminConversationsRestrictAccessAddGroupResponse adminConversationsRestrictAccessAddGroup(
            RequestConfigurator<AdminConversationsRestrictAccessAddGroupRequest.AdminConversationsRestrictAccessAddGroupRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsRestrictAccessRemoveGroupResponse adminConversationsRestrictAccessRemoveGroup(
            AdminConversationsRestrictAccessRemoveGroupRequest req) throws IOException, SlackApiException;

    AdminConversationsRestrictAccessRemoveGroupResponse adminConversationsRestrictAccessRemoveGroup(
            RequestConfigurator<AdminConversationsRestrictAccessRemoveGroupRequest.AdminConversationsRestrictAccessRemoveGroupRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminConversationsRestrictAccessListGroupsResponse adminConversationsRestrictAccessListGroups(
            AdminConversationsRestrictAccessListGroupsRequest req) throws IOException, SlackApiException;

    AdminConversationsRestrictAccessListGroupsResponse adminConversationsRestrictAccessListGroups(
            RequestConfigurator<AdminConversationsRestrictAccessListGroupsRequest.AdminConversationsRestrictAccessListGroupsRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.conversations.whitelist
    // ------------------------------

    @Deprecated
    AdminConversationsWhitelistAddResponse adminConversationsWhitelistAdd(
            AdminConversationsWhitelistAddRequest req) throws IOException, SlackApiException;

    @Deprecated
    AdminConversationsWhitelistAddResponse adminConversationsWhitelistAdd(
            RequestConfigurator<AdminConversationsWhitelistAddRequest.AdminConversationsWhitelistAddRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    AdminConversationsWhitelistRemoveResponse adminConversationsWhitelistRemove(
            AdminConversationsWhitelistRemoveRequest req) throws IOException, SlackApiException;

    @Deprecated
    AdminConversationsWhitelistRemoveResponse adminConversationsWhitelistRemove(
            RequestConfigurator<AdminConversationsWhitelistRemoveRequest.AdminConversationsWhitelistRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    AdminConversationsWhitelistListGroupsLinkedToChannelResponse adminConversationsWhitelistListGroupsLinkedToChannel(
            AdminConversationsWhitelistListGroupsLinkedToChannelRequest req) throws IOException, SlackApiException;

    @Deprecated
    AdminConversationsWhitelistListGroupsLinkedToChannelResponse adminConversationsWhitelistListGroupsLinkedToChannel(
            RequestConfigurator<AdminConversationsWhitelistListGroupsLinkedToChannelRequest.AdminConversationsWhitelistListGroupsLinkedToChannelRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.emoji
    // ------------------------------

    AdminEmojiAddResponse adminEmojiAdd(AdminEmojiAddRequest req) throws IOException, SlackApiException;

    AdminEmojiAddResponse adminEmojiAdd(RequestConfigurator<AdminEmojiAddRequest.AdminEmojiAddRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminEmojiAddAliasResponse adminEmojiAddAlias(AdminEmojiAddAliasRequest req) throws IOException, SlackApiException;

    AdminEmojiAddAliasResponse adminEmojiAddAlias(
            RequestConfigurator<AdminEmojiAddAliasRequest.AdminEmojiAddAliasRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminEmojiListResponse adminEmojiList(AdminEmojiListRequest req) throws IOException, SlackApiException;

    AdminEmojiListResponse adminEmojiList(RequestConfigurator<AdminEmojiListRequest.AdminEmojiListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminEmojiRemoveResponse adminEmojiRemove(AdminEmojiRemoveRequest req) throws IOException, SlackApiException;

    AdminEmojiRemoveResponse adminEmojiRemove(
            RequestConfigurator<AdminEmojiRemoveRequest.AdminEmojiRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminEmojiRenameResponse adminEmojiRename(AdminEmojiRenameRequest req) throws IOException, SlackApiException;

    AdminEmojiRenameResponse adminEmojiRename(
            RequestConfigurator<AdminEmojiRenameRequest.AdminEmojiRenameRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.functions
    // ------------------------------

    AdminFunctionsListResponse adminFunctionsList(AdminFunctionsListRequest req) throws IOException, SlackApiException;

    AdminFunctionsListResponse adminFunctionsList(
            RequestConfigurator<AdminFunctionsListRequest.AdminFunctionsListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminFunctionsPermissionsLookupResponse adminFunctionsPermissionsLookup(AdminFunctionsPermissionsLookupRequest req)
            throws IOException, SlackApiException;

    AdminFunctionsPermissionsLookupResponse adminFunctionsPermissionsLookup(
            RequestConfigurator<AdminFunctionsPermissionsLookupRequest.AdminFunctionsPermissionsLookupRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminFunctionsPermissionsSetResponse adminFunctionsPermissionsSet(AdminFunctionsPermissionsSetRequest req)
            throws IOException, SlackApiException;

    AdminFunctionsPermissionsSetResponse adminFunctionsPermissionsSet(
            RequestConfigurator<AdminFunctionsPermissionsSetRequest.AdminFunctionsPermissionsSetRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.inviteRequests
    // ------------------------------

    AdminInviteRequestsApproveResponse adminInviteRequestsApprove(AdminInviteRequestsApproveRequest req)
            throws IOException, SlackApiException;

    AdminInviteRequestsApproveResponse adminInviteRequestsApprove(
            RequestConfigurator<AdminInviteRequestsApproveRequest.AdminInviteRequestsApproveRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminInviteRequestsDenyResponse adminInviteRequestsDeny(AdminInviteRequestsDenyRequest req)
            throws IOException, SlackApiException;

    AdminInviteRequestsDenyResponse adminInviteRequestsDeny(
            RequestConfigurator<AdminInviteRequestsDenyRequest.AdminInviteRequestsDenyRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminInviteRequestsListResponse adminInviteRequestsList(AdminInviteRequestsListRequest req)
            throws IOException, SlackApiException;

    AdminInviteRequestsListResponse adminInviteRequestsList(
            RequestConfigurator<AdminInviteRequestsListRequest.AdminInviteRequestsListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminInviteRequestsApprovedListResponse adminInviteRequestsApprovedList(AdminInviteRequestsApprovedListRequest req)
            throws IOException, SlackApiException;

    AdminInviteRequestsApprovedListResponse adminInviteRequestsApprovedList(
            RequestConfigurator<AdminInviteRequestsApprovedListRequest.AdminInviteRequestsApprovedListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminInviteRequestsDeniedListResponse adminInviteRequestsDeniedList(AdminInviteRequestsDeniedListRequest req)
            throws IOException, SlackApiException;

    AdminInviteRequestsDeniedListResponse adminInviteRequestsDeniedList(
            RequestConfigurator<AdminInviteRequestsDeniedListRequest.AdminInviteRequestsDeniedListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.roles
    // ------------------------------

    AdminRolesListAssignmentsResponse adminRolesListAssignments(AdminRolesListAssignmentsRequest req)
            throws IOException, SlackApiException;

    AdminRolesListAssignmentsResponse adminRolesListAssignments(
            RequestConfigurator<AdminRolesListAssignmentsRequest.AdminRolesListAssignmentsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminRolesAddAssignmentsResponse adminRolesAddAssignments(AdminRolesAddAssignmentsRequest req)
            throws IOException, SlackApiException;

    AdminRolesAddAssignmentsResponse adminRolesAddAssignments(
            RequestConfigurator<AdminRolesAddAssignmentsRequest.AdminRolesAddAssignmentsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminRolesRemoveAssignmentsResponse adminRolesRemoveAssignments(AdminRolesRemoveAssignmentsRequest req)
            throws IOException, SlackApiException;

    AdminRolesRemoveAssignmentsResponse adminRolesRemoveAssignments(
            RequestConfigurator<AdminRolesRemoveAssignmentsRequest.AdminRolesRemoveAssignmentsRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.slackbot.skills
    // ------------------------------

    AdminSlackbotSkillsListResponse adminSlackbotSkillsList(AdminSlackbotSkillsListRequest req) throws IOException, SlackApiException;

    AdminSlackbotSkillsListResponse adminSlackbotSkillsList(RequestConfigurator<AdminSlackbotSkillsListRequest.AdminSlackbotSkillsListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminSlackbotSkillsPublishResponse adminSlackbotSkillsPublish(AdminSlackbotSkillsPublishRequest req) throws IOException, SlackApiException;

    AdminSlackbotSkillsPublishResponse adminSlackbotSkillsPublish(RequestConfigurator<AdminSlackbotSkillsPublishRequest.AdminSlackbotSkillsPublishRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminSlackbotSkillsSetAutoEnabledResponse adminSlackbotSkillsSetAutoEnabled(AdminSlackbotSkillsSetAutoEnabledRequest req) throws IOException, SlackApiException;

    AdminSlackbotSkillsSetAutoEnabledResponse adminSlackbotSkillsSetAutoEnabled(RequestConfigurator<AdminSlackbotSkillsSetAutoEnabledRequest.AdminSlackbotSkillsSetAutoEnabledRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminSlackbotSkillsUnpublishResponse adminSlackbotSkillsUnpublish(AdminSlackbotSkillsUnpublishRequest req) throws IOException, SlackApiException;

    AdminSlackbotSkillsUnpublishResponse adminSlackbotSkillsUnpublish(RequestConfigurator<AdminSlackbotSkillsUnpublishRequest.AdminSlackbotSkillsUnpublishRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.teams.admins
    // ------------------------------

    AdminTeamsAdminsListResponse adminTeamsAdminsList(AdminTeamsAdminsListRequest req)
            throws IOException, SlackApiException;

    AdminTeamsAdminsListResponse adminTeamsAdminsList(
            RequestConfigurator<AdminTeamsAdminsListRequest.AdminTeamsAdminsListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.teams
    // ------------------------------

    AdminTeamsCreateResponse adminTeamsCreate(AdminTeamsCreateRequest req) throws IOException, SlackApiException;

    AdminTeamsCreateResponse adminTeamsCreate(
            RequestConfigurator<AdminTeamsCreateRequest.AdminTeamsCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminTeamsListResponse adminTeamsList(AdminTeamsListRequest req) throws IOException, SlackApiException;

    AdminTeamsListResponse adminTeamsList(RequestConfigurator<AdminTeamsListRequest.AdminTeamsListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.teams.owners
    // ------------------------------

    AdminTeamsOwnersListResponse adminTeamsOwnersList(AdminTeamsOwnersListRequest req)
            throws IOException, SlackApiException;

    AdminTeamsOwnersListResponse adminTeamsOwnersList(
            RequestConfigurator<AdminTeamsOwnersListRequest.AdminTeamsOwnersListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.teams.settings
    // ------------------------------

    AdminTeamsSettingsInfoResponse adminTeamsSettingsInfo(AdminTeamsSettingsInfoRequest req)
            throws IOException, SlackApiException;

    AdminTeamsSettingsInfoResponse adminTeamsSettingsInfo(
            RequestConfigurator<AdminTeamsSettingsInfoRequest.AdminTeamsSettingsInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminTeamsSettingsSetDefaultChannelsResponse adminTeamsSettingsSetDefaultChannels(
            AdminTeamsSettingsSetDefaultChannelsRequest req) throws IOException, SlackApiException;

    AdminTeamsSettingsSetDefaultChannelsResponse adminTeamsSettingsSetDefaultChannels(
            RequestConfigurator<AdminTeamsSettingsSetDefaultChannelsRequest.AdminTeamsSettingsSetDefaultChannelsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminTeamsSettingsSetDescriptionResponse adminTeamsSettingsSetDescription(
            AdminTeamsSettingsSetDescriptionRequest req) throws IOException, SlackApiException;

    AdminTeamsSettingsSetDescriptionResponse adminTeamsSettingsSetDescription(
            RequestConfigurator<AdminTeamsSettingsSetDescriptionRequest.AdminTeamsSettingsSetDescriptionRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminTeamsSettingsSetDiscoverabilityResponse adminTeamsSettingsSetDiscoverability(
            AdminTeamsSettingsSetDiscoverabilityRequest req) throws IOException, SlackApiException;

    AdminTeamsSettingsSetDiscoverabilityResponse adminTeamsSettingsSetDiscoverability(
            RequestConfigurator<AdminTeamsSettingsSetDiscoverabilityRequest.AdminTeamsSettingsSetDiscoverabilityRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminTeamsSettingsSetIconResponse adminTeamsSettingsSetIcon(AdminTeamsSettingsSetIconRequest req)
            throws IOException, SlackApiException;

    AdminTeamsSettingsSetIconResponse adminTeamsSettingsSetIcon(
            RequestConfigurator<AdminTeamsSettingsSetIconRequest.AdminTeamsSettingsSetIconRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminTeamsSettingsSetNameResponse adminTeamsSettingsSetName(AdminTeamsSettingsSetNameRequest req)
            throws IOException, SlackApiException;

    AdminTeamsSettingsSetNameResponse adminTeamsSettingsSetName(
            RequestConfigurator<AdminTeamsSettingsSetNameRequest.AdminTeamsSettingsSetNameRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.usergroups
    // ------------------------------

    AdminUsergroupsAddChannelsResponse adminUsergroupsAddChannels(AdminUsergroupsAddChannelsRequest req)
            throws IOException, SlackApiException;

    AdminUsergroupsAddChannelsResponse adminUsergroupsAddChannels(
            RequestConfigurator<AdminUsergroupsAddChannelsRequest.AdminUsergroupsAddChannelsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsergroupsAddTeamsResponse adminUsergroupsAddTeams(AdminUsergroupsAddTeamsRequest req)
            throws IOException, SlackApiException;

    AdminUsergroupsAddTeamsResponse adminUsergroupsAddTeams(
            RequestConfigurator<AdminUsergroupsAddTeamsRequest.AdminUsergroupsAddTeamsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsergroupsAddUsersResponse adminUsergroupsAddUsers(AdminUsergroupsAddUsersRequest req)
            throws IOException, SlackApiException;

    AdminUsergroupsAddUsersResponse adminUsergroupsAddUsers(
            RequestConfigurator<AdminUsergroupsAddUsersRequest.AdminUsergroupsAddUsersRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsergroupsCreateResponse adminUsergroupsCreate(AdminUsergroupsCreateRequest req)
            throws IOException, SlackApiException;

    AdminUsergroupsCreateResponse adminUsergroupsCreate(
            RequestConfigurator<AdminUsergroupsCreateRequest.AdminUsergroupsCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsergroupsFetchResponse adminUsergroupsFetch(AdminUsergroupsFetchRequest req)
            throws IOException, SlackApiException;

    AdminUsergroupsFetchResponse adminUsergroupsFetch(
            RequestConfigurator<AdminUsergroupsFetchRequest.AdminUsergroupsFetchRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsergroupsListChannelsResponse adminUsergroupsListChannels(AdminUsergroupsListChannelsRequest req)
            throws IOException, SlackApiException;

    AdminUsergroupsListChannelsResponse adminUsergroupsListChannels(
            RequestConfigurator<AdminUsergroupsListChannelsRequest.AdminUsergroupsListChannelsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsergroupsRemoveChannelsResponse adminUsergroupsRemoveChannels(AdminUsergroupsRemoveChannelsRequest req)
            throws IOException, SlackApiException;

    AdminUsergroupsRemoveChannelsResponse adminUsergroupsRemoveChannels(
            RequestConfigurator<AdminUsergroupsRemoveChannelsRequest.AdminUsergroupsRemoveChannelsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsergroupsRemoveTeamsResponse adminUsergroupsRemoveTeams(AdminUsergroupsRemoveTeamsRequest req)
            throws IOException, SlackApiException;

    AdminUsergroupsRemoveTeamsResponse adminUsergroupsRemoveTeams(
            RequestConfigurator<AdminUsergroupsRemoveTeamsRequest.AdminUsergroupsRemoveTeamsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsergroupsRemoveUsersResponse adminUsergroupsRemoveUsers(AdminUsergroupsRemoveUsersRequest req)
            throws IOException, SlackApiException;

    AdminUsergroupsRemoveUsersResponse adminUsergroupsRemoveUsers(
            RequestConfigurator<AdminUsergroupsRemoveUsersRequest.AdminUsergroupsRemoveUsersRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsergroupsUpdateResponse adminUsergroupsUpdate(AdminUsergroupsUpdateRequest req)
            throws IOException, SlackApiException;

    AdminUsergroupsUpdateResponse adminUsergroupsUpdate(
            RequestConfigurator<AdminUsergroupsUpdateRequest.AdminUsergroupsUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsergroupsUploadUsersResponse adminUsergroupsUploadUsers(AdminUsergroupsUploadUsersRequest req)
            throws IOException, SlackApiException;

    AdminUsergroupsUploadUsersResponse adminUsergroupsUploadUsers(
            RequestConfigurator<AdminUsergroupsUploadUsersRequest.AdminUsergroupsUploadUsersRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.users
    // ------------------------------

    AdminUsersAssignResponse adminUsersAssign(AdminUsersAssignRequest req) throws IOException, SlackApiException;

    AdminUsersAssignResponse adminUsersAssign(
            RequestConfigurator<AdminUsersAssignRequest.AdminUsersAssignRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersDeactivateResponse adminUsersDeactivate(AdminUsersDeactivateRequest req)
            throws IOException, SlackApiException;

    AdminUsersDeactivateResponse adminUsersDeactivate(
            RequestConfigurator<AdminUsersDeactivateRequest.AdminUsersDeactivateRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersGetExpirationResponse adminUsersGetExpiration(AdminUsersGetExpirationRequest req) throws IOException, SlackApiException;

    AdminUsersGetExpirationResponse adminUsersGetExpiration(
            RequestConfigurator<AdminUsersGetExpirationRequest.AdminUsersGetExpirationRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersInviteResponse adminUsersInvite(AdminUsersInviteRequest req) throws IOException, SlackApiException;

    AdminUsersInviteResponse adminUsersInvite(
            RequestConfigurator<AdminUsersInviteRequest.AdminUsersInviteRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersListResponse adminUsersList(AdminUsersListRequest req) throws IOException, SlackApiException;

    AdminUsersListResponse adminUsersList(RequestConfigurator<AdminUsersListRequest.AdminUsersListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersRemoveResponse adminUsersRemove(AdminUsersRemoveRequest req) throws IOException, SlackApiException;

    AdminUsersRemoveResponse adminUsersRemove(
            RequestConfigurator<AdminUsersRemoveRequest.AdminUsersRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersSetAdminResponse adminUsersSetAdmin(AdminUsersSetAdminRequest req) throws IOException, SlackApiException;

    AdminUsersSetAdminResponse adminUsersSetAdmin(
            RequestConfigurator<AdminUsersSetAdminRequest.AdminUsersSetAdminRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersSetExpirationResponse adminUsersSetExpiration(AdminUsersSetExpirationRequest req)
            throws IOException, SlackApiException;

    AdminUsersSetExpirationResponse adminUsersSetExpiration(
            RequestConfigurator<AdminUsersSetExpirationRequest.AdminUsersSetExpirationRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersSetOwnerResponse adminUsersSetOwner(AdminUsersSetOwnerRequest req) throws IOException, SlackApiException;

    AdminUsersSetOwnerResponse adminUsersSetOwner(
            RequestConfigurator<AdminUsersSetOwnerRequest.AdminUsersSetOwnerRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersSetRegularResponse adminUsersSetRegular(AdminUsersSetRegularRequest req)
            throws IOException, SlackApiException;

    AdminUsersSetRegularResponse adminUsersSetRegular(
            RequestConfigurator<AdminUsersSetRegularRequest.AdminUsersSetRegularRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.users.access
    // ------------------------------

    AdminUsersAccessPauseResponse adminUsersAccessPause(AdminUsersAccessPauseRequest req)
            throws IOException, SlackApiException;

    AdminUsersAccessPauseResponse adminUsersAccessPause(
            RequestConfigurator<AdminUsersAccessPauseRequest.AdminUsersAccessPauseRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersAccessResumeResponse adminUsersAccessResume(AdminUsersAccessResumeRequest req)
            throws IOException, SlackApiException;

    AdminUsersAccessResumeResponse adminUsersAccessResume(
            RequestConfigurator<AdminUsersAccessResumeRequest.AdminUsersAccessResumeRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.users.session
    // ------------------------------

    AdminUsersSessionInvalidateResponse adminUsersSessionInvalidate(AdminUsersSessionInvalidateRequest req)
            throws IOException, SlackApiException;

    AdminUsersSessionInvalidateResponse adminUsersSessionInvalidate(
            RequestConfigurator<AdminUsersSessionInvalidateRequest.AdminUsersSessionInvalidateRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersSessionListResponse adminUsersSessionList(AdminUsersSessionListRequest req)
            throws IOException, SlackApiException;

    AdminUsersSessionListResponse adminUsersSessionList(
            RequestConfigurator<AdminUsersSessionListRequest.AdminUsersSessionListRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersSessionResetResponse adminUsersSessionReset(AdminUsersSessionResetRequest req)
            throws IOException, SlackApiException;

    AdminUsersSessionResetResponse adminUsersSessionReset(
            RequestConfigurator<AdminUsersSessionResetRequest.AdminUsersSessionResetRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersSessionResetBulkResponse adminUsersSessionResetBulk(AdminUsersSessionResetBulkRequest req)
            throws IOException, SlackApiException;

    AdminUsersSessionResetBulkResponse adminUsersSessionResetBulk(
            RequestConfigurator<AdminUsersSessionResetBulkRequest.AdminUsersSessionResetBulkRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersSessionGetSettingsResponse adminUsersSessionGetSettings(AdminUsersSessionGetSettingsRequest req)
            throws IOException, SlackApiException;

    AdminUsersSessionGetSettingsResponse adminUsersSessionGetSettings(
            RequestConfigurator<AdminUsersSessionGetSettingsRequest.AdminUsersSessionGetSettingsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersSessionSetSettingsResponse adminUsersSessionSetSettings(AdminUsersSessionSetSettingsRequest req)
            throws IOException, SlackApiException;

    AdminUsersSessionSetSettingsResponse adminUsersSessionSetSettings(
            RequestConfigurator<AdminUsersSessionSetSettingsRequest.AdminUsersSessionSetSettingsRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminUsersSessionClearSettingsResponse adminUsersSessionClearSettings(AdminUsersSessionClearSettingsRequest req)
            throws IOException, SlackApiException;

    AdminUsersSessionClearSettingsResponse adminUsersSessionClearSettings(
            RequestConfigurator<AdminUsersSessionClearSettingsRequest.AdminUsersSessionClearSettingsRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.users.unsupportedVersions
    // ------------------------------

    AdminUsersUnsupportedVersionsExportResponse adminUsersUnsupportedVersionsExport(
            AdminUsersUnsupportedVersionsExportRequest req) throws IOException, SlackApiException;

    AdminUsersUnsupportedVersionsExportResponse adminUsersUnsupportedVersionsExport(
            RequestConfigurator<AdminUsersUnsupportedVersionsExportRequest.AdminUsersUnsupportedVersionsExportRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.workflows
    // ------------------------------

    AdminWorkflowsCollaboratorsAddResponse adminWorkflowsCollaboratorsAdd(AdminWorkflowsCollaboratorsAddRequest req)
            throws IOException, SlackApiException;

    AdminWorkflowsCollaboratorsAddResponse adminWorkflowsCollaboratorsAdd(
            RequestConfigurator<AdminWorkflowsCollaboratorsAddRequest.AdminWorkflowsCollaboratorsAddRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminWorkflowsCollaboratorsRemoveResponse adminWorkflowsCollaboratorsRemove(
            AdminWorkflowsCollaboratorsRemoveRequest req) throws IOException, SlackApiException;

    AdminWorkflowsCollaboratorsRemoveResponse adminWorkflowsCollaboratorsRemove(
            RequestConfigurator<AdminWorkflowsCollaboratorsRemoveRequest.AdminWorkflowsCollaboratorsRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminWorkflowsPermissionsLookupResponse adminWorkflowsPermissionsLookup(AdminWorkflowsPermissionsLookupRequest req)
            throws IOException, SlackApiException;

    AdminWorkflowsPermissionsLookupResponse adminWorkflowsPermissionsLookup(
            RequestConfigurator<AdminWorkflowsPermissionsLookupRequest.AdminWorkflowsPermissionsLookupRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminWorkflowsSearchResponse adminWorkflowsSearch(AdminWorkflowsSearchRequest req)
            throws IOException, SlackApiException;

    AdminWorkflowsSearchResponse adminWorkflowsSearch(
            RequestConfigurator<AdminWorkflowsSearchRequest.AdminWorkflowsSearchRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminWorkflowsUnpublishResponse adminWorkflowsUnpublish(AdminWorkflowsUnpublishRequest req)
            throws IOException, SlackApiException;

    AdminWorkflowsUnpublishResponse adminWorkflowsUnpublish(
            RequestConfigurator<AdminWorkflowsUnpublishRequest.AdminWorkflowsUnpublishRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // admin.workflows.triggers.types.permissions
    // ------------------------------

    AdminWorkflowsTriggersTypesPermissionsLookupResponse adminWorkflowsTriggersTypesPermissionsLookup(AdminWorkflowsTriggersTypesPermissionsLookupRequest req) throws IOException, SlackApiException;

    AdminWorkflowsTriggersTypesPermissionsLookupResponse adminWorkflowsTriggersTypesPermissionsLookup(RequestConfigurator<AdminWorkflowsTriggersTypesPermissionsLookupRequest.AdminWorkflowsTriggersTypesPermissionsLookupRequestBuilder> req)
            throws IOException, SlackApiException;

    AdminWorkflowsTriggersTypesPermissionsSetResponse adminWorkflowsTriggersTypesPermissionsSet(AdminWorkflowsTriggersTypesPermissionsSetRequest req) throws IOException, SlackApiException;

    AdminWorkflowsTriggersTypesPermissionsSetResponse adminWorkflowsTriggersTypesPermissionsSet(RequestConfigurator<AdminWorkflowsTriggersTypesPermissionsSetRequest.AdminWorkflowsTriggersTypesPermissionsSetRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // agents.conversations
    // ------------------------------

    AgentsConversationsArchiveResponse agentsConversationsArchive(AgentsConversationsArchiveRequest req)
            throws IOException, SlackApiException;

    AgentsConversationsArchiveResponse agentsConversationsArchive(
            RequestConfigurator<AgentsConversationsArchiveRequest.AgentsConversationsArchiveRequestBuilder> req)
            throws IOException, SlackApiException;

    AgentsConversationsCreateResponse agentsConversationsCreate(AgentsConversationsCreateRequest req)
            throws IOException, SlackApiException;

    AgentsConversationsCreateResponse agentsConversationsCreate(
            RequestConfigurator<AgentsConversationsCreateRequest.AgentsConversationsCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    AgentsConversationsGetCanvasResponse agentsConversationsGetCanvas(AgentsConversationsGetCanvasRequest req)
            throws IOException, SlackApiException;

    AgentsConversationsGetCanvasResponse agentsConversationsGetCanvas(
            RequestConfigurator<AgentsConversationsGetCanvasRequest.AgentsConversationsGetCanvasRequestBuilder> req)
            throws IOException, SlackApiException;

    AgentsConversationsListViewsResponse agentsConversationsListViews(AgentsConversationsListViewsRequest req)
            throws IOException, SlackApiException;

    AgentsConversationsListViewsResponse agentsConversationsListViews(
            RequestConfigurator<AgentsConversationsListViewsRequest.AgentsConversationsListViewsRequestBuilder> req)
            throws IOException, SlackApiException;

    AgentsConversationsRemoveViewResponse agentsConversationsRemoveView(AgentsConversationsRemoveViewRequest req)
            throws IOException, SlackApiException;

    AgentsConversationsRemoveViewResponse agentsConversationsRemoveView(
            RequestConfigurator<AgentsConversationsRemoveViewRequest.AgentsConversationsRemoveViewRequestBuilder> req)
            throws IOException, SlackApiException;

    AgentsConversationsSetCanvasContentResponse agentsConversationsSetCanvasContent(AgentsConversationsSetCanvasContentRequest req)
            throws IOException, SlackApiException;

    AgentsConversationsSetCanvasContentResponse agentsConversationsSetCanvasContent(
            RequestConfigurator<AgentsConversationsSetCanvasContentRequest.AgentsConversationsSetCanvasContentRequestBuilder> req)
            throws IOException, SlackApiException;

    AgentsConversationsSetCommandsResponse agentsConversationsSetCommands(AgentsConversationsSetCommandsRequest req)
            throws IOException, SlackApiException;

    AgentsConversationsSetCommandsResponse agentsConversationsSetCommands(
            RequestConfigurator<AgentsConversationsSetCommandsRequest.AgentsConversationsSetCommandsRequestBuilder> req)
            throws IOException, SlackApiException;

    AgentsConversationsSetPropertiesResponse agentsConversationsSetProperties(AgentsConversationsSetPropertiesRequest req)
            throws IOException, SlackApiException;

    AgentsConversationsSetPropertiesResponse agentsConversationsSetProperties(
            RequestConfigurator<AgentsConversationsSetPropertiesRequest.AgentsConversationsSetPropertiesRequestBuilder> req)
            throws IOException, SlackApiException;

    AgentsConversationsSetViewResponse agentsConversationsSetView(AgentsConversationsSetViewRequest req)
            throws IOException, SlackApiException;

    AgentsConversationsSetViewResponse agentsConversationsSetView(
            RequestConfigurator<AgentsConversationsSetViewRequest.AgentsConversationsSetViewRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // agents.sessions
    // ------------------------------

    AgentsSessionsRenameResponse agentsSessionsRename(AgentsSessionsRenameRequest req)
            throws IOException, SlackApiException;

    AgentsSessionsRenameResponse agentsSessionsRename(
            RequestConfigurator<AgentsSessionsRenameRequest.AgentsSessionsRenameRequestBuilder> req)
            throws IOException, SlackApiException;

    AgentsSessionsSetStatusResponse agentsSessionsSetStatus(AgentsSessionsSetStatusRequest req)
            throws IOException, SlackApiException;

    AgentsSessionsSetStatusResponse agentsSessionsSetStatus(
            RequestConfigurator<AgentsSessionsSetStatusRequest.AgentsSessionsSetStatusRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // api
    // ------------------------------

    ApiTestResponse apiTest(ApiTestRequest req) throws IOException, SlackApiException;

    ApiTestResponse apiTest(RequestConfigurator<ApiTestRequest.ApiTestRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps
    // ------------------------------

    AppsConnectManagerResponse appsConnectManager(AppsConnectManagerRequest req) throws IOException, SlackApiException;

    AppsConnectManagerResponse appsConnectManager(RequestConfigurator<AppsConnectManagerRequest.AppsConnectManagerRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsDisconnectManagerResponse appsDisconnectManager(AppsDisconnectManagerRequest req) throws IOException, SlackApiException;

    AppsDisconnectManagerResponse appsDisconnectManager(RequestConfigurator<AppsDisconnectManagerRequest.AppsDisconnectManagerRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsManagedInstallResponse appsManagedInstall(AppsManagedInstallRequest req) throws IOException, SlackApiException;

    AppsManagedInstallResponse appsManagedInstall(RequestConfigurator<AppsManagedInstallRequest.AppsManagedInstallRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsUninstallResponse appsUninstall(AppsUninstallRequest req) throws IOException, SlackApiException;

    AppsUninstallResponse appsUninstall(RequestConfigurator<AppsUninstallRequest.AppsUninstallRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.auth.external
    // ------------------------------

    AppsAuthExternalDeleteResponse appsAuthExternalDelete(AppsAuthExternalDeleteRequest req) throws IOException, SlackApiException;

    AppsAuthExternalDeleteResponse appsAuthExternalDelete(RequestConfigurator<AppsAuthExternalDeleteRequest.AppsAuthExternalDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsAuthExternalGetResponse appsAuthExternalGet(AppsAuthExternalGetRequest req) throws IOException, SlackApiException;

    AppsAuthExternalGetResponse appsAuthExternalGet(RequestConfigurator<AppsAuthExternalGetRequest.AppsAuthExternalGetRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.collaborators
    // ------------------------------

    AppsCollaboratorsAddResponse appsCollaboratorsAdd(AppsCollaboratorsAddRequest req) throws IOException, SlackApiException;

    AppsCollaboratorsAddResponse appsCollaboratorsAdd(RequestConfigurator<AppsCollaboratorsAddRequest.AppsCollaboratorsAddRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsCollaboratorsListResponse appsCollaboratorsList(AppsCollaboratorsListRequest req) throws IOException, SlackApiException;

    AppsCollaboratorsListResponse appsCollaboratorsList(RequestConfigurator<AppsCollaboratorsListRequest.AppsCollaboratorsListRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsCollaboratorsRemoveResponse appsCollaboratorsRemove(AppsCollaboratorsRemoveRequest req) throws IOException, SlackApiException;

    AppsCollaboratorsRemoveResponse appsCollaboratorsRemove(RequestConfigurator<AppsCollaboratorsRemoveRequest.AppsCollaboratorsRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.connections
    // ------------------------------

    AppsConnectionsOpenResponse appsConnectionsOpen(AppsConnectionsOpenRequest req)
            throws IOException, SlackApiException;

    AppsConnectionsOpenResponse appsConnectionsOpen(
            RequestConfigurator<AppsConnectionsOpenRequest.AppsConnectionsOpenRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.user.connection
    // ------------------------------

    AppsUserConnectionBulkUpdateResponse appsUserConnectionBulkUpdate(AppsUserConnectionBulkUpdateRequest req)
            throws IOException, SlackApiException;

    AppsUserConnectionBulkUpdateResponse appsUserConnectionBulkUpdate(
            RequestConfigurator<AppsUserConnectionBulkUpdateRequest.AppsUserConnectionBulkUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsUserConnectionRequestAuthResponse appsUserConnectionRequestAuth(AppsUserConnectionRequestAuthRequest req)
            throws IOException, SlackApiException;

    AppsUserConnectionRequestAuthResponse appsUserConnectionRequestAuth(
            RequestConfigurator<AppsUserConnectionRequestAuthRequest.AppsUserConnectionRequestAuthRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsUserConnectionUpdateResponse appsUserConnectionUpdate(AppsUserConnectionUpdateRequest req)
            throws IOException, SlackApiException;

    AppsUserConnectionUpdateResponse appsUserConnectionUpdate(
            RequestConfigurator<AppsUserConnectionUpdateRequest.AppsUserConnectionUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.event.authorizations
    // ------------------------------

    AppsEventAuthorizationsListResponse appsEventAuthorizationsList(AppsEventAuthorizationsListRequest req)
            throws IOException, SlackApiException;

    AppsEventAuthorizationsListResponse appsEventAuthorizationsList(
            RequestConfigurator<AppsEventAuthorizationsListRequest.AppsEventAuthorizationsListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.icon
    // ------------------------------

    AppsIconSetResponse appsIconSet(AppsIconSetRequest req) throws IOException, SlackApiException;

    AppsIconSetResponse appsIconSet(RequestConfigurator<AppsIconSetRequest.AppsIconSetRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.managed.permissions
    // ------------------------------

    AppsManagedPermissionsSetResponse appsManagedPermissionsSet(AppsManagedPermissionsSetRequest req)
            throws IOException, SlackApiException;

    AppsManagedPermissionsSetResponse appsManagedPermissionsSet(
            RequestConfigurator<AppsManagedPermissionsSetRequest.AppsManagedPermissionsSetRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.managed.teamAccess
    // ------------------------------

    AppsManagedTeamAccessRevokeResponse appsManagedTeamAccessRevoke(AppsManagedTeamAccessRevokeRequest req) throws IOException, SlackApiException;

    AppsManagedTeamAccessRevokeResponse appsManagedTeamAccessRevoke(RequestConfigurator<AppsManagedTeamAccessRevokeRequest.AppsManagedTeamAccessRevokeRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.manifest
    // ------------------------------

    AppsManifestCreateResponse appsManifestCreate(AppsManifestCreateRequest req) throws IOException, SlackApiException;

    AppsManifestCreateResponse appsManifestCreate(
            RequestConfigurator<AppsManifestCreateRequest.AppsManifestCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsManifestDeleteResponse appsManifestDelete(AppsManifestDeleteRequest req) throws IOException, SlackApiException;

    AppsManifestDeleteResponse appsManifestDelete(
            RequestConfigurator<AppsManifestDeleteRequest.AppsManifestDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsManifestExportResponse appsManifestExport(AppsManifestExportRequest req) throws IOException, SlackApiException;

    AppsManifestExportResponse appsManifestExport(
            RequestConfigurator<AppsManifestExportRequest.AppsManifestExportRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsManifestUpdateResponse appsManifestUpdate(AppsManifestUpdateRequest req) throws IOException, SlackApiException;

    AppsManifestUpdateResponse appsManifestUpdate(
            RequestConfigurator<AppsManifestUpdateRequest.AppsManifestUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    AppsManifestValidateResponse appsManifestValidate(AppsManifestValidateRequest req)
            throws IOException, SlackApiException;

    AppsManifestValidateResponse appsManifestValidate(
            RequestConfigurator<AppsManifestValidateRequest.AppsManifestValidateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.permissions
    // ------------------------------

    // Developer preview has ended
    // This feature was exclusive to our workspace apps developer preview.
    // The preview has now ended, but fan-favorite features such as token rotation
    // and the Conversations API will become available to classic Slack apps over
    // the coming months.
    @Deprecated
    AppsPermissionsInfoResponse appsPermissionsInfo(AppsPermissionsInfoRequest req)
            throws IOException, SlackApiException;

    // Developer preview has ended
    // This feature was exclusive to our workspace apps developer preview.
    // The preview has now ended, but fan-favorite features such as token rotation
    // and the Conversations API will become available to classic Slack apps over
    // the coming months.
    @Deprecated
    AppsPermissionsInfoResponse appsPermissionsInfo(
            RequestConfigurator<AppsPermissionsInfoRequest.AppsPermissionsInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    // Developer preview has ended
    // This feature was exclusive to our workspace apps developer preview.
    // The preview has now ended, but fan-favorite features such as token rotation
    // and the Conversations API will become available to classic Slack apps over
    // the coming months.
    @Deprecated
    AppsPermissionsRequestResponse appsPermissionsRequest(AppsPermissionsRequestRequest req)
            throws IOException, SlackApiException;

    // Developer preview has ended
    // This feature was exclusive to our workspace apps developer preview.
    // The preview has now ended, but fan-favorite features such as token rotation
    // and the Conversations API will become available to classic Slack apps over
    // the coming months.
    @Deprecated
    AppsPermissionsRequestResponse appsPermissionsRequest(
            RequestConfigurator<AppsPermissionsRequestRequest.AppsPermissionsRequestRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.permissions.resources
    // ------------------------------

    // Developer preview has ended
    // This feature was exclusive to our workspace apps developer preview.
    // The preview has now ended, but fan-favorite features such as token rotation
    // and the Conversations API will become available to classic Slack apps over
    // the coming months.
    @Deprecated
    AppsPermissionsResourcesListResponse appsPermissionsResourcesList(AppsPermissionsResourcesListRequest req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.permissions.scopes
    // ------------------------------

    // Developer preview has ended
    // This feature was exclusive to our workspace apps developer preview.
    // The preview has now ended, but fan-favorite features such as token rotation
    // and the Conversations API will become available to classic Slack apps over
    // the coming months.
    @Deprecated
    AppsPermissionsScopesListResponse appsPermissionsScopesList(AppsPermissionsScopesListRequest req)
            throws IOException, SlackApiException;

    // ------------------------------
    // apps.permissions.users
    // ------------------------------

    // Developer preview has ended
    // This feature was exclusive to our workspace apps developer preview.
    // The preview has now ended, but fan-favorite features such as token rotation
    // and the Conversations API will become available to classic Slack apps over
    // the coming months.
    @Deprecated
    AppsPermissionsUsersListResponse appsPermissionsUsersList(AppsPermissionsUsersListRequest req)
            throws IOException, SlackApiException;

    // Developer preview has ended
    // This feature was exclusive to our workspace apps developer preview.
    // The preview has now ended, but fan-favorite features such as token rotation
    // and the Conversations API will become available to classic Slack apps over
    // the coming months.
    @Deprecated
    AppsPermissionsUsersRequestResponse appsPermissionsUsersRequest(AppsPermissionsUsersRequestRequest req)
            throws IOException, SlackApiException;

    // ------------------------------
    // assistant.search
    // ------------------------------

    AssistantSearchContextResponse assistantSearchContext(AssistantSearchContextRequest req)
            throws IOException, SlackApiException;

    AssistantSearchContextResponse assistantSearchContext(
            RequestConfigurator<AssistantSearchContextRequest.AssistantSearchContextRequestBuilder> req)
            throws IOException, SlackApiException;

    AssistantSearchInfoResponse assistantSearchInfo(AssistantSearchInfoRequest req)
            throws IOException, SlackApiException;

    AssistantSearchInfoResponse assistantSearchInfo(
            RequestConfigurator<AssistantSearchInfoRequest.AssistantSearchInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // assistant.threads
    // ------------------------------

    /**
     * @deprecated Use {@link #agentsSessionsSetStatus(AgentsSessionsSetStatusRequest)} instead: https://docs.slack.dev/ai/migrating-to-agent-messaging#migration-replace
     */
    @Deprecated
    AssistantThreadsSetStatusResponse assistantThreadsSetStatus(AssistantThreadsSetStatusRequest req)
            throws IOException, SlackApiException;

    /**
     * @deprecated Use {@link #agentsSessionsSetStatus(AgentsSessionsSetStatusRequest)} instead: https://docs.slack.dev/ai/migrating-to-agent-messaging#migration-replace
     */
    @Deprecated
    AssistantThreadsSetStatusResponse assistantThreadsSetStatus(
            RequestConfigurator<AssistantThreadsSetStatusRequest.AssistantThreadsSetStatusRequestBuilder> req)
            throws IOException, SlackApiException;

    AssistantThreadsSetSuggestedPromptsResponse assistantThreadsSetSuggestedPrompts(
            AssistantThreadsSetSuggestedPromptsRequest req) throws IOException, SlackApiException;

    AssistantThreadsSetSuggestedPromptsResponse assistantThreadsSetSuggestedPrompts(
            RequestConfigurator<AssistantThreadsSetSuggestedPromptsRequest.AssistantThreadsSetSuggestedPromptsRequestBuilder> req)
            throws IOException, SlackApiException;

    /**
     * @deprecated Use {@link #agentsSessionsRename(AgentsSessionsRenameRequest)} instead: https://docs.slack.dev/ai/migrating-to-agent-messaging#migration-replace
     */
    @Deprecated
    AssistantThreadsSetTitleResponse assistantThreadsSetTitle(AssistantThreadsSetTitleRequest req)
            throws IOException, SlackApiException;

    /**
     * @deprecated Use {@link #agentsSessionsRename(AgentsSessionsRenameRequest)} instead: https://docs.slack.dev/ai/migrating-to-agent-messaging#migration-replace
     */
    @Deprecated
    AssistantThreadsSetTitleResponse assistantThreadsSetTitle(
            RequestConfigurator<AssistantThreadsSetTitleRequest.AssistantThreadsSetTitleRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // auth
    // ------------------------------

    AuthRevokeResponse authRevoke(AuthRevokeRequest req) throws IOException, SlackApiException;

    AuthRevokeResponse authRevoke(RequestConfigurator<AuthRevokeRequest.AuthRevokeRequestBuilder> req)
            throws IOException, SlackApiException;

    AuthTestResponse authTest(AuthTestRequest req) throws IOException, SlackApiException;

    AuthTestResponse authTest(RequestConfigurator<AuthTestRequest.AuthTestRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // auth.teams
    // ------------------------------

    AuthTeamsListResponse authTeamsList(AuthTeamsListRequest req) throws IOException, SlackApiException;

    AuthTeamsListResponse authTeamsList(RequestConfigurator<AuthTeamsListRequest.AuthTeamsListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // blocks
    // ------------------------------

    BlocksValidateResponse blocksValidate(BlocksValidateRequest req) throws IOException, SlackApiException;

    BlocksValidateResponse blocksValidate(
            RequestConfigurator<BlocksValidateRequest.BlocksValidateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // bookmarks
    // ------------------------------

    BookmarksAddResponse bookmarksAdd(BookmarksAddRequest req) throws IOException, SlackApiException;

    BookmarksAddResponse bookmarksAdd(RequestConfigurator<BookmarksAddRequest.BookmarksAddRequestBuilder> req)
            throws IOException, SlackApiException;

    BookmarksEditResponse bookmarksEdit(BookmarksEditRequest req) throws IOException, SlackApiException;

    BookmarksEditResponse bookmarksEdit(RequestConfigurator<BookmarksEditRequest.BookmarksEditRequestBuilder> req)
            throws IOException, SlackApiException;

    BookmarksListResponse bookmarksList(BookmarksListRequest req) throws IOException, SlackApiException;

    BookmarksListResponse bookmarksList(RequestConfigurator<BookmarksListRequest.BookmarksListRequestBuilder> req)
            throws IOException, SlackApiException;

    BookmarksRemoveResponse bookmarksRemove(BookmarksRemoveRequest req) throws IOException, SlackApiException;

    BookmarksRemoveResponse bookmarksRemove(
            RequestConfigurator<BookmarksRemoveRequest.BookmarksRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // bots
    // ------------------------------

    BotsInfoResponse botsInfo(BotsInfoRequest req) throws IOException, SlackApiException;

    BotsInfoResponse botsInfo(RequestConfigurator<BotsInfoRequest.BotsInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // canvases
    // ------------------------------

    CanvasesCreateResponse canvasesCreate(CanvasesCreateRequest req) throws IOException, SlackApiException;

    CanvasesCreateResponse canvasesCreate(RequestConfigurator<CanvasesCreateRequest.CanvasesCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    CanvasesEditResponse canvasesEdit(CanvasesEditRequest req) throws IOException, SlackApiException;

    CanvasesEditResponse canvasesEdit(RequestConfigurator<CanvasesEditRequest.CanvasesEditRequestBuilder> req)
            throws IOException, SlackApiException;

    CanvasesDeleteResponse canvasesDelete(CanvasesDeleteRequest req) throws IOException, SlackApiException;

    CanvasesDeleteResponse canvasesDelete(RequestConfigurator<CanvasesDeleteRequest.CanvasesDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    CanvasesGetContentResponse canvasesGetContent(CanvasesGetContentRequest req) throws IOException, SlackApiException;

    CanvasesGetContentResponse canvasesGetContent(RequestConfigurator<CanvasesGetContentRequest.CanvasesGetContentRequestBuilder> req)
            throws IOException, SlackApiException;

    CanvasesAccessSetResponse canvasesAccessSet(CanvasesAccessSetRequest req) throws IOException, SlackApiException;

    CanvasesAccessSetResponse canvasesAccessSet(
            RequestConfigurator<CanvasesAccessSetRequest.CanvasesAccessSetRequestBuilder> req)
            throws IOException, SlackApiException;

    CanvasesAccessDeleteResponse canvasesAccessDelete(CanvasesAccessDeleteRequest req)
            throws IOException, SlackApiException;

    CanvasesAccessDeleteResponse canvasesAccessDelete(
            RequestConfigurator<CanvasesAccessDeleteRequest.CanvasesAccessDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    CanvasesSectionsLookupResponse canvasesSectionsLookup(CanvasesSectionsLookupRequest req)
            throws IOException, SlackApiException;

    CanvasesSectionsLookupResponse canvasesSectionsLookup(
            RequestConfigurator<CanvasesSectionsLookupRequest.CanvasesSectionsLookupRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // calls
    // ------------------------------

    CallsAddResponse callsAdd(CallsAddRequest req) throws IOException, SlackApiException;

    CallsAddResponse callsAdd(RequestConfigurator<CallsAddRequest.CallsAddRequestBuilder> req)
            throws IOException, SlackApiException;

    CallsEndResponse callsEnd(CallsEndRequest req) throws IOException, SlackApiException;

    CallsEndResponse callsEnd(RequestConfigurator<CallsEndRequest.CallsEndRequestBuilder> req)
            throws IOException, SlackApiException;

    CallsInfoResponse callsInfo(CallsInfoRequest req) throws IOException, SlackApiException;

    CallsInfoResponse callsInfo(RequestConfigurator<CallsInfoRequest.CallsInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    CallsUpdateResponse callsUpdate(CallsUpdateRequest req) throws IOException, SlackApiException;

    CallsUpdateResponse callsUpdate(RequestConfigurator<CallsUpdateRequest.CallsUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // calls.participants
    // ------------------------------

    CallsParticipantsAddResponse callsParticipantsAdd(CallsParticipantsAddRequest req)
            throws IOException, SlackApiException;

    CallsParticipantsAddResponse callsParticipantsAdd(
            RequestConfigurator<CallsParticipantsAddRequest.CallsParticipantsAddRequestBuilder> req)
            throws IOException, SlackApiException;

    CallsParticipantsRemoveResponse callsParticipantsRemove(CallsParticipantsRemoveRequest req)
            throws IOException, SlackApiException;

    CallsParticipantsRemoveResponse callsParticipantsRemove(
            RequestConfigurator<CallsParticipantsRemoveRequest.CallsParticipantsRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // channels
    // ------------------------------

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsArchiveResponse channelsArchive(ChannelsArchiveRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsArchiveResponse channelsArchive(
            RequestConfigurator<ChannelsArchiveRequest.ChannelsArchiveRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsCreateResponse channelsCreate(ChannelsCreateRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsCreateResponse channelsCreate(RequestConfigurator<ChannelsCreateRequest.ChannelsCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsHistoryResponse channelsHistory(ChannelsHistoryRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsHistoryResponse channelsHistory(
            RequestConfigurator<ChannelsHistoryRequest.ChannelsHistoryRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsRepliesResponse channelsReplies(ChannelsRepliesRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsRepliesResponse channelsReplies(
            RequestConfigurator<ChannelsRepliesRequest.ChannelsRepliesRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsInfoResponse channelsInfo(ChannelsInfoRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsInfoResponse channelsInfo(RequestConfigurator<ChannelsInfoRequest.ChannelsInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsListResponse channelsList(ChannelsListRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsListResponse channelsList(RequestConfigurator<ChannelsListRequest.ChannelsListRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsInviteResponse channelsInvite(ChannelsInviteRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsInviteResponse channelsInvite(RequestConfigurator<ChannelsInviteRequest.ChannelsInviteRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsJoinResponse channelsJoin(ChannelsJoinRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsJoinResponse channelsJoin(RequestConfigurator<ChannelsJoinRequest.ChannelsJoinRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsKickResponse channelsKick(ChannelsKickRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsKickResponse channelsKick(RequestConfigurator<ChannelsKickRequest.ChannelsKickRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsLeaveResponse channelsLeave(ChannelsLeaveRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsLeaveResponse channelsLeave(RequestConfigurator<ChannelsLeaveRequest.ChannelsLeaveRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsMarkResponse channelsMark(ChannelsMarkRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsMarkResponse channelsMark(RequestConfigurator<ChannelsMarkRequest.ChannelsMarkRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsRenameResponse channelsRename(ChannelsRenameRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsRenameResponse channelsRename(RequestConfigurator<ChannelsRenameRequest.ChannelsRenameRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsSetPurposeResponse channelsSetPurpose(ChannelsSetPurposeRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsSetPurposeResponse channelsSetPurpose(
            RequestConfigurator<ChannelsSetPurposeRequest.ChannelsSetPurposeRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsSetTopicResponse channelsSetTopic(ChannelsSetTopicRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsSetTopicResponse channelsSetTopic(
            RequestConfigurator<ChannelsSetTopicRequest.ChannelsSetTopicRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsUnarchiveResponse channelsUnarchive(ChannelsUnarchiveRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ChannelsUnarchiveResponse channelsUnarchive(
            RequestConfigurator<ChannelsUnarchiveRequest.ChannelsUnarchiveRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // chat
    // ------------------------------

    ChatAppendStreamResponse chatAppendStream(ChatAppendStreamRequest req) throws IOException, SlackApiException;

    ChatAppendStreamResponse chatAppendStream(RequestConfigurator<ChatAppendStreamRequest.ChatAppendStreamRequestBuilder> req) throws IOException, SlackApiException;

    ChatGetPermalinkResponse chatGetPermalink(ChatGetPermalinkRequest req) throws IOException, SlackApiException;

    ChatGetPermalinkResponse chatGetPermalink(
            RequestConfigurator<ChatGetPermalinkRequest.ChatGetPermalinkRequestBuilder> req)
            throws IOException, SlackApiException;

    ChatDeleteResponse chatDelete(ChatDeleteRequest req) throws IOException, SlackApiException;

    ChatDeleteResponse chatDelete(RequestConfigurator<ChatDeleteRequest.ChatDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    ChatDeleteScheduledMessageResponse chatDeleteScheduledMessage(ChatDeleteScheduledMessageRequest req)
            throws IOException, SlackApiException;

    ChatDeleteScheduledMessageResponse chatDeleteScheduledMessage(
            RequestConfigurator<ChatDeleteScheduledMessageRequest.ChatDeleteScheduledMessageRequestBuilder> req)
            throws IOException, SlackApiException;

    ChatMeMessageResponse chatMeMessage(ChatMeMessageRequest req) throws IOException, SlackApiException;

    ChatMeMessageResponse chatMeMessage(RequestConfigurator<ChatMeMessageRequest.ChatMeMessageRequestBuilder> req)
            throws IOException, SlackApiException;

    ChatPostEphemeralResponse chatPostEphemeral(ChatPostEphemeralRequest req) throws IOException, SlackApiException;

    ChatPostEphemeralResponse chatPostEphemeral(
            RequestConfigurator<ChatPostEphemeralRequest.ChatPostEphemeralRequestBuilder> req)
            throws IOException, SlackApiException;

    ChatPostMessageResponse chatPostMessage(ChatPostMessageRequest req) throws IOException, SlackApiException;

    ChatPostMessageResponse chatPostMessage(
            RequestConfigurator<ChatPostMessageRequest.ChatPostMessageRequestBuilder> req)
            throws IOException, SlackApiException;

    ChatScheduleMessageResponse chatScheduleMessage(ChatScheduleMessageRequest req)
            throws IOException, SlackApiException;

    ChatScheduleMessageResponse chatScheduleMessage(
            RequestConfigurator<ChatScheduleMessageRequest.ChatScheduleMessageRequestBuilder> req)
            throws IOException, SlackApiException;

    ChatStartStreamResponse chatStartStream(ChatStartStreamRequest req) throws IOException, SlackApiException;

    ChatStartStreamResponse chatStartStream(RequestConfigurator<ChatStartStreamRequest.ChatStartStreamRequestBuilder> req) throws IOException, SlackApiException;

    ChatStopStreamResponse chatStopStream(ChatStopStreamRequest req) throws IOException, SlackApiException;

    ChatStopStreamResponse chatStopStream(RequestConfigurator<ChatStopStreamRequest.ChatStopStreamRequestBuilder> req) throws IOException, SlackApiException;

    ChatUpdateResponse chatUpdate(ChatUpdateRequest req) throws IOException, SlackApiException;

    ChatUpdateResponse chatUpdate(RequestConfigurator<ChatUpdateRequest.ChatUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    ChatUnfurlResponse chatUnfurl(ChatUnfurlRequest req) throws IOException, SlackApiException;

    ChatUnfurlResponse chatUnfurl(RequestConfigurator<ChatUnfurlRequest.ChatUnfurlRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // chat.scheduledMessages
    // ------------------------------

    ChatScheduledMessagesListResponse chatScheduledMessagesList(ChatScheduledMessagesListRequest req)
            throws IOException, SlackApiException;

    ChatScheduledMessagesListResponse chatScheduledMessagesList(
            RequestConfigurator<ChatScheduledMessagesListRequest.ChatScheduledMessagesListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // conversations
    // ------------------------------

    ConversationsArchiveResponse conversationsArchive(ConversationsArchiveRequest req)
            throws IOException, SlackApiException;

    ConversationsArchiveResponse conversationsArchive(
            RequestConfigurator<ConversationsArchiveRequest.ConversationsArchiveRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsCloseResponse conversationsClose(ConversationsCloseRequest req) throws IOException, SlackApiException;

    ConversationsCloseResponse conversationsClose(
            RequestConfigurator<ConversationsCloseRequest.ConversationsCloseRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsCreateResponse conversationsCreate(ConversationsCreateRequest req)
            throws IOException, SlackApiException;

    ConversationsCreateResponse conversationsCreate(
            RequestConfigurator<ConversationsCreateRequest.ConversationsCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsHistoryResponse conversationsHistory(ConversationsHistoryRequest req)
            throws IOException, SlackApiException;

    ConversationsHistoryResponse conversationsHistory(
            RequestConfigurator<ConversationsHistoryRequest.ConversationsHistoryRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsInfoResponse conversationsInfo(ConversationsInfoRequest req) throws IOException, SlackApiException;

    ConversationsInfoResponse conversationsInfo(
            RequestConfigurator<ConversationsInfoRequest.ConversationsInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsInviteResponse conversationsInvite(ConversationsInviteRequest req)
            throws IOException, SlackApiException;

    ConversationsInviteResponse conversationsInvite(
            RequestConfigurator<ConversationsInviteRequest.ConversationsInviteRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsJoinResponse conversationsJoin(ConversationsJoinRequest req) throws IOException, SlackApiException;

    ConversationsJoinResponse conversationsJoin(
            RequestConfigurator<ConversationsJoinRequest.ConversationsJoinRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsKickResponse conversationsKick(ConversationsKickRequest req) throws IOException, SlackApiException;

    ConversationsKickResponse conversationsKick(
            RequestConfigurator<ConversationsKickRequest.ConversationsKickRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsLeaveResponse conversationsLeave(ConversationsLeaveRequest req) throws IOException, SlackApiException;

    ConversationsLeaveResponse conversationsLeave(
            RequestConfigurator<ConversationsLeaveRequest.ConversationsLeaveRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsListResponse conversationsList(ConversationsListRequest req) throws IOException, SlackApiException;

    ConversationsListResponse conversationsList(
            RequestConfigurator<ConversationsListRequest.ConversationsListRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsMarkResponse conversationsMark(ConversationsMarkRequest req) throws IOException, SlackApiException;

    ConversationsMarkResponse conversationsMark(
            RequestConfigurator<ConversationsMarkRequest.ConversationsMarkRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsMembersResponse conversationsMembers(ConversationsMembersRequest req)
            throws IOException, SlackApiException;

    ConversationsMembersResponse conversationsMembers(
            RequestConfigurator<ConversationsMembersRequest.ConversationsMembersRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsOpenResponse conversationsOpen(ConversationsOpenRequest req) throws IOException, SlackApiException;

    ConversationsOpenResponse conversationsOpen(
            RequestConfigurator<ConversationsOpenRequest.ConversationsOpenRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsRenameResponse conversationsRename(ConversationsRenameRequest req)
            throws IOException, SlackApiException;

    ConversationsRenameResponse conversationsRename(
            RequestConfigurator<ConversationsRenameRequest.ConversationsRenameRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsRepliesResponse conversationsReplies(ConversationsRepliesRequest req)
            throws IOException, SlackApiException;

    ConversationsRepliesResponse conversationsReplies(
            RequestConfigurator<ConversationsRepliesRequest.ConversationsRepliesRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsSetPurposeResponse conversationsSetPurpose(ConversationsSetPurposeRequest req)
            throws IOException, SlackApiException;

    ConversationsSetPurposeResponse conversationsSetPurpose(
            RequestConfigurator<ConversationsSetPurposeRequest.ConversationsSetPurposeRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsSetTopicResponse conversationsSetTopic(ConversationsSetTopicRequest req)
            throws IOException, SlackApiException;

    ConversationsSetTopicResponse conversationsSetTopic(
            RequestConfigurator<ConversationsSetTopicRequest.ConversationsSetTopicRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsUnarchiveResponse conversationsUnarchive(ConversationsUnarchiveRequest req)
            throws IOException, SlackApiException;

    ConversationsUnarchiveResponse conversationsUnarchive(
            RequestConfigurator<ConversationsUnarchiveRequest.ConversationsUnarchiveRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsExternalInvitePermissionsSetResponse conversationsExternalInvitePermissionsSet(
            ConversationsExternalInvitePermissionsSetRequest req) throws IOException, SlackApiException;

    ConversationsExternalInvitePermissionsSetResponse conversationsExternalInvitePermissionsSet(
            RequestConfigurator<ConversationsExternalInvitePermissionsSetRequest.ConversationsExternalInvitePermissionsSetRequestBuilder> req)
            throws IOException, SlackApiException;

    // -------------
    // Slack Connect

    ConversationsInviteSharedResponse conversationsInviteShared(ConversationsInviteSharedRequest req)
            throws IOException, SlackApiException;

    ConversationsInviteSharedResponse conversationsInviteShared(
            RequestConfigurator<ConversationsInviteSharedRequest.ConversationsInviteSharedRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsAcceptSharedInviteResponse conversationsAcceptSharedInvite(ConversationsAcceptSharedInviteRequest req)
            throws IOException, SlackApiException;

    ConversationsAcceptSharedInviteResponse conversationsAcceptSharedInvite(
            RequestConfigurator<ConversationsAcceptSharedInviteRequest.ConversationsAcceptSharedInviteRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsApproveSharedInviteResponse conversationsApproveSharedInvite(
            ConversationsApproveSharedInviteRequest req) throws IOException, SlackApiException;

    ConversationsApproveSharedInviteResponse conversationsApproveSharedInvite(
            RequestConfigurator<ConversationsApproveSharedInviteRequest.ConversationsApproveSharedInviteRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsDeclineSharedInviteResponse conversationsDeclineSharedInvite(
            ConversationsDeclineSharedInviteRequest req) throws IOException, SlackApiException;

    ConversationsDeclineSharedInviteResponse conversationsDeclineSharedInvite(
            RequestConfigurator<ConversationsDeclineSharedInviteRequest.ConversationsDeclineSharedInviteRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsListConnectInvitesResponse conversationsListConnectInvites(ConversationsListConnectInvitesRequest req)
            throws IOException, SlackApiException;

    ConversationsListConnectInvitesResponse conversationsListConnectInvites(
            RequestConfigurator<ConversationsListConnectInvitesRequest.ConversationsListConnectInvitesRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsCanvasesCreateResponse conversationsCanvasesCreate(ConversationsCanvasesCreateRequest req)
            throws IOException, SlackApiException;

    ConversationsCanvasesCreateResponse conversationsCanvasesCreate(
            RequestConfigurator<ConversationsCanvasesCreateRequest.ConversationsCanvasesCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsRequestSharedInviteApproveResponse conversationsRequestSharedInviteApprove(
            ConversationsRequestSharedInviteApproveRequest req) throws IOException, SlackApiException;

    ConversationsRequestSharedInviteApproveResponse conversationsRequestSharedInviteApprove(
            RequestConfigurator<ConversationsRequestSharedInviteApproveRequest.ConversationsRequestSharedInviteApproveRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsRequestSharedInviteDenyResponse conversationsRequestSharedInviteDeny(
            ConversationsRequestSharedInviteDenyRequest req) throws IOException, SlackApiException;

    ConversationsRequestSharedInviteDenyResponse conversationsRequestSharedInviteDeny(
            RequestConfigurator<ConversationsRequestSharedInviteDenyRequest.ConversationsRequestSharedInviteDenyRequestBuilder> req)
            throws IOException, SlackApiException;

    ConversationsRequestSharedInviteListResponse conversationsRequestSharedInviteList(
            ConversationsRequestSharedInviteListRequest req) throws IOException, SlackApiException;

    ConversationsRequestSharedInviteListResponse conversationsRequestSharedInviteList(
            RequestConfigurator<ConversationsRequestSharedInviteListRequest.ConversationsRequestSharedInviteListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // dialog
    // ------------------------------

    DialogOpenResponse dialogOpen(DialogOpenRequest req) throws IOException, SlackApiException;

    DialogOpenResponse dialogOpen(RequestConfigurator<DialogOpenRequest.DialogOpenRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // dnd
    // ------------------------------

    DndEndDndResponse dndEndDnd(DndEndDndRequest req) throws IOException, SlackApiException;

    DndEndDndResponse dndEndDnd(RequestConfigurator<DndEndDndRequest.DndEndDndRequestBuilder> req)
            throws IOException, SlackApiException;

    DndEndSnoozeResponse dndEndSnooze(DndEndSnoozeRequest req) throws IOException, SlackApiException;

    DndEndSnoozeResponse dndEndSnooze(RequestConfigurator<DndEndSnoozeRequest.DndEndSnoozeRequestBuilder> req)
            throws IOException, SlackApiException;

    DndInfoResponse dndInfo(DndInfoRequest req) throws IOException, SlackApiException;

    DndInfoResponse dndInfo(RequestConfigurator<DndInfoRequest.DndInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    DndSetSnoozeResponse dndSetSnooze(DndSetSnoozeRequest req) throws IOException, SlackApiException;

    DndSetSnoozeResponse dndSetSnooze(RequestConfigurator<DndSetSnoozeRequest.DndSetSnoozeRequestBuilder> req)
            throws IOException, SlackApiException;

    DndTeamInfoResponse dndTeamInfo(DndTeamInfoRequest req) throws IOException, SlackApiException;

    DndTeamInfoResponse dndTeamInfo(RequestConfigurator<DndTeamInfoRequest.DndTeamInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // emoji
    // ------------------------------

    EmojiListResponse emojiList(EmojiListRequest req) throws IOException, SlackApiException;

    EmojiListResponse emojiList(RequestConfigurator<EmojiListRequest.EmojiListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // entity
    // ------------------------------

    EntityAcknowledgeCommentActionResponse entityAcknowledgeCommentAction(EntityAcknowledgeCommentActionRequest req)
            throws IOException, SlackApiException;

    EntityAcknowledgeCommentActionResponse entityAcknowledgeCommentAction(
            RequestConfigurator<EntityAcknowledgeCommentActionRequest.EntityAcknowledgeCommentActionRequestBuilder> req)
            throws IOException, SlackApiException;

    EntityPresentCommentsResponse entityPresentComments(EntityPresentCommentsRequest req)
            throws IOException, SlackApiException;

    EntityPresentCommentsResponse entityPresentComments(
            RequestConfigurator<EntityPresentCommentsRequest.EntityPresentCommentsRequestBuilder> req)
            throws IOException, SlackApiException;

    EntityPresentDetailsResponse entityPresentDetails(EntityPresentDetailsRequest req)
            throws IOException, SlackApiException;

    EntityPresentDetailsResponse entityPresentDetails(
            RequestConfigurator<EntityPresentDetailsRequest.EntityPresentDetailsRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // files
    // ------------------------------

    FilesDeleteResponse filesDelete(FilesDeleteRequest req) throws IOException, SlackApiException;

    FilesDeleteResponse filesDelete(RequestConfigurator<FilesDeleteRequest.FilesDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesInfoResponse filesInfo(FilesInfoRequest req) throws IOException, SlackApiException;

    FilesInfoResponse filesInfo(RequestConfigurator<FilesInfoRequest.FilesInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesListResponse filesList(FilesListRequest req) throws IOException, SlackApiException;

    FilesListResponse filesList(RequestConfigurator<FilesListRequest.FilesListRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesRevokePublicURLResponse filesRevokePublicURL(FilesRevokePublicURLRequest req)
            throws IOException, SlackApiException;

    FilesRevokePublicURLResponse filesRevokePublicURL(
            RequestConfigurator<FilesRevokePublicURLRequest.FilesRevokePublicURLRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesSharedPublicURLResponse filesSharedPublicURL(FilesSharedPublicURLRequest req)
            throws IOException, SlackApiException;

    FilesSharedPublicURLResponse filesSharedPublicURL(
            RequestConfigurator<FilesSharedPublicURLRequest.FilesSharedPublicURLRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2024-04-a-better-way-to-upload-files-is-here-to-stay
    FilesUploadResponse filesUpload(FilesUploadRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2024-04-a-better-way-to-upload-files-is-here-to-stay
    FilesUploadResponse filesUpload(RequestConfigurator<FilesUploadRequest.FilesUploadRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesGetUploadURLExternalResponse filesGetUploadURLExternal(FilesGetUploadURLExternalRequest req)
            throws IOException, SlackApiException;

    FilesGetUploadURLExternalResponse filesGetUploadURLExternal(
            RequestConfigurator<FilesGetUploadURLExternalRequest.FilesGetUploadURLExternalRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesCompleteUploadExternalResponse filesCompleteUploadExternal(FilesCompleteUploadExternalRequest req)
            throws IOException, SlackApiException;

    FilesCompleteUploadExternalResponse filesCompleteUploadExternal(
            RequestConfigurator<FilesCompleteUploadExternalRequest.FilesCompleteUploadExternalRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesUploadV2Response filesUploadV2(FilesUploadV2Request req)
            throws IOException, SlackApiException, SlackFilesUploadV2Exception;

    FilesUploadV2Response filesUploadV2(RequestConfigurator<FilesUploadV2Request.FilesUploadV2RequestBuilder> req)
            throws IOException, SlackApiException, SlackFilesUploadV2Exception;

    // ------------------------------
    // files.comments
    // ------------------------------

    // https://docs.slack.dev/changelog/2018-05-file-threads-soon-tread
    @Deprecated
    FilesCommentsAddResponse filesCommentsAdd(FilesCommentsAddRequest req) throws IOException, SlackApiException;

    // https://docs.slack.dev/changelog/2018-05-file-threads-soon-tread
    @Deprecated
    FilesCommentsDeleteResponse filesCommentsDelete(FilesCommentsDeleteRequest req)
            throws IOException, SlackApiException;

    // https://docs.slack.dev/changelog/2018-05-file-threads-soon-tread
    @Deprecated
    FilesCommentsEditResponse filesCommentEdit(FilesCommentsEditRequest req) throws IOException, SlackApiException;

    // ------------------------------
    // files.remote
    // ------------------------------

    FilesRemoteAddResponse filesRemoteAdd(FilesRemoteAddRequest req) throws IOException, SlackApiException;

    FilesRemoteAddResponse filesRemoteAdd(RequestConfigurator<FilesRemoteAddRequest.FilesRemoteAddRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesRemoteInfoResponse filesRemoteInfo(FilesRemoteInfoRequest req) throws IOException, SlackApiException;

    FilesRemoteInfoResponse filesRemoteInfo(
            RequestConfigurator<FilesRemoteInfoRequest.FilesRemoteInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesRemoteListResponse filesRemoteList(FilesRemoteListRequest req) throws IOException, SlackApiException;

    FilesRemoteListResponse filesRemoteList(
            RequestConfigurator<FilesRemoteListRequest.FilesRemoteListRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesRemoteRemoveResponse filesRemoteRemove(FilesRemoteRemoveRequest req) throws IOException, SlackApiException;

    FilesRemoteRemoveResponse filesRemoteRemove(
            RequestConfigurator<FilesRemoteRemoveRequest.FilesRemoteRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesRemoteShareResponse filesRemoteShare(FilesRemoteShareRequest req) throws IOException, SlackApiException;

    FilesRemoteShareResponse filesRemoteShare(
            RequestConfigurator<FilesRemoteShareRequest.FilesRemoteShareRequestBuilder> req)
            throws IOException, SlackApiException;

    FilesRemoteUpdateResponse filesRemoteUpdate(FilesRemoteUpdateRequest req) throws IOException, SlackApiException;

    FilesRemoteUpdateResponse filesRemoteUpdate(
            RequestConfigurator<FilesRemoteUpdateRequest.FilesRemoteUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // functions
    // ------------------------------

    FunctionsCompleteSuccessResponse functionsCompleteSuccess(FunctionsCompleteSuccessRequest req)
            throws IOException, SlackApiException;

    FunctionsCompleteSuccessResponse functionsCompleteSuccess(
            RequestConfigurator<FunctionsCompleteSuccessRequest.FunctionsCompleteSuccessRequestBuilder> req)
            throws IOException, SlackApiException;

    FunctionsCompleteErrorResponse functionsCompleteError(FunctionsCompleteErrorRequest req)
            throws IOException, SlackApiException;

    FunctionsCompleteErrorResponse functionsCompleteError(
            RequestConfigurator<FunctionsCompleteErrorRequest.FunctionsCompleteErrorRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // functions.distributions.permissions
    // ------------------------------

    FunctionsDistributionsPermissionsAddResponse functionsDistributionsPermissionsAdd(FunctionsDistributionsPermissionsAddRequest req) throws IOException, SlackApiException;

    FunctionsDistributionsPermissionsAddResponse functionsDistributionsPermissionsAdd(RequestConfigurator<FunctionsDistributionsPermissionsAddRequest.FunctionsDistributionsPermissionsAddRequestBuilder> req)
            throws IOException, SlackApiException;

    FunctionsDistributionsPermissionsListResponse functionsDistributionsPermissionsList(FunctionsDistributionsPermissionsListRequest req) throws IOException, SlackApiException;

    FunctionsDistributionsPermissionsListResponse functionsDistributionsPermissionsList(RequestConfigurator<FunctionsDistributionsPermissionsListRequest.FunctionsDistributionsPermissionsListRequestBuilder> req)
            throws IOException, SlackApiException;

    FunctionsDistributionsPermissionsRemoveResponse functionsDistributionsPermissionsRemove(FunctionsDistributionsPermissionsRemoveRequest req) throws IOException, SlackApiException;

    FunctionsDistributionsPermissionsRemoveResponse functionsDistributionsPermissionsRemove(RequestConfigurator<FunctionsDistributionsPermissionsRemoveRequest.FunctionsDistributionsPermissionsRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    FunctionsDistributionsPermissionsSetResponse functionsDistributionsPermissionsSet(FunctionsDistributionsPermissionsSetRequest req) throws IOException, SlackApiException;

    FunctionsDistributionsPermissionsSetResponse functionsDistributionsPermissionsSet(RequestConfigurator<FunctionsDistributionsPermissionsSetRequest.FunctionsDistributionsPermissionsSetRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // functions.workflows.steps
    // ------------------------------

    FunctionsWorkflowsStepsListResponse functionsWorkflowsStepsList(FunctionsWorkflowsStepsListRequest req) throws IOException, SlackApiException;

    FunctionsWorkflowsStepsListResponse functionsWorkflowsStepsList(RequestConfigurator<FunctionsWorkflowsStepsListRequest.FunctionsWorkflowsStepsListRequestBuilder> req)
            throws IOException, SlackApiException;

    FunctionsWorkflowsStepsResponsesExportResponse functionsWorkflowsStepsResponsesExport(FunctionsWorkflowsStepsResponsesExportRequest req) throws IOException, SlackApiException;

    FunctionsWorkflowsStepsResponsesExportResponse functionsWorkflowsStepsResponsesExport(RequestConfigurator<FunctionsWorkflowsStepsResponsesExportRequest.FunctionsWorkflowsStepsResponsesExportRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // groups
    // ------------------------------

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsArchiveResponse groupsArchive(GroupsArchiveRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsArchiveResponse groupsArchive(RequestConfigurator<GroupsArchiveRequest.GroupsArchiveRequestBuilder> req)
            throws IOException, SlackApiException;

    // https://github.com/slackapi/slack-api-specs/issues/12
    @Deprecated
    GroupsCloseResponse groupsClose(GroupsCloseRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsCreateChildResponse groupsCreateChild(GroupsCreateChildRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsCreateChildResponse groupsCreateChild(
            RequestConfigurator<GroupsCreateChildRequest.GroupsCreateChildRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsCreateResponse groupsCreate(GroupsCreateRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsCreateResponse groupsCreate(RequestConfigurator<GroupsCreateRequest.GroupsCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsHistoryResponse groupsHistory(GroupsHistoryRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsHistoryResponse groupsHistory(RequestConfigurator<GroupsHistoryRequest.GroupsHistoryRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsInfoResponse groupsInfo(GroupsInfoRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsInfoResponse groupsInfo(RequestConfigurator<GroupsInfoRequest.GroupsInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsInviteResponse groupsInvite(GroupsInviteRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsInviteResponse groupsInvite(RequestConfigurator<GroupsInviteRequest.GroupsInviteRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsKickResponse groupsKick(GroupsKickRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsKickResponse groupsKick(RequestConfigurator<GroupsKickRequest.GroupsKickRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsLeaveResponse groupsLeave(GroupsLeaveRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsLeaveResponse groupsLeave(RequestConfigurator<GroupsLeaveRequest.GroupsLeaveRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsListResponse groupsList(GroupsListRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsListResponse groupsList(RequestConfigurator<GroupsListRequest.GroupsListRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsMarkResponse groupsMark(GroupsMarkRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsMarkResponse groupsMark(RequestConfigurator<GroupsMarkRequest.GroupsMarkRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsOpenResponse groupsOpen(GroupsOpenRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsOpenResponse groupsOpen(RequestConfigurator<GroupsOpenRequest.GroupsOpenRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsRenameResponse groupsRename(GroupsRenameRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsRenameResponse groupsRename(RequestConfigurator<GroupsRenameRequest.GroupsRenameRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsSetPurposeResponse groupsSetPurpose(GroupsSetPurposeRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsSetPurposeResponse groupsSetPurpose(
            RequestConfigurator<GroupsSetPurposeRequest.GroupsSetPurposeRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsSetTopicResponse groupsSetTopic(GroupsSetTopicRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsSetTopicResponse groupsSetTopic(RequestConfigurator<GroupsSetTopicRequest.GroupsSetTopicRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsUnarchiveResponse groupsUnarchive(GroupsUnarchiveRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsUnarchiveResponse groupsUnarchive(
            RequestConfigurator<GroupsUnarchiveRequest.GroupsUnarchiveRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsRepliesResponse groupsReplies(GroupsRepliesRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    GroupsRepliesResponse groupsReplies(RequestConfigurator<GroupsRepliesRequest.GroupsRepliesRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // im
    // ------------------------------

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ImCloseResponse imClose(ImCloseRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ImCloseResponse imClose(RequestConfigurator<ImCloseRequest.ImCloseRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api-api
    ImHistoryResponse imHistory(ImHistoryRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ImHistoryResponse imHistory(RequestConfigurator<ImHistoryRequest.ImHistoryRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ImListResponse imList(ImListRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ImListResponse imList(RequestConfigurator<ImListRequest.ImListRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ImMarkResponse imMark(ImMarkRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ImMarkResponse imMark(RequestConfigurator<ImMarkRequest.ImMarkRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ImOpenResponse imOpen(ImOpenRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ImOpenResponse imOpen(RequestConfigurator<ImOpenRequest.ImOpenRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ImRepliesResponse imReplies(ImRepliesRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    ImRepliesResponse imReplies(RequestConfigurator<ImRepliesRequest.ImRepliesRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // migration
    // ------------------------------

    MigrationExchangeResponse migrationExchange(MigrationExchangeRequest req) throws IOException, SlackApiException;

    MigrationExchangeResponse migrationExchange(
            RequestConfigurator<MigrationExchangeRequest.MigrationExchangeRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // mpim
    // ------------------------------

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimCloseResponse mpimClose(MpimCloseRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimCloseResponse mpimClose(RequestConfigurator<MpimCloseRequest.MpimCloseRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimHistoryResponse mpimHistory(MpimHistoryRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimHistoryResponse mpimHistory(RequestConfigurator<MpimHistoryRequest.MpimHistoryRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimListResponse mpimList(MpimListRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimListResponse mpimList(RequestConfigurator<MpimListRequest.MpimListRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimRepliesResponse mpimReplies(MpimRepliesRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimRepliesResponse mpimReplies(RequestConfigurator<MpimRepliesRequest.MpimRepliesRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimMarkResponse mpimMark(MpimMarkRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimMarkResponse mpimMark(RequestConfigurator<MpimMarkRequest.MpimMarkRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimOpenResponse mpimOpen(MpimOpenRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2020-01-deprecating-antecedents-to-the-conversations-api
    MpimOpenResponse mpimOpen(RequestConfigurator<MpimOpenRequest.MpimOpenRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // oauth
    // ------------------------------

    OAuthAccessResponse oauthAccess(OAuthAccessRequest req) throws IOException, SlackApiException;

    OAuthAccessResponse oauthAccess(RequestConfigurator<OAuthAccessRequest.OAuthAccessRequestBuilder> req)
            throws IOException, SlackApiException;

    OAuthV2AccessResponse oauthV2Access(OAuthV2AccessRequest req) throws IOException, SlackApiException;

    OAuthV2AccessResponse oauthV2Access(RequestConfigurator<OAuthV2AccessRequest.OAuthV2AccessRequestBuilder> req)
            throws IOException, SlackApiException;

    OAuthV2BeginShortTokenRotationResponse oauthV2BeginShortTokenRotation(OAuthV2BeginShortTokenRotationRequest req)
            throws IOException, SlackApiException;

    OAuthV2BeginShortTokenRotationResponse oauthV2BeginShortTokenRotation(
            RequestConfigurator<OAuthV2BeginShortTokenRotationRequest.OAuthV2BeginShortTokenRotationRequestBuilder> req)
            throws IOException, SlackApiException;

    OAuthV2CompleteShortTokenRotationResponse oauthV2CompleteShortTokenRotation(OAuthV2CompleteShortTokenRotationRequest req)
            throws IOException, SlackApiException;

    OAuthV2CompleteShortTokenRotationResponse oauthV2CompleteShortTokenRotation(
            RequestConfigurator<OAuthV2CompleteShortTokenRotationRequest.OAuthV2CompleteShortTokenRotationRequestBuilder> req)
            throws IOException, SlackApiException;

    OAuthV2ExchangeResponse oauthV2Exchange(OAuthV2ExchangeRequest req) throws IOException, SlackApiException;

    OAuthV2ExchangeResponse oauthV2Exchange(
            RequestConfigurator<OAuthV2ExchangeRequest.OAuthV2ExchangeRequestBuilder> req)
            throws IOException, SlackApiException;

    OAuthV2UserAccessResponse oauthV2UserAccess(OAuthV2UserAccessRequest req) throws IOException, SlackApiException;

    OAuthV2UserAccessResponse oauthV2UserAccess(RequestConfigurator<OAuthV2UserAccessRequest.OAuthV2UserAccessRequestBuilder> req)
            throws IOException, SlackApiException;

    OAuthTokenResponse oauthToken(OAuthTokenRequest req) throws IOException, SlackApiException;

    OAuthTokenResponse oauthToken(RequestConfigurator<OAuthTokenRequest.OAuthTokenRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // openid.connect
    // ------------------------------

    OpenIDConnectTokenResponse openIDConnectToken(OpenIDConnectTokenRequest req) throws IOException, SlackApiException;

    OpenIDConnectTokenResponse openIDConnectToken(
            RequestConfigurator<OpenIDConnectTokenRequest.OpenIDConnectTokenRequestBuilder> req)
            throws IOException, SlackApiException;

    OpenIDConnectUserInfoResponse openIDConnectUserInfo(OpenIDConnectUserInfoRequest req)
            throws IOException, SlackApiException;

    OpenIDConnectUserInfoResponse openIDConnectUserInfo(
            RequestConfigurator<OpenIDConnectUserInfoRequest.OpenIDConnectUserInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // pins
    // ------------------------------

    PinsAddResponse pinsAdd(PinsAddRequest req) throws IOException, SlackApiException;

    PinsAddResponse pinsAdd(RequestConfigurator<PinsAddRequest.PinsAddRequestBuilder> req)
            throws IOException, SlackApiException;

    PinsListResponse pinsList(PinsListRequest req) throws IOException, SlackApiException;

    PinsListResponse pinsList(RequestConfigurator<PinsListRequest.PinsListRequestBuilder> req)
            throws IOException, SlackApiException;

    PinsRemoveResponse pinsRemove(PinsRemoveRequest req) throws IOException, SlackApiException;

    PinsRemoveResponse pinsRemove(RequestConfigurator<PinsRemoveRequest.PinsRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // reactions
    // ------------------------------

    ReactionsAddResponse reactionsAdd(ReactionsAddRequest req) throws IOException, SlackApiException;

    ReactionsAddResponse reactionsAdd(RequestConfigurator<ReactionsAddRequest.ReactionsAddRequestBuilder> req)
            throws IOException, SlackApiException;

    ReactionsGetResponse reactionsGet(ReactionsGetRequest req) throws IOException, SlackApiException;

    ReactionsGetResponse reactionsGet(RequestConfigurator<ReactionsGetRequest.ReactionsGetRequestBuilder> req)
            throws IOException, SlackApiException;

    ReactionsListResponse reactionsList(ReactionsListRequest req) throws IOException, SlackApiException;

    ReactionsListResponse reactionsList(RequestConfigurator<ReactionsListRequest.ReactionsListRequestBuilder> req)
            throws IOException, SlackApiException;

    ReactionsRemoveResponse reactionsRemove(ReactionsRemoveRequest req) throws IOException, SlackApiException;

    ReactionsRemoveResponse reactionsRemove(
            RequestConfigurator<ReactionsRemoveRequest.ReactionsRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // reminders
    // ------------------------------

    RemindersAddResponse remindersAdd(RemindersAddRequest req) throws IOException, SlackApiException;

    RemindersAddResponse remindersAdd(RequestConfigurator<RemindersAddRequest.RemindersAddRequestBuilder> req)
            throws IOException, SlackApiException;

    RemindersCompleteResponse remindersComplete(RemindersCompleteRequest req) throws IOException, SlackApiException;

    RemindersCompleteResponse remindersComplete(
            RequestConfigurator<RemindersCompleteRequest.RemindersCompleteRequestBuilder> req)
            throws IOException, SlackApiException;

    RemindersDeleteResponse remindersDelete(RemindersDeleteRequest req) throws IOException, SlackApiException;

    RemindersDeleteResponse remindersDelete(
            RequestConfigurator<RemindersDeleteRequest.RemindersDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    RemindersInfoResponse remindersInfo(RemindersInfoRequest req) throws IOException, SlackApiException;

    RemindersInfoResponse remindersInfo(RequestConfigurator<RemindersInfoRequest.RemindersInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    RemindersListResponse remindersList(RemindersListRequest req) throws IOException, SlackApiException;

    RemindersListResponse remindersList(RequestConfigurator<RemindersListRequest.RemindersListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // rtm
    // ------------------------------

    @Deprecated
    // https://docs.slack.dev/changelog/2024-09-legacy-custom-bots-classic-apps-deprecation
    RTMConnectResponse rtmConnect(RTMConnectRequest req) throws IOException, SlackApiException;

    @Deprecated
    // https://docs.slack.dev/changelog/2024-09-legacy-custom-bots-classic-apps-deprecation
    RTMConnectResponse rtmConnect(RequestConfigurator<RTMConnectRequest.RTMConnectRequestBuilder> req)
            throws IOException, SlackApiException;

    @Deprecated
    RTMStartResponse rtmStart(RTMStartRequest req) throws IOException, SlackApiException;

    @Deprecated
    RTMStartResponse rtmStart(RequestConfigurator<RTMStartRequest.RTMStartRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // search
    // ------------------------------

    SearchAllResponse searchAll(SearchAllRequest req) throws IOException, SlackApiException;

    SearchAllResponse searchAll(RequestConfigurator<SearchAllRequest.SearchAllRequestBuilder> req)
            throws IOException, SlackApiException;

    SearchMessagesResponse searchMessages(SearchMessagesRequest req) throws IOException, SlackApiException;

    SearchMessagesResponse searchMessages(RequestConfigurator<SearchMessagesRequest.SearchMessagesRequestBuilder> req)
            throws IOException, SlackApiException;

    SearchFilesResponse searchFiles(SearchFilesRequest req) throws IOException, SlackApiException;

    SearchFilesResponse searchFiles(RequestConfigurator<SearchFilesRequest.SearchFilesRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // slackLists
    // ------------------------------
    
    SlackListsAccessDeleteResponse slackListsAccessDelete(SlackListsAccessDeleteRequest req) throws IOException, SlackApiException;

    SlackListsAccessDeleteResponse slackListsAccessDelete(RequestConfigurator<SlackListsAccessDeleteRequest.SlackListsAccessDeleteRequestBuilder> req)
            throws IOException, SlackApiException;
    
    SlackListsAccessSetResponse slackListsAccessSet(SlackListsAccessSetRequest req) throws IOException, SlackApiException;

    SlackListsAccessSetResponse slackListsAccessSet(RequestConfigurator<SlackListsAccessSetRequest.SlackListsAccessSetRequestBuilder> req)
            throws IOException, SlackApiException;
    
    SlackListsCreateResponse slackListsCreate(SlackListsCreateRequest req) throws IOException, SlackApiException;

    SlackListsCreateResponse slackListsCreate(RequestConfigurator<SlackListsCreateRequest.SlackListsCreateRequestBuilder> req)
            throws IOException, SlackApiException;
    
    SlackListsDownloadGetResponse slackListsDownloadGet(SlackListsDownloadGetRequest req) throws IOException, SlackApiException;

    SlackListsDownloadGetResponse slackListsDownloadGet(RequestConfigurator<SlackListsDownloadGetRequest.SlackListsDownloadGetRequestBuilder> req)
            throws IOException, SlackApiException;
    
    SlackListsDownloadStartResponse slackListsDownloadStart(SlackListsDownloadStartRequest req) throws IOException, SlackApiException;

    SlackListsDownloadStartResponse slackListsDownloadStart(RequestConfigurator<SlackListsDownloadStartRequest.SlackListsDownloadStartRequestBuilder> req)
            throws IOException, SlackApiException;
    
    SlackListsItemsCreateResponse slackListsItemsCreate(SlackListsItemsCreateRequest req) throws IOException, SlackApiException;

    SlackListsItemsCreateResponse slackListsItemsCreate(RequestConfigurator<SlackListsItemsCreateRequest.SlackListsItemsCreateRequestBuilder> req)
            throws IOException, SlackApiException;
    
    SlackListsItemsDeleteResponse slackListsItemsDelete(SlackListsItemsDeleteRequest req) throws IOException, SlackApiException;

    SlackListsItemsDeleteResponse slackListsItemsDelete(RequestConfigurator<SlackListsItemsDeleteRequest.SlackListsItemsDeleteRequestBuilder> req)
            throws IOException, SlackApiException;
    
    SlackListsItemsDeleteMultipleResponse slackListsItemsDeleteMultiple(SlackListsItemsDeleteMultipleRequest req) throws IOException, SlackApiException;

    SlackListsItemsDeleteMultipleResponse slackListsItemsDeleteMultiple(RequestConfigurator<SlackListsItemsDeleteMultipleRequest.SlackListsItemsDeleteMultipleRequestBuilder> req)
            throws IOException, SlackApiException;
    
    SlackListsItemsInfoResponse slackListsItemsInfo(SlackListsItemsInfoRequest req) throws IOException, SlackApiException;

    SlackListsItemsInfoResponse slackListsItemsInfo(RequestConfigurator<SlackListsItemsInfoRequest.SlackListsItemsInfoRequestBuilder> req)
            throws IOException, SlackApiException;
    
    SlackListsItemsListResponse slackListsItemsList(SlackListsItemsListRequest req) throws IOException, SlackApiException;

    SlackListsItemsListResponse slackListsItemsList(RequestConfigurator<SlackListsItemsListRequest.SlackListsItemsListRequestBuilder> req)
            throws IOException, SlackApiException;
    
    SlackListsItemsUpdateResponse slackListsItemsUpdate(SlackListsItemsUpdateRequest req) throws IOException, SlackApiException;

    SlackListsItemsUpdateResponse slackListsItemsUpdate(RequestConfigurator<SlackListsItemsUpdateRequest.SlackListsItemsUpdateRequestBuilder> req)
            throws IOException, SlackApiException;
    
    SlackListsUpdateResponse slackListsUpdate(SlackListsUpdateRequest req) throws IOException, SlackApiException;

    SlackListsUpdateResponse slackListsUpdate(RequestConfigurator<SlackListsUpdateRequest.SlackListsUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // slackbot.feedback
    // ------------------------------

    SlackbotFeedbackListResponse slackbotFeedbackList(SlackbotFeedbackListRequest req) throws IOException, SlackApiException;

    SlackbotFeedbackListResponse slackbotFeedbackList(RequestConfigurator<SlackbotFeedbackListRequest.SlackbotFeedbackListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // slackbot.skillSets
    // ------------------------------

    SlackbotSkillSetsCreateResponse slackbotSkillSetsCreate(SlackbotSkillSetsCreateRequest req) throws IOException, SlackApiException;

    SlackbotSkillSetsCreateResponse slackbotSkillSetsCreate(RequestConfigurator<SlackbotSkillSetsCreateRequest.SlackbotSkillSetsCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillSetsDeleteResponse slackbotSkillSetsDelete(SlackbotSkillSetsDeleteRequest req) throws IOException, SlackApiException;

    SlackbotSkillSetsDeleteResponse slackbotSkillSetsDelete(RequestConfigurator<SlackbotSkillSetsDeleteRequest.SlackbotSkillSetsDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillSetsInfoResponse slackbotSkillSetsInfo(SlackbotSkillSetsInfoRequest req) throws IOException, SlackApiException;

    SlackbotSkillSetsInfoResponse slackbotSkillSetsInfo(RequestConfigurator<SlackbotSkillSetsInfoRequest.SlackbotSkillSetsInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillSetsItemsAddResponse slackbotSkillSetsItemsAdd(SlackbotSkillSetsItemsAddRequest req) throws IOException, SlackApiException;

    SlackbotSkillSetsItemsAddResponse slackbotSkillSetsItemsAdd(RequestConfigurator<SlackbotSkillSetsItemsAddRequest.SlackbotSkillSetsItemsAddRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillSetsItemsRemoveResponse slackbotSkillSetsItemsRemove(SlackbotSkillSetsItemsRemoveRequest req) throws IOException, SlackApiException;

    SlackbotSkillSetsItemsRemoveResponse slackbotSkillSetsItemsRemove(RequestConfigurator<SlackbotSkillSetsItemsRemoveRequest.SlackbotSkillSetsItemsRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillSetsLibraryAddResponse slackbotSkillSetsLibraryAdd(SlackbotSkillSetsLibraryAddRequest req) throws IOException, SlackApiException;

    SlackbotSkillSetsLibraryAddResponse slackbotSkillSetsLibraryAdd(RequestConfigurator<SlackbotSkillSetsLibraryAddRequest.SlackbotSkillSetsLibraryAddRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillSetsLibraryRemoveResponse slackbotSkillSetsLibraryRemove(SlackbotSkillSetsLibraryRemoveRequest req) throws IOException, SlackApiException;

    SlackbotSkillSetsLibraryRemoveResponse slackbotSkillSetsLibraryRemove(RequestConfigurator<SlackbotSkillSetsLibraryRemoveRequest.SlackbotSkillSetsLibraryRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillSetsListResponse slackbotSkillSetsList(SlackbotSkillSetsListRequest req) throws IOException, SlackApiException;

    SlackbotSkillSetsListResponse slackbotSkillSetsList(RequestConfigurator<SlackbotSkillSetsListRequest.SlackbotSkillSetsListRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillSetsUpdateResponse slackbotSkillSetsUpdate(SlackbotSkillSetsUpdateRequest req) throws IOException, SlackApiException;

    SlackbotSkillSetsUpdateResponse slackbotSkillSetsUpdate(RequestConfigurator<SlackbotSkillSetsUpdateRequest.SlackbotSkillSetsUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // slackbot.skills
    // ------------------------------

    SlackbotSkillsCreateResponse slackbotSkillsCreate(SlackbotSkillsCreateRequest req) throws IOException, SlackApiException;

    SlackbotSkillsCreateResponse slackbotSkillsCreate(RequestConfigurator<SlackbotSkillsCreateRequest.SlackbotSkillsCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillsDeleteResponse slackbotSkillsDelete(SlackbotSkillsDeleteRequest req) throws IOException, SlackApiException;

    SlackbotSkillsDeleteResponse slackbotSkillsDelete(RequestConfigurator<SlackbotSkillsDeleteRequest.SlackbotSkillsDeleteRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillsInfoResponse slackbotSkillsInfo(SlackbotSkillsInfoRequest req) throws IOException, SlackApiException;

    SlackbotSkillsInfoResponse slackbotSkillsInfo(RequestConfigurator<SlackbotSkillsInfoRequest.SlackbotSkillsInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillsLibraryAddResponse slackbotSkillsLibraryAdd(SlackbotSkillsLibraryAddRequest req) throws IOException, SlackApiException;

    SlackbotSkillsLibraryAddResponse slackbotSkillsLibraryAdd(RequestConfigurator<SlackbotSkillsLibraryAddRequest.SlackbotSkillsLibraryAddRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillsLibraryRemoveResponse slackbotSkillsLibraryRemove(SlackbotSkillsLibraryRemoveRequest req) throws IOException, SlackApiException;

    SlackbotSkillsLibraryRemoveResponse slackbotSkillsLibraryRemove(RequestConfigurator<SlackbotSkillsLibraryRemoveRequest.SlackbotSkillsLibraryRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillsListResponse slackbotSkillsList(SlackbotSkillsListRequest req) throws IOException, SlackApiException;

    SlackbotSkillsListResponse slackbotSkillsList(RequestConfigurator<SlackbotSkillsListRequest.SlackbotSkillsListRequestBuilder> req)
            throws IOException, SlackApiException;

    SlackbotSkillsUpdateResponse slackbotSkillsUpdate(SlackbotSkillsUpdateRequest req) throws IOException, SlackApiException;

    SlackbotSkillsUpdateResponse slackbotSkillsUpdate(RequestConfigurator<SlackbotSkillsUpdateRequest.SlackbotSkillsUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // slackbot.traces
    // ------------------------------

    SlackbotTracesListResponse slackbotTracesList(SlackbotTracesListRequest req) throws IOException, SlackApiException;

    SlackbotTracesListResponse slackbotTracesList(RequestConfigurator<SlackbotTracesListRequest.SlackbotTracesListRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // stars
    // ------------------------------

    /**
     * @deprecated Stars can no longer be viewed or interacted with by end-users: https://docs.slack.dev/changelog/2023-07-its-later-already-for-stars-and-reminders
     * Use {@link #todosCreate(TodosCreateRequest)} instead.
     */
    @Deprecated
    StarsAddResponse starsAdd(StarsAddRequest req) throws IOException, SlackApiException;

    /**
     * @deprecated Stars can no longer be viewed or interacted with by end-users: https://docs.slack.dev/changelog/2023-07-its-later-already-for-stars-and-reminders
     * Use {@link #todosCreate(TodosCreateRequest)} instead.
     */
    @Deprecated
    StarsAddResponse starsAdd(RequestConfigurator<StarsAddRequest.StarsAddRequestBuilder> req)
            throws IOException, SlackApiException;

    /**
     * @deprecated Stars can no longer be viewed or interacted with by end-users: https://docs.slack.dev/changelog/2023-07-its-later-already-for-stars-and-reminders
     * Use {@link #todosList(TodosListRequest)} instead.
     */
    @Deprecated
    StarsListResponse starsList(StarsListRequest req) throws IOException, SlackApiException;

    /**
     * @deprecated Stars can no longer be viewed or interacted with by end-users: https://docs.slack.dev/changelog/2023-07-its-later-already-for-stars-and-reminders
     * Use {@link #todosList(TodosListRequest)} instead.
     */
    @Deprecated
    StarsListResponse starsList(RequestConfigurator<StarsListRequest.StarsListRequestBuilder> req)
            throws IOException, SlackApiException;

    /**
     * @deprecated Stars can no longer be viewed or interacted with by end-users: https://docs.slack.dev/changelog/2023-07-its-later-already-for-stars-and-reminders
     * Use {@link #todosUpdate(TodosUpdateRequest)} to mark a to-do completed instead.
     */
    @Deprecated
    StarsRemoveResponse starsRemove(StarsRemoveRequest req) throws IOException, SlackApiException;

    /**
     * @deprecated Stars can no longer be viewed or interacted with by end-users: https://docs.slack.dev/changelog/2023-07-its-later-already-for-stars-and-reminders
     * Use {@link #todosUpdate(TodosUpdateRequest)} to mark a to-do completed instead.
     */
    @Deprecated
    StarsRemoveResponse starsRemove(RequestConfigurator<StarsRemoveRequest.StarsRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // team
    // ------------------------------

    TeamAccessLogsResponse teamAccessLogs(TeamAccessLogsRequest req) throws IOException, SlackApiException;

    TeamAccessLogsResponse teamAccessLogs(RequestConfigurator<TeamAccessLogsRequest.TeamAccessLogsRequestBuilder> req)
            throws IOException, SlackApiException;

    TeamBillableInfoResponse teamBillableInfo(TeamBillableInfoRequest req) throws IOException, SlackApiException;

    TeamBillableInfoResponse teamBillableInfo(
            RequestConfigurator<TeamBillableInfoRequest.TeamBillableInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    TeamInfoResponse teamInfo(TeamInfoRequest req) throws IOException, SlackApiException;

    TeamInfoResponse teamInfo(RequestConfigurator<TeamInfoRequest.TeamInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    TeamIntegrationLogsResponse teamIntegrationLogs(TeamIntegrationLogsRequest req)
            throws IOException, SlackApiException;

    TeamIntegrationLogsResponse teamIntegrationLogs(
            RequestConfigurator<TeamIntegrationLogsRequest.TeamIntegrationLogsRequestBuilder> req)
            throws IOException, SlackApiException;

    TeamProfileGetResponse teamProfileGet(TeamProfileGetRequest req) throws IOException, SlackApiException;

    TeamProfileGetResponse teamProfileGet(RequestConfigurator<TeamProfileGetRequest.TeamProfileGetRequestBuilder> req)
            throws IOException, SlackApiException;

    TeamBillingInfoResponse teamBillingInfo(TeamBillingInfoRequest req) throws IOException, SlackApiException;

    TeamBillingInfoResponse teamBillingInfo(
            RequestConfigurator<TeamBillingInfoRequest.TeamBillingInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    TeamPreferencesListResponse teamPreferencesList(TeamPreferencesListRequest req)
            throws IOException, SlackApiException;

    TeamPreferencesListResponse teamPreferencesList(
            RequestConfigurator<TeamPreferencesListRequest.TeamPreferencesListRequestBuilder> req)
            throws IOException, SlackApiException;

    TeamExternalTeamsListResponse teamExternalTeamsList(TeamExternalTeamsListRequest req)
            throws IOException, SlackApiException;

    TeamExternalTeamsListResponse teamExternalTeamsList(
            RequestConfigurator<TeamExternalTeamsListRequest.TeamExternalTeamsListRequestBuilder> req)
            throws IOException, SlackApiException;

    TeamExternalTeamsDisconnectResponse teamExternalTeamsDisconnect(TeamExternalTeamsDisconnectRequest req)
            throws IOException, SlackApiException;

    TeamExternalTeamsDisconnectResponse teamExternalTeamsDisconnect(
            RequestConfigurator<TeamExternalTeamsDisconnectRequest.TeamExternalTeamsDisconnectRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // todos
    // ------------------------------

    TodosCreateResponse todosCreate(TodosCreateRequest req) throws IOException, SlackApiException;

    TodosCreateResponse todosCreate(RequestConfigurator<TodosCreateRequest.TodosCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    TodosListResponse todosList(TodosListRequest req) throws IOException, SlackApiException;

    TodosListResponse todosList(RequestConfigurator<TodosListRequest.TodosListRequestBuilder> req)
            throws IOException, SlackApiException;

    TodosUpdateResponse todosUpdate(TodosUpdateRequest req) throws IOException, SlackApiException;

    TodosUpdateResponse todosUpdate(RequestConfigurator<TodosUpdateRequest.TodosUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // tooling.tokens
    // ------------------------------

    ToolingTokensRotateResponse toolingTokensRotate(ToolingTokensRotateRequest req)
            throws IOException, SlackApiException;

    ToolingTokensRotateResponse toolingTokensRotate(
            RequestConfigurator<ToolingTokensRotateRequest.ToolingTokensRotateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // usergroups
    // ------------------------------

    UsergroupsCreateResponse usergroupsCreate(UsergroupsCreateRequest req) throws IOException, SlackApiException;

    UsergroupsCreateResponse usergroupsCreate(
            RequestConfigurator<UsergroupsCreateRequest.UsergroupsCreateRequestBuilder> req)
            throws IOException, SlackApiException;

    UsergroupsDisableResponse usergroupsDisable(UsergroupsDisableRequest req) throws IOException, SlackApiException;

    UsergroupsDisableResponse usergroupsDisable(
            RequestConfigurator<UsergroupsDisableRequest.UsergroupsDisableRequestBuilder> req)
            throws IOException, SlackApiException;

    UsergroupsEnableResponse usergroupsEnable(UsergroupsEnableRequest req) throws IOException, SlackApiException;

    UsergroupsEnableResponse usergroupsEnable(
            RequestConfigurator<UsergroupsEnableRequest.UsergroupsEnableRequestBuilder> req)
            throws IOException, SlackApiException;

    UsergroupsListResponse usergroupsList(UsergroupsListRequest req) throws IOException, SlackApiException;

    UsergroupsListResponse usergroupsList(RequestConfigurator<UsergroupsListRequest.UsergroupsListRequestBuilder> req)
            throws IOException, SlackApiException;

    UsergroupsUpdateResponse usergroupsUpdate(UsergroupsUpdateRequest req) throws IOException, SlackApiException;

    UsergroupsUpdateResponse usergroupsUpdate(
            RequestConfigurator<UsergroupsUpdateRequest.UsergroupsUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    UsergroupsUsersListResponse usergroupsUsersList(UsergroupsUsersListRequest req)
            throws IOException, SlackApiException;

    UsergroupsUsersListResponse usergroupsUsersList(
            RequestConfigurator<UsergroupsUsersListRequest.UsergroupsUsersListRequestBuilder> req)
            throws IOException, SlackApiException;

    UsergroupsUsersUpdateResponse usergroupsUsersUpdate(UsergroupsUsersUpdateRequest req)
            throws IOException, SlackApiException;

    UsergroupsUsersUpdateResponse usergroupsUsersUpdate(
            RequestConfigurator<UsergroupsUsersUpdateRequest.UsergroupsUsersUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // users
    // ------------------------------

    UsersConversationsResponse usersConversations(UsersConversationsRequest req) throws IOException, SlackApiException;

    UsersConversationsResponse usersConversations(
            RequestConfigurator<UsersConversationsRequest.UsersConversationsRequestBuilder> req)
            throws IOException, SlackApiException;

    UsersDeletePhotoResponse usersDeletePhoto(UsersDeletePhotoRequest req) throws IOException, SlackApiException;

    UsersDeletePhotoResponse usersDeletePhoto(
            RequestConfigurator<UsersDeletePhotoRequest.UsersDeletePhotoRequestBuilder> req)
            throws IOException, SlackApiException;

    UsersGetPresenceResponse usersGetPresence(UsersGetPresenceRequest req) throws IOException, SlackApiException;

    UsersGetPresenceResponse usersGetPresence(
            RequestConfigurator<UsersGetPresenceRequest.UsersGetPresenceRequestBuilder> req)
            throws IOException, SlackApiException;

    UsersIdentityResponse usersIdentity(UsersIdentityRequest req) throws IOException, SlackApiException;

    UsersIdentityResponse usersIdentity(RequestConfigurator<UsersIdentityRequest.UsersIdentityRequestBuilder> req)
            throws IOException, SlackApiException;

    UsersInfoResponse usersInfo(UsersInfoRequest req) throws IOException, SlackApiException;

    UsersInfoResponse usersInfo(RequestConfigurator<UsersInfoRequest.UsersInfoRequestBuilder> req)
            throws IOException, SlackApiException;

    UsersListResponse usersList(UsersListRequest req) throws IOException, SlackApiException;

    UsersListResponse usersList(RequestConfigurator<UsersListRequest.UsersListRequestBuilder> req)
            throws IOException, SlackApiException;

    UsersLookupByEmailResponse usersLookupByEmail(UsersLookupByEmailRequest req) throws IOException, SlackApiException;

    UsersLookupByEmailResponse usersLookupByEmail(
            RequestConfigurator<UsersLookupByEmailRequest.UsersLookupByEmailRequestBuilder> req)
            throws IOException, SlackApiException;

    UsersSetActiveResponse usersSetActive(UsersSetActiveRequest req) throws IOException, SlackApiException;

    UsersSetActiveResponse usersSetActive(RequestConfigurator<UsersSetActiveRequest.UsersSetActiveRequestBuilder> req)
            throws IOException, SlackApiException;

    UsersSetPhotoResponse usersSetPhoto(UsersSetPhotoRequest req) throws IOException, SlackApiException;

    UsersSetPhotoResponse usersSetPhoto(RequestConfigurator<UsersSetPhotoRequest.UsersSetPhotoRequestBuilder> req)
            throws IOException, SlackApiException;

    UsersSetPresenceResponse usersSetPresence(UsersSetPresenceRequest req) throws IOException, SlackApiException;

    UsersSetPresenceResponse usersSetPresence(
            RequestConfigurator<UsersSetPresenceRequest.UsersSetPresenceRequestBuilder> req)
            throws IOException, SlackApiException;

    UsersDiscoverableContactsLookupResponse usersDiscoverableContactsLookup(UsersDiscoverableContactsLookupRequest req)
            throws IOException, SlackApiException;

    UsersDiscoverableContactsLookupResponse usersDiscoverableContactsLookup(
            RequestConfigurator<UsersDiscoverableContactsLookupRequest.UsersDiscoverableContactsLookupRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // users.profile
    // ------------------------------

    UsersProfileGetResponse usersProfileGet(UsersProfileGetRequest req) throws IOException, SlackApiException;

    UsersProfileGetResponse usersProfileGet(
            RequestConfigurator<UsersProfileGetRequest.UsersProfileGetRequestBuilder> req)
            throws IOException, SlackApiException;

    UsersProfileSetResponse usersProfileSet(UsersProfileSetRequest req) throws IOException, SlackApiException;

    UsersProfileSetResponse usersProfileSet(
            RequestConfigurator<UsersProfileSetRequest.UsersProfileSetRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // views
    // ------------------------------

    ViewsOpenResponse viewsOpen(ViewsOpenRequest req) throws IOException, SlackApiException;

    ViewsOpenResponse viewsOpen(RequestConfigurator<ViewsOpenRequest.ViewsOpenRequestBuilder> req)
            throws IOException, SlackApiException;

    ViewsPushResponse viewsPush(ViewsPushRequest req) throws IOException, SlackApiException;

    ViewsPushResponse viewsPush(RequestConfigurator<ViewsPushRequest.ViewsPushRequestBuilder> req)
            throws IOException, SlackApiException;

    ViewsUpdateResponse viewsUpdate(ViewsUpdateRequest req) throws IOException, SlackApiException;

    ViewsUpdateResponse viewsUpdate(RequestConfigurator<ViewsUpdateRequest.ViewsUpdateRequestBuilder> req)
            throws IOException, SlackApiException;

    ViewsPublishResponse viewsPublish(ViewsPublishRequest req) throws IOException, SlackApiException;

    ViewsPublishResponse viewsPublish(RequestConfigurator<ViewsPublishRequest.ViewsPublishRequestBuilder> req)
            throws IOException, SlackApiException;

    // ------------------------------
    // workflows
    // ------------------------------

    WorkflowsFeaturedAddResponse workflowsFeaturedAdd(WorkflowsFeaturedAddRequest req)
            throws IOException, SlackApiException;

    WorkflowsFeaturedAddResponse workflowsFeaturedAdd(
            RequestConfigurator<WorkflowsFeaturedAddRequest.WorkflowsFeaturedAddRequestBuilder> req)
            throws IOException, SlackApiException;

    WorkflowsFeaturedListResponse workflowsFeaturedList(WorkflowsFeaturedListRequest req)
            throws IOException, SlackApiException;

    WorkflowsFeaturedListResponse workflowsFeaturedList(
            RequestConfigurator<WorkflowsFeaturedListRequest.WorkflowsFeaturedListRequestBuilder> req)
            throws IOException, SlackApiException;

    WorkflowsFeaturedRemoveResponse workflowsFeaturedRemove(WorkflowsFeaturedRemoveRequest req)
            throws IOException, SlackApiException;

    WorkflowsFeaturedRemoveResponse workflowsFeaturedRemove(
            RequestConfigurator<WorkflowsFeaturedRemoveRequest.WorkflowsFeaturedRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    WorkflowsFeaturedSetResponse workflowsFeaturedSet(WorkflowsFeaturedSetRequest req)
            throws IOException, SlackApiException;

    WorkflowsFeaturedSetResponse workflowsFeaturedSet(
            RequestConfigurator<WorkflowsFeaturedSetRequest.WorkflowsFeaturedSetRequestBuilder> req)
            throws IOException, SlackApiException;

    /**
     * @deprecated Steps from Apps retired in September 2024: https://docs.slack.dev/changelog/2023-08-workflow-steps-from-apps-step-back
     * Use new custom steps instead: https://docs.slack.dev/workflows/workflow-steps
     */
    @Deprecated
    WorkflowsStepCompletedResponse workflowsStepCompleted(WorkflowsStepCompletedRequest req)
            throws IOException, SlackApiException;

    /**
     * @deprecated Steps from Apps retired in September 2024: https://docs.slack.dev/changelog/2023-08-workflow-steps-from-apps-step-back
     * Use new custom steps instead: https://docs.slack.dev/workflows/workflow-steps
     */
    @Deprecated
    WorkflowsStepCompletedResponse workflowsStepCompleted(
            RequestConfigurator<WorkflowsStepCompletedRequest.WorkflowsStepCompletedRequestBuilder> req)
            throws IOException, SlackApiException;

    /**
     * @deprecated Steps from Apps retired in September 2024: https://docs.slack.dev/changelog/2023-08-workflow-steps-from-apps-step-back
     * Use new custom steps instead: https://docs.slack.dev/workflows/workflow-steps
     */
    @Deprecated
    WorkflowsStepFailedResponse workflowsStepFailed(WorkflowsStepFailedRequest req)
            throws IOException, SlackApiException;

    /**
     * @deprecated Steps from Apps retired in September 2024: https://docs.slack.dev/changelog/2023-08-workflow-steps-from-apps-step-back
     * Use new custom steps instead: https://docs.slack.dev/workflows/workflow-steps
     */
    @Deprecated
    WorkflowsStepFailedResponse workflowsStepFailed(
            RequestConfigurator<WorkflowsStepFailedRequest.WorkflowsStepFailedRequestBuilder> req)
            throws IOException, SlackApiException;

    WorkflowsTriggersPermissionsAddResponse workflowsTriggersPermissionsAdd(WorkflowsTriggersPermissionsAddRequest req) throws IOException, SlackApiException;

    WorkflowsTriggersPermissionsAddResponse workflowsTriggersPermissionsAdd(RequestConfigurator<WorkflowsTriggersPermissionsAddRequest.WorkflowsTriggersPermissionsAddRequestBuilder> req)
            throws IOException, SlackApiException;

    WorkflowsTriggersPermissionsListResponse workflowsTriggersPermissionsList(WorkflowsTriggersPermissionsListRequest req) throws IOException, SlackApiException;

    WorkflowsTriggersPermissionsListResponse workflowsTriggersPermissionsList(RequestConfigurator<WorkflowsTriggersPermissionsListRequest.WorkflowsTriggersPermissionsListRequestBuilder> req)
            throws IOException, SlackApiException;

    WorkflowsTriggersPermissionsRemoveResponse workflowsTriggersPermissionsRemove(WorkflowsTriggersPermissionsRemoveRequest req) throws IOException, SlackApiException;

    WorkflowsTriggersPermissionsRemoveResponse workflowsTriggersPermissionsRemove(RequestConfigurator<WorkflowsTriggersPermissionsRemoveRequest.WorkflowsTriggersPermissionsRemoveRequestBuilder> req)
            throws IOException, SlackApiException;

    WorkflowsTriggersPermissionsSetResponse workflowsTriggersPermissionsSet(WorkflowsTriggersPermissionsSetRequest req) throws IOException, SlackApiException;

    WorkflowsTriggersPermissionsSetResponse workflowsTriggersPermissionsSet(RequestConfigurator<WorkflowsTriggersPermissionsSetRequest.WorkflowsTriggersPermissionsSetRequestBuilder> req)
            throws IOException, SlackApiException;

    /**
     * @deprecated Steps from Apps retired in September 2024: https://docs.slack.dev/changelog/2023-08-workflow-steps-from-apps-step-back
     * Use new custom steps instead: https://docs.slack.dev/workflows/workflow-steps
     */
    @Deprecated
    WorkflowsUpdateStepResponse workflowsUpdateStep(WorkflowsUpdateStepRequest req)
            throws IOException, SlackApiException;

    /**
     * @deprecated Steps from Apps retired in September 2024: https://docs.slack.dev/changelog/2023-08-workflow-steps-from-apps-step-back
     * Use new custom steps instead: https://docs.slack.dev/workflows/workflow-steps
     */
    @Deprecated
    WorkflowsUpdateStepResponse workflowsUpdateStep(
            RequestConfigurator<WorkflowsUpdateStepRequest.WorkflowsUpdateStepRequestBuilder> req)
            throws IOException, SlackApiException;

}
