package com.slack.api.methods;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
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
import com.slack.api.methods.request.chat.ChatUnfurlRequest.UnfurlMetadata;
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
import com.slack.api.methods.request.stars.StarsAddRequest;
import com.slack.api.methods.request.stars.StarsListRequest;
import com.slack.api.methods.request.stars.StarsRemoveRequest;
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
import com.slack.api.model.Attachment;
import com.slack.api.model.ConversationType;
import com.slack.api.model.canvas.CanvasDocumentContent;
import com.slack.api.model.EntityMetadata;
import com.slack.api.model.EntityMetadata.EntityPayload;
import com.slack.api.model.Message;
import com.slack.api.util.json.GsonFactory;
import lombok.extern.slf4j.Slf4j;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

import java.util.*;

import static java.util.stream.Collectors.joining;

/**
 * Binds API request parameters to the form body.
 */
@Slf4j
public class RequestFormBuilder {

    private static final Gson GSON = GsonFactory.createSnakeCase();

    private RequestFormBuilder() {
    }

    public static FormBody.Builder toForm(AdminAnalyticsGetFileRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("date", req.getDate(), form);
        setIfNotNull("type", req.getType(), form);
        setIfNotNull("metadata_only", req.getMetadataOnly(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAnalyticsChannelsActivityRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("date", req.getDate(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("privacy", req.getPrivacy(), form);
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAnalyticsChannelsMetadataRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("privacy", req.getPrivacy(), form);
        setIfNotNull("query", req.getQuery(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAnalyticsMembersActivityRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("date", req.getDate(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        if (req.getMemberTypes() != null) {
            setIfNotNull("member_types", req.getMemberTypes().stream().collect(joining(",")), form);
        }
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAnalyticsMembersMetadataRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("include_deactivated_since", req.getIncludeDeactivatedSince(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        if (req.getMemberTypes() != null) {
            setIfNotNull("member_types", req.getMemberTypes().stream().collect(joining(",")), form);
        }
        setIfNotNull("query", req.getQuery(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAnalyticsMessagesActivityRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("oldest_ts", req.getOldestTs(), form);
        setIfNotNull("latest_ts", req.getLatestTs(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAnalyticsMessagesMetadataRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("oldest_ts", req.getOldestTs(), form);
        setIfNotNull("latest_ts", req.getLatestTs(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAnalyticsSlackbotSkillsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("date", req.getDate(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAnalyticsSlackbotToolsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("date", req.getDate(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersSessionResetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user_id", req.getUserId(), form);
        setIfNotNull("mobile_only", req.isMobileOnly(), form);
        setIfNotNull("web_only", req.isWebOnly(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersSessionResetBulkRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("mobile_only", req.isMobileOnly(), form);
        setIfNotNull("web_only", req.isWebOnly(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersSessionInvalidateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user_id", req.getUserId(), form);
        setIfNotNull("session_id", req.getSessionId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersSessionListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("user_id", req.getUserId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersSessionGetSettingsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersSessionSetSettingsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("desktop_app_browser_quit", req.getDesktopAppBrowserQuit(), form);
        setIfNotNull("duration", req.getDuration(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersSessionClearSettingsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsApproveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("request_id", req.getRequestId(), form);
        setIfNotNull("enterprise_id", req.getEnterpriseId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("allow_child_auto_install", req.getAllowChildAutoInstall(), form);
        setIfNotNull("user_scopes", req.getUserScopes(), form);
        setIfNotNull("bot_scopes", req.getBotScopes(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsApprovedListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("enterprise_id", req.getEnterpriseId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("certified", req.getCertified(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsRestrictRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("request_id", req.getRequestId(), form);
        setIfNotNull("enterprise_id", req.getEnterpriseId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsRestrictedListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("enterprise_id", req.getEnterpriseId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("certified", req.getCertified(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsRequestsCancelRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("request_id", req.getRequestId(), form);
        setIfNotNull("enterprise_id", req.getEnterpriseId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsRequestsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("enterprise_id", req.getEnterpriseId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("certified", req.getCertified(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsClearResolutionRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("enterprise_id", req.getEnterpriseId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsUninstallRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("enterprise_id", req.getEnterpriseId(), form);
        if (req.getTeamIds() != null) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsActivitiesListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("component_id", req.getComponentId(), form);
        setIfNotNull("component_type", req.getComponentType(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("log_event_type", req.getLogEventType(), form);
        setIfNotNull("max_date_created", req.getMaxDateCreated(), form);
        setIfNotNull("min_date_created", req.getMinDateCreated(), form);
        setIfNotNull("min_log_level", req.getMinLogLevel(), form);
        setIfNotNull("sort_direction", req.getSortDirection(), form);
        setIfNotNull("source", req.getSource(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("trace_id", req.getTraceId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsConfigLookupRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getAppIds() != null) {
            setIfNotNull("app_ids", req.getAppIds().stream().collect(joining(",")), form);
        }
        if (req.getRichLinkPreviewTypes() != null) {
            setIfNotNull("rich_link_preview_types", req.getRichLinkPreviewTypes().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsConfigSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        if (req.getDomainRestrictions() != null) {
            setIfNotNull("domain_restrictions", GSON.toJson(req.getDomainRestrictions()), form);
        }
        setIfNotNull("workflow_auth_strategy", req.getWorkflowAuthStrategy(), form);
        setIfNotNull("rich_link_preview_type", req.getRichLinkPreviewType(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsMcpServersListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsMcpServersPermissionsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsMcpServersPermissionsSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("server_id", req.getServerId(), form);
        setIfNotNull("permission_type", req.getPermissionType(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        if (req.getUsergroupIds() != null) {
            setIfNotNull("usergroup_ids", req.getUsergroupIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsPermissionsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        if (req.getUsergroupIds() != null) {
            setIfNotNull("usergroup_ids", req.getUsergroupIds().stream().collect(joining(",")), form);
        }
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsPermissionsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsPermissionsRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        if (req.getUsergroupIds() != null) {
            setIfNotNull("usergroup_ids", req.getUsergroupIds().stream().collect(joining(",")), form);
        }
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminAppsPermissionsSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("permission_type", req.getPermissionType(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        if (req.getUsergroupIds() != null) {
            setIfNotNull("usergroup_ids", req.getUsergroupIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("channel_restriction_mode", req.getChannelRestrictionMode(), form);
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminAuditAnomalyAllowGetItemRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(AdminAuditAnomalyAllowUpdateItemRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getTrustedCidr() != null) {
            setIfNotNull("trusted_cidr", GSON.toJson(req.getTrustedCidr()), form);
        }
        if (req.getTrustedAsns() != null) {
            setIfNotNull("trusted_asns", GSON.toJson(req.getTrustedAsns()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminAuthPolicyAssignEntitiesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("entity_type", req.getEntityType(), form);
        setIfNotNull("policy_name", req.getPolicyName(), form);
        if (req.getEntityIds() != null) {
            setIfNotNull("entity_ids", req.getEntityIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminAuthPolicyGetEntitiesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("entity_type", req.getEntityType(), form);
        setIfNotNull("policy_name", req.getPolicyName(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminAuthPolicyRemoveEntitiesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("entity_type", req.getEntityType(), form);
        setIfNotNull("policy_name", req.getPolicyName(), form);
        if (req.getEntityIds() != null) {
            setIfNotNull("entity_ids", req.getEntityIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminBarriersCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getBarrieredFromUsergroupIds() != null) {
            setIfNotNull("barriered_from_usergroup_ids",
                    req.getBarrieredFromUsergroupIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("primary_usergroup_id", req.getPrimaryUsergroupId(), form);
        if (req.getRestrictedSubjects() != null) {
            setIfNotNull("restricted_subjects", req.getRestrictedSubjects().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminBarriersDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("barrier_id", req.getBarrierId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminBarriersListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminBarriersUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("barrier_id", req.getBarrierId(), form);
        if (req.getBarrieredFromUsergroupIds() != null) {
            setIfNotNull("barriered_from_usergroup_ids",
                    req.getBarrieredFromUsergroupIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("primary_usergroup_id", req.getPrimaryUsergroupId(), form);
        if (req.getRestrictedSubjects() != null) {
            setIfNotNull("restricted_subjects", req.getRestrictedSubjects().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsSetTeamsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("org_channel", req.getOrgChannel(), form);
        if (req.getTargetTeamIds() != null) {
            setIfNotNull("target_team_ids", req.getTargetTeamIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsArchiveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsConvertToPrivateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("name", req.getName(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("is_private", req.getIsPrivate(), form);
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("description", req.getDescription(), form);
        setIfNotNull("org_wide", req.getOrgWide(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsCreateForObjectsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("object_id", req.getObjectId(), form);
        setIfNotNull("salesforce_org_id", req.getSalesforceOrgId(), form);
        setIfNotNull("invite_object_team", req.getInviteObjectTeam(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsDisconnectSharedRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        if (req.getLeavingTeamIds() != null) {
            setIfNotNull("leaving_team_ids", req.getLeavingTeamIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsGetConversationPrefsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsGetTeamsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsInviteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsKickRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsLinkObjectsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("record_id", req.getRecordId(), form);
        setIfNotNull("salesforce_org_id", req.getSalesforceOrgId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsRenameRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("name", req.getName(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsSearchRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("query", req.getQuery(), form);
        if (req.getSearchChannelTypes() != null) {
            setIfNotNull("search_channel_types", req.getSearchChannelTypes().stream().collect(joining(",")), form);
        }
        setIfNotNull("sort", req.getSort(), form);
        setIfNotNull("sort_dir", req.getSortDir(), form);
        if (req.getTeamIds() != null) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        if (req.getConnectedTeamIds() != null) {
            setIfNotNull("connected_team_ids", req.getConnectedTeamIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("total_count_only", req.getTotalCountOnly(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsSetConversationPrefsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        if (req.getPrefsAsString() != null) {
            setIfNotNull("prefs", req.getPrefsAsString(), form);
        } else if (req.getPrefs() != null) {
            setIfNotNull("prefs", req.getPrefs().toValue(), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsUnarchiveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsUnlinkObjectsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("new_name", req.getNewName(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsBulkArchiveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsBulkDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsBulkMoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("target_team_id", req.getTargetTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsBulkSetExcludeFromSlackAiRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("exclude", req.getExclude(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsBulkSetPropertiesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("property", req.getProperty(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsConvertToPublicRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsLookupRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("last_message_activity_before", req.getLastMessageActivityBefore(), form);
        if (req.getTeamIds() != null) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("max_member_count", req.getMaxMemberCount(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsEkmListOriginalConnectedChannelInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        if (req.getTeamIds() != null) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsGetCustomRetentionRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsRemoveCustomRetentionRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsSetCustomRetentionRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("duration_days", req.getDurationDays(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsRestrictAccessAddGroupRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("group_id", req.getGroupId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsRestrictAccessRemoveGroupRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("group_id", req.getGroupId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsRestrictAccessListGroupsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsWhitelistAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("group_id", req.getGroupId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsWhitelistRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("group_id", req.getGroupId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminConversationsWhitelistListGroupsLinkedToChannelRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminEmojiAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("url", req.getUrl(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminEmojiAddAliasRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("alias_for", req.getAliasFor(), form);
        setIfNotNull("name", req.getName(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminEmojiListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminEmojiRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminEmojiRenameRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("new_name", req.getNewName(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminFunctionsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getAppIds() != null) {
            setIfNotNull("app_ids", req.getAppIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("include_non_distributed_functions", req.getIncludeNonDistributedFunctions(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminFunctionsPermissionsLookupRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getFunctionIds() != null) {
            setIfNotNull("function_ids", req.getFunctionIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminFunctionsPermissionsSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("visibility", req.getVisibility(), form);
        setIfNotNull("function_id", req.getFunctionId(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        if (req.getPermissions() != null) {
            setIfNotNull("permissions", GSON.toJson(req.getPermissions()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminInviteRequestsApproveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("invite_request_id", req.getInviteRequestId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminInviteRequestsDenyRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("invite_request_id", req.getInviteRequestId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminInviteRequestsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminInviteRequestsApprovedListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminInviteRequestsDeniedListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminRolesAddAssignmentsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("role_id", req.getRoleId(), form);
        if (req.getEntityIds() != null) {
            setIfNotNull("entity_ids", req.getEntityIds().stream().collect(joining(",")), form);
        }
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminRolesListAssignmentsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getEntityIds() != null) {
            setIfNotNull("entity_ids", req.getEntityIds().stream().collect(joining(",")), form);
        }
        if (req.getRoleIds() != null) {
            setIfNotNull("role_ids", req.getRoleIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("sort_dir", req.getSortDir(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminRolesRemoveAssignmentsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("role_id", req.getRoleId(), form);
        if (req.getEntityIds() != null) {
            setIfNotNull("entity_ids", req.getEntityIds().stream().collect(joining(",")), form);
        }
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminSlackbotSkillsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("category", req.getCategory(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        if (req.getCreatorIds() != null) {
            setIfNotNull("creator_ids", req.getCreatorIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("publish_status", req.getPublishStatus(), form);
        setIfNotNull("auto_enabled_status", req.getAutoEnabledStatus(), form);
        setIfNotNull("sort", req.getSort(), form);
        setIfNotNull("sort_dir", req.getSortDir(), form);
        setIfNotNull("custom_category_id", req.getCustomCategoryId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminSlackbotSkillsPublishRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getSkillIds() != null) {
            setIfNotNull("skill_ids", req.getSkillIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminSlackbotSkillsSetAutoEnabledRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_id", req.getSkillId(), form);
        setIfNotNull("permission_type", req.getPermissionType(), form);
        if (req.getUsergroupIds() != null) {
            setIfNotNull("usergroup_ids", req.getUsergroupIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminSlackbotSkillsUnpublishRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getSkillIds() != null) {
            setIfNotNull("skill_ids", req.getSkillIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminTeamsAdminsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminTeamsOwnersListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminTeamsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_domain", req.getTeamDomain(), form);
        setIfNotNull("team_name", req.getTeamName(), form);
        setIfNotNull("team_description", req.getTeamDescription(), form);
        setIfNotNull("team_discoverability", req.getTeamDiscoverability(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminTeamsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminTeamsSettingsInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminTeamsSettingsSetDescriptionRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("description", req.getDescription(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminTeamsSettingsSetDefaultChannelsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminTeamsSettingsSetDiscoverabilityRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("discoverability", req.getDiscoverability(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminTeamsSettingsSetIconRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("image_url", req.getImageUrl(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminTeamsSettingsSetNameRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("name", req.getName(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsergroupsAddChannelsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("usergroup_id", req.getUsergroupId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsergroupsAddTeamsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        setIfNotNull("usergroup_id", req.getUsergroupId(), form);
        setIfNotNull("auto_provision", req.getAutoProvision(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsergroupsAddUsersRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("id", req.getId(), form);
        if (req.getUsers() != null) {
            setIfNotNull("users", req.getUsers().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminUsergroupsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("handle", req.getHandle(), form);
        setIfNotNull("purpose", req.getPurpose(), form);
        setIfNotNull("is_visible", req.getIsVisible(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsergroupsFetchRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("id", req.getId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsergroupsListChannelsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("usergroup_id", req.getUsergroupId(), form);
        setIfNotNull("include_num_members", req.getIncludeNumMembers(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsergroupsRemoveChannelsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        setIfNotNull("usergroup_id", req.getUsergroupId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsergroupsRemoveTeamsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("usergroup_id", req.getUsergroupId(), form);
        if (req.getTeamIds() != null) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminUsergroupsRemoveUsersRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("id", req.getId(), form);
        if (req.getUsers() != null) {
            setIfNotNull("users", req.getUsers().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminUsergroupsUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("id", req.getId(), form);
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("handle", req.getHandle(), form);
        setIfNotNull("description", req.getDescription(), form);
        setIfNotNull("is_visible", req.getIsVisible(), form);
        return form;
    }

    public static MultipartBody.Builder toMultipartBody(AdminUsergroupsUploadUsersRequest req) {
        MultipartBody.Builder form = new MultipartBody.Builder();
        setIfNotNull("id", req.getId(), form);
        if (req.getFileData() != null) {
            RequestBody file = RequestBody.create(req.getFileData(), MultipartBody.FORM);
            form.addFormDataPart("file", "file", file);
        } else if (req.getFile() != null) {
            RequestBody file = RequestBody.create(req.getFile(), MultipartBody.FORM);
            form.addFormDataPart("file", "file", file);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersAssignRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("user_id", req.getUserId(), form);
        if (req.getChannelIds() != null && req.getChannelIds().size() > 0) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("is_restricted", req.isRestricted(), form);
        setIfNotNull("is_ultra_restricted", req.isUltraRestricted(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersDeactivateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user_id", req.getUserId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersGetExpirationRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user_id", req.getUserId(), form);
        setIfNotNull("target_team", req.getTargetTeam(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersInviteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        setIfNotNull("email", req.getEmail(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("custom_message", req.getCustomMessage(), form);
        setIfNotNull("email_password_policy_enabled", req.getEmailPasswordPolicyEnabled(), form);
        setIfNotNull("guest_expiration_ts", req.getGuestExpirationTs(), form);
        setIfNotNull("is_restricted", req.isRestricted(), form);
        setIfNotNull("is_ultra_restricted", req.isUltraRestricted(), form);
        setIfNotNull("real_name", req.getRealName(), form);
        setIfNotNull("resend", req.isResend(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("include_deactivated_user_workspaces", req.getIncludeDeactivatedUserWorkspaces(), form);
        setIfNotNull("is_active", req.getIsActive(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("only_guests", req.getOnlyGuests(), form);
        setIfNotNull("include_admins", req.getIncludeAdmins(), form);
        setIfNotNull("include_owners", req.getIncludeOwners(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("user_id", req.getUserId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersSetAdminRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("user_id", req.getUserId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersSetExpirationRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("user_id", req.getUserId(), form);
        setIfNotNull("expiration_ts", req.getExpirationTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersSetOwnerRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("user_id", req.getUserId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersSetRegularRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("user_id", req.getUserId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersAccessPauseRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("reason", req.getReason(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersAccessResumeRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("reason", req.getReason(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminUsersUnsupportedVersionsExportRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("date_end_of_support", req.getDateEndOfSupport(), form);
        setIfNotNull("date_sessions_started", req.getDateSessionsStarted(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminWorkflowsCollaboratorsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getCollaboratorIds() != null && req.getCollaboratorIds().size() > 0) {
            setIfNotNull("collaborator_ids", req.getCollaboratorIds().stream().collect(joining(",")), form);
        }
        if (req.getWorkflowIds() != null && req.getWorkflowIds().size() > 0) {
            setIfNotNull("workflow_ids", req.getWorkflowIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminWorkflowsCollaboratorsRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getCollaboratorIds() != null && req.getCollaboratorIds().size() > 0) {
            setIfNotNull("collaborator_ids", req.getCollaboratorIds().stream().collect(joining(",")), form);
        }
        if (req.getWorkflowIds() != null && req.getWorkflowIds().size() > 0) {
            setIfNotNull("workflow_ids", req.getWorkflowIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminWorkflowsPermissionsLookupRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getWorkflowIds() != null && req.getWorkflowIds().size() > 0) {
            setIfNotNull("workflow_ids", req.getWorkflowIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("max_workflow_triggers", req.getMaxWorkflowTriggers(), form);
        return form;
    }

    public static FormBody.Builder toForm(AdminWorkflowsSearchRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        if (req.getCollaboratorIds() != null && req.getCollaboratorIds().size() > 0) {
            setIfNotNull("collaborator_ids", req.getCollaboratorIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("no_collaborators", req.getNoCollaborators(), form);
        setIfNotNull("num_trigger_ids", req.getNumTriggerIds(), form);
        setIfNotNull("query", req.getQuery(), form);
        setIfNotNull("sort", req.getSort(), form);
        setIfNotNull("sort_dir", req.getSortDir(), form);
        setIfNotNull("source", req.getSource(), form);
        setIfNotNull("is_sales_elevate", req.getIsSalesElevate(), form);
        setIfNotNull("trigger_type_id", req.getTriggerTypeId(), form);
        setIfNotNull("publish_status", req.getPublishStatus(), form);
        if (req.getStepFunctionIds() != null) {
            setIfNotNull("step_function_ids", req.getStepFunctionIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminWorkflowsUnpublishRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getWorkflowIds() != null && req.getWorkflowIds().size() > 0) {
            setIfNotNull("workflow_ids", req.getWorkflowIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminWorkflowsTriggersTypesPermissionsLookupRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getTriggerTypeIds() != null && req.getTriggerTypeIds().size() > 0) {
            setIfNotNull("trigger_type_ids", req.getTriggerTypeIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AdminWorkflowsTriggersTypesPermissionsSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("id", req.getId(), form);
        setIfNotNull("visibility", req.getVisibility(), form);
        if (req.getUserIds() != null && req.getUserIds().size() > 0) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        if (req.getTeamIds() != null && req.getTeamIds().size() > 0) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        if (req.getOrgIds() != null && req.getOrgIds().size() > 0) {
            setIfNotNull("org_ids", req.getOrgIds().stream().collect(joining(",")), form);
        }
        if (req.getPermissions() != null) {
            setIfNotNull("permissions", GSON.toJson(req.getPermissions()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AgentsConversationsArchiveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("summary_message_ts", req.getSummaryMessageTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(AgentsConversationsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("session_id", req.getSessionId(), form);
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("is_private", req.getIsPrivate(), form);
        setIfNotNull("origin_channel_id", req.getOriginChannelId(), form);
        setIfNotNull("origin_message_ts", req.getOriginMessageTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(AgentsConversationsGetCanvasRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("canvas_id", req.getCanvasId(), form);
        setIfNotNull("content_format", req.getContentFormat(), form);
        setIfNotNull("include_resolved", req.getIncludeResolved(), form);
        return form;
    }

    public static FormBody.Builder toForm(AgentsConversationsListViewsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AgentsConversationsRemoveViewRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("view_key", req.getViewKey(), form);
        setIfNotNull("view_id", req.getViewId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AgentsConversationsSetCanvasContentRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("canvas_id", req.getCanvasId(), form);
        setIfNotNull("content", req.getContent(), form);
        return form;
    }

    public static FormBody.Builder toForm(AgentsConversationsSetCommandsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        if (req.getCommands() != null) {
            form.add("commands", getJsonWithGsonAnonymInnerClassHandling(req.getCommands()));
        }
        return form;
    }

    public static FormBody.Builder toForm(AgentsConversationsSetPropertiesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("title", req.getTitle(), form);
        setIfNotNull("status", req.getStatus(), form);
        if (req.getCodeChannel() != null) {
            form.add("code_channel", GSON.toJson(req.getCodeChannel()));
        }
        if (req.getAgentResource() != null) {
            form.add("agent_resource", GSON.toJson(req.getAgentResource()));
        }
        return form;
    }

    public static FormBody.Builder toForm(AgentsConversationsSetViewRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("type", req.getType(), form);
        setIfNotNull("view_key", req.getViewKey(), form);
        setIfNotNull("content", req.getContent(), form);
        setIfNotNull("file_id", req.getFileId(), form);
        if (req.getBlocksAsString() != null) {
            form.add("blocks", req.getBlocksAsString());
        } else if (req.getBlocks() != null) {
            form.add("blocks", getJsonWithGsonAnonymInnerClassHandling(req.getBlocks()));
        }
        if (req.getBlocksAsString() != null && req.getBlocks() != null) {
            log.warn("Although you set both blocksAsString and blocks, only blocksAsString was used.");
        }
        setIfNotNull("canvas_id", req.getCanvasId(), form);
        setIfNotNull("list_id", req.getListId(), form);
        setIfNotNull("access_level", req.getAccessLevel(), form);
        setIfNotNull("agent_content_hash", req.getAgentContentHash(), form);
        setIfNotNull("pr_url", req.getPrUrl(), form);
        setIfNotNull("base_branch", req.getBaseBranch(), form);
        setIfNotNull("head_branch", req.getHeadBranch(), form);
        setIfNotNull("name", req.getName(), form);
        if (req.getCsp() != null) {
            form.add("csp", GSON.toJson(req.getCsp()));
        }
        return form;
    }


    public static FormBody.Builder toForm(AgentsSessionsRenameRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("title", req.getTitle(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(AgentsSessionsSetStatusRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("status", req.getStatus(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        setIfNotNull("title", req.getTitle(), form);
        setIfNotNull("initiator_user_id", req.getInitiatorUserId(), form);
        setIfNotNull("icon_emoji", req.getIconEmoji(), form);
        setIfNotNull("icon_url", req.getIconUrl(), form);
        setIfNotNull("username", req.getUsername(), form);
        return form;
    }

    public static FormBody.Builder toForm(ApiTestRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("foo", req.getFoo(), form);
        setIfNotNull("error", req.getError(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsConnectManagerRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsDisconnectManagerRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsManagedInstallRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        if (req.getTeamIds() != null) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("exclude_future_workspaces", req.getExcludeFutureWorkspaces(), form);
        if (req.getBotScopes() != null) {
            setIfNotNull("bot_scopes", req.getBotScopes().stream().collect(joining(",")), form);
        }
        if (req.getUserScopes() != null) {
            setIfNotNull("user_scopes", req.getUserScopes().stream().collect(joining(",")), form);
        }
        setIfNotNull("request_approval", req.getRequestApproval(), form);
        setIfNotNull("approval_request_reason", req.getApprovalRequestReason(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsUninstallRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("client_id", req.getClientId(), form);
        setIfNotNull("client_secret", req.getClientSecret(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsAuthExternalDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("provider_key", req.getProviderKey(), form);
        setIfNotNull("external_token_id", req.getExternalTokenId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsAuthExternalGetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("external_token_id", req.getExternalTokenId(), form);
        setIfNotNull("force_refresh", req.getForceRefresh(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsCollaboratorsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("user_id", req.getUserId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsCollaboratorsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsCollaboratorsRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("user_id", req.getUserId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsConnectionsOpenRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(AppsUserConnectionBulkUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getConnectedUserIds() != null) {
            setIfNotNull("connected_user_ids", getJsonWithGsonAnonymInnerClassHandling(req.getConnectedUserIds()), form);
        }
        if (req.getDisconnectedUserIds() != null) {
            setIfNotNull("disconnected_user_ids", getJsonWithGsonAnonymInnerClassHandling(req.getDisconnectedUserIds()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AppsUserConnectionRequestAuthRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        setIfNotNull("user_id", req.getUserId(), form);
        if (req.getPrimaryProviderAsString() != null) {
            setIfNotNull("primary_provider", req.getPrimaryProviderAsString(), form);
        } else if (req.getPrimaryProvider() != null) {
            setIfNotNull("primary_provider", GSON.toJson(req.getPrimaryProvider()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AppsUserConnectionUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user_id", req.getUserId(), form);
        setIfNotNull("status", req.getStatus(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsEventAuthorizationsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("event_context", req.getEventContext(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static MultipartBody.Builder toMultipartBody(AppsIconSetRequest req) {
        MultipartBody.Builder form = new MultipartBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        if (req.getFileData() != null) {
            RequestBody file = RequestBody.create(req.getFileData(), MultipartBody.FORM);
            form.addFormDataPart("file", "file", file);
        } else if (req.getFile() != null) {
            RequestBody file = RequestBody.create(req.getFile(), MultipartBody.FORM);
            form.addFormDataPart("file", "file", file);
        }
        setIfNotNull("url", req.getUrl(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsManagedPermissionsSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("permissions", req.getPermissions(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        if (req.getUsergroupIds() != null) {
            setIfNotNull("usergroup_ids", req.getUsergroupIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AppsManagedTeamAccessRevokeRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        if (req.getTeamIds() != null) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        setIfNotNull("exclude_future_workspaces", req.getExcludeFutureWorkspaces(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsManifestCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getManifestAsString() != null) {
            setIfNotNull("manifest", req.getManifestAsString(), form);
        } else if (req.getManifest() != null) {
            setIfNotNull("manifest", GSON.toJson(req.getManifest()), form);
        }
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsManifestDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsManifestUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getManifestAsString() != null) {
            setIfNotNull("manifest", req.getManifestAsString(), form);
        } else if (req.getManifest() != null) {
            setIfNotNull("manifest", GSON.toJson(req.getManifest()), form);
        }
        setIfNotNull("app_id", req.getAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsManifestExportRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsManifestValidateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getManifestAsString() != null) {
            setIfNotNull("manifest", req.getManifestAsString(), form);
        } else if (req.getManifest() != null) {
            setIfNotNull("manifest", GSON.toJson(req.getManifest()), form);
        }
        setIfNotNull("app_id", req.getAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsPermissionsRequestRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        if (req.getScopes() != null) {
            setIfNotNull("scopes", req.getScopes().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(AppsPermissionsInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(AppsPermissionsResourcesListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsPermissionsScopesListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(AppsPermissionsUsersListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(AppsPermissionsUsersRequestRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        if (req.getScopes() != null) {
            setIfNotNull("scopes", req.getScopes().stream().collect(joining(",")), form);
        }
        setIfNotNull("user", req.getUser(), form);
        return form;
    }

    public static FormBody.Builder toForm(AssistantSearchContextRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("query", req.getQuery(), form);
        setIfNotNull("action_token", req.getActionToken(), form);
        if (req.getChannelTypes() != null) {
            setIfNotNull("channel_types", req.getChannelTypes().stream().collect(joining(",")), form);
        }
        if (req.getContentTypes() != null) {
            setIfNotNull("content_types", req.getContentTypes().stream().collect(joining(",")), form);
        }
        setIfNotNull("include_bots", req.getIncludeBots(), form);
        setIfNotNull("include_deleted_users", req.getIncludeDeletedUsers(), form);
        setIfNotNull("before", req.getBefore(), form);
        setIfNotNull("after", req.getAfter(), form);
        setIfNotNull("include_context_messages", req.getIncludeContextMessages(), form);
        setIfNotNull("context_channel_id", req.getContextChannelId(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("sort", req.getSort(), form);
        setIfNotNull("sort_dir", req.getSortDir(), form);
        setIfNotNull("include_message_blocks", req.getIncludeMessageBlocks(), form);
        setIfNotNull("highlight", req.getHighlight(), form);
        if (req.getTermClauses() != null) {
            setIfNotNull("term_clauses", GSON.toJson(req.getTermClauses()), form);
        }
        setIfNotNull("modifiers", req.getModifiers(), form);
        setIfNotNull("include_archived_channels", req.getIncludeArchivedChannels(), form);
        setIfNotNull("disable_semantic_search", req.getDisableSemanticSearch(), form);
        return form;
    }

    public static FormBody.Builder toForm(AssistantSearchInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(AssistantThreadsSetStatusRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        setIfNotNull("status", req.getStatus(), form);
        if (req.getLoadingMessages() != null) {
            setIfNotNull("loading_messages", req.getLoadingMessages().stream().collect(joining(",")), form);
        }
        setIfNotNull("icon_emoji", req.getIconEmoji(), form);
        setIfNotNull("icon_url", req.getIconUrl(), form);
        setIfNotNull("username", req.getUsername(), form);
        return form;
    }

    public static FormBody.Builder toForm(AssistantThreadsSetSuggestedPromptsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        setIfNotNull("title", req.getTitle(), form);
        setIfNotNull("prompts", GSON.toJson(req.getPrompts()), form);
        return form;
    }

    public static FormBody.Builder toForm(AssistantThreadsSetTitleRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        setIfNotNull("title", req.getTitle(), form);
        return form;
    }

    public static FormBody.Builder toForm(AuthRevokeRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("test", req.isTest(), form);
        return form;
    }

    public static FormBody.Builder toForm(AuthTestRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(AuthTeamsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("include_icon", req.getIncludeIcon(), form);
        return form;
    }

    public static FormBody.Builder toForm(BlocksValidateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getBlocksAsString() != null) {
            form.add("blocks", req.getBlocksAsString());
        } else if (req.getBlocks() != null) {
            form.add("blocks", getJsonWithGsonAnonymInnerClassHandling(req.getBlocks()));
        }
        if (req.getBlocksAsString() != null && req.getBlocks() != null) {
            log.warn("Although you set both blocksAsString and blocks, only blocksAsString was used.");
        }
        if (req.getMessageAsString() != null) {
            form.add("message", req.getMessageAsString());
        } else if (req.getMessage() != null) {
            form.add("message", GSON.toJson(req.getMessage()));
        }
        if (req.getMessageAsString() != null && req.getMessage() != null) {
            log.warn("Although you set both messageAsString and message, only messageAsString was used.");
        }
        if (req.getViewAsString() != null) {
            form.add("view", req.getViewAsString());
        } else if (req.getView() != null) {
            form.add("view", GSON.toJson(req.getView()));
        }
        if (req.getViewAsString() != null && req.getView() != null) {
            log.warn("Although you set both viewAsString and view, only viewAsString was used.");
        }
        return form;
    }

    public static FormBody.Builder toForm(BookmarksAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("title", req.getTitle(), form);
        setIfNotNull("type", req.getType(), form);
        setIfNotNull("emoji", req.getEmoji(), form);
        setIfNotNull("entity_id", req.getEntityId(), form);
        setIfNotNull("link", req.getLink(), form);
        setIfNotNull("parent_id", req.getParentId(), form);
        return form;
    }

    public static FormBody.Builder toForm(BookmarksEditRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("bookmark_id", req.getBookmarkId(), form);
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("emoji", req.getEmoji(), form);
        setIfNotNull("link", req.getLink(), form);
        setIfNotNull("title", req.getTitle(), form);
        return form;
    }

    public static FormBody.Builder toForm(BookmarksListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("include_folders", req.getIncludeFolders(), form);
        return form;
    }

    public static FormBody.Builder toForm(BookmarksRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("bookmark_id", req.getBookmarkId(), form);
        setIfNotNull("channel_id", req.getChannelId(), form);
        return form;
    }

    public static FormBody.Builder toForm(BotsInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("bot", req.getBot(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(CanvasesCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("title", req.getTitle(), form);
        if (req.getDocumentContent() != null) {
            setIfNotNull("document_content", GSON.toJson(req.getDocumentContent()), form);
        } else if (req.getMarkdown() != null) {
            CanvasDocumentContent documentContent = CanvasDocumentContent.builder()
                    .type("markdown")
                    .markdown(req.getMarkdown())
                    .build();
            setIfNotNull("document_content", GSON.toJson(documentContent), form);
        }
        setIfNotNull("channel_id", req.getChannelId(), form);
        return form;
    }

    public static FormBody.Builder toForm(CanvasesEditRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("canvas_id", req.getCanvasId(), form);
        if (req.getChanges() != null) {
            setIfNotNull("changes", getJsonWithGsonAnonymInnerClassHandling(req.getChanges()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(CanvasesDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("canvas_id", req.getCanvasId(), form);
        return form;
    }

    public static FormBody.Builder toForm(CanvasesGetContentRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("canvas_id", req.getCanvasId(), form);
        setIfNotNull("content_type", req.getContentType(), form);
        return form;
    }

    public static FormBody.Builder toForm(CanvasesAccessSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("canvas_id", req.getCanvasId(), form);
        setIfNotNull("access_level", req.getAccessLevel(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", getJsonWithGsonAnonymInnerClassHandling(req.getUserIds()), form);
        }
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", getJsonWithGsonAnonymInnerClassHandling(req.getChannelIds()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(CanvasesAccessDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("canvas_id", req.getCanvasId(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", getJsonWithGsonAnonymInnerClassHandling(req.getUserIds()), form);
        }
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", getJsonWithGsonAnonymInnerClassHandling(req.getChannelIds()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(CanvasesSectionsLookupRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("canvas_id", req.getCanvasId(), form);
        if (req.getCriteria() != null) {
            setIfNotNull("criteria", GSON.toJson(req.getCriteria()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(CallsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("external_unique_id", req.getExternalUniqueId(), form);
        setIfNotNull("join_url", req.getJoinUrl(), form);
        setIfNotNull("created_by", req.getCreatedBy(), form);
        setIfNotNull("date_start", req.getDateStart(), form);
        setIfNotNull("desktop_app_join_url", req.getDesktopAppJoinUrl(), form);
        setIfNotNull("external_display_id", req.getExternalDisplayId(), form);
        setIfNotNull("title", req.getTitle(), form);
        if (req.getUsers() != null && req.getUsers().size() > 0) {
            String usersJson = getJsonWithGsonAnonymInnerClassHandling(req.getUsers());
            setIfNotNull("users", usersJson, form);
        }
        return form;
    }

    public static FormBody.Builder toForm(CallsEndRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("id", req.getId(), form);
        setIfNotNull("duration", req.getDuration(), form);
        return form;
    }

    public static FormBody.Builder toForm(CallsInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("id", req.getId(), form);
        return form;
    }

    public static FormBody.Builder toForm(CallsUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("id", req.getId(), form);
        setIfNotNull("desktop_app_join_url", req.getDesktopAppJoinUrl(), form);
        setIfNotNull("join_url", req.getJoinUrl(), form);
        setIfNotNull("title", req.getTitle(), form);
        return form;
    }

    public static FormBody.Builder toForm(CallsParticipantsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("id", req.getId(), form);
        if (req.getUsers() != null && req.getUsers().size() > 0) {
            String usersJson = getJsonWithGsonAnonymInnerClassHandling(req.getUsers());
            setIfNotNull("users", usersJson, form);
        }
        return form;
    }

    public static FormBody.Builder toForm(CallsParticipantsRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("id", req.getId(), form);
        if (req.getUsers() != null && req.getUsers().size() > 0) {
            String usersJson = getJsonWithGsonAnonymInnerClassHandling(req.getUsers());
            setIfNotNull("users", usersJson, form);
        }
        return form;
    }

    public static FormBody.Builder toForm(ChannelsArchiveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("validate", req.isValidate(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsHistoryRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("latest", req.getLatest(), form);
        setIfNotNull("oldest", req.getOldest(), form);
        setIfNotNull("inclusive", req.isInclusive(), form);
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("unreads", req.isUnreads(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsRepliesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("include_locale", req.isIncludeLocale(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("exclude_members", req.isExcludeMembers(), form);
        setIfNotNull("exclude_archived", req.isExcludeArchived(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsInviteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("user", req.getUser(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsJoinRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("validate", req.isValidate(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsKickRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("user", req.getUser(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsLeaveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsMarkRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("ts", req.getTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsRenameRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("validate", req.isValidate(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsSetPurposeRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("purpose", req.getPurpose(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsSetTopicRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("topic", req.getTopic(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChannelsUnarchiveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatAppendStreamRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("ts", req.getTs(), form);
        setIfNotNull("markdown_text", req.getMarkdownText(), form);
        if (req.getChunks() != null) {
            form.add("chunks", getJsonWithGsonAnonymInnerClassHandling(req.getChunks()));
        }
        return form;
    }

    public static FormBody.Builder toForm(ChatDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("ts", req.getTs(), form);
        setIfNotNull("as_user", req.isAsUser(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatDeleteScheduledMessageRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("scheduled_message_id", req.getScheduledMessageId(), form);
        setIfNotNull("as_user", req.isAsUser(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatGetPermalinkRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("message_ts", req.getMessageTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatMeMessageRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        // We don't use #setTextAndWarnIfMissing for this because text here is required
        setIfNotNull("text", req.getText(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatScheduleMessageRequest req) {
        warnIfEitherTextOrAttachmentFallbackIsMissing(
                "chat.scheduleMessage",
                req.getText(),
                req.getMarkdownText(),
                req.getAttachments(),
                req.getAttachmentsAsString());
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("post_at", req.getPostAt(), form);
        setIfNotNull("text", req.getText(), form);
        setIfNotNull("as_user", req.isAsUser(), form);

        if (req.getMetadataAsString() != null) {
            form.add("metadata", req.getMetadataAsString());
        } else if (req.getMetadata() != null) {
            String json = GSON.toJson(req.getMetadata());
            form.add("metadata", json);
        }
        if (req.getBlocksAsString() != null) {
            form.add("blocks", req.getBlocksAsString());
        } else if (req.getBlocks() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getBlocks());
            form.add("blocks", json);
        }
        if (req.getBlocksAsString() != null && req.getBlocks() != null) {
            log.warn("Although you set both blocksAsString and blocks, only blocksAsString was used.");
        }

        if (req.getAttachmentsAsString() != null) {
            form.add("attachments", req.getAttachmentsAsString());
        } else if (req.getAttachments() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getAttachments());
            form.add("attachments", json);
        }
        setIfNotNull("link_names", req.isLinkNames(), form);
        setIfNotNull("markdown_text", req.getMarkdownText(), form);
        setIfNotNull("parse", req.getParse(), form);
        setIfNotNull("reply_broadcast", req.isReplyBroadcast(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        setIfNotNull("unfurl_links", req.isUnfurlLinks(), form);
        setIfNotNull("unfurl_media", req.isUnfurlMedia(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatScheduledMessagesListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("latest", req.getLatest(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("oldest", req.getOldest(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatPostEphemeralRequest req) {
        warnIfEitherTextOrAttachmentFallbackIsMissing(
                "chat.postEphemeral",
                req.getText(),
                req.getMarkdownText(),
                req.getAttachments(),
                req.getAttachmentsAsString());
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("text", req.getText(), form);
        setIfNotNull("user", req.getUser(), form);
        setIfNotNull("as_user", req.isAsUser(), form);

        if (req.getBlocksAsString() != null) {
            form.add("blocks", req.getBlocksAsString());
        } else if (req.getBlocks() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getBlocks());
            form.add("blocks", json);
        }
        if (req.getBlocksAsString() != null && req.getBlocks() != null) {
            log.warn("Although you set both blocksAsString and blocks, only blocksAsString was used.");
        }

        if (req.getAttachmentsAsString() != null) {
            form.add("attachments", req.getAttachmentsAsString());
        } else if (req.getAttachments() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getAttachments());
            form.add("attachments", json);
        }
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        setIfNotNull("icon_emoji", req.getIconEmoji(), form);
        setIfNotNull("icon_url", req.getIconUrl(), form);
        setIfNotNull("username", req.getUsername(), form);
        setIfNotNull("link_names", req.isLinkNames(), form);
        setIfNotNull("markdown_text", req.getMarkdownText(), form);
        setIfNotNull("parse", req.getParse(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatPostMessageRequest req) {
        warnIfEitherTextOrAttachmentFallbackIsMissing(
                "chat.postMessage",
                req.getText(),
                req.getMarkdownText(),
                req.getAttachments(),
                req.getAttachmentsAsString());
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        setIfNotNull("text", req.getText(), form);
        setIfNotNull("parse", req.getParse(), form);
        setIfNotNull("link_names", req.isLinkNames(), form);
        setIfNotNull("markdown_text", req.getMarkdownText(), form);
        setIfNotNull("mrkdwn", req.isMrkdwn(), form);

        if (req.getMetadataAsString() != null) {
            form.add("metadata", req.getMetadataAsString());
        } else if (req.getMetadata() != null) {
            String json = GSON.toJson(req.getMetadata());
            form.add("metadata", json);
        } else if (req.getEventAndEntityMetadataAsString() != null) {
            form.add("metadata", req.getEventAndEntityMetadataAsString());
        } else if (req.getEventAndEntityMetadata() != null) {
            Message.EventAndEntityMetadata metadata = req.getEventAndEntityMetadata();
            if (metadata.getEntities() == null) {
                String json = GSON.toJson(metadata);
                form.add("metadata", json);
            } else {
                EntityMetadata[] entities = metadata.getEntities();
                entities = setEntityMetadataFieldsPropertyForEntities(metadata.getEntities());
                metadata.setEntities(entities);
                String json = GSON.toJson(metadata);
                form.add("metadata", json);
            }
        }

        // Output warnings related to the metadata property
        Boolean eventMetadataSet = req.getMetadata() != null || req.getMetadataAsString() != null;
        Boolean eventEntityMetadataSet = req.getEventAndEntityMetadata() != null
                || req.getEventAndEntityMetadataAsString() != null;
        if (eventMetadataSet && eventEntityMetadataSet) {
            log.warn("When both Metadata and EventAndEntityMetadata properties are set, only Metadata will be used.");
        }
        if (req.getMetadata() != null && req.getMetadataAsString() != null) {
            log.warn("When both metadata and metadataAsString are set, only metadataAsString will be used.");
        }
        if (req.getEventAndEntityMetadata() != null && req.getEventAndEntityMetadataAsString() != null) {
            log.warn(
                    "When both eventAndEntityMetadata and eventAndEntityMetadataAsString are set, only eventAndEntityMetadataAsString will be used.");
        }

        if (req.getBlocksAsString() != null) {
            form.add("blocks", req.getBlocksAsString());
        } else if (req.getBlocks() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getBlocks());
            form.add("blocks", json);
        }
        if (req.getBlocksAsString() != null && req.getBlocks() != null) {
            log.warn("Although you set both blocksAsString and blocks, only blocksAsString was used.");
        }

        if (req.getAttachmentsAsString() != null) {
            form.add("attachments", req.getAttachmentsAsString());
        } else if (req.getAttachments() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getAttachments());
            form.add("attachments", json);
        }
        setIfNotNull("unfurl_links", req.isUnfurlLinks(), form);
        setIfNotNull("unfurl_media", req.isUnfurlMedia(), form);
        setIfNotNull("unfurl_app_links", req.getUnfurlAppLinks(), form);
        setIfNotNull("username", req.getUsername(), form);
        setIfNotNull("as_user", req.isAsUser(), form);
        setIfNotNull("icon_url", req.getIconUrl(), form);
        setIfNotNull("icon_emoji", req.getIconEmoji(), form);
        setIfNotNull("reply_broadcast", req.isReplyBroadcast(), form);
        setIfNotNull("current_draft_last_updated_ts", req.getCurrentDraftLastUpdatedTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatStartStreamRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        setIfNotNull("markdown_text", req.getMarkdownText(), form);
        if (req.getChunks() != null) {
            form.add("chunks", getJsonWithGsonAnonymInnerClassHandling(req.getChunks()));
        }
        setIfNotNull("recipient_user_id", req.getRecipientUserId(), form);
        setIfNotNull("recipient_team_id", req.getRecipientTeamId(), form);
        setIfNotNull("task_display_mode", req.getTaskDisplayMode(), form);
        setIfNotNull("icon_emoji", req.getIconEmoji(), form);
        setIfNotNull("icon_url", req.getIconUrl(), form);
        setIfNotNull("username", req.getUsername(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatStopStreamRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("ts", req.getTs(), form);
        setIfNotNull("markdown_text", req.getMarkdownText(), form);
        if (req.getChunks() != null) {
            form.add("chunks", getJsonWithGsonAnonymInnerClassHandling(req.getChunks()));
        }

        if (req.getMetadataAsString() != null) {
            form.add("metadata", req.getMetadataAsString());
        } else if (req.getMetadata() != null) {
            String json = GSON.toJson(req.getMetadata());
            form.add("metadata", json);
        }
        if (req.getBlocksAsString() != null) {
            form.add("blocks", req.getBlocksAsString());
        } else if (req.getBlocks() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getBlocks());
            form.add("blocks", json);
        }
        if (req.getBlocksAsString() != null && req.getBlocks() != null) {
            log.warn("Although you set both blocksAsString and blocks, only blocksAsString was used.");
        }
        setIfNotNull("session_status", req.getSessionStatus(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatUpdateRequest req) {
        warnIfEitherTextOrAttachmentFallbackIsMissing(
                "chat.update",
                req.getText(),
                req.getMarkdownText(),
                req.getAttachments(),
                req.getAttachmentsAsString());
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("ts", req.getTs(), form);
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("markdown_text", req.getMarkdownText(), form);
        setIfNotNull("text", req.getText(), form);
        setIfNotNull("parse", req.getParse(), form);
        setIfNotNull("link_names", req.isLinkNames(), form);
        if (req.getFileIds() != null) {
            setIfNotNull("file_ids", req.getFileIds().stream().collect(joining(",")), form);
        }

        if (req.getMetadataAsString() != null) {
            form.add("metadata", req.getMetadataAsString());
        } else if (req.getMetadata() != null) {
            String json = GSON.toJson(req.getMetadata());
            form.add("metadata", json);
        }
        if (req.getBlocksAsString() != null) {
            form.add("blocks", req.getBlocksAsString());
        } else if (req.getBlocks() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getBlocks());
            form.add("blocks", json);
        }
        if (req.getBlocksAsString() != null && req.getBlocks() != null) {
            log.warn("Although you set both blocksAsString and blocks, only blocksAsString was used.");
        }

        if (req.getAttachmentsAsString() != null) {
            form.add("attachments", req.getAttachmentsAsString());
        } else if (req.getAttachments() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getAttachments());
            form.add("attachments", json);
        }
        setIfNotNull("as_user", req.isAsUser(), form);
        setIfNotNull("reply_broadcast", req.isReplyBroadcast(), form);
        return form;
    }

    public static FormBody.Builder toForm(ChatUnfurlRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("ts", req.getTs(), form);
        setIfNotNull("channel", req.getChannel(), form);

        if (req.getRawUnfurls() != null) {
            setIfNotNull("unfurls", req.getRawUnfurls(), form);
        } else if (req.getUnfurls() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getUnfurls());
            setIfNotNull("unfurls", json, form);
        }
        if (req.getRawUnfurls() != null && req.getUnfurls() != null) {
            log.warn("When both unfurls and rawUnfurls are set, only rawUnfurls will be used.");
        }

        if (req.getRawMetadata() != null) {
            setIfNotNull("metadata", req.getRawMetadata(), form);
        } else if (req.getMetadata() != null) {
            ChatUnfurlRequest.UnfurlMetadata metadata = req.getMetadata();

            EntityMetadata[] entities = setEntityMetadataFieldsPropertyForEntities(metadata.getEntities());
            metadata.setEntities(entities);

            String json = GSON.toJson(metadata, ChatUnfurlRequest.UnfurlMetadata.class);
            setIfNotNull("metadata", json, form);
        }
        if (req.getRawMetadata() != null && req.getMetadata() != null) {
            log.warn("When both metadata and rawMetadata are set, only rawMetadata will be used.");
        }

        setIfNotNull("user_auth_required", req.isUserAuthRequired(), form);
        setIfNotNull("user_auth_message", req.getUserAuthMessage(), form);
        if (req.getRawUserAuthBlocks() != null) {
            setIfNotNull("user_auth_blocks", req.getRawUserAuthBlocks(), form);
        } else if (req.getUserAuthBlocks() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getUserAuthBlocks());
            setIfNotNull("user_auth_blocks", json, form);
        }
        setIfNotNull("user_auth_url", req.getUserAuthUrl(), form);
        setIfNotNull("unfurl_id", req.getUnfurlId(), form);
        setIfNotNull("source", req.getSource(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsArchiveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsCloseRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("is_private", req.isPrivate(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsHistoryRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("latest", req.getLatest(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("oldest", req.getOldest(), form);
        setIfNotNull("inclusive", req.isInclusive(), form);
        setIfNotNull("include_all_metadata", req.isIncludeAllMetadata(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("include_locale", req.isIncludeLocale(), form);
        setIfNotNull("include_num_members", req.isIncludeNumMembers(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsInviteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("force", req.getForce(), form);
        if (req.getUsers() != null) {
            setIfNotNull("users", req.getUsers().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(ConversationsJoinRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsKickRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("user", req.getUser(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsLeaveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("exclude_archived", req.isExcludeArchived(), form);
        setIfNotNull("limit", req.getLimit(), form);

        if (req.getTypes() != null) {
            List<String> typeValues = new ArrayList<>();
            for (ConversationType type : req.getTypes()) {
                typeValues.add(type.value());
            }
            setIfNotNull("types", typeValues.stream().collect(joining(",")), form);
        }
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsMarkRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("ts", req.getTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsMembersRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsOpenRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("return_im", req.isReturnIm(), form);
        if (req.getUsers() != null) {
            setIfNotNull("users", req.getUsers().stream().collect(joining(",")), form);
        }
        setIfNotNull("prevent_creation", req.getPreventCreation(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsRenameRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("name", req.getName(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsRepliesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("inclusive", req.isInclusive(), form);
        setIfNotNull("ts", req.getTs(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("oldest", req.getOldest(), form);
        setIfNotNull("latest", req.getLatest(), form);
        setIfNotNull("include_all_metadata", req.isIncludeAllMetadata(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsSetPurposeRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("purpose", req.getPurpose(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsSetTopicRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("topic", req.getTopic(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsUnarchiveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsExternalInvitePermissionsSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("action", req.getAction(), form);
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("target_team", req.getTargetTeam(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsInviteSharedRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        if (req.getEmails() != null) {
            setIfNotNull("emails", req.getEmails().stream().collect(joining(",")), form);
        }
        setIfNotNull("external_limited", req.getExternalLimited(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(ConversationsAcceptSharedInviteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_name", req.getChannelName(), form);
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("free_trial_accepted", req.getFreeTrialAccepted() != null ? req.getFreeTrialAccepted() : req.getFreeTrialAccept(), form);
        setIfNotNull("invite_id", req.getInviteId(), form);
        setIfNotNull("is_private", req.getIsPrivate(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsApproveSharedInviteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("invite_id", req.getInviteId(), form);
        setIfNotNull("target_team", req.getTargetTeam(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsDeclineSharedInviteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("invite_id", req.getInviteId(), form);
        setIfNotNull("target_team", req.getTargetTeam(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsListConnectInvitesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsRequestSharedInviteApproveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("invite_id", req.getInviteId(), form);
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("is_external_limited", req.getIsExternalLimited(), form);
        if (req.getMessage() != null) {
            setIfNotNull("message", GSON.toJson(req.getMessage()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(ConversationsRequestSharedInviteDenyRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("invite_id", req.getInviteId(), form);
        setIfNotNull("message", req.getMessage(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsRequestSharedInviteListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("include_approved", req.getIncludeApproved(), form);
        setIfNotNull("include_denied", req.getIncludeDenied(), form);
        setIfNotNull("include_expired", req.getIncludeExpired(), form);
        if (req.getInviteIds() != null) {
            setIfNotNull("invite_ids", String.join(",", req.getInviteIds()), form);
        }
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("user_id", req.getUserId(), form);
        return form;
    }

    public static FormBody.Builder toForm(ConversationsCanvasesCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("title", req.getTitle(), form);
        if (req.getDocumentContent() != null) {
            setIfNotNull("document_content", GSON.toJson(req.getDocumentContent()), form);
        } else if (req.getMarkdown() != null) {
            CanvasDocumentContent documentContent = CanvasDocumentContent.builder()
                    .type("markdown")
                    .markdown(req.getMarkdown())
                    .build();
            setIfNotNull("document_content", GSON.toJson(documentContent), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(DialogOpenRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        if (req.getDialogAsString() != null) {
            setIfNotNull("dialog", req.getDialogAsString(), form);
        } else if (req.getDialog() != null) {
            String json = GSON.toJson(req.getDialog());
            setIfNotNull("dialog", json, form);
        }
        return form;
    }

    public static FormBody.Builder toForm(DndEndDndRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(DndEndSnoozeRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(DndInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user", req.getUser(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(DndSetSnoozeRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("num_minutes", req.getNumMinutes(), form);
        return form;
    }

    public static FormBody.Builder toForm(DndTeamInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getUsers() != null) {
            setIfNotNull("users", req.getUsers().stream().collect(joining(",")), form);
        }
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(EmojiListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("include_categories", req.getIncludeCategories(), form);
        return form;
    }

    public static FormBody.Builder toForm(EntityAcknowledgeCommentActionRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        if (req.getComment() != null) {
            setIfNotNull("comment", GSON.toJson(req.getComment()), form);
        }
        setIfNotNull("error", req.getError(), form);
        return form;
    }

    public static FormBody.Builder toForm(EntityPresentCommentsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getComments() != null) {
            setIfNotNull("comments", getJsonWithGsonAnonymInnerClassHandling(req.getComments()), form);
        }
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("can_post_comment", req.getCanPostComment(), form);
        setIfNotNull("delete_action_id", req.getDeleteActionId(), form);
        setIfNotNull("user_auth_required", req.getUserAuthRequired(), form);
        setIfNotNull("user_auth_url", req.getUserAuthUrl(), form);
        if (req.getError() != null) {
            setIfNotNull("error", GSON.toJson(req.getError()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(EntityPresentDetailsRequest req) {
        FormBody.Builder form = new FormBody.Builder();

        setIfNotNull("trigger_id", req.getTriggerId(), form);

        if (req.getRawMetadata() != null) {
            setIfNotNull("metadata", req.getRawMetadata(), form);
        } else if (req.getMetadata() != null) {
            EntityMetadata metadata = req.getMetadata();
            metadata = setEntityMetadataFieldsPropertyForEntity(metadata);
            String json = GSON.toJson(metadata, EntityMetadata.class);
            setIfNotNull("metadata", json, form);
        }

        setIfNotNull("user_auth_required", req.isUserAuthRequired(), form);

        setIfNotNull("user_auth_url", req.getUserAuthUrl(), form);

        if (req.getError() != null) {
            setIfNotNull("error", GSON.toJson(req.getError()), form);
        }

        return form;
    }

    public static FormBody.Builder toForm(FilesDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("file", req.getFile(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("page", req.getPage(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user", req.getUser(), form);
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("ts_from", req.getTsFrom(), form);
        setIfNotNull("ts_to", req.getTsTo(), form);
        if (req.getTypes() != null) {
            setIfNotNull("types", req.getTypes().stream().collect(joining(",")), form);
        }
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("page", req.getPage(), form);
        setIfNotNull("show_files_hidden_by_limit", req.isShowFilesHiddenByLimit(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesRevokePublicURLRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("file", req.getFile(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesSharedPublicURLRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("file", req.getFile(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesUploadRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("content", req.getContent(), form);
        setIfNotNull("filetype", req.getFiletype(), form);
        setIfNotNull("filename", req.getFilename(), form);
        setIfNotNull("title", req.getTitle(), form);
        setIfNotNull("initial_comment", req.getInitialComment(), form);
        if (req.getChannels() != null) {
            setIfNotNull("channels", req.getChannels().stream().collect(joining(",")), form);
        }
        if (req.getThreadTs() != null) {
            setIfNotNull("thread_ts", req.getThreadTs(), form);
        }
        return form;
    }

    public static MultipartBody.Builder toMultipartBody(FilesUploadRequest req) {
        MultipartBody.Builder form = new MultipartBody.Builder();

        if (req.getFileData() != null) {
            if (req.getFilename() == null) {
                req.setFilename("uploaded_file"); // filename is required for multipart/form-data
            }
            RequestBody file = RequestBody.create(req.getFileData(), MultipartBody.FORM);
            form.addFormDataPart("file", req.getFilename(), file);
        } else if (req.getFile() != null) {
            RequestBody file = RequestBody.create(req.getFile(), MultipartBody.FORM);
            form.addFormDataPart("file", req.getFilename(), file);
        }

        setIfNotNull("filetype", req.getFiletype(), form);
        setIfNotNull("filename", req.getFilename(), form);
        setIfNotNull("title", req.getTitle(), form);
        setIfNotNull("initial_comment", req.getInitialComment(), form);
        if (req.getChannels() != null) {
            setIfNotNull("channels", req.getChannels().stream().collect(joining(",")), form);
        }
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesGetUploadURLExternalRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("filename", req.getFilename(), form);
        setIfNotNull("length", req.getLength(), form);
        setIfNotNull("alt_txt", req.getAltTxt(), form);
        setIfNotNull("snippet_type", req.getSnippetType(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesCompleteUploadExternalRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getFiles() != null) {
            setIfNotNull("files", GSON.toJson(req.getFiles()), form);
        }
        if (req.getChannels() != null) {
            setIfNotNull("channels", req.getChannels().stream().collect(joining(",")), form);
        } else {
            setIfNotNull("channel_id", req.getChannelId(), form);
        }
        setIfNotNull("initial_comment", req.getInitialComment(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        if (req.getBlocksAsString() != null) {
            form.add("blocks", req.getBlocksAsString());
        } else if (req.getBlocks() != null) {
            form.add("blocks", getJsonWithGsonAnonymInnerClassHandling(req.getBlocks()));
        }
        if (req.getBlocksAsString() != null && req.getBlocks() != null) {
            log.warn("Although you set both blocksAsString and blocks, only blocksAsString was used.");
        }
        setIfNotNull("username", req.getUsername(), form);
        setIfNotNull("icon_url", req.getIconUrl(), form);
        setIfNotNull("icon_emoji", req.getIconEmoji(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesCommentsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("comment", req.getComment(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesCommentsDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("id", req.getId(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesCommentsEditRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("comment", req.getComment(), form);
        setIfNotNull("id", req.getId(), form);
        return form;
    }

    public static MultipartBody.Builder toMultipartBody(FilesRemoteAddRequest req) {
        MultipartBody.Builder form = new MultipartBody.Builder();
        setIfNotNull("external_id", req.getExternalId(), form);
        setIfNotNull("external_url", req.getExternalUrl(), form);
        setIfNotNull("title", req.getTitle(), form);
        setIfNotNull("filetype", req.getFiletype(), form);
        if (req.getIndexableFileContents() != null) {
            RequestBody indexableFileContents = RequestBody.create(
                    req.getFiletype() != null ? MediaType.parse(req.getFiletype()) : null,
                    req.getIndexableFileContents());
            form.addFormDataPart("indexable_file_contents", req.getTitle(), indexableFileContents);
        }
        if (req.getPreviewImage() != null) {
            RequestBody previewImage = RequestBody.create(
                    req.getFiletype() != null ? MediaType.parse(req.getFiletype()) : null, req.getPreviewImage());
            form.addFormDataPart("preview_image", req.getTitle(), previewImage);
        }
        return form;
    }

    public static FormBody.Builder toForm(FilesRemoteInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("external_id", req.getExternalId(), form);
        setIfNotNull("file", req.getFile(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesRemoteListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("ts_from", req.getTsFrom(), form);
        setIfNotNull("ts_to", req.getTsTo(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesRemoteRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("external_id", req.getExternalId(), form);
        setIfNotNull("file", req.getFile(), form);
        return form;
    }

    public static FormBody.Builder toForm(FilesRemoteShareRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("external_id", req.getExternalId(), form);
        setIfNotNull("file", req.getFile(), form);
        if (req.getChannels() != null) {
            setIfNotNull("channels", req.getChannels().stream().collect(joining(",")), form);
        } else {
            throw new IllegalArgumentException("channels parameter is required for files.remote.share API");
        }
        return form;
    }

    public static MultipartBody.Builder toMultipartBody(FilesRemoteUpdateRequest req) {
        MultipartBody.Builder form = new MultipartBody.Builder();
        setIfNotNull("external_id", req.getExternalId(), form);
        setIfNotNull("external_url", req.getExternalUrl(), form);
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("title", req.getTitle(), form);
        setIfNotNull("filetype", req.getFiletype(), form);
        if (req.getIndexableFileContents() != null) {
            RequestBody indexableFileContents = RequestBody.create(
                    req.getFiletype() != null ? MediaType.parse(req.getFiletype()) : null,
                    req.getIndexableFileContents());
            form.addFormDataPart("indexable_file_contents", null, indexableFileContents);
        }
        if (req.getPreviewImage() != null) {
            RequestBody previewImage = RequestBody.create(
                    req.getFiletype() != null ? MediaType.parse(req.getFiletype()) : null, req.getPreviewImage());
            form.addFormDataPart("preview_image", null, previewImage);
        }
        return form;
    }

    public static FormBody.Builder toForm(FunctionsCompleteSuccessRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("function_execution_id", req.getFunctionExecutionId(), form);
        setIfNotNull("outputs", GSON.toJson(req.getOutputs()), form);
        return form;
    }

    public static FormBody.Builder toForm(FunctionsCompleteErrorRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("function_execution_id", req.getFunctionExecutionId(), form);
        setIfNotNull("error", req.getError(), form);
        return form;
    }

    public static FormBody.Builder toForm(FunctionsDistributionsPermissionsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("function_id", req.getFunctionId(), form);
        setIfNotNull("function_callback_id", req.getFunctionCallbackId(), form);
        setIfNotNull("function_app_id", req.getFunctionAppId(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(FunctionsDistributionsPermissionsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("function_id", req.getFunctionId(), form);
        setIfNotNull("function_callback_id", req.getFunctionCallbackId(), form);
        setIfNotNull("function_app_id", req.getFunctionAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(FunctionsDistributionsPermissionsRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("function_id", req.getFunctionId(), form);
        setIfNotNull("function_callback_id", req.getFunctionCallbackId(), form);
        setIfNotNull("function_app_id", req.getFunctionAppId(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(FunctionsDistributionsPermissionsSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("function_id", req.getFunctionId(), form);
        setIfNotNull("function_callback_id", req.getFunctionCallbackId(), form);
        setIfNotNull("function_app_id", req.getFunctionAppId(), form);
        setIfNotNull("permission_type", req.getPermissionType(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        if (req.getTeamIds() != null) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        if (req.getOrgIds() != null) {
            setIfNotNull("org_ids", req.getOrgIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(FunctionsWorkflowsStepsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("function_id", req.getFunctionId(), form);
        setIfNotNull("workflow_id", req.getWorkflowId(), form);
        setIfNotNull("workflow", req.getWorkflow(), form);
        setIfNotNull("workflow_app_id", req.getWorkflowAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(FunctionsWorkflowsStepsResponsesExportRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("step_id", req.getStepId(), form);
        setIfNotNull("workflow_id", req.getWorkflowId(), form);
        setIfNotNull("workflow", req.getWorkflow(), form);
        setIfNotNull("workflow_app_id", req.getWorkflowAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsArchiveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsCloseRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsCreateChildRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("validate", req.isValidate(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsHistoryRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("latest", req.getLatest(), form);
        setIfNotNull("oldest", req.getOldest(), form);
        setIfNotNull("inclusive", req.isInclusive(), form);
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("unreads", req.isUnreads(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsRepliesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("include_locale", req.isIncludeLocale(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsInviteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("user", req.getUser(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsKickRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("user", req.getUser(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsLeaveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("exclude_archived", req.isExcludeArchived(), form);
        setIfNotNull("exclude_members", req.isExcludeMembers(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsMarkRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("ts", req.getTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsOpenRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsRenameRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("name", req.getName(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsSetPurposeRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("purpose", req.getPurpose(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsSetTopicRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("topic", req.getTopic(), form);
        return form;
    }

    public static FormBody.Builder toForm(GroupsUnarchiveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(ImCloseRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(ImHistoryRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("latest", req.getLatest(), form);
        setIfNotNull("oldest", req.getOldest(), form);
        setIfNotNull("inclusive", req.isInclusive(), form);
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("unreads", req.isUnreads(), form);
        return form;
    }

    public static FormBody.Builder toForm(ImListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(ImMarkRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("ts", req.getTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(ImOpenRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user", req.getUser(), form);
        setIfNotNull("return_im", req.isReturnIm(), form);
        setIfNotNull("include_locale", req.isIncludeLocale(), form);
        return form;
    }

    public static FormBody.Builder toForm(ImRepliesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(MigrationExchangeRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("to_old", req.isToOld(), form);
        if (req.getUsers() != null) {
            setIfNotNull("users", req.getUsers().stream().collect(joining(",")), form);
        }
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(MpimCloseRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(MpimHistoryRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("latest", req.getLatest(), form);
        setIfNotNull("oldest", req.getOldest(), form);
        setIfNotNull("inclusive", req.isInclusive(), form);
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("unreads", req.isUnreads(), form);
        return form;
    }

    public static FormBody.Builder toForm(MpimListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(MpimRepliesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("thread_ts", req.getThreadTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(MpimMarkRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("ts", req.getTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(MpimOpenRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getUsers() != null) {
            setIfNotNull("users", req.getUsers().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(OAuthAccessRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("client_id", req.getClientId(), form);
        setIfNotNull("client_secret", req.getClientSecret(), form);
        setIfNotNull("code", req.getCode(), form);
        setIfNotNull("redirect_uri", req.getRedirectUri(), form);
        setIfNotNull("single_channel", req.isSingleChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(OAuthTokenRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("client_id", req.getClientId(), form);
        setIfNotNull("client_secret", req.getClientSecret(), form);
        setIfNotNull("code", req.getCode(), form);
        setIfNotNull("redirect_uri", req.getRedirectUri(), form);
        setIfNotNull("single_channel", req.isSingleChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(OAuthV2AccessRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("code", req.getCode(), form);
        setIfNotNull("code_verifier", req.getCodeVerifier(), form);
        setIfNotNull("redirect_uri", req.getRedirectUri(), form);
        setIfNotNull("grant_type", req.getGrantType(), form);
        setIfNotNull("refresh_token", req.getRefreshToken(), form);
        return form;
    }

    public static FormBody.Builder toForm(OAuthV2BeginShortTokenRotationRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("client_id", req.getClientId(), form);
        setIfNotNull("client_secret", req.getClientSecret(), form);
        return form;
    }

    public static FormBody.Builder toForm(OAuthV2CompleteShortTokenRotationRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("client_id", req.getClientId(), form);
        setIfNotNull("client_secret", req.getClientSecret(), form);
        setIfNotNull("new_token", req.getNewToken(), form);
        return form;
    }

    public static FormBody.Builder toForm(OAuthV2ExchangeRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("client_id", req.getClientId(), form);
        setIfNotNull("client_secret", req.getClientSecret(), form);
        setIfNotNull("token", req.getToken(), form);
        return form;
    }

    public static FormBody.Builder toForm(OAuthV2UserAccessRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("code", req.getCode(), form);
        setIfNotNull("code_verifier", req.getCodeVerifier(), form);
        setIfNotNull("redirect_uri", req.getRedirectUri(), form);
        setIfNotNull("grant_type", req.getGrantType(), form);
        setIfNotNull("refresh_token", req.getRefreshToken(), form);
        setIfNotNull("assertion", req.getAssertion(), form);
        return form;
    }

    public static FormBody.Builder toForm(OpenIDConnectUserInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(PinsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("file_comment", req.getFileComment(), form);
        setIfNotNull("timestamp", req.getTimestamp(), form);
        return form;
    }

    public static FormBody.Builder toForm(PinsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        return form;
    }

    public static FormBody.Builder toForm(PinsRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("file_comment", req.getFileComment(), form);
        setIfNotNull("timestamp", req.getTimestamp(), form);
        return form;
    }

    public static FormBody.Builder toForm(ReactionsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("file_comment", req.getFileComment(), form);
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("timestamp", req.getTimestamp(), form);
        return form;
    }

    public static FormBody.Builder toForm(ReactionsGetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("file_comment", req.getFileComment(), form);
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("timestamp", req.getTimestamp(), form);
        setIfNotNull("full", req.isFull(), form);
        return form;
    }

    public static FormBody.Builder toForm(ReactionsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user", req.getUser(), form);
        setIfNotNull("full", req.isFull(), form);
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("page", req.getPage(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(ReactionsRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("file_comment", req.getFileComment(), form);
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("timestamp", req.getTimestamp(), form);
        return form;
    }

    public static FormBody.Builder toForm(RemindersAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("text", req.getText(), form);
        setIfNotNull("time", req.getTime(), form);
        setIfNotNull("user", req.getUser(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(RemindersCompleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("reminder", req.getReminder(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(RemindersDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("reminder", req.getReminder(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(RemindersInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("reminder", req.getReminder(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(RemindersListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(RTMConnectRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("batch_presence_aware", req.isBatchPresenceAware(), form);
        setIfNotNull("presence_sub", req.isPresenceSub(), form);
        return form;
    }

    public static FormBody.Builder toForm(RTMStartRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("include_locale", req.isIncludeLocale(), form);
        setIfNotNull("batch_presence_aware", req.isBatchPresenceAware(), form);
        setIfNotNull("no_latest", req.isNoLatest(), form);
        setIfNotNull("no_unreads", req.isNoUnreads(), form);
        setIfNotNull("presence_sub", req.isPresenceSub(), form);
        setIfNotNull("simple_latest", req.isSimpleLatest(), form);
        setIfNotNull("mpim_aware", req.isMpimAware(), form);
        return form;
    }

    public static FormBody.Builder toForm(SearchAllRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("query", req.getQuery(), form);
        setIfNotNull("sort", req.getSort(), form);
        setIfNotNull("sort_dir", req.getSortDir(), form);
        setIfNotNull("highlight", req.isHighlight(), form);
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("page", req.getPage(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SearchMessagesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("query", req.getQuery(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("sort", req.getSort(), form);
        setIfNotNull("sort_dir", req.getSortDir(), form);
        setIfNotNull("highlight", req.isHighlight(), form);
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("page", req.getPage(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SearchFilesRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("query", req.getQuery(), form);
        setIfNotNull("sort", req.getSort(), form);
        setIfNotNull("sort_dir", req.getSortDir(), form);
        setIfNotNull("highlight", req.isHighlight(), form);
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("page", req.getPage(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(StarsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("file_comment", req.getFileComment(), form);
        setIfNotNull("timestamp", req.getTimestamp(), form);
        return form;
    }

    public static FormBody.Builder toForm(StarsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("page", req.getPage(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(StarsRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel", req.getChannel(), form);
        setIfNotNull("file", req.getFile(), form);
        setIfNotNull("file_comment", req.getFileComment(), form);
        setIfNotNull("timestamp", req.getTimestamp(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackListsAccessDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("list_id", req.getListId(), form);
        if (req.getUserIds() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getUserIds());
            form.add("user_ids", json);
        }
        if (req.getChannelIds() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getChannelIds());
            form.add("channel_ids", json);
        }
        return form;
    }

    public static FormBody.Builder toForm(SlackListsAccessSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("list_id", req.getListId(), form);
        setIfNotNull("access_level", req.getAccessLevel(), form);
        if (req.getUserIds() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getUserIds());
            form.add("user_ids", json);
        }
        if (req.getChannelIds() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getChannelIds());
            form.add("channel_ids", json);
        }
        return form;
    }

    public static FormBody.Builder toForm(SlackListsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        if (req.getDescriptionBlocks() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getDescriptionBlocks());
            form.add("description_blocks", json);
        }
        if (req.getSchema() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getSchema());
            form.add("schema", json);
        }
        setIfNotNull("copy_from_list_id", req.getCopyFromListId(), form);
        setIfNotNull("include_copied_list_records", req.getIncludeCopiedListRecords(), form);
        setIfNotNull("todo_mode", req.getTodoMode(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackListsDownloadGetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("list_id", req.getListId(), form);
        setIfNotNull("job_id", req.getJobId(), form);
        setIfNotNull("format", req.getFormat(), form);
        setIfNotNull("include_threads", req.getIncludeThreads(), form);
        setIfNotNull("include_attachments", req.getIncludeAttachments(), form);
        setIfNotNull("include_archived", req.getIncludeArchived(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackListsDownloadStartRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("list_id", req.getListId(), form);
        setIfNotNull("include_archived", req.getIncludeArchived(), form);
        setIfNotNull("format", req.getFormat(), form);
        setIfNotNull("include_threads", req.getIncludeThreads(), form);
        setIfNotNull("include_attachments", req.getIncludeAttachments(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackListsItemsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("list_id", req.getListId(), form);
        setIfNotNull("duplicated_item_id", req.getDuplicatedItemId(), form);
        setIfNotNull("parent_item_id", req.getParentItemId(), form);
        if (req.getInitialFields() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getInitialFields());
            form.add("initial_fields", json);
        }
        return form;
    }

    public static FormBody.Builder toForm(SlackListsItemsDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("list_id", req.getListId(), form);
        setIfNotNull("id", req.getId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackListsItemsDeleteMultipleRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("list_id", req.getListId(), form);
        if (req.getIds() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getIds());
            form.add("ids", json);
        }
        return form;
    }

    public static FormBody.Builder toForm(SlackListsItemsInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("list_id", req.getListId(), form);
        setIfNotNull("id", req.getId(), form);
        setIfNotNull("include_is_subscribed", req.getIncludeIsSubscribed(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackListsItemsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("list_id", req.getListId(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("archived", req.getArchived(), form);
        setIfNotNull("view_id", req.getViewId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackListsItemsUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("list_id", req.getListId(), form);
        if (req.getCells() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getCells());
            form.add("cells", json);
        }
        return form;
    }

    public static FormBody.Builder toForm(SlackListsUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("id", req.getId(), form);
        setIfNotNull("name", req.getName(), form);
        if (req.getDescriptionBlocks() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getDescriptionBlocks());
            form.add("description_blocks", json);
        }
        setIfNotNull("todo_mode", req.getTodoMode(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotFeedbackListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("since", req.getSince(), form);
        setIfNotNull("until", req.getUntil(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillSetsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("display_name", req.getDisplayName(), form);
        setIfNotNull("description", req.getDescription(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillSetsDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_set_id", req.getSkillSetId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillSetsInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_set_id", req.getSkillSetId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillSetsItemsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_set_id", req.getSkillSetId(), form);
        if (req.getSkillIds() != null) {
            setIfNotNull("skill_ids", req.getSkillIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillSetsItemsRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_set_id", req.getSkillSetId(), form);
        if (req.getSkillIds() != null) {
            setIfNotNull("skill_ids", req.getSkillIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillSetsLibraryAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_set_id", req.getSkillSetId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillSetsLibraryRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_set_id", req.getSkillSetId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillSetsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("filter", req.getFilter(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillSetsUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_set_id", req.getSkillSetId(), form);
        setIfNotNull("display_name", req.getDisplayName(), form);
        setIfNotNull("description", req.getDescription(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("display_name", req.getDisplayName(), form);
        setIfNotNull("instructions", req.getInstructions(), form);
        setIfNotNull("canvas_id", req.getCanvasId(), form);
        setIfNotNull("description", req.getDescription(), form);
        setIfNotNull("category", req.getCategory(), form);
        setIfNotNull("example_prompt", req.getExamplePrompt(), form);
        if (req.getMcpServers() != null) {
            setIfNotNull("mcp_servers", GSON.toJson(req.getMcpServers()), form);
        }
        setIfNotNull("custom_category_id", req.getCustomCategoryId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillsDeleteRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_id", req.getSkillId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillsInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_id", req.getSkillId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillsLibraryAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_id", req.getSkillId(), form);
        setIfNotNull("app_id", req.getAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillsLibraryRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_id", req.getSkillId(), form);
        setIfNotNull("app_id", req.getAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("filter", req.getFilter(), form);
        setIfNotNull("category", req.getCategory(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("custom_category_id", req.getCustomCategoryId(), form);
        setIfNotNull("app_id", req.getAppId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotSkillsUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("skill_id", req.getSkillId(), form);
        setIfNotNull("display_name", req.getDisplayName(), form);
        setIfNotNull("instructions", req.getInstructions(), form);
        setIfNotNull("description", req.getDescription(), form);
        setIfNotNull("category", req.getCategory(), form);
        setIfNotNull("example_prompt", req.getExamplePrompt(), form);
        if (req.getMcpServers() != null) {
            setIfNotNull("mcp_servers", GSON.toJson(req.getMcpServers()), form);
        }
        setIfNotNull("custom_category_id", req.getCustomCategoryId(), form);
        return form;
    }

    public static FormBody.Builder toForm(SlackbotTracesListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("since", req.getSince(), form);
        setIfNotNull("until", req.getUntil(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        return form;
    }

    public static FormBody.Builder toForm(TeamAccessLogsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("before", req.getBefore(), form);
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("page", req.getPage(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        return form;
    }

    public static FormBody.Builder toForm(TeamBillableInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user", req.getUser(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        return form;
    }

    public static FormBody.Builder toForm(TeamInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("team", req.getTeam(), form);
        setIfNotNull("domain", req.getDomain(), form);
        setIfNotNull("include_slackbot_availability", req.getIncludeSlackbotAvailability(), form);
        return form;
    }

    public static FormBody.Builder toForm(TeamIntegrationLogsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("app_id", req.getAppId(), form);
        setIfNotNull("service_id", req.getServiceId(), form);
        setIfNotNull("user", req.getUser(), form);
        setIfNotNull("change_type", req.getChangeType(), form);
        setIfNotNull("count", req.getCount(), form);
        setIfNotNull("page", req.getPage(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(TeamProfileGetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("visibility", req.getVisibility(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(TeamBillingInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(TeamPreferencesListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(TeamExternalTeamsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("connection_status_filter", req.getConnectionStatusFilter(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        if (req.getSlackConnectPrefFilter() != null) {
            setIfNotNull("slack_connect_pref_filter", req.getSlackConnectPrefFilter().stream().collect(joining(",")),
                    form);
        }
        setIfNotNull("sort_direction", req.getSortDirection(), form);
        setIfNotNull("sort_field", req.getSortField(), form);
        if (req.getWorkspaceFilter() != null) {
            setIfNotNull("workspace_filter", req.getWorkspaceFilter().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(TeamExternalTeamsDisconnectRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("target_team", req.getTargetTeam(), form);
        return form;
    }

    public static FormBody.Builder toForm(TodosCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("title", req.getTitle(), form);
        setIfNotNull("date_due", req.getDateDue(), form);
        setIfNotNull("channel_id", req.getChannelId(), form);
        setIfNotNull("message_ts", req.getMessageTs(), form);
        return form;
    }

    public static FormBody.Builder toForm(TodosListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("status", req.getStatus(), form);
        setIfNotNull("sort_by", req.getSortBy(), form);
        setIfNotNull("sort_direction", req.getSortDirection(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        return form;
    }

    public static FormBody.Builder toForm(TodosUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("todo_id", req.getTodoId(), form);
        setIfNotNull("status", req.getStatus(), form);
        setIfNotNull("title", req.getTitle(), form);
        setIfNotNull("date_due", req.getDateDue(), form);
        setIfNotNull("date_snoozed_until", req.getDateSnoozedUntil(), form);
        return form;
    }

    public static FormBody.Builder toForm(ToolingTokensRotateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        String token = req.getRefreshToken();
        if (token == null) {
            token = req.getToken();
        }
        setIfNotNull("refresh_token", token, form);
        return form;
    }

    public static FormBody.Builder toForm(UsergroupsCreateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("handle", req.getHandle(), form);
        setIfNotNull("description", req.getDescription(), form);
        if (req.getChannels() != null) {
            setIfNotNull("channels", req.getChannels().stream().collect(joining(",")), form);
        }
        if (req.getAdditionalChannels() != null) {
            setIfNotNull("additional_channels", req.getAdditionalChannels().stream().collect(joining(",")), form);
        }
        setIfNotNull("include_count", req.isIncludeCount(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("enable_section", req.getEnableSection(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsergroupsDisableRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("usergroup", req.getUsergroup(), form);
        setIfNotNull("include_count", req.isIncludeCount(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsergroupsEnableRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("usergroup", req.getUsergroup(), form);
        setIfNotNull("include_count", req.isIncludeCount(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsergroupsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("include_disabled", req.isIncludeDisabled(), form);
        setIfNotNull("include_count", req.isIncludeCount(), form);
        setIfNotNull("include_users", req.isIncludeUsers(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsergroupsUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("usergroup", req.getUsergroup(), form);
        setIfNotNull("name", req.getName(), form);
        setIfNotNull("handle", req.getHandle(), form);
        setIfNotNull("description", req.getDescription(), form);
        if (req.getChannels() != null) {
            setIfNotNull("channels", req.getChannels().stream().collect(joining(",")), form);
        }
        if (req.getAdditionalChannels() != null) {
            setIfNotNull("additional_channels", req.getAdditionalChannels().stream().collect(joining(",")), form);
        }
        setIfNotNull("include_count", req.isIncludeCount(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        setIfNotNull("enable_section", req.getEnableSection(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsergroupsUsersListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("usergroup", req.getUsergroup(), form);
        setIfNotNull("include_disabled", req.isIncludeDisabled(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsergroupsUsersUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("usergroup", req.getUsergroup(), form);
        if (req.getUsers() != null) {
            if (!req.getUsers().isEmpty()) {
                setIfNotNull("users", req.getUsers().stream().collect(joining(",")), form);
            }
            else {
                setIfNotNull("users", "[]", form);
            }
        }
        setIfNotNull("include_count", req.isIncludeCount(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        if (req.getAdditionalChannels() != null) {
            setIfNotNull("additional_channels", req.getAdditionalChannels().stream().collect(joining(",")), form);
        }
        setIfNotNull("is_shared", req.getIsShared(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsersConversationsRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user", req.getUser(), form);
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("exclude_archived", req.isExcludeArchived(), form);
        setIfNotNull("exclude_muted", req.getExcludeMuted(), form);
        setIfNotNull("limit", req.getLimit(), form);

        if (req.getTypes() != null) {
            List<String> typeValues = new ArrayList<>();
            for (ConversationType type : req.getTypes()) {
                typeValues.add(type.value());
            }
            setIfNotNull("types", typeValues.stream().collect(joining(",")), form);
        }
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsersDeletePhotoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(UsersGetPresenceRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user", req.getUser(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsersIdentityRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static FormBody.Builder toForm(UsersInfoRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user", req.getUser(), form);
        setIfNotNull("include_locale", req.isIncludeLocale(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsersListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("cursor", req.getCursor(), form);
        setIfNotNull("limit", req.getLimit(), form);
        setIfNotNull("include_locale", req.isIncludeLocale(), form);
        setIfNotNull("presence", req.isPresence(), form);
        setIfNotNull("team_id", req.getTeamId(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsersLookupByEmailRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("email", req.getEmail(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsersSetActiveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        return form;
    }

    public static MultipartBody.Builder toMultipartBody(UsersSetPhotoRequest req) {
        MultipartBody.Builder form = new MultipartBody.Builder();
        if (req.getImageData() != null) {
            RequestBody image = RequestBody.create(MediaType.parse("imageData/*"), req.getImageData());
            form.addFormDataPart("image", "image", image);
        } else if (req.getImage() != null) {
            RequestBody image = RequestBody.create(MediaType.parse("imageData/*"), req.getImage());
            form.addFormDataPart("image", "image", image);
        }
        setIfNotNull("crop_x", req.getCropX(), form);
        setIfNotNull("crop_y", req.getCropY(), form);
        setIfNotNull("crop_w", req.getCropW(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsersSetPresenceRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("presence", req.getPresence(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsersDiscoverableContactsLookupRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("email", req.getEmail(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsersProfileGetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user", req.getUser(), form);
        setIfNotNull("include_labels", req.isIncludeLabels(), form);
        return form;
    }

    public static FormBody.Builder toForm(UsersProfileSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user", req.getUser(), form);
        if (req.getProfile() != null) {
            setIfNotNull("profile", GSON.toJson(req.getProfile()), form);
        } else {
            setIfNotNull("name", req.getName(), form);
            setIfNotNull("value", req.getValue(), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(ViewsOpenRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        setIfNotNull("interactivity_pointer", req.getInteractivityPointer(), form);
        if (req.getViewAsString() != null) {
            setIfNotNull("view", req.getViewAsString(), form);
        } else {
            setIfNotNull("view", GSON.toJson(req.getView()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(ViewsPushRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        setIfNotNull("interactivity_pointer", req.getInteractivityPointer(), form);
        if (req.getViewAsString() != null) {
            setIfNotNull("view", req.getViewAsString(), form);
        } else {
            setIfNotNull("view", GSON.toJson(req.getView()), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(ViewsUpdateRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getViewAsString() != null) {
            setIfNotNull("view", req.getViewAsString(), form);
        } else {
            setIfNotNull("view", GSON.toJson(req.getView()), form);
        }
        setIfNotNull("external_id", req.getExternalId(), form);
        setIfNotNull("hash", req.getHash(), form);
        setIfNotNull("view_id", req.getViewId(), form);
        return form;
    }

    public static FormBody.Builder toForm(ViewsPublishRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("user_id", req.getUserId(), form);
        if (req.getViewAsString() != null) {
            setIfNotNull("view", req.getViewAsString(), form);
        } else {
            setIfNotNull("view", GSON.toJson(req.getView()), form);
        }
        setIfNotNull("hash", req.getHash(), form);
        return form;
    }

    public static FormBody.Builder toForm(WorkflowsFeaturedAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        if (req.getTriggerIds() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getTriggerIds());
            form.add("trigger_ids", json);
        }
        return form;
    }

    public static FormBody.Builder toForm(WorkflowsFeaturedListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        if (req.getChannelIds() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getChannelIds());
            form.add("channel_ids", json);
        }
        return form;
    }

    public static FormBody.Builder toForm(WorkflowsFeaturedRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        if (req.getTriggerIds() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getTriggerIds());
            form.add("trigger_ids", json);
        }
        return form;
    }

    public static FormBody.Builder toForm(WorkflowsFeaturedSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("channel_id", req.getChannelId(), form);
        if (req.getTriggerIds() != null) {
            String json = getJsonWithGsonAnonymInnerClassHandling(req.getTriggerIds());
            form.add("trigger_ids", json);
        }
        return form;
    }

    public static FormBody.Builder toForm(WorkflowsStepCompletedRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("workflow_step_execute_id", req.getWorkflowStepExecuteId(), form);
        if (req.getOutputsAsString() != null) {
            setIfNotNull("outputs", req.getOutputsAsString(), form);
        } else if (req.getOutputs() != null) {
            setIfNotNull("outputs",
                    getJsonWithGsonAnonymInnerClassHandling(req.getOutputs()),
                    form);
        }
        return form;
    }

    public static FormBody.Builder toForm(WorkflowsStepFailedRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("workflow_step_execute_id", req.getWorkflowStepExecuteId(), form);
        setIfNotNull("error",
                getJsonWithGsonAnonymInnerClassHandling(req.getError()),
                form);
        return form;
    }

    public static FormBody.Builder toForm(WorkflowsTriggersPermissionsAddRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        if (req.getTeamIds() != null) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        if (req.getOrgIds() != null) {
            setIfNotNull("org_ids", req.getOrgIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(WorkflowsTriggersPermissionsListRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        return form;
    }

    public static FormBody.Builder toForm(WorkflowsTriggersPermissionsRemoveRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        if (req.getTeamIds() != null) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        if (req.getOrgIds() != null) {
            setIfNotNull("org_ids", req.getOrgIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(WorkflowsTriggersPermissionsSetRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("trigger_id", req.getTriggerId(), form);
        setIfNotNull("permission_type", req.getPermissionType(), form);
        if (req.getUserIds() != null) {
            setIfNotNull("user_ids", req.getUserIds().stream().collect(joining(",")), form);
        }
        if (req.getChannelIds() != null) {
            setIfNotNull("channel_ids", req.getChannelIds().stream().collect(joining(",")), form);
        }
        if (req.getTeamIds() != null) {
            setIfNotNull("team_ids", req.getTeamIds().stream().collect(joining(",")), form);
        }
        if (req.getOrgIds() != null) {
            setIfNotNull("org_ids", req.getOrgIds().stream().collect(joining(",")), form);
        }
        return form;
    }

    public static FormBody.Builder toForm(WorkflowsUpdateStepRequest req) {
        FormBody.Builder form = new FormBody.Builder();
        setIfNotNull("workflow_step_edit_id", req.getWorkflowStepEditId(), form);
        setIfNotNull("step_image_url", req.getStepImageUrl(), form);
        setIfNotNull("step_name", req.getStepName(), form);
        if (req.getInputsAsString() != null) {
            setIfNotNull("inputs", req.getInputsAsString(), form);
        } else if (req.getInputs() != null) {
            setIfNotNull("inputs",
                    getJsonWithGsonAnonymInnerClassHandling(req.getInputs()),
                    form);
        }
        if (req.getOutputsAsString() != null) {
            setIfNotNull("outputs", req.getOutputsAsString(), form);
        } else if (req.getOutputs() != null) {
            setIfNotNull("outputs",
                    getJsonWithGsonAnonymInnerClassHandling(req.getOutputs()),
                    form);
        }
        return form;
    }

    // ----------------------------------------------------------------------------------
    // internal methods
    // ----------------------------------------------------------------------------------
    private static final String TEXT_WARN_MESSAGE_TEMPLATE = "The top-level `text` argument is missing in the request payload for a {} call - It's a best practice to always provide a `text` argument when posting a message. The `text` is used in places where the content cannot be rendered such as: system push notifications, assistive technology such as screen readers, etc.";

    private static final String FALLBACK_WARN_MESSAGE_TEMPLATE = "Additionally, the attachment-level `fallback` argument is missing in the request payload for a {} call - To avoid this warning, it is recommended to always provide a top-level `text` argument when posting a message. Alternatively, you can provide an attachment-level `fallback` argument, though this is now considered a legacy field (see https://docs.slack.dev/legacy/legacy-messaging/legacy-secondary-message-attachments#legacy_fields for more details).";

    private static final String GSON_ANONYM_INNER_CLASS_INIT_OUTPUT = "null";

    private static void warnIfAttachmentWithoutFallbackDetected(String endpointName, List<Attachment> attachments) {
        boolean fallbackMissing = false;
        for (Attachment a : attachments) {
            if (a.getFallback() == null || a.getFallback().trim().length() == 0) {
                fallbackMissing = true;
                break;
            }
        }
        if (fallbackMissing) {
            log.warn(TEXT_WARN_MESSAGE_TEMPLATE, endpointName);
            log.warn(FALLBACK_WARN_MESSAGE_TEMPLATE, endpointName);
        }
    }

    private static void warnIfEitherTextOrAttachmentFallbackIsMissing(
            String endpointName,
            String text,
            String markdownText,
            List<Attachment> attachments,
            String attachmentsAsString) {

        if (attachments != null && attachments.size() > 0) {
            // when attachments exist, the top-level text is not always required
            warnIfAttachmentWithoutFallbackDetected(endpointName, attachments);
        } else if (attachmentsAsString != null && attachmentsAsString.trim().length() > 0) {
            // when attachments exist, the top-level text is not always required
            warnIfAttachmentWithoutFallbackDetected(
                    endpointName,
                    Arrays.asList(GSON.fromJson(attachmentsAsString, Attachment[].class)));
        } else {
            // when attachments do not exist, the top-level text or markdown_text is always required
            if ((text == null || text.trim().isEmpty()) && (markdownText == null || markdownText.trim().isEmpty())) {
                log.warn(TEXT_WARN_MESSAGE_TEMPLATE, endpointName);
            }
        }
    }

    private static void setIfNotNull(String name, Object value, FormBody.Builder form) {
        if (value != null) {
            if (value instanceof Boolean) {
                String numValue = ((Boolean) value) ? "1" : "0";
                form.add(name, numValue);
            } else {
                form.add(name, String.valueOf(value));
            }
        }
    }

    private static void setIfNotNull(String name, Object value, MultipartBody.Builder form) {
        if (value != null) {
            if (value instanceof Boolean) {
                String numValue = ((Boolean) value) ? "1" : "0";
                form.addFormDataPart(name, numValue);
            } else {
                form.addFormDataPart(name, String.valueOf(value));
            }
        }
    }

    // Workarounds to solve GSON not handling anonymous inner class object
    // initialization
    // https://github.com/google/gson/issues/2023
    private static <T> String getJsonWithGsonAnonymInnerClassHandling(Map<String, T> stringTMap) {
        String json = GSON.toJson(stringTMap);
        return GSON_ANONYM_INNER_CLASS_INIT_OUTPUT.equals(json) ? GSON.toJson(new HashMap<>(stringTMap)) : json;
    }

    private static <T> String getJsonWithGsonAnonymInnerClassHandling(List<T> tList) {
        String json = GSON.toJson(tList);
        return GSON_ANONYM_INNER_CLASS_INIT_OUTPUT.equals(json) ? GSON.toJson(new ArrayList<>(tList)) : json;
    }

    private static EntityMetadata[] setEntityMetadataFieldsPropertyForEntities(EntityMetadata[] entities) {
        List<EntityMetadata> updatedEntities = new ArrayList<EntityMetadata>();
        for (EntityMetadata entity : entities) {
            entity = setEntityMetadataFieldsPropertyForEntity(entity);
            updatedEntities.add(entity);
        }

        EntityMetadata[] entityArray = new EntityMetadata[updatedEntities.size()];
        entityArray = updatedEntities.toArray(entityArray);

        return entityArray;
    }

    private static EntityMetadata setEntityMetadataFieldsPropertyForEntity(EntityMetadata entity) {
        if (entity.getEntityPayload().getFileFields() != null) {
            String json = GSON.toJson(entity.getEntityPayload().getFileFields(),
                    EntityPayload.FileFields.class);
            JsonElement fields = GSON.fromJson(json, JsonElement.class);
            entity.getEntityPayload().setFields(fields);
            entity.getEntityPayload().setFileFields(null);
        } else if (entity.getEntityPayload().getTaskFields() != null) {
            String json = GSON.toJson(entity.getEntityPayload().getTaskFields(),
                    EntityPayload.TaskFields.class);
            JsonElement fields = GSON.fromJson(json, JsonElement.class);
            entity.getEntityPayload().setFields(fields);
            entity.getEntityPayload().setTaskFields(null);
        } else if (entity.getEntityPayload().getIncidentFields() != null) {
            String json = GSON.toJson(entity.getEntityPayload().getIncidentFields(),
                    EntityPayload.IncidentFields.class);
            JsonElement fields = GSON.fromJson(json, JsonElement.class);
            entity.getEntityPayload().setFields(fields);
            entity.getEntityPayload().setIncidentFields(null);
        } else if (entity.getEntityPayload().getContentItemFields() != null) {
            String json = GSON.toJson(entity.getEntityPayload().getContentItemFields(),
                    EntityPayload.ContentItemFields.class);
            JsonElement fields = GSON.fromJson(json, JsonElement.class);
            entity.getEntityPayload().setFields(fields);
            entity.getEntityPayload().setContentItemFields(null);
        }

        return entity;
    }
}
