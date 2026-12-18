package test_locally.api.methods;

import com.google.gson.Gson;
import com.slack.api.methods.RequestFormBuilder;
import com.slack.api.methods.request.admin.analytics.channels.AdminAnalyticsChannelsActivityRequest;
import com.slack.api.methods.request.admin.analytics.channels.AdminAnalyticsChannelsMetadataRequest;
import com.slack.api.methods.request.admin.analytics.members.AdminAnalyticsMembersActivityRequest;
import com.slack.api.methods.request.admin.analytics.members.AdminAnalyticsMembersMetadataRequest;
import com.slack.api.methods.request.admin.analytics.messages.AdminAnalyticsMessagesActivityRequest;
import com.slack.api.methods.request.admin.analytics.messages.AdminAnalyticsMessagesMetadataRequest;
import com.slack.api.methods.request.admin.analytics.slackbot.AdminAnalyticsSlackbotSkillsRequest;
import com.slack.api.methods.request.admin.analytics.slackbot.AdminAnalyticsSlackbotToolsRequest;
import com.slack.api.methods.request.admin.apps.AdminAppsApproveRequest;
import com.slack.api.methods.request.admin.apps.AdminAppsConfigLookupRequest;
import com.slack.api.methods.request.admin.apps.AdminAppsConfigSetRequest;
import com.slack.api.methods.request.admin.apps.AdminAppsRequestsListRequest;
import com.slack.api.methods.request.admin.apps.permissions.AdminAppsPermissionsAddRequest;
import com.slack.api.methods.request.admin.apps.permissions.AdminAppsPermissionsListRequest;
import com.slack.api.methods.request.admin.apps.permissions.AdminAppsPermissionsRemoveRequest;
import com.slack.api.methods.request.admin.apps.permissions.AdminAppsPermissionsSetRequest;
import com.slack.api.methods.request.admin.audit.anomaly.allow.AdminAuditAnomalyAllowUpdateItemRequest;
import com.slack.api.methods.request.admin.conversations.AdminConversationsBulkSetExcludeFromSlackAiRequest;
import com.slack.api.methods.request.admin.conversations.AdminConversationsBulkSetPropertiesRequest;
import com.slack.api.methods.request.admin.conversations.AdminConversationsConvertToPrivateRequest;
import com.slack.api.methods.request.admin.conversations.AdminConversationsCreateForObjectsRequest;
import com.slack.api.methods.request.admin.conversations.AdminConversationsKickRequest;
import com.slack.api.methods.request.admin.conversations.AdminConversationsLinkObjectsRequest;
import com.slack.api.methods.request.admin.conversations.AdminConversationsSearchRequest;
import com.slack.api.methods.request.admin.conversations.AdminConversationsUnlinkObjectsRequest;
import com.slack.api.methods.request.admin.functions.AdminFunctionsListRequest;
import com.slack.api.methods.request.admin.slackbot.skills.AdminSlackbotSkillsListRequest;
import com.slack.api.methods.request.admin.slackbot.skills.AdminSlackbotSkillsPublishRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsAddUsersRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsRemoveTeamsRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsRemoveUsersRequest;
import com.slack.api.methods.request.admin.usergroups.AdminUsergroupsUploadUsersRequest;
import com.slack.api.methods.request.admin.users.AdminUsersDeactivateRequest;
import com.slack.api.methods.request.admin.users.AdminUsersListRequest;
import com.slack.api.methods.request.admin.users.AdminUsersSessionInvalidateRequest;
import com.slack.api.methods.request.admin.users.access.AdminUsersAccessPauseRequest;
import com.slack.api.methods.request.admin.users.access.AdminUsersAccessResumeRequest;
import com.slack.api.methods.request.admin.workflows.AdminWorkflowsSearchRequest;
import com.slack.api.methods.request.admin.workflows.triggers.types.permissions.AdminWorkflowsTriggersTypesPermissionsLookupRequest;
import com.slack.api.methods.request.admin.workflows.triggers.types.permissions.AdminWorkflowsTriggersTypesPermissionsSetRequest;
import com.slack.api.methods.request.agents.conversations.AgentsConversationsSetPropertiesRequest;
import com.slack.api.methods.request.agents.conversations.AgentsConversationsSetViewRequest;
import com.slack.api.methods.request.apps.AppsConnectManagerRequest;
import com.slack.api.methods.request.apps.AppsDisconnectManagerRequest;
import com.slack.api.methods.request.apps.AppsManagedInstallRequest;
import com.slack.api.methods.request.apps.auth.external.AppsAuthExternalDeleteRequest;
import com.slack.api.methods.request.apps.auth.external.AppsAuthExternalGetRequest;
import com.slack.api.methods.request.apps.collaborators.AppsCollaboratorsAddRequest;
import com.slack.api.methods.request.apps.collaborators.AppsCollaboratorsListRequest;
import com.slack.api.methods.request.apps.collaborators.AppsCollaboratorsRemoveRequest;
import com.slack.api.methods.request.apps.managed.permissions.AppsManagedPermissionsSetRequest;
import com.slack.api.methods.request.apps.managed.team_access.AppsManagedTeamAccessRevokeRequest;
import com.slack.api.methods.request.apps.manifest.AppsManifestCreateRequest;
import com.slack.api.methods.request.apps.user.connection.AppsUserConnectionBulkUpdateRequest;
import com.slack.api.methods.request.apps.user.connection.AppsUserConnectionRequestAuthRequest;
import com.slack.api.methods.request.assistant.search.AssistantSearchContextRequest;
import com.slack.api.methods.request.bookmarks.BookmarksListRequest;
import com.slack.api.methods.request.calls.CallsAddRequest;
import com.slack.api.methods.request.chat.ChatAppendStreamRequest;
import com.slack.api.methods.request.chat.ChatPostMessageRequest;
import com.slack.api.methods.request.chat.ChatStartStreamRequest;
import com.slack.api.methods.request.chat.ChatStopStreamRequest;
import com.slack.api.methods.request.chat.ChatUnfurlRequest;
import com.slack.api.methods.request.conversations.ConversationsAcceptSharedInviteRequest;
import com.slack.api.methods.request.conversations.ConversationsOpenRequest;
import com.slack.api.methods.request.conversations.request_shared_invite.ConversationsRequestSharedInviteApproveRequest;
import com.slack.api.methods.request.entity.EntityAcknowledgeCommentActionRequest;
import com.slack.api.methods.request.entity.EntityPresentCommentsRequest;
import com.slack.api.methods.request.entity.EntityPresentDetailsRequest;
import com.slack.api.methods.request.files.FilesCompleteUploadExternalRequest;
import com.slack.api.methods.request.files.FilesInfoRequest;
import com.slack.api.methods.request.files.remote.FilesRemoteUpdateRequest;
import com.slack.api.methods.request.functions.distributions.permissions.FunctionsDistributionsPermissionsAddRequest;
import com.slack.api.methods.request.functions.distributions.permissions.FunctionsDistributionsPermissionsListRequest;
import com.slack.api.methods.request.functions.distributions.permissions.FunctionsDistributionsPermissionsRemoveRequest;
import com.slack.api.methods.request.functions.distributions.permissions.FunctionsDistributionsPermissionsSetRequest;
import com.slack.api.methods.request.functions.workflows.steps.FunctionsWorkflowsStepsListRequest;
import com.slack.api.methods.request.functions.workflows.steps.responses.FunctionsWorkflowsStepsResponsesExportRequest;
import com.slack.api.methods.request.oauth.OAuthV2BeginShortTokenRotationRequest;
import com.slack.api.methods.request.oauth.OAuthV2CompleteShortTokenRotationRequest;
import com.slack.api.methods.request.slack_lists.SlackListsDownloadGetRequest;
import com.slack.api.methods.request.slack_lists.SlackListsDownloadStartRequest;
import com.slack.api.methods.request.slack_lists.SlackListsItemsListRequest;
import com.slack.api.methods.request.slackbot.feedback.SlackbotFeedbackListRequest;
import com.slack.api.methods.request.slackbot.skill_sets.SlackbotSkillSetsUpdateRequest;
import com.slack.api.methods.request.slackbot.skill_sets.items.SlackbotSkillSetsItemsAddRequest;
import com.slack.api.methods.request.slackbot.skill_sets.items.SlackbotSkillSetsItemsRemoveRequest;
import com.slack.api.methods.request.slackbot.skills.SlackbotSkillsCreateRequest;
import com.slack.api.methods.request.slackbot.skills.SlackbotSkillsListRequest;
import com.slack.api.methods.request.slackbot.skills.SlackbotSkillsUpdateRequest;
import com.slack.api.methods.request.slackbot.skills.library.SlackbotSkillsLibraryAddRequest;
import com.slack.api.methods.request.slackbot.skills.library.SlackbotSkillsLibraryRemoveRequest;
import com.slack.api.methods.request.slackbot.traces.SlackbotTracesListRequest;
import com.slack.api.methods.request.team.TeamInfoRequest;
import com.slack.api.methods.request.team.TeamIntegrationLogsRequest;
import com.slack.api.methods.request.team.external_teams.TeamExternalTeamsListRequest;
import com.slack.api.methods.request.todos.TodosCreateRequest;
import com.slack.api.methods.request.todos.TodosListRequest;
import com.slack.api.methods.request.todos.TodosUpdateRequest;
import com.slack.api.methods.request.usergroups.UsergroupsCreateRequest;
import com.slack.api.methods.request.usergroups.UsergroupsUpdateRequest;
import com.slack.api.methods.request.usergroups.users.UsergroupsUsersUpdateRequest;
import com.slack.api.methods.request.users.UsersConversationsRequest;
import com.slack.api.methods.request.users.profile.UsersProfileSetRequest;
import com.slack.api.methods.request.workflows.triggers.permissions.WorkflowsTriggersPermissionsAddRequest;
import com.slack.api.methods.request.workflows.triggers.permissions.WorkflowsTriggersPermissionsListRequest;
import com.slack.api.methods.request.workflows.triggers.permissions.WorkflowsTriggersPermissionsRemoveRequest;
import com.slack.api.methods.request.workflows.triggers.permissions.WorkflowsTriggersPermissionsSetRequest;
import com.slack.api.model.Attachment;
import com.slack.api.model.CallParticipant;
import com.slack.api.model.EntityComment;
import com.slack.api.model.EntityMetadata;
import com.slack.api.model.Message;
import com.slack.api.model.block.DividerBlock;
import com.slack.api.model.block.LayoutBlock;
import com.slack.api.model.block.RichTextBlock;
import com.slack.api.model.block.SectionBlock;
import com.slack.api.model.block.composition.OptionObject;
import com.slack.api.model.block.composition.PlainTextObject;
import com.slack.api.model.block.composition.SlackIconObject;
import com.slack.api.model.block.element.OverflowMenuElement;
import com.slack.api.model.block.element.RichTextSectionElement;
import com.slack.api.model.block.element.UrlSourceElement;
import com.slack.api.model.chunk.BlocksChunk;
import com.slack.api.model.chunk.Chunk;
import com.slack.api.model.chunk.MarkdownTextChunk;
import com.slack.api.model.chunk.PlanUpdateChunk;
import com.slack.api.model.chunk.TaskUpdateChunk;
import com.slack.api.util.json.GsonFactory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import okhttp3.FormBody;
import okhttp3.MultipartBody;
import okio.Buffer;
import org.junit.Test;

import java.beans.Introspector;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.junit.Assert.assertTrue;

public class RequestFormBuilderTest {

    private static final Gson GSON = GsonFactory.createSnakeCase();

    @Test
    public void adminAnalyticsChannelsActivity() {
        FormBody form = RequestFormBuilder.toForm(AdminAnalyticsChannelsActivityRequest.builder()
                .date("2026-09-30")
                .teamId("T1234567890")
                .privacy("all")
                .channelIds(Arrays.asList("C0123ABCD", "C0456EFGH"))
                .cursor("Y2hhbm5lbHNfYWN0aXZpdHk6QW9JSUtqWTA=")
                .limit(100)
                .build()).build();
        assertThat(form.size(), is(6));
        assertThat(form.name(0), is("date"));
        assertThat(form.value(0), is("2026-09-30"));
        assertThat(form.name(1), is("team_id"));
        assertThat(form.value(1), is("T1234567890"));
        assertThat(form.name(2), is("privacy"));
        assertThat(form.value(2), is("all"));
        assertThat(form.name(3), is("channel_ids"));
        assertThat(form.value(3), is("C0123ABCD,C0456EFGH"));
        assertThat(form.name(4), is("cursor"));
        assertThat(form.value(4), is("Y2hhbm5lbHNfYWN0aXZpdHk6QW9JSUtqWTA="));
        assertThat(form.name(5), is("limit"));
        assertThat(form.value(5), is("100"));
    }

    @Test
    public void adminAnalyticsChannelsMetadata() {
        FormBody form = RequestFormBuilder.toForm(AdminAnalyticsChannelsMetadataRequest.builder()
                .teamId("T1234567890")
                .privacy("all")
                .query("launch")
                .cursor("Y2hhbm5lbHNfbWV0YWRhdGE6QW9JSUtqWTA=")
                .limit(100)
                .build()).build();
        assertThat(form.size(), is(5));
        assertThat(form.name(0), is("team_id"));
        assertThat(form.value(0), is("T1234567890"));
        assertThat(form.name(1), is("privacy"));
        assertThat(form.value(1), is("all"));
        assertThat(form.name(2), is("query"));
        assertThat(form.value(2), is("launch"));
        assertThat(form.name(3), is("cursor"));
        assertThat(form.value(3), is("Y2hhbm5lbHNfbWV0YWRhdGE6QW9JSUtqWTA="));
        assertThat(form.name(4), is("limit"));
        assertThat(form.value(4), is("100"));
    }

    @Test
    public void adminAnalyticsMembersActivity() {
        FormBody form = RequestFormBuilder.toForm(AdminAnalyticsMembersActivityRequest.builder()
                .date("2026-09-30")
                .teamId("T1234567890")
                .memberTypes(Arrays.asList("single_channel_guests", "multi_channel_guests"))
                .userIds(Arrays.asList("U0123ABCD", "U0456EFGH"))
                .cursor("Y3Vyc29yX21hcms6QW9JSUtqWTA=")
                .limit(100)
                .build()).build();
        assertThat(form.size(), is(6));
        assertThat(form.name(0), is("date"));
        assertThat(form.value(0), is("2026-09-30"));
        assertThat(form.name(1), is("team_id"));
        assertThat(form.value(1), is("T1234567890"));
        assertThat(form.name(2), is("member_types"));
        assertThat(form.value(2), is("single_channel_guests,multi_channel_guests"));
        assertThat(form.name(3), is("user_ids"));
        assertThat(form.value(3), is("U0123ABCD,U0456EFGH"));
        assertThat(form.name(4), is("cursor"));
        assertThat(form.value(4), is("Y3Vyc29yX21hcms6QW9JSUtqWTA="));
        assertThat(form.name(5), is("limit"));
        assertThat(form.value(5), is("100"));
    }

    @Test
    public void adminAnalyticsMembersMetadata() {
        FormBody form = RequestFormBuilder.toForm(AdminAnalyticsMembersMetadataRequest.builder()
                .includeDeactivatedSince("2026-09-01")
                .teamId("T1234567890")
                .memberTypes(Arrays.asList("single_channel_guests", "multi_channel_guests"))
                .query("jane doe")
                .cursor("Y3Vyc29yX21hcms6QW9JSUtqWTA=")
                .limit(100)
                .build()).build();
        assertThat(form.size(), is(6));
        assertThat(form.name(0), is("include_deactivated_since"));
        assertThat(form.value(0), is("2026-09-01"));
        assertThat(form.name(1), is("team_id"));
        assertThat(form.value(1), is("T1234567890"));
        assertThat(form.name(2), is("member_types"));
        assertThat(form.value(2), is("single_channel_guests,multi_channel_guests"));
        assertThat(form.name(3), is("query"));
        assertThat(form.value(3), is("jane doe"));
        assertThat(form.name(4), is("cursor"));
        assertThat(form.value(4), is("Y3Vyc29yX21hcms6QW9JSUtqWTA="));
        assertThat(form.name(5), is("limit"));
        assertThat(form.value(5), is("100"));
    }

    @Test
    public void adminAnalyticsMessagesActivity() {
        FormBody form = RequestFormBuilder.toForm(AdminAnalyticsMessagesActivityRequest.builder()
                .channel("C123ABC456")
                .oldestTs("1234567890.123456")
                .latestTs("1234567899.123456")
                .cursor("cGFnZTo0")
                .limit(100)
                .build()).build();
        assertThat(form.size(), is(5));
        assertThat(form.name(0), is("channel"));
        assertThat(form.value(0), is("C123ABC456"));
        assertThat(form.name(1), is("oldest_ts"));
        assertThat(form.value(1), is("1234567890.123456"));
        assertThat(form.name(2), is("latest_ts"));
        assertThat(form.value(2), is("1234567899.123456"));
        assertThat(form.name(3), is("cursor"));
        assertThat(form.value(3), is("cGFnZTo0"));
        assertThat(form.name(4), is("limit"));
        assertThat(form.value(4), is("100"));
    }

    @Test
    public void adminAnalyticsMessagesMetadata() {
        FormBody form = RequestFormBuilder.toForm(AdminAnalyticsMessagesMetadataRequest.builder()
                .channel("C0123456789")
                .oldestTs("1234567890.123456")
                .latestTs("1234567899.123456")
                .cursor("cGFnZTo0")
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(0), is("channel"));
        assertThat(form.value(0), is("C0123456789"));
        assertThat(form.name(1), is("oldest_ts"));
        assertThat(form.value(1), is("1234567890.123456"));
        assertThat(form.name(2), is("latest_ts"));
        assertThat(form.value(2), is("1234567899.123456"));
        assertThat(form.name(3), is("cursor"));
        assertThat(form.value(3), is("cGFnZTo0"));
    }

    @Test
    public void adminAnalyticsSlackbotSkills() {
        FormBody form = RequestFormBuilder.toForm(AdminAnalyticsSlackbotSkillsRequest.builder()
                .date("2026-09-13")
                .cursor("rINXW545qlMoCHsOvVoSbLyn")
                .limit(500)
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("date"));
        assertThat(form.value(0), is("2026-09-13"));
        assertThat(form.name(1), is("cursor"));
        assertThat(form.value(1), is("rINXW545qlMoCHsOvVoSbLyn"));
        assertThat(form.name(2), is("limit"));
        assertThat(form.value(2), is("500"));
    }

    @Test
    public void adminAnalyticsSlackbotTools() {
        FormBody form = RequestFormBuilder.toForm(AdminAnalyticsSlackbotToolsRequest.builder()
                .date("2026-09-13")
                .cursor("rINXW545qlMoCHsOvVoSbLyn")
                .limit(500)
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("date"));
        assertThat(form.value(0), is("2026-09-13"));
        assertThat(form.name(1), is("cursor"));
        assertThat(form.value(1), is("rINXW545qlMoCHsOvVoSbLyn"));
        assertThat(form.name(2), is("limit"));
        assertThat(form.value(2), is("500"));
    }

    @Test
    public void adminAppsApproveScopesAndChildAutoInstall() {
        FormBody form = RequestFormBuilder.toForm(AdminAppsApproveRequest.builder()
                .appId("A12345")
                .allowChildAutoInstall(true)
                .userScopes("emoji:read,pins:read")
                .botScopes("emoji:read,pins:read")
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(1), is("allow_child_auto_install"));
        assertThat(form.value(1), is("1"));
        assertThat(form.name(2), is("user_scopes"));
        assertThat(form.value(2), is("emoji:read,pins:read"));
        assertThat(form.name(3), is("bot_scopes"));
        assertThat(form.value(3), is("emoji:read,pins:read"));
    }

    @Test
    public void adminAppsConfigLookupRichLinkPreviewTypes() {
        FormBody form = RequestFormBuilder.toForm(AdminAppsConfigLookupRequest.builder()
                .appIds(Arrays.asList("A12345"))
                .richLinkPreviewTypes(Arrays.asList("limited_details", "no_preview"))
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("rich_link_preview_types"));
        assertThat(form.value(1), is("limited_details,no_preview"));
    }

    @Test
    public void adminAppsConfigSetRichLinkPreviewType() {
        FormBody form = RequestFormBuilder.toForm(AdminAppsConfigSetRequest.builder()
                .appId("A12345")
                .richLinkPreviewType("no_preview")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("rich_link_preview_type"));
        assertThat(form.value(1), is("no_preview"));
    }

    @Test
    public void adminAppsRequestsListCertified() {
        FormBody form = RequestFormBuilder.toForm(AdminAppsRequestsListRequest.builder()
                .teamId("T12345")
                .certified(true)
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("certified"));
        assertThat(form.value(1), is("1"));
    }

    @Test
    public void adminConversationsConvertToPrivateName() {
        FormBody form = RequestFormBuilder.toForm(AdminConversationsConvertToPrivateRequest.builder()
                .channelId("C12345")
                .name("new_private_channel_name")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("name"));
        assertThat(form.value(1), is("new_private_channel_name"));
    }

    @Test
    public void adminAppsPermissionsAdd() {
        FormBody form = RequestFormBuilder.toForm(AdminAppsPermissionsAddRequest.builder()
                .appId("A0000000001")
                .userIds(Arrays.asList("U00000001", "U00000002"))
                .usergroupIds(Arrays.asList("S00000001", "S00000002"))
                .channelIds(Arrays.asList("C00000001", "C00000002"))
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A0000000001"));
        assertThat(form.name(1), is("user_ids"));
        assertThat(form.value(1), is("U00000001,U00000002"));
        assertThat(form.name(2), is("usergroup_ids"));
        assertThat(form.value(2), is("S00000001,S00000002"));
        assertThat(form.name(3), is("channel_ids"));
        assertThat(form.value(3), is("C00000001,C00000002"));
    }

    @Test
    public void adminAppsPermissionsList() {
        FormBody form = RequestFormBuilder.toForm(AdminAppsPermissionsListRequest.builder()
                .appId("A0000000001")
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A0000000001"));
    }

    @Test
    public void adminAppsPermissionsRemove() {
        FormBody form = RequestFormBuilder.toForm(AdminAppsPermissionsRemoveRequest.builder()
                .appId("A0000000001")
                .userIds(Arrays.asList("U00000001", "U00000002"))
                .usergroupIds(Arrays.asList("S00000001", "S00000002"))
                .channelIds(Arrays.asList("C00000001", "C00000002"))
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A0000000001"));
        assertThat(form.name(1), is("user_ids"));
        assertThat(form.value(1), is("U00000001,U00000002"));
        assertThat(form.name(2), is("usergroup_ids"));
        assertThat(form.value(2), is("S00000001,S00000002"));
        assertThat(form.name(3), is("channel_ids"));
        assertThat(form.value(3), is("C00000001,C00000002"));
    }

    @Test
    public void adminAppsPermissionsSet() {
        FormBody form = RequestFormBuilder.toForm(AdminAppsPermissionsSetRequest.builder()
                .appId("A0000000001")
                .permissionType("named_entities")
                .userIds(Arrays.asList("U00000001", "U00000002"))
                .usergroupIds(Arrays.asList("S00000001", "S00000002"))
                .channelRestrictionMode("specific_channels")
                .channelIds(Arrays.asList("C00000001", "C00000002"))
                .build()).build();
        assertThat(form.size(), is(6));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A0000000001"));
        assertThat(form.name(1), is("permission_type"));
        assertThat(form.value(1), is("named_entities"));
        assertThat(form.name(2), is("user_ids"));
        assertThat(form.value(2), is("U00000001,U00000002"));
        assertThat(form.name(3), is("usergroup_ids"));
        assertThat(form.value(3), is("S00000001,S00000002"));
        assertThat(form.name(4), is("channel_restriction_mode"));
        assertThat(form.value(4), is("specific_channels"));
        assertThat(form.name(5), is("channel_ids"));
        assertThat(form.value(5), is("C00000001,C00000002"));
    }

    @Test

    public void adminConversationsBulkSetExcludeFromSlackAi() {
        FormBody form = RequestFormBuilder.toForm(AdminConversationsBulkSetExcludeFromSlackAiRequest.builder()
                .channelIds(Arrays.asList("C12345", "C98765"))
                .exclude(true)
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("channel_ids"));
        assertThat(form.value(0), is("C12345,C98765"));
        assertThat(form.name(1), is("exclude"));
        assertThat(form.value(1), is("1"));
    }

    @Test
    public void adminConversationsBulkSetProperties() {
        FormBody form = RequestFormBuilder.toForm(AdminConversationsBulkSetPropertiesRequest.builder()
                .channelIds(Arrays.asList("C12345", "C98765"))
                .property("{\"exclude_from_slack_ai\": true }")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("channel_ids"));
        assertThat(form.value(0), is("C12345,C98765"));
        assertThat(form.name(1), is("property"));
        assertThat(form.value(1), is("{\"exclude_from_slack_ai\": true }"));
    }

    @Test

    public void adminAuditAnomalyAllowUpdateItem() {
        FormBody form = RequestFormBuilder.toForm(AdminAuditAnomalyAllowUpdateItemRequest.builder()
                .trustedCidr(Arrays.asList("8.8.8.8/24", "8.8.4.4/22"))
                .trustedAsns(Arrays.asList(12345L, 12344L))
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("trusted_cidr"));
        assertThat(form.value(0), is("[\"8.8.8.8/24\",\"8.8.4.4/22\"]"));
        assertThat(form.name(1), is("trusted_asns"));
        assertThat(form.value(1), is("[12345,12344]"));
    }

    @Test
    public void adminConversationsCreateForObjects() {
        FormBody form = RequestFormBuilder.toForm(AdminConversationsCreateForObjectsRequest.builder()
                .objectId("0019000000DmehKAAR")
                .salesforceOrgId("00DGC00000024hsuWY")
                .inviteObjectTeam(true)
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("object_id"));
        assertThat(form.value(0), is("0019000000DmehKAAR"));
        assertThat(form.name(1), is("salesforce_org_id"));
        assertThat(form.value(1), is("00DGC00000024hsuWY"));
        assertThat(form.name(2), is("invite_object_team"));
        assertThat(form.value(2), is("1"));
    }

    @Test
    public void adminConversationsKick() {
        FormBody form = RequestFormBuilder.toForm(AdminConversationsKickRequest.builder()
                .channelId("C12345")
                .userIds(Arrays.asList("U12345", "U67890"))
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("channel_id"));
        assertThat(form.value(0), is("C12345"));
        assertThat(form.name(1), is("user_ids"));
        assertThat(form.value(1), is("U12345,U67890"));
    }

    @Test
    public void adminConversationsLinkObjects() {
        FormBody form = RequestFormBuilder.toForm(AdminConversationsLinkObjectsRequest.builder()
                .channel("C0123456789")
                .recordId("0019000000DmehKAAR")
                .salesforceOrgId("00DGC00000024hsuWY")
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("channel"));
        assertThat(form.value(0), is("C0123456789"));
        assertThat(form.name(1), is("record_id"));
        assertThat(form.value(1), is("0019000000DmehKAAR"));
        assertThat(form.name(2), is("salesforce_org_id"));
        assertThat(form.value(2), is("00DGC00000024hsuWY"));
    }

    @Test
    public void adminConversationsSearchConnectedTeamIdsAndTotalCountOnly() {
        FormBody form = RequestFormBuilder.toForm(AdminConversationsSearchRequest.builder()
                .connectedTeamIds(Arrays.asList("T00000000", "T00000001"))
                .totalCountOnly(true)
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("connected_team_ids"));
        assertThat(form.value(0), is("T00000000,T00000001"));
        assertThat(form.name(1), is("total_count_only"));
        assertThat(form.value(1), is("1"));
    }

    @Test
    public void adminConversationsUnlinkObjects() {
        FormBody form = RequestFormBuilder.toForm(AdminConversationsUnlinkObjectsRequest.builder()
                .channel("C0123456789")
                .newName("example-unlinked")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("channel"));
        assertThat(form.value(0), is("C0123456789"));
        assertThat(form.name(1), is("new_name"));
        assertThat(form.value(1), is("example-unlinked"));
    }

    @Test
    public void adminFunctionsListIncludeNonDistributedFunctions() {
        FormBody form = RequestFormBuilder.toForm(AdminFunctionsListRequest.builder()
                .appIds(Arrays.asList("A12345"))
                .includeNonDistributedFunctions(true)
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("include_non_distributed_functions"));
        assertThat(form.value(1), is("1"));
    }

    @Test
    public void adminSlackbotSkillsListCustomCategoryId() {
        FormBody form = RequestFormBuilder.toForm(AdminSlackbotSkillsListRequest.builder()
                .customCategoryId("Cc0123ABCD")
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("custom_category_id"));
        assertThat(form.value(0), is("Cc0123ABCD"));
    }

    @Test
    public void adminUsersListRoles() {
        FormBody form = RequestFormBuilder.toForm(AdminUsersListRequest.builder()
                .teamId("T12345")
                .onlyGuests(false)
                .includeAdmins(true)
                .includeOwners(true)
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(1), is("only_guests"));
        assertThat(form.value(1), is("0"));
        assertThat(form.name(2), is("include_admins"));
        assertThat(form.value(2), is("1"));
        assertThat(form.name(3), is("include_owners"));
        assertThat(form.value(3), is("1"));
    }

    @Test
    public void adminUsersSessionInvalidateUserId() {
        FormBody form = RequestFormBuilder.toForm(AdminUsersSessionInvalidateRequest.builder()
                .userId("U12345")
                .sessionId("12345")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("user_id"));
        assertThat(form.value(0), is("U12345"));
        assertThat(form.name(1), is("session_id"));
        assertThat(form.value(1), is("12345"));
    }

    @Test
    public void adminWorkflowsSearchFilters() {
        FormBody form = RequestFormBuilder.toForm(AdminWorkflowsSearchRequest.builder()
                .isSalesElevate(false)
                .triggerTypeId("Ft0123ABCD")
                .publishStatus("published")
                .stepFunctionIds(Arrays.asList("Fn0123ABCD", "Fn0456EFGH"))
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(0), is("is_sales_elevate"));
        assertThat(form.value(0), is("0"));
        assertThat(form.name(1), is("trigger_type_id"));
        assertThat(form.value(1), is("Ft0123ABCD"));
        assertThat(form.name(2), is("publish_status"));
        assertThat(form.value(2), is("published"));
        assertThat(form.name(3), is("step_function_ids"));
        assertThat(form.value(3), is("Fn0123ABCD,Fn0456EFGH"));
    }

    @Test

    public void adminUsergroupsAddUsers() {
        FormBody form = RequestFormBuilder.toForm(AdminUsergroupsAddUsersRequest.builder()
                .id("S0123ABC456")
                .users(Arrays.asList("U1111AAA111", "U222BBB222"))
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("id"));
        assertThat(form.value(0), is("S0123ABC456"));
        assertThat(form.name(1), is("users"));
        assertThat(form.value(1), is("U1111AAA111,U222BBB222"));
    }

    @Test
    public void adminUsergroupsRemoveTeams() {
        FormBody form = RequestFormBuilder.toForm(AdminUsergroupsRemoveTeamsRequest.builder()
                .usergroupId("S12345678")
                .teamIds(Arrays.asList("T12345678", "T98765432"))
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("usergroup_id"));
        assertThat(form.value(0), is("S12345678"));
        assertThat(form.name(1), is("team_ids"));
        assertThat(form.value(1), is("T12345678,T98765432"));
    }

    @Test
    public void adminUsergroupsRemoveUsers() {
        FormBody form = RequestFormBuilder.toForm(AdminUsergroupsRemoveUsersRequest.builder()
                .id("S0604QSJC")
                .users(Arrays.asList("U060R4BJ4", "U060RNRCZ"))
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("id"));
        assertThat(form.value(0), is("S0604QSJC"));
        assertThat(form.name(1), is("users"));
        assertThat(form.value(1), is("U060R4BJ4,U060RNRCZ"));
    }

    @Test
    public void adminUsergroupsUploadUsers() {
        MultipartBody form = RequestFormBuilder.toMultipartBody(AdminUsergroupsUploadUsersRequest.builder()
                .id("S0604QSJC")
                .fileData("U060R4BJ4,\n".getBytes(StandardCharsets.UTF_8))
                .build()).setType(MultipartBody.FORM).build();
        assertThat(form.parts().size(), is(2));
        assertThat(form.part(0).headers().get("Content-Disposition"), is("form-data; name=\"id\""));
        assertThat(form.part(1).headers().get("Content-Disposition"), is("form-data; name=\"file\"; filename=\"file\""));
    }

    @Test
    public void adminUsersAccessPause() {
        FormBody form = RequestFormBuilder.toForm(AdminUsersAccessPauseRequest.builder()
                .userIds(Arrays.asList("U1111AAA111", "U222BBB222"))
                .reason("Seasonal break")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("user_ids"));
        assertThat(form.value(0), is("U1111AAA111,U222BBB222"));
        assertThat(form.name(1), is("reason"));
        assertThat(form.value(1), is("Seasonal break"));
    }

    @Test
    public void adminUsersAccessResume() {
        FormBody form = RequestFormBuilder.toForm(AdminUsersAccessResumeRequest.builder()
                .userIds(Arrays.asList("U1111AAA111", "U222BBB222"))
                .reason("Back from break")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("user_ids"));
        assertThat(form.value(0), is("U1111AAA111,U222BBB222"));
        assertThat(form.name(1), is("reason"));
        assertThat(form.value(1), is("Back from break"));
    }

    @Test
    public void adminUsersAccessResumeUserIdsOnly() {
        FormBody form = RequestFormBuilder.toForm(AdminUsersAccessResumeRequest.builder()
                .userIds(Arrays.asList("U1111AAA111"))
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("user_ids"));
        assertThat(form.value(0), is("U1111AAA111"));
    }

    @Test
    public void adminUsersAccessResumeWithoutUserIds() {
        FormBody form = RequestFormBuilder.toForm(AdminUsersAccessResumeRequest.builder()
                .reason("Back from break")
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("reason"));
        assertThat(form.value(0), is("Back from break"));
    }

    @Test
    public void adminUsersDeactivate() {
        FormBody form = RequestFormBuilder.toForm(AdminUsersDeactivateRequest.builder()
                .userId("W12345678")
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("user_id"));
        assertThat(form.value(0), is("W12345678"));
    }

    @Test
    public void adminWorkflowsSearchCollaboratorIds() {
        FormBody form = RequestFormBuilder.toForm(AdminWorkflowsSearchRequest.builder()
                .collaboratorIds(Arrays.asList("U0123456789", "W0123456789"))
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("collaborator_ids"));
        assertThat(form.value(0), is("U0123456789,W0123456789"));
    }

    @Test
    public void adminWorkflowsTriggersTypesPermissionsLookup() {
        FormBody form = RequestFormBuilder.toForm(AdminWorkflowsTriggersTypesPermissionsLookupRequest.builder()
                .triggerTypeIds(Arrays.asList("FTT01", "FTT02", "FTT03"))
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("trigger_type_ids"));
        assertThat(form.value(0), is("FTT01,FTT02,FTT03"));
    }

    @Test
    public void adminWorkflowsTriggersTypesPermissionsSet() {
        FormBody form = RequestFormBuilder.toForm(AdminWorkflowsTriggersTypesPermissionsSetRequest.builder()
                .id("FTT01")
                .visibility("named_entities")
                .userIds(Arrays.asList("U00000001", "U00000002"))
                .teamIds(Arrays.asList("T00000001", "T00000002"))
                .orgIds(Arrays.asList("E00000001"))
                .permissions(AdminWorkflowsTriggersTypesPermissionsSetRequest.Permissions.builder()
                        .permissions(Collections.singletonMap("trigger_type", AdminWorkflowsTriggersTypesPermissionsSetRequest.Permission.builder()
                                .visibility("named_entities")
                                .userIds(Arrays.asList("U00000001", "U00000002"))
                                .teamIds(Arrays.asList("T00000001"))
                                .build()))
                        .build())
                .build()).build();
        assertThat(form.size(), is(6));
        assertThat(form.name(0), is("id"));
        assertThat(form.value(0), is("FTT01"));
        assertThat(form.name(1), is("visibility"));
        assertThat(form.value(1), is("named_entities"));
        assertThat(form.name(2), is("user_ids"));
        assertThat(form.value(2), is("U00000001,U00000002"));
        assertThat(form.name(3), is("team_ids"));
        assertThat(form.value(3), is("T00000001,T00000002"));
        assertThat(form.name(4), is("org_ids"));
        assertThat(form.value(4), is("E00000001"));
        assertThat(form.name(5), is("permissions"));
        assertThat(form.value(5), is("{\"permissions\":{\"trigger_type\":{\"visibility\":\"named_entities\",\"user_ids\":[\"U00000001\",\"U00000002\"],\"team_ids\":[\"T00000001\"]}}}"));
    }

    @Test
    public void adminWorkflowsTriggersTypesPermissionsSetEmptyIds() {
        FormBody form = RequestFormBuilder.toForm(AdminWorkflowsTriggersTypesPermissionsSetRequest.builder()
                .id("FTT01")
                .visibility("everyone")
                .userIds(Collections.emptyList())
                .teamIds(Collections.emptyList())
                .orgIds(Collections.emptyList())
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("id"));
        assertThat(form.name(1), is("visibility"));
    }

    @Test
    public void agentsConversationsSetPropertiesPrStatus() {
        for (String prStatus : Arrays.asList("open", "")) {
            FormBody form = RequestFormBuilder.toForm(AgentsConversationsSetPropertiesRequest.builder()
                    .codeChannel(AgentsConversationsSetPropertiesRequest.CodeChannel.builder()
                            .prStatus(prStatus)
                            .build())
                    .build()).build();
            assertThat(form.size(), is(1));
            assertThat(form.name(0), is("code_channel"));
            assertThat(form.value(0), is("{\"pr_status\":\"" + prStatus + "\"}"));
        }
    }

    @Test
    public void agentsConversationsSetPropertiesTitleAndStatus() {
        FormBody form = RequestFormBuilder.toForm(AgentsConversationsSetPropertiesRequest.builder()
                .channelId("C0123456789")
                .title("Fix the flaky test")
                .status("processing")
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(1), is("title"));
        assertThat(form.value(1), is("Fix the flaky test"));
        assertThat(form.name(2), is("status"));
        assertThat(form.value(2), is("processing"));
    }

    @Test
    public void agentsConversationsSetViewFileIdAndListId() {
        FormBody html = RequestFormBuilder.toForm(AgentsConversationsSetViewRequest.builder()
                .viewKey("reports/coverage.html")
                .fileId("F1234567890")
                .build()).build();
        assertThat(html.size(), is(2));
        assertThat(html.name(1), is("file_id"));
        assertThat(html.value(1), is("F1234567890"));

        FormBody list = RequestFormBuilder.toForm(AgentsConversationsSetViewRequest.builder()
                .type("list")
                .listId("F1234567890")
                .build()).build();
        assertThat(list.size(), is(2));
        assertThat(list.name(1), is("list_id"));
        assertThat(list.value(1), is("F1234567890"));
    }

    @Test
    public void appsAuthExternalDelete() {
        FormBody form = RequestFormBuilder.toForm(AppsAuthExternalDeleteRequest.builder()
                .appId("A12345")
                .providerKey("google")
                .externalTokenId("Et12345ABCDE")
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A12345"));
        assertThat(form.name(1), is("provider_key"));
        assertThat(form.value(1), is("google"));
        assertThat(form.name(2), is("external_token_id"));
        assertThat(form.value(2), is("Et12345ABCDE"));
    }

    @Test
    public void appsAuthExternalGet() {
        FormBody form = RequestFormBuilder.toForm(AppsAuthExternalGetRequest.builder()
                .externalTokenId("Et12345ABCDE")
                .forceRefresh(true)
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("external_token_id"));
        assertThat(form.value(0), is("Et12345ABCDE"));
        assertThat(form.name(1), is("force_refresh"));
        assertThat(form.value(1), is("1"));
    }

    @Test
    public void appsCollaboratorsAdd() {
        FormBody form = RequestFormBuilder.toForm(AppsCollaboratorsAddRequest.builder()
                .appId("A12345")
                .userId("U12345")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A12345"));
        assertThat(form.name(1), is("user_id"));
        assertThat(form.value(1), is("U12345"));
    }

    @Test
    public void appsCollaboratorsList() {
        FormBody form = RequestFormBuilder.toForm(AppsCollaboratorsListRequest.builder()
                .appId("A12345")
                .limit(1)
                .cursor("dXNlcjpVMDYxTkZUVDI=")
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A12345"));
        assertThat(form.name(1), is("limit"));
        assertThat(form.value(1), is("1"));
        assertThat(form.name(2), is("cursor"));
        assertThat(form.value(2), is("dXNlcjpVMDYxTkZUVDI="));
    }

    @Test
    public void appsCollaboratorsRemove() {
        FormBody form = RequestFormBuilder.toForm(AppsCollaboratorsRemoveRequest.builder()
                .appId("A12345")
                .userId("U12345")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A12345"));
        assertThat(form.name(1), is("user_id"));
        assertThat(form.value(1), is("U12345"));
    }

    @Test
    public void appsConnectManager() {
        FormBody form = RequestFormBuilder.toForm(AppsConnectManagerRequest.builder()
                .appId("A12345678")
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A12345678"));
    }

    @Test
    public void appsDisconnectManager() {
        FormBody form = RequestFormBuilder.toForm(AppsDisconnectManagerRequest.builder()
                .appId("A12345678")
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A12345678"));
    }

    @Test
    public void appsManagedInstall() {
        FormBody form = RequestFormBuilder.toForm(AppsManagedInstallRequest.builder()
                .appId("A12345678")
                .teamIds(Arrays.asList("T00000001", "T00000002"))
                .botScopes(Arrays.asList("chat:write", "commands"))
                .userScopes(Arrays.asList("search:read"))
                .requestApproval(true)
                .approvalRequestReason("Install the example app")
                .build()).build();
        assertThat(form.size(), is(6));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A12345678"));
        assertThat(form.name(1), is("team_ids"));
        assertThat(form.value(1), is("T00000001,T00000002"));
        assertThat(form.name(2), is("bot_scopes"));
        assertThat(form.value(2), is("chat:write,commands"));
        assertThat(form.name(3), is("user_scopes"));
        assertThat(form.value(3), is("search:read"));
        assertThat(form.name(4), is("request_approval"));
        assertThat(form.value(4), is("1"));
        assertThat(form.name(5), is("approval_request_reason"));
        assertThat(form.value(5), is("Install the example app"));
    }

    @Test
    public void appsManagedInstall_org() {
        FormBody form = RequestFormBuilder.toForm(AppsManagedInstallRequest.builder()
                .appId("A12345678")
                .teamId("E00000001")
                .excludeFutureWorkspaces(true)
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A12345678"));
        assertThat(form.name(1), is("team_id"));
        assertThat(form.value(1), is("E00000001"));
        assertThat(form.name(2), is("exclude_future_workspaces"));
        assertThat(form.value(2), is("1"));
    }

    @Test
    public void appsManagedPermissionsSetSpecificUsers() {
        FormBody form = RequestFormBuilder.toForm(AppsManagedPermissionsSetRequest.builder()
                .appId("A0123456789")
                .permissions("specific_users")
                .userIds(Arrays.asList("U0123456789", "U0234567890"))
                .usergroupIds(Arrays.asList("S0123456789"))
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(2), is("user_ids"));
        assertThat(form.value(2), is("U0123456789,U0234567890"));
        assertThat(form.name(3), is("usergroup_ids"));
        assertThat(form.value(3), is("S0123456789"));
    }

    @Test
    public void appsManagedTeamAccessRevoke() {
        FormBody form = RequestFormBuilder.toForm(AppsManagedTeamAccessRevokeRequest.builder()
                .appId("A12345678")
                .teamIds(Arrays.asList("T00000001", "T00000002"))
                .excludeFutureWorkspaces(true)
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A12345678"));
        assertThat(form.name(1), is("team_ids"));
        assertThat(form.value(1), is("T00000001,T00000002"));
        assertThat(form.name(2), is("exclude_future_workspaces"));
        assertThat(form.value(2), is("1"));
    }

    @Test
    public void appsManifestCreateTeamId() {
        FormBody form = RequestFormBuilder.toForm(AppsManifestCreateRequest.builder()
                .manifestAsString("{}")
                .teamId("T0123456789")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("team_id"));
        assertThat(form.value(1), is("T0123456789"));
    }

    @Test
    public void bookmarksListIncludeFolders() {
        FormBody omitted = RequestFormBuilder.toForm(BookmarksListRequest.builder().build()).build();
        assertThat(omitted.size(), is(0));

        for (Boolean include : Arrays.asList(true, false)) {
            FormBody form = RequestFormBuilder.toForm(BookmarksListRequest.builder()
                    .includeFolders(include).build()).build();
            assertThat(form.size(), is(1));
            assertThat(form.name(0), is("include_folders"));
            assertThat(form.value(0), is(include ? "1" : "0"));
        }
    }

    @Test
    public void chatAppendStreamChunks() {
        FormBody form = RequestFormBuilder.toForm(ChatAppendStreamRequest.builder()
                .channel("C0123456789")
                .ts("1721609600.123456")
                .chunks(Arrays.asList(PlanUpdateChunk.builder()
                        .title("The new and improved plan")
                        .build()))
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(2), is("chunks"));
        assertThat(form.value(2), is("[{\"type\":\"plan_update\",\"title\":\"The new and improved plan\"}]"));
    }

    @Test
    public void chatPostMessageUnfurlAppLinksAndCurrentDraftLastUpdatedTs() {
        List<String> omitted = new ArrayList<>();
        FormBody defaults = RequestFormBuilder.toForm(ChatPostMessageRequest.builder().build()).build();
        for (int i = 0; i < defaults.size(); i++) {
            omitted.add(defaults.name(i));
        }
        assertThat(omitted.contains("unfurl_app_links"), is(false));
        assertThat(omitted.contains("current_draft_last_updated_ts"), is(false));

        FormBody form = RequestFormBuilder.toForm(ChatPostMessageRequest.builder()
                .unfurlAppLinks(false)
                .currentDraftLastUpdatedTs("1524523204.000192")
                .build()).build();
        List<String> fieldNames = new ArrayList<>();
        for (int i = 0; i < form.size(); i++) {
            fieldNames.add(form.name(i));
        }
        assertThat(form.value(fieldNames.indexOf("unfurl_app_links")), is("0"));
        assertThat(form.value(fieldNames.indexOf("current_draft_last_updated_ts")), is("1524523204.000192"));
    }

    @Test
    public void chatStartStreamChunks() {
        FormBody form = RequestFormBuilder.toForm(ChatStartStreamRequest.builder()
                .channel("C0123456789")
                .threadTs("1721609600.123456")
                .chunks(Arrays.asList(
                        MarkdownTextChunk.builder()
                                .text("We love Sandra")
                                .build(),
                        TaskUpdateChunk.builder()
                                .id("unique_task_id")
                                .title("Remind Sandra how amazing she is")
                                .hideTitle(false)
                                .icon(SlackIconObject.builder().name("star").build())
                                .status("pending")
                                .details("wow such good details")
                                .output("amazing output here")
                                .sources(Arrays.asList(UrlSourceElement.builder()
                                        .text("Example.com")
                                        .url("https://example.com")
                                        .build()))
                                .build(),
                        PlanUpdateChunk.builder()
                                .title("The new and improved plan")
                                .build(),
                        BlocksChunk.builder()
                                .blocks(Arrays.asList(SectionBlock.builder()
                                        .text(PlainTextObject.builder().text("The plan outline").build())
                                        .build()))
                                .build()))
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(2), is("chunks"));
        assertThat(form.value(2), is("["
                + "{\"type\":\"markdown_text\",\"text\":\"We love Sandra\"},"
                + "{\"type\":\"task_update\",\"id\":\"unique_task_id\",\"title\":\"Remind Sandra how amazing she is\","
                + "\"hide_title\":false,\"icon\":{\"type\":\"icon\",\"name\":\"star\"},\"status\":\"pending\","
                + "\"details\":\"wow such good details\",\"output\":\"amazing output here\","
                + "\"sources\":[{\"type\":\"url\",\"url\":\"https://example.com\",\"text\":\"Example.com\"}]},"
                + "{\"type\":\"plan_update\",\"title\":\"The new and improved plan\"},"
                + "{\"type\":\"blocks\",\"blocks\":[{\"type\":\"section\",\"text\":{\"type\":\"plain_text\",\"text\":\"The plan outline\"}}]}"
                + "]"));
    }

    @Test
    public void chatStartStreamTaskDisplayMode() {
        FormBody omitted = RequestFormBuilder.toForm(ChatStartStreamRequest.builder()
                .channel("C0123456789")
                .threadTs("1721609600.123456")
                .build()).build();
        assertThat(omitted.size(), is(2));

        FormBody form = RequestFormBuilder.toForm(ChatStartStreamRequest.builder()
                .channel("C0123456789")
                .threadTs("1721609600.123456")
                .taskDisplayMode("plan")
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(2), is("task_display_mode"));
        assertThat(form.value(2), is("plan"));
    }

    @Test
    public void chatStopStreamChunks() {
        FormBody form = RequestFormBuilder.toForm(ChatStopStreamRequest.builder()
                .channel("C0123456789")
                .ts("1721609600.123456")
                .chunks(Arrays.asList(TaskUpdateChunk.builder()
                        .id("unique_task_id")
                        .status("complete")
                        .build()))
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(2), is("chunks"));
        assertThat(form.value(2), is("[{\"type\":\"task_update\",\"id\":\"unique_task_id\",\"status\":\"complete\"}]"));
    }

    @Test
    public void conversationsOpenPreventCreation() {
        FormBody form = RequestFormBuilder.toForm(ConversationsOpenRequest.builder()
                .users(Arrays.asList("U0123456789", "U9876543210"))
                .preventCreation(true)
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(2), is("prevent_creation"));
        assertThat(form.value(2), is("1"));
    }

    @Test
    public void conversationsRequestSharedInviteApproveChannelId() {
        FormBody form = RequestFormBuilder.toForm(ConversationsRequestSharedInviteApproveRequest.builder()
                .inviteId("I12345")
                .channelId("C12345")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("channel_id"));
        assertThat(form.value(1), is("C12345"));
    }

    @Test
    public void filesCompleteUploadExternalAuthorship() {
        FormBody form = RequestFormBuilder.toForm(FilesCompleteUploadExternalRequest.builder()
                .username("My Bot")
                .iconUrl("http://lorempixel.com/48/48")
                .iconEmoji(":chart_with_upwards_trend:")
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("username"));
        assertThat(form.value(0), is("My Bot"));
        assertThat(form.name(1), is("icon_url"));
        assertThat(form.value(1), is("http://lorempixel.com/48/48"));
        assertThat(form.name(2), is("icon_emoji"));
        assertThat(form.value(2), is(":chart_with_upwards_trend:"));
    }

    @Test
    public void filesInfoCursorAndLimit() {
        FormBody form = RequestFormBuilder.toForm(FilesInfoRequest.builder()
                .file("F2147483862")
                .cursor("dXNlcjpVMDYxTkZUVDI=")
                .limit(20)
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(1), is("cursor"));
        assertThat(form.value(1), is("dXNlcjpVMDYxTkZUVDI="));
        assertThat(form.name(2), is("limit"));
        assertThat(form.value(2), is("20"));
    }

    @Test
    public void filesRemoteUpdateFile() throws Exception {
        MultipartBody body = RequestFormBuilder.toMultipartBody(FilesRemoteUpdateRequest.builder()
                .file("F2147483862")
                .build()).setType(MultipartBody.FORM).build();
        assertThat(body.size(), is(1));
        assertThat(body.part(0).headers().get("Content-Disposition"), is("form-data; name=\"file\""));
        Buffer value = new Buffer();
        body.part(0).body().writeTo(value);
        assertThat(value.readUtf8(), is("F2147483862"));
    }

    @Test
    public void conversationsAcceptSharedInviteFreeTrialAccepted() {
        FormBody form = RequestFormBuilder.toForm(ConversationsAcceptSharedInviteRequest.builder()
                .channelName("puppies-r-us")
                .freeTrialAccepted(true)
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("free_trial_accepted"));
        assertThat(form.value(1), is("1"));
    }

    @Test
    public void conversationsAcceptSharedInviteFreeTrialAccept() {
        FormBody form = RequestFormBuilder.toForm(ConversationsAcceptSharedInviteRequest.builder()
                .channelName("puppies-r-us")
                .freeTrialAccept(true)
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("free_trial_accepted"));
        assertThat(form.value(1), is("1"));
    }

    @Test
    public void conversationsAcceptSharedInviteFreeTrialAcceptedOverFreeTrialAccept() {
        FormBody form = RequestFormBuilder.toForm(ConversationsAcceptSharedInviteRequest.builder()
                .channelName("puppies-r-us")
                .freeTrialAccept(true)
                .freeTrialAccepted(false)
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("free_trial_accepted"));
        assertThat(form.value(1), is("0"));
    }

    @Test
    public void functionsDistributionsPermissionsAdd() {
        FormBody form = RequestFormBuilder.toForm(FunctionsDistributionsPermissionsAddRequest.builder()
                .functionId("Fn12345")
                .functionCallbackId("my_function")
                .functionAppId("A12345")
                .userIds(Arrays.asList("U1234", "U2345"))
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(0), is("function_id"));
        assertThat(form.value(0), is("Fn12345"));
        assertThat(form.name(1), is("function_callback_id"));
        assertThat(form.value(1), is("my_function"));
        assertThat(form.name(2), is("function_app_id"));
        assertThat(form.value(2), is("A12345"));
        assertThat(form.name(3), is("user_ids"));
        assertThat(form.value(3), is("U1234,U2345"));
    }

    @Test
    public void functionsDistributionsPermissionsList() {
        FormBody form = RequestFormBuilder.toForm(FunctionsDistributionsPermissionsListRequest.builder()
                .functionId("Fn12345")
                .functionCallbackId("my_function")
                .functionAppId("A12345")
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("function_id"));
        assertThat(form.value(0), is("Fn12345"));
        assertThat(form.name(1), is("function_callback_id"));
        assertThat(form.value(1), is("my_function"));
        assertThat(form.name(2), is("function_app_id"));
        assertThat(form.value(2), is("A12345"));
    }

    @Test
    public void functionsDistributionsPermissionsRemove() {
        FormBody form = RequestFormBuilder.toForm(FunctionsDistributionsPermissionsRemoveRequest.builder()
                .functionId("Fn12345")
                .functionCallbackId("my_function")
                .functionAppId("A12345")
                .userIds(Arrays.asList("U1234", "U2345"))
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(0), is("function_id"));
        assertThat(form.value(0), is("Fn12345"));
        assertThat(form.name(1), is("function_callback_id"));
        assertThat(form.value(1), is("my_function"));
        assertThat(form.name(2), is("function_app_id"));
        assertThat(form.value(2), is("A12345"));
        assertThat(form.name(3), is("user_ids"));
        assertThat(form.value(3), is("U1234,U2345"));
    }

    @Test
    public void functionsDistributionsPermissionsSet() {
        FormBody form = RequestFormBuilder.toForm(FunctionsDistributionsPermissionsSetRequest.builder()
                .functionId("Fn12345")
                .functionCallbackId("my_function")
                .functionAppId("A12345")
                .permissionType("named_entities")
                .userIds(Arrays.asList("U1234", "U2345"))
                .teamIds(Arrays.asList("T00000001", "T00000002"))
                .orgIds(Arrays.asList("E00000001", "E00000002"))
                .build()).build();
        assertThat(form.size(), is(7));
        assertThat(form.name(0), is("function_id"));
        assertThat(form.value(0), is("Fn12345"));
        assertThat(form.name(1), is("function_callback_id"));
        assertThat(form.value(1), is("my_function"));
        assertThat(form.name(2), is("function_app_id"));
        assertThat(form.value(2), is("A12345"));
        assertThat(form.name(3), is("permission_type"));
        assertThat(form.value(3), is("named_entities"));
        assertThat(form.name(4), is("user_ids"));
        assertThat(form.value(4), is("U1234,U2345"));
        assertThat(form.name(5), is("team_ids"));
        assertThat(form.value(5), is("T00000001,T00000002"));
        assertThat(form.name(6), is("org_ids"));
        assertThat(form.value(6), is("E00000001,E00000002"));
    }

    @Test
    public void functionsWorkflowsStepsList() {
        FormBody form = RequestFormBuilder.toForm(FunctionsWorkflowsStepsListRequest.builder()
                .functionId("Fn010N")
                .workflowId("WfABC123")
                .workflow("#/workflows/my_workflow_callback_id")
                .workflowAppId("AABC123")
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(0), is("function_id"));
        assertThat(form.value(0), is("Fn010N"));
        assertThat(form.name(1), is("workflow_id"));
        assertThat(form.value(1), is("WfABC123"));
        assertThat(form.name(2), is("workflow"));
        assertThat(form.value(2), is("#/workflows/my_workflow_callback_id"));
        assertThat(form.name(3), is("workflow_app_id"));
        assertThat(form.value(3), is("AABC123"));
    }

    @Test
    public void functionsWorkflowsStepsResponsesExport() {
        FormBody form = RequestFormBuilder.toForm(FunctionsWorkflowsStepsResponsesExportRequest.builder()
                .stepId("0")
                .workflowId("WfABC123")
                .workflow("#/workflows/my_workflow_callback_id")
                .workflowAppId("AABC123")
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(0), is("step_id"));
        assertThat(form.value(0), is("0"));
        assertThat(form.name(1), is("workflow_id"));
        assertThat(form.value(1), is("WfABC123"));
        assertThat(form.name(2), is("workflow"));
        assertThat(form.value(2), is("#/workflows/my_workflow_callback_id"));
        assertThat(form.name(3), is("workflow_app_id"));
        assertThat(form.value(3), is("AABC123"));
    }

    @Test
    public void oauthV2BeginShortTokenRotation() {
        FormBody form = RequestFormBuilder.toForm(OAuthV2BeginShortTokenRotationRequest.builder()
                .clientId("4123121235.9872358710")
                .clientSecret("e1b9e11dfcd19c1982d5de12921e17e8c")
                .token("xoxp-12345-67890-1928471-abcdefg")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("client_id"));
        assertThat(form.value(0), is("4123121235.9872358710"));
        assertThat(form.name(1), is("client_secret"));
        assertThat(form.value(1), is("e1b9e11dfcd19c1982d5de12921e17e8c"));
    }

    @Test
    public void oauthV2CompleteShortTokenRotation() {
        FormBody form = RequestFormBuilder.toForm(OAuthV2CompleteShortTokenRotationRequest.builder()
                .clientId("4123121235.9872358710")
                .clientSecret("e1b9e11dfcd19c1982d5de12921e17e8c")
                .token("xoxp-12345-67890-1928471-abcdefg")
                .newToken("xoxp-12345-67890-1928471-qemwiiwglagjacakvqbvbfkmvbsvsuzn")
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("client_id"));
        assertThat(form.value(0), is("4123121235.9872358710"));
        assertThat(form.name(1), is("client_secret"));
        assertThat(form.value(1), is("e1b9e11dfcd19c1982d5de12921e17e8c"));
        assertThat(form.name(2), is("new_token"));
        assertThat(form.value(2), is("xoxp-12345-67890-1928471-qemwiiwglagjacakvqbvbfkmvbsvsuzn"));
    }

    @Test
    public void slackListsDownloadGetJsonOptions() {
        FormBody form = RequestFormBuilder.toForm(SlackListsDownloadGetRequest.builder()
                .listId("F1234ABCD")
                .jobId("LeF1234ABCD")
                .format("json")
                .includeThreads(true)
                .includeAttachments(false)
                .includeArchived(true)
                .build()).build();
        assertThat(form.size(), is(6));
        assertThat(form.name(2), is("format"));
        assertThat(form.value(2), is("json"));
        assertThat(form.name(3), is("include_threads"));
        assertThat(form.value(3), is("1"));
        assertThat(form.name(4), is("include_attachments"));
        assertThat(form.value(4), is("0"));
        assertThat(form.name(5), is("include_archived"));
        assertThat(form.value(5), is("1"));
    }

    @Test
    public void slackListsDownloadStartJsonOptions() {
        FormBody form = RequestFormBuilder.toForm(SlackListsDownloadStartRequest.builder()
                .listId("F1234ABCD")
                .format("json")
                .includeThreads(true)
                .includeAttachments(true)
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(1), is("format"));
        assertThat(form.value(1), is("json"));
        assertThat(form.name(2), is("include_threads"));
        assertThat(form.value(2), is("1"));
        assertThat(form.name(3), is("include_attachments"));
        assertThat(form.value(3), is("1"));
    }

    @Test
    public void slackListsItemsListViewId() {
        FormBody form = RequestFormBuilder.toForm(SlackListsItemsListRequest.builder()
                .listId("F1234ABCD")
                .viewId("View0123ABCD")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("view_id"));
        assertThat(form.value(1), is("View0123ABCD"));
    }

    @Test
    public void teamExternalTeamsListCursor() {
        FormBody form = RequestFormBuilder.toForm(TeamExternalTeamsListRequest.builder()
                .cursor("T123ABC456")
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("cursor"));
        assertThat(form.value(0), is("T123ABC456"));
    }

    @Test
    public void teamInfoSlackbotAvailability() {
        FormBody omitted = RequestFormBuilder.toForm(TeamInfoRequest.builder().build()).build();
        assertThat(omitted.size(), is(0));

        for (Boolean include : Arrays.asList(true, false)) {
            FormBody form = RequestFormBuilder.toForm(TeamInfoRequest.builder()
                    .includeSlackbotAvailability(include).build()).build();
            assertThat(form.size(), is(1));
            assertThat(form.name(0), is("include_slackbot_availability"));
            assertThat(form.value(0), is(include ? "1" : "0"));
        }
    }

    @Test
    public void teamIntegrationLogsAppId() {
        FormBody form = RequestFormBuilder.toForm(TeamIntegrationLogsRequest.builder()
                .appId("A0123456789")
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("app_id"));
        assertThat(form.value(0), is("A0123456789"));
    }

    @Test
    public void todosCreateFreeTextAndMessage() {
        FormBody freeText = RequestFormBuilder.toForm(TodosCreateRequest.builder()
                .title("Book travel for the offsite")
                .dateDue(4294967295L).build()).build();
        assertThat(freeText.size(), is(2));
        assertThat(freeText.name(0), is("title"));
        assertThat(freeText.value(0), is("Book travel for the offsite"));
        assertThat(freeText.name(1), is("date_due"));
        assertThat(freeText.value(1), is("4294967295"));

        FormBody message = RequestFormBuilder.toForm(TodosCreateRequest.builder()
                .channelId("C0123456789")
                .messageTs("1752969600.000200").build()).build();
        assertThat(message.size(), is(2));
        assertThat(message.name(0), is("channel_id"));
        assertThat(message.value(0), is("C0123456789"));
        assertThat(message.name(1), is("message_ts"));
        assertThat(message.value(1), is("1752969600.000200"));
    }

    @Test
    public void todosListOptions() {
        FormBody form = RequestFormBuilder.toForm(TodosListRequest.builder()
                .status("all")
                .sortBy("date_created")
                .sortDirection("desc")
                .limit(50)
                .cursor("dXNlcjpVMDYxTkZUVDI=").build()).build();
        assertThat(form.size(), is(5));
        assertThat(form.name(0), is("status"));
        assertThat(form.value(0), is("all"));
        assertThat(form.name(1), is("sort_by"));
        assertThat(form.value(1), is("date_created"));
        assertThat(form.name(2), is("sort_direction"));
        assertThat(form.value(2), is("desc"));
        assertThat(form.name(3), is("limit"));
        assertThat(form.value(3), is("50"));
        assertThat(form.name(4), is("cursor"));
        assertThat(form.value(4), is("dXNlcjpVMDYxTkZUVDI="));
    }

    @Test
    public void todosUpdateOptions() {
        FormBody cleared = RequestFormBuilder.toForm(TodosUpdateRequest.builder()
                .todoId("bWVzc2FnZTpDMDEyMzQ1Njc4OToxNzUyODk5OTk5LjAwMDEwMDo")
                .dateDue(0L).build()).build();
        assertThat(cleared.size(), is(2));
        assertThat(cleared.name(0), is("todo_id"));
        assertThat(cleared.value(0), is("bWVzc2FnZTpDMDEyMzQ1Njc4OToxNzUyODk5OTk5LjAwMDEwMDo"));
        assertThat(cleared.name(1), is("date_due"));
        assertThat(cleared.value(1), is("0"));

        FormBody snoozed = RequestFormBuilder.toForm(TodosUpdateRequest.builder()
                .todoId("bWFudWFsOlRkMDlBQkNERUY")
                .status("snoozed")
                .title("Book travel for the offsite")
                .dateSnoozedUntil(4294967295L).build()).build();
        assertThat(snoozed.size(), is(4));
        assertThat(snoozed.name(0), is("todo_id"));
        assertThat(snoozed.value(0), is("bWFudWFsOlRkMDlBQkNERUY"));
        assertThat(snoozed.name(1), is("status"));
        assertThat(snoozed.value(1), is("snoozed"));
        assertThat(snoozed.name(2), is("title"));
        assertThat(snoozed.value(2), is("Book travel for the offsite"));
        assertThat(snoozed.name(3), is("date_snoozed_until"));
        assertThat(snoozed.value(3), is("4294967295"));
    }

    @Test
    public void usergroupsCreateAdditionalChannelsAndEnableSection() {
        FormBody form = RequestFormBuilder.toForm(UsergroupsCreateRequest.builder()
                .name("My Test Team")
                .additionalChannels(Arrays.asList("C0123456789", "C0234567890"))
                .enableSection(true)
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(1), is("additional_channels"));
        assertThat(form.value(1), is("C0123456789,C0234567890"));
        assertThat(form.name(3), is("enable_section"));
        assertThat(form.value(3), is("1"));
    }

    @Test
    public void usergroupsUpdateAdditionalChannelsAndEnableSection() {
        FormBody form = RequestFormBuilder.toForm(UsergroupsUpdateRequest.builder()
                .usergroup("S0614TZR7")
                .additionalChannels(Arrays.asList("C0123456789", "C0234567890"))
                .enableSection(false)
                .build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(1), is("additional_channels"));
        assertThat(form.value(1), is("C0123456789,C0234567890"));
        assertThat(form.name(3), is("enable_section"));
        assertThat(form.value(3), is("0"));
    }

    @Test
    public void usergroupsUsersUpdateAdditionalChannelsAndIsShared() {
        FormBody form = RequestFormBuilder.toForm(UsergroupsUsersUpdateRequest.builder()
                .usergroup("S0614TZR7")
                .users(Arrays.asList("U060R4BJ4", "U060RNRCZ"))
                .additionalChannels(Arrays.asList("C0123456789"))
                .isShared(true)
                .build()).build();
        assertThat(form.size(), is(5));
        assertThat(form.name(3), is("additional_channels"));
        assertThat(form.value(3), is("C0123456789"));
        assertThat(form.name(4), is("is_shared"));
        assertThat(form.value(4), is("1"));
    }

    @Test
    public void usersConversationsExcludeMuted() {
        FormBody form = RequestFormBuilder.toForm(UsersConversationsRequest.builder()
                .excludeMuted(true)
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("exclude_archived"));
        assertThat(form.value(0), is("0"));
        assertThat(form.name(1), is("exclude_muted"));
        assertThat(form.value(1), is("1"));
    }

    @Test
    public void workflowsTriggersPermissionsAdd() {
        FormBody form = RequestFormBuilder.toForm(WorkflowsTriggersPermissionsAddRequest.builder()
                .triggerId("Ft0000000001")
                .userIds(Arrays.asList("U0000000001", "U0000000002"))
                .channelIds(Arrays.asList("C0000000001", "C0000000002"))
                .teamIds(Arrays.asList("T0000000001", "T0000000002"))
                .orgIds(Arrays.asList("E00000001", "E00000002"))
                .build()).build();
        assertThat(form.size(), is(5));
        assertThat(form.name(0), is("trigger_id"));
        assertThat(form.value(0), is("Ft0000000001"));
        assertThat(form.name(1), is("user_ids"));
        assertThat(form.value(1), is("U0000000001,U0000000002"));
        assertThat(form.name(2), is("channel_ids"));
        assertThat(form.value(2), is("C0000000001,C0000000002"));
        assertThat(form.name(3), is("team_ids"));
        assertThat(form.value(3), is("T0000000001,T0000000002"));
        assertThat(form.name(4), is("org_ids"));
        assertThat(form.value(4), is("E00000001,E00000002"));
    }

    @Test
    public void workflowsTriggersPermissionsList() {
        FormBody form = RequestFormBuilder.toForm(WorkflowsTriggersPermissionsListRequest.builder()
                .triggerId("Ft0000000001")
                .build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("trigger_id"));
        assertThat(form.value(0), is("Ft0000000001"));
    }

    @Test
    public void workflowsTriggersPermissionsRemove() {
        FormBody form = RequestFormBuilder.toForm(WorkflowsTriggersPermissionsRemoveRequest.builder()
                .triggerId("Ft0000000001")
                .userIds(Arrays.asList("U0000000001", "U0000000002"))
                .channelIds(Arrays.asList("C0000000001", "C0000000002"))
                .teamIds(Arrays.asList("T0000000001", "T0000000002"))
                .orgIds(Arrays.asList("E00000001", "E00000002"))
                .build()).build();
        assertThat(form.size(), is(5));
        assertThat(form.name(0), is("trigger_id"));
        assertThat(form.value(0), is("Ft0000000001"));
        assertThat(form.name(1), is("user_ids"));
        assertThat(form.value(1), is("U0000000001,U0000000002"));
        assertThat(form.name(2), is("channel_ids"));
        assertThat(form.value(2), is("C0000000001,C0000000002"));
        assertThat(form.name(3), is("team_ids"));
        assertThat(form.value(3), is("T0000000001,T0000000002"));
        assertThat(form.name(4), is("org_ids"));
        assertThat(form.value(4), is("E00000001,E00000002"));
    }

    @Test
    public void workflowsTriggersPermissionsRemove_channelsOnly() {
        FormBody form = RequestFormBuilder.toForm(WorkflowsTriggersPermissionsRemoveRequest.builder()
                .triggerId("Ft0000000001")
                .channelIds(Arrays.asList("C0000000001"))
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("trigger_id"));
        assertThat(form.value(0), is("Ft0000000001"));
        assertThat(form.name(1), is("channel_ids"));
        assertThat(form.value(1), is("C0000000001"));
    }

    @Test
    public void workflowsTriggersPermissionsSet() {
        FormBody form = RequestFormBuilder.toForm(WorkflowsTriggersPermissionsSetRequest.builder()
                .triggerId("Ft0000000001")
                .permissionType("named_entities")
                .userIds(Arrays.asList("U0000000001", "U0000000002"))
                .channelIds(Arrays.asList("C0000000001", "C0000000002"))
                .teamIds(Arrays.asList("T0000000001", "T0000000002"))
                .orgIds(Arrays.asList("E00000001", "E00000002"))
                .build()).build();
        assertThat(form.size(), is(6));
        assertThat(form.name(0), is("trigger_id"));
        assertThat(form.value(0), is("Ft0000000001"));
        assertThat(form.name(1), is("permission_type"));
        assertThat(form.value(1), is("named_entities"));
        assertThat(form.name(2), is("user_ids"));
        assertThat(form.value(2), is("U0000000001,U0000000002"));
        assertThat(form.name(3), is("channel_ids"));
        assertThat(form.value(3), is("C0000000001,C0000000002"));
        assertThat(form.name(4), is("team_ids"));
        assertThat(form.value(4), is("T0000000001,T0000000002"));
        assertThat(form.name(5), is("org_ids"));
        assertThat(form.value(5), is("E00000001,E00000002"));
    }

    @Test
    public void testChatPostMessageFieldsAreSerializedOnce() {
        FormBody form = RequestFormBuilder.toForm(ChatPostMessageRequest.builder()
                .channel("C1234567890")
                .text("A threaded reply")
                .threadTs("1234567890.123456")
                .parse("none")
                .metadataAsString("{\"event_type\":\"test\",\"event_payload\":{}}")
                .blocksAsString("[]")
                .attachmentsAsString("[]")
                .username("Test bot")
                .asUser(false)
                .iconUrl("https://example.com/icon.png")
                .iconEmoji(":wave:")
                .build()).build();

        List<String> fieldNames = new ArrayList<>();
        for (int i = 0; i < form.size(); i++) {
            fieldNames.add(form.name(i));
        }
        assertThat(fieldNames, containsInAnyOrder(
                "channel", "thread_ts", "text", "parse", "link_names", "mrkdwn", "metadata",
                "blocks", "attachments", "unfurl_links", "unfurl_media", "username", "as_user",
                "icon_url", "icon_emoji", "reply_broadcast"));
        assertThat(form.value(fieldNames.indexOf("thread_ts")), is("1234567890.123456"));
    }

    @Test
    public void testAllFormsSerializeFieldNamesOnce() throws ReflectiveOperationException {
        int checked = 0;
        Method[] methods = RequestFormBuilder.class.getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::toString));
        for (Method method : methods) {
            if (!method.getName().equals("toForm")) {
                continue;
            }
            checked++;
            assertUniqueFormFields(method, "all fields", Collections.emptySet());

            // JSON strings take precedence over objects, so an all-fields request skips those object paths.
            Set<String> jsonFields = new HashSet<>();
            for (Field field : method.getParameterTypes()[0].getDeclaredFields()) {
                if (isJsonString(field)) {
                    jsonFields.add(field.getName());
                }
            }
            if (!jsonFields.isEmpty()) {
                assertUniqueFormFields(method, "structured inputs", jsonFields);
            }

            if (method.getParameterTypes()[0] == ChatPostMessageRequest.class) {
                // Legacy metadata takes precedence over both event-and-entity representations.
                assertUniqueFormFields(method, "event and entity JSON", new HashSet<>(Arrays.asList(
                        "metadataAsString", "metadata")));
                Set<String> omitted = new HashSet<>(jsonFields);
                omitted.add("metadata");
                assertUniqueFormFields(method, "event and entity object", omitted);
            }
            if (method.getParameterTypes()[0] == UsersProfileSetRequest.class) {
                assertUniqueFormFields(method, "single profile field", Collections.singleton("profile"));
            }
            for (Field field : method.getParameterTypes()[0].getDeclaredFields()) {
                if (field.getName().equals("documentContent")) {
                    assertUniqueFormFields(method, "markdown", Collections.singleton("documentContent"));
                }
            }
        }
        assertTrue("No toForm methods found", checked > 0);
    }

    @Test
    public void adminSlackbotSkillsPublishSkillIds() {
        FormBody form = RequestFormBuilder.toForm(AdminSlackbotSkillsPublishRequest.builder()
                .skillIds(Arrays.asList("F0123ABCD", "F0456EFGH")).build()).build();
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("skill_ids"));
        assertThat(form.value(0), is("F0123ABCD,F0456EFGH"));
    }

    @Test
    public void slackbotFeedbackListWindow() {
        FormBody form = RequestFormBuilder.toForm(SlackbotFeedbackListRequest.builder()
                .since(1790000000L)
                .until(1791221500L)
                .limit(100)
                .cursor("dGVhbTpDMDYxRkE1UEI=").build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(0), is("since"));
        assertThat(form.value(0), is("1790000000"));
        assertThat(form.name(1), is("until"));
        assertThat(form.value(1), is("1791221500"));
        assertThat(form.name(2), is("limit"));
        assertThat(form.value(2), is("100"));
        assertThat(form.name(3), is("cursor"));
        assertThat(form.value(3), is("dGVhbTpDMDYxRkE1UEI="));
    }

    @Test
    public void slackbotSkillSetsItemsSkillIds() {
        FormBody addition = RequestFormBuilder.toForm(SlackbotSkillSetsItemsAddRequest.builder()
                .skillSetId("F0789IJKL")
                .skillIds(Arrays.asList("F0123ABCD", "F0456EFGH")).build()).build();
        assertThat(addition.size(), is(2));
        assertThat(addition.name(0), is("skill_set_id"));
        assertThat(addition.value(0), is("F0789IJKL"));
        assertThat(addition.name(1), is("skill_ids"));
        assertThat(addition.value(1), is("F0123ABCD,F0456EFGH"));

        FormBody removal = RequestFormBuilder.toForm(SlackbotSkillSetsItemsRemoveRequest.builder()
                .skillSetId("F0789IJKL")
                .skillIds(Collections.singletonList("F0123ABCD")).build()).build();
        assertThat(removal.size(), is(2));
        assertThat(removal.name(1), is("skill_ids"));
        assertThat(removal.value(1), is("F0123ABCD"));
    }

    @Test
    public void slackbotSkillSetsUpdateDescription() {
        FormBody omitted = RequestFormBuilder.toForm(SlackbotSkillSetsUpdateRequest.builder()
                .skillSetId("F0789IJKL").build()).build();
        assertThat(omitted.size(), is(1));
        assertThat(omitted.name(0), is("skill_set_id"));

        FormBody cleared = RequestFormBuilder.toForm(SlackbotSkillSetsUpdateRequest.builder()
                .skillSetId("F0789IJKL").description("").build()).build();
        assertThat(cleared.size(), is(2));
        assertThat(cleared.name(1), is("description"));
        assertThat(cleared.value(1), is(""));
    }

    @Test
    public void slackbotSkillsCreateCustomCategoryId() {
        FormBody form = RequestFormBuilder.toForm(SlackbotSkillsCreateRequest.builder()
                .displayName("Weekly digest")
                .customCategoryId("Cc0123ABCD")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("custom_category_id"));
        assertThat(form.value(1), is("Cc0123ABCD"));
    }

    @Test
    public void slackbotSkillsLibraryAppId() {
        FormBody add = RequestFormBuilder.toForm(SlackbotSkillsLibraryAddRequest.builder()
                .skillId("F0123ABCD")
                .appId("A0123ABCD")
                .build()).build();
        assertThat(add.size(), is(2));
        assertThat(add.name(1), is("app_id"));
        assertThat(add.value(1), is("A0123ABCD"));

        FormBody remove = RequestFormBuilder.toForm(SlackbotSkillsLibraryRemoveRequest.builder()
                .skillId("F0123ABCD")
                .appId("A0123ABCD")
                .build()).build();
        assertThat(remove.size(), is(2));
        assertThat(remove.name(1), is("app_id"));
        assertThat(remove.value(1), is("A0123ABCD"));
    }

    @Test
    public void slackbotSkillsListCustomCategoryIdAndAppId() {
        FormBody form = RequestFormBuilder.toForm(SlackbotSkillsListRequest.builder()
                .filter("library")
                .customCategoryId("Cc0123ABCD")
                .appId("A0123ABCD")
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(1), is("custom_category_id"));
        assertThat(form.value(1), is("Cc0123ABCD"));
        assertThat(form.name(2), is("app_id"));
        assertThat(form.value(2), is("A0123ABCD"));
    }

    @Test
    public void slackbotSkillsUpdateMcpServers() {
        FormBody omitted = RequestFormBuilder.toForm(SlackbotSkillsUpdateRequest.builder()
                .skillId("F0123ABCD").build()).build();
        assertThat(omitted.size(), is(1));
        assertThat(omitted.name(0), is("skill_id"));

        FormBody cleared = RequestFormBuilder.toForm(SlackbotSkillsUpdateRequest.builder()
                .skillId("F0123ABCD").mcpServers(Collections.emptyList()).build()).build();
        assertThat(cleared.size(), is(2));
        assertThat(cleared.name(1), is("mcp_servers"));
        assertThat(cleared.value(1), is("[]"));

        FormBody declared = RequestFormBuilder.toForm(SlackbotSkillsUpdateRequest.builder()
                .skillId("F0123ABCD")
                .mcpServers(Arrays.asList(SlackbotSkillsUpdateRequest.McpServer.builder()
                        .serviceType("app")
                        .appId("A0123ABCD")
                        .serverId("Amcp0456EFGH")
                        .build()))
                .build()).build();
        assertThat(declared.name(1), is("mcp_servers"));
        assertThat(declared.value(1), is("[{\"service_type\":\"app\",\"app_id\":\"A0123ABCD\",\"server_id\":\"Amcp0456EFGH\"}]"));
    }

    @Test
    public void slackbotSkillsUpdateCustomCategoryId() {
        FormBody form = RequestFormBuilder.toForm(SlackbotSkillsUpdateRequest.builder()
                .skillId("F0123ABCD")
                .customCategoryId("Cc0123ABCD")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("custom_category_id"));
        assertThat(form.value(1), is("Cc0123ABCD"));
    }

    @Test
    public void slackbotTracesListWindow() {
        FormBody form = RequestFormBuilder.toForm(SlackbotTracesListRequest.builder()
                .since(1790000000L)
                .until(1791221500L)
                .limit(1000)
                .cursor("dGVhbTpDMDYxRkE1UEI=").build()).build();
        assertThat(form.size(), is(4));
        assertThat(form.name(0), is("since"));
        assertThat(form.value(0), is("1790000000"));
        assertThat(form.name(1), is("until"));
        assertThat(form.value(1), is("1791221500"));
        assertThat(form.name(2), is("limit"));
        assertThat(form.value(2), is("1000"));
        assertThat(form.name(3), is("cursor"));
        assertThat(form.value(3), is("dGVhbTpDMDYxRkE1UEI="));
    }

    @Test
    public void entityAcknowledgeCommentActionComment() {
        FormBody form = RequestFormBuilder.toForm(EntityAcknowledgeCommentActionRequest.builder()
                .triggerId("1234567890123.1234567890123.abcdef01234567890abcdef012345689")
                .comment(EntityComment.builder()
                        .id("comment-identifier-002")
                        .sender(EntityMetadata.EntityPayload.User.builder().userId("U123456789").build())
                        .timestamp(1741164358)
                        .comment(EntityComment.Content.builder().value("Plain text comment").format("markdown").build())
                        .build())
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("trigger_id"));
        assertThat(form.name(1), is("comment"));
        assertThat(form.value(1), is("{\"comment\":{\"format\":\"markdown\",\"value\":\"Plain text comment\"},"
                + "\"id\":\"comment-identifier-002\","
                + "\"sender\":{\"user_id\":\"U123456789\"},"
                + "\"timestamp\":1741164358}"));
    }

    @Test
    public void entityAcknowledgeCommentActionError() {
        FormBody form = RequestFormBuilder.toForm(EntityAcknowledgeCommentActionRequest.builder()
                .triggerId("1234567890123.1234567890123.abcdef01234567890abcdef012345689")
                .error("The comment could not be saved")
                .build()).build();
        assertThat(form.size(), is(2));
        assertThat(form.name(1), is("error"));
        assertThat(form.value(1), is("The comment could not be saved"));
    }

    @Test
    public void entityPresentCommentsComments() {
        FormBody form = RequestFormBuilder.toForm(EntityPresentCommentsRequest.builder()
                .comments(Arrays.asList(EntityComment.builder()
                        .comment(EntityComment.Content.builder()
                                .blocks(RichTextBlock.builder()
                                        .elements(Arrays.asList(RichTextSectionElement.builder()
                                                .elements(Arrays.asList(RichTextSectionElement.Text.builder()
                                                        .text("Check out these different block types with paragraph breaks between them:\n\n")
                                                        .build()))
                                                .build()))
                                        .build())
                                .build())
                        .id("comment-identifier-001")
                        .sender(EntityMetadata.EntityPayload.User.builder().userId("U123456789").build())
                        .timestamp(1741164235)
                        .replyUsers(Arrays.asList(EntityMetadata.EntityPayload.User.builder().userId("U234567890").build()))
                        .build()))
                .triggerId("1234567890123.1234567890123.abcdef01234567890abcdef012345689")
                .canPostComment(true)
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(0), is("comments"));
        assertThat(form.value(0), is("[{\"comment\":{\"blocks\":{\"type\":\"rich_text\",\"elements\":[{\"type\":\"rich_text_section\",\"elements\":["
                + "{\"type\":\"text\",\"text\":\"Check out these different block types with paragraph breaks between them:\\n\\n\"}]}]}},"
                + "\"id\":\"comment-identifier-001\","
                + "\"sender\":{\"user_id\":\"U123456789\"},"
                + "\"timestamp\":1741164235,"
                + "\"reply_users\":[{\"user_id\":\"U234567890\"}]}]"));
        assertThat(form.name(1), is("trigger_id"));
        assertThat(form.name(2), is("can_post_comment"));
        assertThat(form.value(2), is("1"));
    }

    @Test
    public void entityPresentCommentsError() {
        FormBody form = RequestFormBuilder.toForm(EntityPresentCommentsRequest.builder()
                .comments(Collections.emptyList())
                .triggerId("1234567890123.1234567890123.abcdef01234567890abcdef012345689")
                .error(EntityPresentDetailsRequest.Error.builder()
                        .status("custom")
                        .customMessage("The comments could not be loaded")
                        .build())
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(2), is("error"));
        assertThat(form.value(2), is("{\"status\":\"custom\",\"custom_message\":\"The comments could not be loaded\"}"));
    }

    @Test
    public void entityPresentDetailsError() {
        FormBody form = RequestFormBuilder.toForm(EntityPresentDetailsRequest.builder()
                .triggerId("1234567890123.1234567890123.abcdef01234567890abcdef012345689")
                .error(EntityPresentDetailsRequest.Error.builder()
                        .status("custom")
                        .customMessage("The details could not be loaded")
                        .build())
                .build()).build();
        assertThat(form.size(), is(3));
        assertThat(form.name(2), is("error"));
        assertThat(form.value(2), is("{\"status\":\"custom\",\"custom_message\":\"The details could not be loaded\"}"));
    }

    @Test
    public void testBlocksJsonSerialization() {
        // GIVEN
        List<LayoutBlock> blocks = new ArrayList<>();
        blocks.add(MyTestBlock.builder().build());

        ChatPostMessageRequest chatPostMessageRequest = ChatPostMessageRequest.builder().build();
        chatPostMessageRequest.setBlocks(blocks);

        // WHEN
        FormBody form = RequestFormBuilder.toForm(chatPostMessageRequest).build();

        // THEN
        final int blocksIndexInForm = 2;
        assertThat(form.name(blocksIndexInForm), is("blocks"));
        assertThat(form.value(blocksIndexInForm), is("[{\"type\":\"myTestBlock\"}]"));
    }

    @Test
    public void testEmptyListJsonSerialization() {
        // GIVEN
        List<LayoutBlock> blocks = new ArrayList<>();

        ChatPostMessageRequest chatPostMessageRequest = ChatPostMessageRequest.builder().build();
        chatPostMessageRequest.setBlocks(blocks);

        // WHEN
        FormBody form = RequestFormBuilder.toForm(chatPostMessageRequest).build();

        // THEN
        final int blocksIndexInForm = 2;
        assertThat(form.name(blocksIndexInForm), is("blocks"));
        assertThat(form.value(blocksIndexInForm), is("[]"));
    }

    @Test
    public void testBlocksJsonSerializationWithInnerClassInit() {
        // GIVEN
        ChatPostMessageRequest chatPostMessageRequest = ChatPostMessageRequest.builder().build();
        chatPostMessageRequest.setBlocks(new ArrayList<LayoutBlock>() {{
            add(MyTestBlock.builder().build());
        }});

        // WHEN
        FormBody form = RequestFormBuilder.toForm(chatPostMessageRequest).build();

        // THEN
        final int blocksIndexInForm = 2;
        assertThat(form.name(blocksIndexInForm), is("blocks"));
        assertThat(form.value(blocksIndexInForm), is("[{\"type\":\"myTestBlock\"}]"));
    }

    @Test
    public void testAttachmentsJsonSerializationWithInnerClassInit() {
        // GIVEN
        ChatPostMessageRequest chatPostMessageRequest = ChatPostMessageRequest.builder().build();
        chatPostMessageRequest.setAttachments(new ArrayList<Attachment>() {{
            add(Attachment.builder().build());
        }});

        // WHEN
        FormBody form = RequestFormBuilder.toForm(chatPostMessageRequest).build();

        // THEN
        final int attachmentIndexInForm = 2;
        assertThat(form.name(attachmentIndexInForm), is("attachments"));
        assertThat(form.value(attachmentIndexInForm), is("[{}]"));
    }

    @Test
    public void testUserAuthBlocksJsonSerializationWithInnerClassInit() {
        // GIVEN
        ChatUnfurlRequest chatUnfurlRequest = ChatUnfurlRequest.builder().build();
        chatUnfurlRequest.setUserAuthBlocks(new ArrayList<LayoutBlock>() {{
            add(MyTestBlock.builder().build());
        }});

        // WHEN
        FormBody form = RequestFormBuilder.toForm(chatUnfurlRequest).build();

        // THEN
        final int userAuthBlocksIndexInFrom = 1;
        assertThat(form.name(userAuthBlocksIndexInFrom), is("user_auth_blocks"));
        assertThat(form.value(userAuthBlocksIndexInFrom), is("[{\"type\":\"myTestBlock\"}]"));
    }

    @Test
    public void testUsersJsonSerializationWithInnerClassInit() {
        // GIVEN
        CallParticipant participant = CallParticipant.builder().build();
        participant.setDisplayName("Bill");

        CallsAddRequest callsAddRequest = CallsAddRequest.builder().build();
        callsAddRequest.setUsers(new ArrayList<CallParticipant>() {{
            add(participant);
        }});

        // WHEN
        FormBody form = RequestFormBuilder.toForm(callsAddRequest).build();

        // THEN
        final int usersIndexInFrom = 0;
        assertThat(form.name(usersIndexInFrom), is("users"));
        assertThat(form.value(usersIndexInFrom), is("[{\"display_name\":\"Bill\"}]"));
    }

    @Test
    public void testUnfurlsJsonSerializationWithInnerClassInit() {
        // GIVEN
        ChatUnfurlRequest chatUnfurlRequest = ChatUnfurlRequest.builder().build();
        chatUnfurlRequest.setUnfurls(new HashMap<String, ChatUnfurlRequest.UnfurlDetail>() {{
            put("key", ChatUnfurlRequest.UnfurlDetail.builder().build());
        }});

        // WHEN
        FormBody form = RequestFormBuilder.toForm(chatUnfurlRequest).build();

        // THEN
        final int userAuthBlocksIndexInFrom = 0;
        assertThat(form.name(userAuthBlocksIndexInFrom), is("unfurls"));
        assertThat(form.value(userAuthBlocksIndexInFrom), is("{\"key\":{}}"));
    }

    @Test
    public void testUnfurlsJsonSerialization() {
        // GIVEN
        Map<String, ChatUnfurlRequest.UnfurlDetail> unfurls = new HashMap<>();
        unfurls.put("key", ChatUnfurlRequest.UnfurlDetail.builder().build());

        ChatUnfurlRequest chatUnfurlRequest = ChatUnfurlRequest.builder().build();
        chatUnfurlRequest.setUnfurls(unfurls);

        // WHEN
        FormBody form = RequestFormBuilder.toForm(chatUnfurlRequest).build();

        // THEN
        final int userAuthBlocksIndexInFrom = 0;
        assertThat(form.name(userAuthBlocksIndexInFrom), is("unfurls"));
        assertThat(form.value(userAuthBlocksIndexInFrom), is("{\"key\":{}}"));
    }

    @Test
    public void testAppsUserConnectionBulkUpdateUserIdsJsonSerialization() {
        // GIVEN
        AppsUserConnectionBulkUpdateRequest request = AppsUserConnectionBulkUpdateRequest.builder()
                .connectedUserIds(Arrays.asList("U1", "U2"))
                .disconnectedUserIds(Arrays.asList("U3"))
                .build();

        // WHEN
        FormBody form = RequestFormBuilder.toForm(request).build();

        // THEN
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("connected_user_ids"));
        assertThat(form.value(0), is("[\"U1\",\"U2\"]"));
        assertThat(form.name(1), is("disconnected_user_ids"));
        assertThat(form.value(1), is("[\"U3\"]"));
    }

    @Test
    public void testAppsUserConnectionBulkUpdateOmitsMissingUserIds() {
        // GIVEN
        AppsUserConnectionBulkUpdateRequest request = AppsUserConnectionBulkUpdateRequest.builder()
                .disconnectedUserIds(Arrays.asList("U3"))
                .build();

        // WHEN
        FormBody form = RequestFormBuilder.toForm(request).build();

        // THEN
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("disconnected_user_ids"));
    }

    @Test
    public void testAppsUserConnectionRequestAuthPrimaryProviderJsonSerialization() {
        // GIVEN
        AppsUserConnectionRequestAuthRequest request = AppsUserConnectionRequestAuthRequest.builder()
                .triggerId("T1")
                .primaryProvider(AppsUserConnectionRequestAuthRequest.PrimaryProvider.builder()
                        .value("github")
                        .name(PlainTextObject.builder().text("GitHub").build())
                        .isConnected(false)
                        .connectedIdentity(PlainTextObject.builder().text("octocat").build())
                        .accessory(OverflowMenuElement.builder()
                                .actionId("menu")
                                .options(Arrays.asList(
                                        OptionObject.builder().text(PlainTextObject.builder().text("Switch").build()).value("switch").build(),
                                        OptionObject.builder().text(PlainTextObject.builder().text("Disconnect").build()).value("disconnect").build()))
                                .build())
                        .build())
                .build();

        // WHEN
        FormBody form = RequestFormBuilder.toForm(request).build();

        // THEN
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("trigger_id"));
        assertThat(form.value(0), is("T1"));
        assertThat(form.name(1), is("primary_provider"));
        assertThat(form.value(1), is("{\"value\":\"github\","
                + "\"name\":{\"type\":\"plain_text\",\"text\":\"GitHub\"},"
                + "\"is_connected\":false,"
                + "\"connected_identity\":{\"type\":\"plain_text\",\"text\":\"octocat\"},"
                + "\"accessory\":{\"type\":\"overflow\",\"action_id\":\"menu\",\"options\":["
                + "{\"text\":{\"type\":\"plain_text\",\"text\":\"Switch\"},\"value\":\"switch\"},"
                + "{\"text\":{\"type\":\"plain_text\",\"text\":\"Disconnect\"},\"value\":\"disconnect\"}]}}"));
    }

    @Test
    public void testAppsUserConnectionRequestAuthPrimaryProviderAsStringTakesPrecedence() {
        // GIVEN
        AppsUserConnectionRequestAuthRequest request = AppsUserConnectionRequestAuthRequest.builder()
                .userId("U1")
                .primaryProvider(AppsUserConnectionRequestAuthRequest.PrimaryProvider.builder().value("ignored").build())
                .primaryProviderAsString("{\"value\":\"github\"}")
                .build();

        // WHEN
        FormBody form = RequestFormBuilder.toForm(request).build();

        // THEN
        assertThat(form.size(), is(2));
        assertThat(form.name(0), is("user_id"));
        assertThat(form.name(1), is("primary_provider"));
        assertThat(form.value(1), is("{\"value\":\"github\"}"));
    }

    @Test
    public void testAssistantSearchContextSerialization() {
        // GIVEN
        AssistantSearchContextRequest request = AssistantSearchContextRequest.builder()
                .query("project gizmo")
                .actionToken("xoxe-123")
                .channelTypes(new ArrayList<String>() {{
                    add("public_channel");
                    add("private_channel");
                }})
                .contentTypes(new ArrayList<String>() {{
                    add("messages");
                    add("files");
                }})
                .includeBots(true)
                .includeDeletedUsers(false)
                .before(1717200000)
                .after(1717113600)
                .includeContextMessages(true)
                .contextChannelId("C12345678")
                .cursor("dXNlcjpVMDYxTkZUVDI=")
                .limit(10)
                .sort("timestamp")
                .sortDir("desc")
                .includeMessageBlocks(true)
                .highlight(false)
                .termClauses(new ArrayList<String>() {{
                    add("launch");
                    add("milestone");
                }})
                .modifiers("from:@sergei")
                .includeArchivedChannels(true)
                .disableSemanticSearch(false)
                .build();

        // WHEN
        FormBody form = RequestFormBuilder.toForm(request).build();

        // THEN
        assertThat(form.size(), is(20));
        assertThat(form.name(0), is("query"));
        assertThat(form.value(0), is("project gizmo"));
        assertThat(form.name(1), is("action_token"));
        assertThat(form.value(1), is("xoxe-123"));
        assertThat(form.name(2), is("channel_types"));
        assertThat(form.value(2), is("public_channel,private_channel"));
        assertThat(form.name(3), is("content_types"));
        assertThat(form.value(3), is("messages,files"));
        assertThat(form.name(4), is("include_bots"));
        assertThat(form.value(4), is("1"));
        assertThat(form.name(5), is("include_deleted_users"));
        assertThat(form.value(5), is("0"));
        assertThat(form.name(6), is("before"));
        assertThat(form.value(6), is("1717200000"));
        assertThat(form.name(7), is("after"));
        assertThat(form.value(7), is("1717113600"));
        assertThat(form.name(8), is("include_context_messages"));
        assertThat(form.value(8), is("1"));
        assertThat(form.name(9), is("context_channel_id"));
        assertThat(form.value(9), is("C12345678"));
        assertThat(form.name(10), is("cursor"));
        assertThat(form.value(10), is("dXNlcjpVMDYxTkZUVDI="));
        assertThat(form.name(11), is("limit"));
        assertThat(form.value(11), is("10"));
        assertThat(form.name(12), is("sort"));
        assertThat(form.value(12), is("timestamp"));
        assertThat(form.name(13), is("sort_dir"));
        assertThat(form.value(13), is("desc"));
        assertThat(form.name(14), is("include_message_blocks"));
        assertThat(form.value(14), is("1"));
        assertThat(form.name(15), is("highlight"));
        assertThat(form.value(15), is("0"));
        assertThat(form.name(16), is("term_clauses"));
        assertThat(form.value(16), is("[\"launch\",\"milestone\"]"));
        assertThat(form.name(17), is("modifiers"));
        assertThat(form.value(17), is("from:@sergei"));
        assertThat(form.name(18), is("include_archived_channels"));
        assertThat(form.value(18), is("1"));
        assertThat(form.name(19), is("disable_semantic_search"));
        assertThat(form.value(19), is("0"));
    }

    @Test
    public void testAssistantSearchContextSkipsNullJsonClauses() {
        // GIVEN
        AssistantSearchContextRequest request = AssistantSearchContextRequest.builder()
                .query("project gizmo")
                .build();

        // WHEN
        FormBody form = RequestFormBuilder.toForm(request).build();

        // THEN
        assertThat(form.size(), is(1));
        assertThat(form.name(0), is("query"));
        assertThat(form.value(0), is("project gizmo"));
    }

    private static void assertUniqueFormFields(Method toForm, String input, Set<String> omittedFields)
            throws ReflectiveOperationException {
        Class<?> requestType = toForm.getParameterTypes()[0];
        Object builder = requestType.getMethod("builder").invoke(null);
        Object request = builder.getClass().getMethod("build").invoke(builder);
        for (Field field : requestType.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers()) || omittedFields.contains(field.getName())) {
                continue;
            }
            field.setAccessible(true);
            if (isJsonString(field)) {
                String name = field.getName();
                String objectFieldName = name.startsWith("raw")
                        ? Introspector.decapitalize(name.substring(3))
                        : name.substring(0, name.length() - "AsString".length());
                Type objectType = requestType.getDeclaredField(objectFieldName).getGenericType();
                field.set(request, GSON.toJson(sampleValue(objectType)));
            } else {
                field.set(request, sampleValue(field.getGenericType()));
            }
        }

        FormBody form = FormBody.Builder.class.cast(toForm.invoke(null, request)).build();
        Set<String> names = new HashSet<>();
        for (int i = 0; i < form.size(); i++) {
            assertTrue(requestType.getSimpleName() + " / " + input + ": duplicate form field " + form.name(i),
                    names.add(form.name(i)));
        }
    }

    private static boolean isJsonString(Field field) {
        return field.getType() == String.class
                && (field.getName().endsWith("AsString") || field.getName().startsWith("raw"));
    }

    private static Object sampleValue(Type type) {
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterized = (ParameterizedType) type;
            Type[] arguments = parameterized.getActualTypeArguments();
            if (parameterized.getRawType() == List.class) {
                return Collections.singletonList(sampleValue(arguments[0]));
            }
            if (parameterized.getRawType() == Map.class) {
                return Collections.singletonMap(sampleValue(arguments[0]), sampleValue(arguments[1]));
            }
        }
        if (type instanceof WildcardType) {
            return sampleValue(((WildcardType) type).getUpperBounds()[0]);
        }
        if (type == String.class || type == Object.class) {
            return "value";
        }
        if (type == boolean.class || type == Boolean.class) {
            return true;
        }
        if (type == int.class || type == Integer.class) {
            return 1;
        }
        if (type == Long.class) {
            return 1L;
        }
        if (type == byte[].class) {
            return new byte[] {1};
        }
        if (type == File.class) {
            // FilesUploadRequest also supports multipart; toForm only reads its text fields.
            return new File("unused-by-toForm");
        }
        if (type == LayoutBlock.class) {
            return DividerBlock.builder().build();
        }
        if (type == Chunk.class) {
            return MarkdownTextChunk.builder().text("value").build();
        }
        if (type == Attachment.class) {
            return Attachment.builder().fallback("fallback").build();
        }
        if (type == EntityMetadata.class) {
            return EntityMetadata.builder().entityPayload(EntityMetadata.EntityPayload.builder().build()).build();
        }
        if (type == ChatUnfurlRequest.UnfurlMetadata.class) {
            return ChatUnfurlRequest.UnfurlMetadata.builder().entities(new EntityMetadata[0]).build();
        }
        if (type == Message.EventAndEntityMetadata.class) {
            return Message.EventAndEntityMetadata.builder().entities(new EntityMetadata[0]).build();
        }
        if (type instanceof Class) {
            Class<?> valueType = (Class<?>) type;
            if (valueType.isEnum()) {
                return valueType.getEnumConstants()[0];
            }
            if (valueType.getName().startsWith("com.slack.api.")
                    && !valueType.isInterface() && !Modifier.isAbstract(valueType.getModifiers())) {
                // Nested JSON contents do not affect the outer form's field names.
                return GSON.fromJson("{}", valueType);
            }
        }
        throw new AssertionError("Add a sample value for request field type: " + type);
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    private static class MyTestBlock implements LayoutBlock {
        public static final String TYPE = "myTestBlock";
        private final String type = TYPE;
        private String blockId;
    }
}
