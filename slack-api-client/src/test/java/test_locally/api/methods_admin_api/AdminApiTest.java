package test_locally.api.methods_admin_api;

import com.google.gson.Gson;
import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.admin.analytics.AdminAnalyticsGetFileResponse;
import com.slack.api.methods.response.admin.analytics.channels.AdminAnalyticsChannelsActivityResponse;
import com.slack.api.methods.response.admin.analytics.channels.AdminAnalyticsChannelsMetadataResponse;
import com.slack.api.methods.response.admin.analytics.members.AdminAnalyticsMembersActivityResponse;
import com.slack.api.methods.response.admin.analytics.members.AdminAnalyticsMembersMetadataResponse;
import com.slack.api.methods.response.admin.analytics.messages.AdminAnalyticsMessagesActivityResponse;
import com.slack.api.methods.response.admin.analytics.messages.AdminAnalyticsMessagesMetadataResponse;
import com.slack.api.methods.response.admin.analytics.slackbot.AdminAnalyticsSlackbotSkillsResponse;
import com.slack.api.methods.response.admin.analytics.slackbot.AdminAnalyticsSlackbotToolsResponse;
import com.slack.api.methods.response.admin.apps.mcp.servers.AdminAppsMcpServersListResponse;
import com.slack.api.methods.response.admin.apps.mcp.servers.permissions.AdminAppsMcpServersPermissionsListResponse;
import com.slack.api.methods.response.admin.apps.mcp.servers.permissions.AdminAppsMcpServersPermissionsSetResponse;
import com.slack.api.methods.response.admin.apps.permissions.AdminAppsPermissionsAddResponse;
import com.slack.api.methods.response.admin.audit.anomaly.allow.AdminAuditAnomalyAllowGetItemResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsAddUsersResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsCreateResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsFetchResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsUploadUsersResponse;
import com.slack.api.methods.response.admin.users.access.AdminUsersAccessPauseResponse;
import com.slack.api.methods.response.admin.users.access.AdminUsersAccessResumeResponse;
import com.slack.api.methods.response.admin.workflows.triggers.types.permissions.AdminWorkflowsTriggersTypesPermissionsLookupResponse;
import com.slack.api.util.json.GsonFactory;
import config.SlackTestConfig;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import util.MockSlackApiServer;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static util.MockSlackApi.ValidToken;

public class AdminApiTest {

    MockSlackApiServer server = new MockSlackApiServer();
    SlackConfig config = new SlackConfig();
    Slack slack = Slack.getInstance(config);

    @Before
    public void setup() throws Exception {
        server.start();
        config.setMethodsEndpointUrlPrefix(server.getMethodsEndpointPrefix());
    }

    @After
    public void tearDown() throws Exception {
        server.stop();
    }

    @Test
    public void adminAnalytics() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        AdminAnalyticsGetFileResponse response = methods.adminAnalyticsGetFile(r -> r.date("2020-10-20").type("member"));
        assertThat(response.isOk(), is(true));
        assertThat(response.getFileStream(), is(nullValue()));
    }

    @Test
    public void adminAnalyticsChannels() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminAnalyticsChannelsActivity(r -> r
                .date("2026-09-30")
                .teamId("T1234567890")
                .privacy("all")
                .channelIds(Arrays.asList("C0123ABCD", "C0456EFGH"))
                .cursor("Y2hhbm5lbHNfYWN0aXZpdHk6QW9JSUtqWTA=")
                .limit(100)).isOk(), is(true));
        assertThat(methods.adminAnalyticsChannelsMetadata(r -> r
                .teamId("T1234567890")
                .privacy("all")
                .query("launch")
                .cursor("Y2hhbm5lbHNfbWV0YWRhdGE6QW9JSUtqWTA=")
                .limit(100)).isOk(), is(true));
    }

    @Test
    public void adminAnalyticsChannelsActivityResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"date\": \"2026-09-30\",\n" +
                "  \"available_date_range\": {\n" +
                "    \"start_date\": \"2025-11-01\",\n" +
                "    \"end_date\": \"2026-09-30\"\n" +
                "  },\n" +
                "  \"channels\": [\n" +
                "    {\n" +
                "      \"channel_id\": \"C0123ABCD\",\n" +
                "      \"team_id\": \"T0123ABCD\",\n" +
                "      \"message_count\": 42,\n" +
                "      \"member_message_count\": 40,\n" +
                "      \"members_who_posted_count\": 15,\n" +
                "      \"reaction_count\": 30,\n" +
                "      \"members_who_reacted_count\": 12,\n" +
                "      \"members_who_viewed_count\": 80,\n" +
                "      \"huddle_count\": 2\n" +
                "    }\n" +
                "  ],\n" +
                "  \"total_count\": 860,\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"Y2hhbm5lbHNfYWN0aXZpdHk6QW9JSUtqWTA=\"\n" +
                "  }\n" +
                "}\n";
        AdminAnalyticsChannelsActivityResponse response = gson.fromJson(json, AdminAnalyticsChannelsActivityResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getDate(), is("2026-09-30"));
        assertThat(response.getAvailableDateRange().getStartDate(), is("2025-11-01"));
        assertThat(response.getAvailableDateRange().getEndDate(), is("2026-09-30"));
        assertThat(response.getChannels().get(0).getChannelId(), is("C0123ABCD"));
        assertThat(response.getChannels().get(0).getTeamId(), is("T0123ABCD"));
        assertThat(response.getChannels().get(0).getMessageCount(), is(42));
        assertThat(response.getChannels().get(0).getMemberMessageCount(), is(40));
        assertThat(response.getChannels().get(0).getMembersWhoPostedCount(), is(15));
        assertThat(response.getChannels().get(0).getReactionCount(), is(30));
        assertThat(response.getChannels().get(0).getMembersWhoReactedCount(), is(12));
        assertThat(response.getChannels().get(0).getMembersWhoViewedCount(), is(80));
        assertThat(response.getChannels().get(0).getHuddleCount(), is(2));
        assertThat(response.getTotalCount(), is(860));
        assertThat(response.getResponseMetadata().getNextCursor(), is("Y2hhbm5lbHNfYWN0aXZpdHk6QW9JSUtqWTA="));
    }

    @Test
    public void adminAnalyticsChannelsMetadataResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"date\": \"2026-09-30\",\n" +
                "  \"channels\": [\n" +
                "    {\n" +
                "      \"channel_id\": \"C0123ABCD\",\n" +
                "      \"team_id\": \"T0123ABCD\",\n" +
                "      \"name\": \"launch-planning\",\n" +
                "      \"topic\": \"Launch on Oct 15\",\n" +
                "      \"purpose\": \"Coordinating the fall launch\",\n" +
                "      \"date_created\": 1693526400,\n" +
                "      \"is_private\": false,\n" +
                "      \"is_ext_shared\": false,\n" +
                "      \"is_org_shared\": false,\n" +
                "      \"total_member_count\": 120,\n" +
                "      \"full_member_count\": 110,\n" +
                "      \"guest_member_count\": 10,\n" +
                "      \"date_last_message_posted\": 1790798400\n" +
                "    }\n" +
                "  ],\n" +
                "  \"total_count\": 3,\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"Y2hhbm5lbHNfbWV0YWRhdGE6QW9JSUtqWTA=\"\n" +
                "  }\n" +
                "}\n";
        AdminAnalyticsChannelsMetadataResponse response = gson.fromJson(json, AdminAnalyticsChannelsMetadataResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getDate(), is("2026-09-30"));
        assertThat(response.getChannels().get(0).getChannelId(), is("C0123ABCD"));
        assertThat(response.getChannels().get(0).getTeamId(), is("T0123ABCD"));
        assertThat(response.getChannels().get(0).getName(), is("launch-planning"));
        assertThat(response.getChannels().get(0).getTopic(), is("Launch on Oct 15"));
        assertThat(response.getChannels().get(0).getPurpose(), is("Coordinating the fall launch"));
        assertThat(response.getChannels().get(0).getDateCreated(), is(1693526400L));
        assertThat(response.getChannels().get(0).getIsPrivate(), is(false));
        assertThat(response.getChannels().get(0).getIsExtShared(), is(false));
        assertThat(response.getChannels().get(0).getIsOrgShared(), is(false));
        assertThat(response.getChannels().get(0).getTotalMemberCount(), is(120));
        assertThat(response.getChannels().get(0).getFullMemberCount(), is(110));
        assertThat(response.getChannels().get(0).getGuestMemberCount(), is(10));
        assertThat(response.getChannels().get(0).getDateLastMessagePosted(), is(1790798400L));
        assertThat(response.getTotalCount(), is(3));
        assertThat(response.getResponseMetadata().getNextCursor(), is("Y2hhbm5lbHNfbWV0YWRhdGE6QW9JSUtqWTA="));
    }

    @Test
    public void adminAnalyticsMembersActivity() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminAnalyticsMembersActivity(r -> r
                .date("2026-09-30")
                .memberTypes(Arrays.asList("regular_members", "org_admins"))
                .userIds(Arrays.asList("U0123ABCD", "U0456EFGH"))
                .limit(100)
                .cursor("xxx")).isOk(), is(true));
    }

    @Test
    public void adminAnalyticsMembersActivityResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"date\": \"2026-09-30\",\n" +
                "  \"available_date_range\": {\n" +
                "    \"start_date\": \"2025-11-01\",\n" +
                "    \"end_date\": \"2026-09-30\"\n" +
                "  },\n" +
                "  \"members\": [\n" +
                "    {\n" +
                "      \"user_id\": \"U0123ABCD\",\n" +
                "      \"team_id\": \"E0123ABCD\",\n" +
                "      \"enterprise_id\": \"E0123ABCD\",\n" +
                "      \"date_created\": 1600000000,\n" +
                "      \"account_type\": \"member\",\n" +
                "      \"is_admin\": false,\n" +
                "      \"is_owner\": false,\n" +
                "      \"is_primary_owner\": false,\n" +
                "      \"is_restricted\": false,\n" +
                "      \"is_ultra_restricted\": false,\n" +
                "      \"date_last_active\": 1760054400,\n" +
                "      \"active_day_count\": 1,\n" +
                "      \"message_count\": 14,\n" +
                "      \"reaction_count\": 3,\n" +
                "      \"ai_usage_count\": 2\n" +
                "    }\n" +
                "  ],\n" +
                "  \"total_count\": 1250,\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"Y3Vyc29yX21hcms6QW9JSUtqWTA=\"\n" +
                "  }\n" +
                "}\n";
        AdminAnalyticsMembersActivityResponse response = gson.fromJson(json, AdminAnalyticsMembersActivityResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getDate(), is("2026-09-30"));
        assertThat(response.getAvailableDateRange().getStartDate(), is("2025-11-01"));
        assertThat(response.getAvailableDateRange().getEndDate(), is("2026-09-30"));
        assertThat(response.getMembers().get(0).getUserId(), is("U0123ABCD"));
        assertThat(response.getMembers().get(0).getTeamId(), is("E0123ABCD"));
        assertThat(response.getMembers().get(0).isAdmin(), is(false));
        assertThat(response.getMembers().get(0).getActiveDayCount(), is(1));
        assertThat(response.getMembers().get(0).getMessageCount(), is(14));
        assertThat(response.getTotalCount(), is(1250));
        assertThat(response.getResponseMetadata().getNextCursor(), is("Y3Vyc29yX21hcms6QW9JSUtqWTA="));
    }

    @Test
    public void adminAnalyticsMembersMetadata() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminAnalyticsMembersMetadata(r -> r
                .includeDeactivatedSince("2026-09-30")
                .memberTypes(Arrays.asList("regular_members", "single_channel_guests"))
                .query("alex")
                .limit(100)
                .cursor("xxx")).isOk(), is(true));
    }

    @Test
    public void adminAnalyticsMembersMetadataResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"members\": [\n" +
                "    {\n" +
                "      \"user_id\": \"U0123ABCD\",\n" +
                "      \"team_id\": \"E0123ABCD\",\n" +
                "      \"username\": \"alex\",\n" +
                "      \"real_name\": \"Alex Smith\",\n" +
                "      \"email\": \"alex@example.com\",\n" +
                "      \"workspaces\": {\n" +
                "        \"T0123ABCD\": \"Example Workspace\"\n" +
                "      }\n" +
                "    }\n" +
                "  ],\n" +
                "  \"total_count\": 1250,\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"Y3Vyc29yX21hcms6QW9JSUtqWTA=\"\n" +
                "  }\n" +
                "}\n";
        AdminAnalyticsMembersMetadataResponse response = gson.fromJson(json, AdminAnalyticsMembersMetadataResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getMembers().get(0).getUserId(), is("U0123ABCD"));
        assertThat(response.getMembers().get(0).getUsername(), is("alex"));
        assertThat(response.getMembers().get(0).getRealName(), is("Alex Smith"));
        assertThat(response.getMembers().get(0).getEmail(), is("alex@example.com"));
        assertThat(response.getMembers().get(0).getWorkspaces().get("T0123ABCD"), is("Example Workspace"));
        assertThat(response.getTotalCount(), is(1250));
        assertThat(response.getResponseMetadata().getNextCursor(), is("Y3Vyc29yX21hcms6QW9JSUtqWTA="));
    }

    @Test
    public void adminAnalyticsMessages() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminAnalyticsMessagesActivity(r -> r
                .channel("C123ABC456")
                .oldestTs("1234567890.123456")
                .latestTs("1234567899.123456")
                .cursor("cGFnZTo0")
                .limit(100)).isOk(), is(true));
        assertThat(methods.adminAnalyticsMessagesMetadata(r -> r
                .channel("C0123456789")
                .oldestTs("1234567890.123456")
                .latestTs("1234567899.123456")
                .cursor("cGFnZTo0")).isOk(), is(true));
    }

    @Test
    public void adminAnalyticsMessagesActivityResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"message_activities\": [\n" +
                "    {\n" +
                "      \"channel_id\": \"C123ABC456\",\n" +
                "      \"timestamp\": \"1234567890.123456\",\n" +
                "      \"unique_user_reactions_count\": 15,\n" +
                "      \"unique_user_shares_count\": 8,\n" +
                "      \"unique_user_views_count\": 142,\n" +
                "      \"unique_user_clicks_count\": 23,\n" +
                "      \"unique_views_client\": {\n" +
                "        \"desktop_views_count\": 89,\n" +
                "        \"mobile_views_count\": 42,\n" +
                "        \"web_views_count\": 11\n" +
                "      },\n" +
                "      \"unique_stats_by_department\": [\n" +
                "        {\n" +
                "          \"department\": \"Engineering\",\n" +
                "          \"views\": 45,\n" +
                "          \"reactions\": 8,\n" +
                "          \"shares\": 3,\n" +
                "          \"clicks\": 12\n" +
                "        }\n" +
                "      ],\n" +
                "      \"unique_stats_by_org\": [\n" +
                "        {\n" +
                "          \"team_id\": \"T123ABC456\",\n" +
                "          \"views\": 98,\n" +
                "          \"reactions\": 12,\n" +
                "          \"shares\": 5,\n" +
                "          \"clicks\": 18\n" +
                "        }\n" +
                "      ]\n" +
                "    }\n" +
                "  ],\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"cGFnZTo0\"\n" +
                "  }\n" +
                "}\n";
        AdminAnalyticsMessagesActivityResponse response = gson.fromJson(json, AdminAnalyticsMessagesActivityResponse.class);
        assertThat(response.isOk(), is(true));
        AdminAnalyticsMessagesActivityResponse.MessageActivity activity = response.getMessageActivities().get(0);
        assertThat(activity.getChannelId(), is("C123ABC456"));
        assertThat(activity.getTimestamp(), is("1234567890.123456"));
        assertThat(activity.getUniqueUserReactionsCount(), is(15));
        assertThat(activity.getUniqueUserSharesCount(), is(8));
        assertThat(activity.getUniqueUserViewsCount(), is(142));
        assertThat(activity.getUniqueUserClicksCount(), is(23));
        assertThat(activity.getUniqueViewsClient().getDesktopViewsCount(), is(89));
        assertThat(activity.getUniqueViewsClient().getMobileViewsCount(), is(42));
        assertThat(activity.getUniqueViewsClient().getWebViewsCount(), is(11));
        assertThat(activity.getUniqueStatsByDepartment().get(0).getDepartment(), is("Engineering"));
        assertThat(activity.getUniqueStatsByDepartment().get(0).getViews(), is(45));
        assertThat(activity.getUniqueStatsByDepartment().get(0).getReactions(), is(8));
        assertThat(activity.getUniqueStatsByDepartment().get(0).getShares(), is(3));
        assertThat(activity.getUniqueStatsByDepartment().get(0).getClicks(), is(12));
        assertThat(activity.getUniqueStatsByOrg().get(0).getTeamId(), is("T123ABC456"));
        assertThat(activity.getUniqueStatsByOrg().get(0).getViews(), is(98));
        assertThat(activity.getUniqueStatsByOrg().get(0).getReactions(), is(12));
        assertThat(activity.getUniqueStatsByOrg().get(0).getShares(), is(5));
        assertThat(activity.getUniqueStatsByOrg().get(0).getClicks(), is(18));
        assertThat(response.getResponseMetadata().getNextCursor(), is("cGFnZTo0"));
    }

    @Test
    public void adminAnalyticsMessagesMetadataResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"messages\": [\n" +
                "    {\n" +
                "      \"type\": \"message\",\n" +
                "      \"ts\": \"1234567890.123456\",\n" +
                "      \"user_id\": \"U123ABC456\",\n" +
                "      \"text_character_count\": 42,\n" +
                "      \"subtype\": \"bot_message\",\n" +
                "      \"thread_ts\": \"1234567890.123456\",\n" +
                "      \"reactions\": [\n" +
                "        {\n" +
                "          \"name\": \"thumbsup\",\n" +
                "          \"count\": 5\n" +
                "        }\n" +
                "      ],\n" +
                "      \"files\": [\n" +
                "        {\n" +
                "          \"id\": \"F123ABC456\",\n" +
                "          \"created\": 1234567890,\n" +
                "          \"timestamp\": 1234567890,\n" +
                "          \"mimetype\": \"image/png\",\n" +
                "          \"filetype\": \"png\",\n" +
                "          \"pretty_type\": \"PNG\"\n" +
                "        }\n" +
                "      ]\n" +
                "    }\n" +
                "  ],\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"cGFnZTo0\"\n" +
                "  }\n" +
                "}\n";
        AdminAnalyticsMessagesMetadataResponse response = gson.fromJson(json, AdminAnalyticsMessagesMetadataResponse.class);
        assertThat(response.isOk(), is(true));
        AdminAnalyticsMessagesMetadataResponse.Message message = response.getMessages().get(0);
        assertThat(message.getType(), is("message"));
        assertThat(message.getTs(), is("1234567890.123456"));
        assertThat(message.getUserId(), is("U123ABC456"));
        assertThat(message.getTextCharacterCount(), is(42));
        assertThat(message.getSubtype(), is("bot_message"));
        assertThat(message.getThreadTs(), is("1234567890.123456"));
        assertThat(message.getReactions().get(0).getName(), is("thumbsup"));
        assertThat(message.getReactions().get(0).getCount(), is(5));
        assertThat(message.getFiles().get(0).getId(), is("F123ABC456"));
        assertThat(message.getFiles().get(0).getCreated(), is(1234567890));
        assertThat(message.getFiles().get(0).getTimestamp(), is(1234567890));
        assertThat(message.getFiles().get(0).getMimetype(), is("image/png"));
        assertThat(message.getFiles().get(0).getFiletype(), is("png"));
        assertThat(message.getFiles().get(0).getPrettyType(), is("PNG"));
        assertThat(response.getResponseMetadata().getNextCursor(), is("cGFnZTo0"));
    }

    @Test
    public void adminAnalyticsSlackbot() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminAnalyticsSlackbotSkills(r -> r
                .date("2026-09-13")
                .cursor("rINXW545qlMoCHsOvVoSbLyn")
                .limit(500)).isOk(), is(true));
        assertThat(methods.adminAnalyticsSlackbotTools(r -> r
                .date("2026-09-13")
                .cursor("rINXW545qlMoCHsOvVoSbLyn")
                .limit(500)).isOk(), is(true));
    }

    @Test
    public void adminAnalyticsSlackbotSkillsResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"date\": \"2026-09-13\",\n" +
                "  \"available_date_range\": {\n" +
                "    \"start_date\": \"2025-09-14\",\n" +
                "    \"end_date\": \"2026-09-13\"\n" +
                "  },\n" +
                "  \"skill_usage\": [\n" +
                "    {\n" +
                "      \"date\": \"2026-09-13\",\n" +
                "      \"enterprise_id\": \"E123ABC456\",\n" +
                "      \"user_id\": \"W111AAA111\",\n" +
                "      \"email_address\": \"person@acme.com\",\n" +
                "      \"skills\": [\n" +
                "        {\n" +
                "          \"id\": \"F111AAA111\",\n" +
                "          \"name\": \"Summarize Channel\",\n" +
                "          \"use_count\": 5,\n" +
                "          \"added_count\": 2,\n" +
                "          \"shared_count\": 1\n" +
                "        }\n" +
                "      ]\n" +
                "    }\n" +
                "  ],\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"rINXW545qlMoCHsOvVoSbLyn\"\n" +
                "  }\n" +
                "}\n";
        AdminAnalyticsSlackbotSkillsResponse response = gson.fromJson(json, AdminAnalyticsSlackbotSkillsResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getDate(), is("2026-09-13"));
        assertThat(response.getAvailableDateRange().getStartDate(), is("2025-09-14"));
        assertThat(response.getAvailableDateRange().getEndDate(), is("2026-09-13"));
        assertThat(response.getSkillUsage().get(0).getDate(), is("2026-09-13"));
        assertThat(response.getSkillUsage().get(0).getEnterpriseId(), is("E123ABC456"));
        assertThat(response.getSkillUsage().get(0).getUserId(), is("W111AAA111"));
        assertThat(response.getSkillUsage().get(0).getEmailAddress(), is("person@acme.com"));
        assertThat(response.getSkillUsage().get(0).getSkills().get(0).getId(), is("F111AAA111"));
        assertThat(response.getSkillUsage().get(0).getSkills().get(0).getName(), is("Summarize Channel"));
        assertThat(response.getSkillUsage().get(0).getSkills().get(0).getUseCount(), is(5));
        assertThat(response.getSkillUsage().get(0).getSkills().get(0).getAddedCount(), is(2));
        assertThat(response.getSkillUsage().get(0).getSkills().get(0).getSharedCount(), is(1));
        assertThat(response.getResponseMetadata().getNextCursor(), is("rINXW545qlMoCHsOvVoSbLyn"));
    }

    @Test
    public void adminAnalyticsSlackbotToolsResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"date\": \"2026-09-13\",\n" +
                "  \"available_date_range\": {\n" +
                "    \"start_date\": \"2025-09-14\",\n" +
                "    \"end_date\": \"2026-09-13\"\n" +
                "  },\n" +
                "  \"tool_usage\": [\n" +
                "    {\n" +
                "      \"date\": \"2026-09-13\",\n" +
                "      \"enterprise_id\": \"E123ABC456\",\n" +
                "      \"user_id\": \"W111AAA111\",\n" +
                "      \"email_address\": \"person@acme.com\",\n" +
                "      \"tools\": [\n" +
                "        {\n" +
                "          \"name\": \"Web Search\",\n" +
                "          \"use_count\": 5\n" +
                "        }\n" +
                "      ]\n" +
                "    }\n" +
                "  ],\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"rINXW545qlMoCHsOvVoSbLyn\"\n" +
                "  }\n" +
                "}\n";
        AdminAnalyticsSlackbotToolsResponse response = gson.fromJson(json, AdminAnalyticsSlackbotToolsResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getDate(), is("2026-09-13"));
        assertThat(response.getAvailableDateRange().getStartDate(), is("2025-09-14"));
        assertThat(response.getAvailableDateRange().getEndDate(), is("2026-09-13"));
        assertThat(response.getToolUsage().get(0).getDate(), is("2026-09-13"));
        assertThat(response.getToolUsage().get(0).getEnterpriseId(), is("E123ABC456"));
        assertThat(response.getToolUsage().get(0).getUserId(), is("W111AAA111"));
        assertThat(response.getToolUsage().get(0).getEmailAddress(), is("person@acme.com"));
        assertThat(response.getToolUsage().get(0).getTools().get(0).getName(), is("Web Search"));
        assertThat(response.getToolUsage().get(0).getTools().get(0).getUseCount(), is(5));
        assertThat(response.getResponseMetadata().getNextCursor(), is("rINXW545qlMoCHsOvVoSbLyn"));
    }

    @Test
    public void adminAuditAnomalyAllow() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminAuditAnomalyAllowGetItem(r -> r).isOk(), is(true));
        assertThat(methods.adminAuditAnomalyAllowUpdateItem(r -> r
                .trustedCidr(Arrays.asList("8.8.8.8/24", "8.8.4.4/22"))
                .trustedAsns(Arrays.asList(12345L, 12344L))).isOk(), is(true));
    }

    @Test
    public void adminAuditAnomalyAllowGetItemResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"trusted_cidr\": [\"8.8.8.8/24\", \"8.8.4.4/22\"],\n" +
                "  \"trusted_asns\": [12345, 12344]\n" +
                "}\n";
        AdminAuditAnomalyAllowGetItemResponse response = gson.fromJson(json, AdminAuditAnomalyAllowGetItemResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getTrustedCidr(), is(Arrays.asList("8.8.8.8/24", "8.8.4.4/22")));
        assertThat(response.getTrustedAsns(), is(Arrays.asList(12345L, 12344L)));
    }

    @Test
    public void adminAuthPolicy() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminAuthPolicyAssignEntities(r -> r
                .policyName("user_password").entityIds(Arrays.asList("U1"))
        ).isOk(), is(true));
        assertThat(methods.adminAuthPolicyGetEntities(r -> r
                .policyName("user_password")
        ).isOk(), is(true));
        assertThat(methods.adminAuthPolicyRemoveEntities(r -> r
                .policyName("user_password").entityIds(Arrays.asList("U1"))
        ).isOk(), is(true));
    }

    @Test
    public void adminBarriers() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminBarriersCreate(r -> r).isOk(), is(true));
        assertThat(methods.adminBarriersDelete(r -> r).isOk(), is(true));
        assertThat(methods.adminBarriersList(r -> r).isOk(), is(true));
        assertThat(methods.adminBarriersUpdate(r -> r).isOk(), is(true));
    }

    @Test
    public void adminApps() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminAppsApprove(r -> r.appId("A123").teamId("T123").requestId("test"))
                .isOk(), is(true));
        assertThat(methods.adminAppsRestrict(r -> r.appId("A123").teamId("T123").requestId("test"))
                .isOk(), is(true));
        assertThat(methods.adminAppsApprovedList(r -> r.teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminAppsRequestsList(r -> r.teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminAppsRequestsCancel(r -> r.requestId("XXX").enterpriseId("E123").teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminAppsRestrictedList(r -> r.teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminAppsClearResolution(r -> r.appId("A123").teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminAppsUninstall(r -> r.appId("A123").enterpriseId("E111").teamIds(Arrays.asList("T123")))
                .isOk(), is(true));
    }

    @Test
    public void adminAppsMcpServers() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminAppsMcpServersList(r -> r
                .limit(100)
                .cursor("xxx")).isOk(), is(true));
        assertThat(methods.adminAppsMcpServersPermissionsList(r -> r
                .appId("A0123ABCD")).isOk(), is(true));
        assertThat(methods.adminAppsMcpServersPermissionsSet(r -> r
                .appId("A0123ABCD")
                .serverId("Amcp0123ABCD")
                .permissionType("named_entities")
                .userIds(Arrays.asList("U0123ABCD", "U0456EFGH"))
                .usergroupIds(Arrays.asList("S0123ABCD"))).isOk(), is(true));
    }

    @Test
    public void adminAppsMcpServersListResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"servers\": [\n" +
                "    {\n" +
                "      \"server_id\": \"Amcp0123ABCD\",\n" +
                "      \"server_name\": \"example-server\",\n" +
                "      \"url\": \"https://mcp.example.com/mcp\",\n" +
                "      \"auth_type\": \"no_auth\",\n" +
                "      \"app_id\": \"A0123ABCD\",\n" +
                "      \"app_name\": \"Example App\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"dGVhbTpDMDYxRkE1UEI=\"\n" +
                "  }\n" +
                "}\n";
        AdminAppsMcpServersListResponse response = gson.fromJson(json, AdminAppsMcpServersListResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getServers().get(0).getServerId(), is("Amcp0123ABCD"));
        assertThat(response.getServers().get(0).getServerName(), is("example-server"));
        assertThat(response.getServers().get(0).getUrl(), is("https://mcp.example.com/mcp"));
        assertThat(response.getServers().get(0).getAuthType(), is("no_auth"));
        assertThat(response.getServers().get(0).getAppId(), is("A0123ABCD"));
        assertThat(response.getServers().get(0).getAppName(), is("Example App"));
        assertThat(response.getResponseMetadata().getNextCursor(), is("dGVhbTpDMDYxRkE1UEI="));
    }

    @Test
    public void adminAppsMcpServersPermissionsListResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"servers\": [\n" +
                "    {\n" +
                "      \"server_id\": \"Amcp0123ABCD\",\n" +
                "      \"server_name\": \"example-server\",\n" +
                "      \"url\": \"https://mcp.example.com/mcp\",\n" +
                "      \"permission_type\": \"named_entities\",\n" +
                "      \"is_inherited\": false,\n" +
                "      \"user_ids\": [\n" +
                "        \"U0123ABCD\",\n" +
                "        \"U0456EFGH\"\n" +
                "      ],\n" +
                "      \"usergroup_ids\": [\n" +
                "        \"S0123ABCD\"\n" +
                "      ]\n" +
                "    }\n" +
                "  ]\n" +
                "}\n";
        AdminAppsMcpServersPermissionsListResponse response = gson.fromJson(json, AdminAppsMcpServersPermissionsListResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getServers().get(0).getServerId(), is("Amcp0123ABCD"));
        assertThat(response.getServers().get(0).getServerName(), is("example-server"));
        assertThat(response.getServers().get(0).getUrl(), is("https://mcp.example.com/mcp"));
        assertThat(response.getServers().get(0).getPermissionType(), is("named_entities"));
        assertThat(response.getServers().get(0).getIsInherited(), is(false));
        assertThat(response.getServers().get(0).getUserIds(), is(Arrays.asList("U0123ABCD", "U0456EFGH")));
        assertThat(response.getServers().get(0).getUsergroupIds(), is(Collections.singletonList("S0123ABCD")));
    }

    @Test
    public void adminAppsMcpServersPermissionsSetResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"server_id\": \"Amcp0123ABCD\",\n" +
                "  \"server_name\": \"example-server\",\n" +
                "  \"url\": \"https://mcp.example.com/mcp\",\n" +
                "  \"permission_type\": \"named_entities\",\n" +
                "  \"is_inherited\": false,\n" +
                "  \"user_ids\": [\n" +
                "    \"U0123ABCD\",\n" +
                "    \"U0456EFGH\"\n" +
                "  ],\n" +
                "  \"usergroup_ids\": [\n" +
                "    \"S0123ABCD\"\n" +
                "  ]\n" +
                "}\n";
        AdminAppsMcpServersPermissionsSetResponse response = gson.fromJson(json, AdminAppsMcpServersPermissionsSetResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getServerId(), is("Amcp0123ABCD"));
        assertThat(response.getServerName(), is("example-server"));
        assertThat(response.getUrl(), is("https://mcp.example.com/mcp"));
        assertThat(response.getPermissionType(), is("named_entities"));
        assertThat(response.getIsInherited(), is(false));
        assertThat(response.getUserIds(), is(Arrays.asList("U0123ABCD", "U0456EFGH")));
        assertThat(response.getUsergroupIds(), is(Collections.singletonList("S0123ABCD")));
    }

    @Test
    public void adminAppsPermissions() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminAppsPermissionsAdd(r -> r
                .appId("A0000000001")
                .userIds(Arrays.asList("U00000001", "U00000002"))
                .usergroupIds(Arrays.asList("S00000001"))
                .channelIds(Arrays.asList("C00000001"))).isOk(), is(true));
        assertThat(methods.adminAppsPermissionsList(r -> r
                .appId("A0000000001")).isOk(), is(true));
        assertThat(methods.adminAppsPermissionsRemove(r -> r
                .appId("A0000000001")
                .userIds(Arrays.asList("U00000001"))
                .usergroupIds(Arrays.asList("S00000001"))
                .channelIds(Arrays.asList("C00000001"))).isOk(), is(true));
        assertThat(methods.adminAppsPermissionsSet(r -> r
                .appId("A0000000001")
                .permissionType("named_entities")
                .userIds(Arrays.asList("U00000001"))
                .usergroupIds(Arrays.asList("S00000001"))
                .channelRestrictionMode("specific_channels")
                .channelIds(Arrays.asList("C00000001"))).isOk(), is(true));
    }

    @Test
    public void adminAppsPermissionsAddResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"permission_type\": \"named_entities\",\n" +
                "  \"user_ids\": [\n" +
                "    \"U00000001\",\n" +
                "    \"U00000002\"\n" +
                "  ],\n" +
                "  \"usergroup_ids\": [\n" +
                "    \"S00000001\"\n" +
                "  ],\n" +
                "  \"channel_restriction_mode\": \"specific_channels\",\n" +
                "  \"channel_ids\": [\n" +
                "    \"C00000001\",\n" +
                "    \"C00000002\"\n" +
                "  ]\n" +
                "}\n";
        AdminAppsPermissionsAddResponse response = gson.fromJson(json, AdminAppsPermissionsAddResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getPermissionType(), is("named_entities"));
        assertThat(response.getUserIds(), is(Arrays.asList("U00000001", "U00000002")));
        assertThat(response.getUsergroupIds(), is(Collections.singletonList("S00000001")));
        assertThat(response.getChannelRestrictionMode(), is("specific_channels"));
        assertThat(response.getChannelIds(), is(Arrays.asList("C00000001", "C00000002")));
    }

    @Test
    public void adminConversations() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminConversationsSetTeams(r ->
                r.channelId("C123").teamId("T123").targetTeamIds(Arrays.asList("T123", "T234")))
                .isOk(), is(true));
        assertThat(methods.adminConversationsArchive(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsConvertToPrivate(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsCreate(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsDelete(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsDisconnectShared(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsEkmListOriginalConnectedChannelInfo(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsGetConversationPrefs(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsGetTeams(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsInvite(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsKick(r -> r
                .channelId("C12345")
                .userIds(Arrays.asList("U12345", "U67890"))).isOk(), is(true));
        assertThat(methods.adminConversationsRename(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsSearch(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsSetConversationPrefs(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsSetTeams(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsUnarchive(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsBulkMove(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsBulkSetExcludeFromSlackAi(r -> r
                .channelIds(Arrays.asList("C12345", "C98765"))
                .exclude(true)).isOk(), is(true));
        assertThat(methods.adminConversationsBulkSetProperties(r -> r
                .channelIds(Arrays.asList("C12345", "C98765"))
                .property("{\"exclude_from_slack_ai\": true }")).isOk(), is(true));
        assertThat(methods.adminConversationsBulkDelete(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsBulkArchive(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsConvertToPublic(r -> r).isOk(), is(true));
        assertThat(methods.adminConversationsLookup(r -> r).isOk(), is(true));
    }

    @Test
    public void adminConversationsObjects() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminConversationsCreateForObjects(r -> r
                .objectId("0019000000DmehKAAR")
                .salesforceOrgId("00DGC00000024hsuWY")
                .inviteObjectTeam(true)).isOk(), is(true));
        assertThat(methods.adminConversationsLinkObjects(r -> r
                .channel("C123")
                .recordId("0019000000DmehKAAR")
                .salesforceOrgId("00DGC00000024hsuWY")).isOk(), is(true));
        assertThat(methods.adminConversationsUnlinkObjects(r -> r
                .channel("C123")
                .newName("example-unlinked")).isOk(), is(true));
    }

    @Test
    public void adminConversationsWhitelist() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminConversationsWhitelistAdd(r -> r.channelId("C123").teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminConversationsWhitelistRemove(r -> r.channelId("C123").teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminConversationsWhitelistListGroupsLinkedToChannel(r -> r.channelId("C123").teamId("T123"))
                .isOk(), is(true));
    }

    @Test
    public void adminConversationsCustomRetention() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminConversationsGetCustomRetention(r -> r.channelId("C123"))
                .isOk(), is(true));
        assertThat(methods.adminConversationsRemoveCustomRetention(r -> r.channelId("C123"))
                .isOk(), is(true));
        assertThat(methods.adminConversationsSetCustomRetention(r -> r.channelId("C123").durationDays(365))
                .isOk(), is(true));
    }

    @Test
    public void adminConversationsRestrictAccess() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminConversationsRestrictAccessAddGroup(r -> r.channelId("C123").teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminConversationsRestrictAccessRemoveGroup(r -> r.channelId("C123").teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminConversationsRestrictAccessListGroups(r -> r.channelId("C123").teamId("T123"))
                .isOk(), is(true));
    }

    @Test
    public void adminEmoji() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminEmojiAdd(r -> r.name("smile").url("https://www.example.com"))
                .isOk(), is(true));
        assertThat(methods.adminEmojiAddAlias(r -> r.name("happy").aliasFor("smiley"))
                .isOk(), is(true));
        assertThat(methods.adminEmojiList(r -> r.limit(1).cursor("xxx"))
                .isOk(), is(true));
        assertThat(methods.adminEmojiRemove(r -> r.name("smile"))
                .isOk(), is(true));
        assertThat(methods.adminEmojiRename(r -> r.name("smile").newName("smile2"))
                .isOk(), is(true));
    }

    @Test
    public void adminInviteRequests() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminInviteRequestsApprove(r -> r.inviteRequestId("id").teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminInviteRequestsDeny(r -> r.inviteRequestId("id").teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminInviteRequestsList(r -> r.teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminInviteRequestsApprovedList(r -> r.teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminInviteRequestsDeniedList(r -> r.teamId("T123"))
                .isOk(), is(true));
    }

    @Test
    public void adminRoles() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminRolesAddAssignments(r -> r).isOk(), is(true));
        assertThat(methods.adminRolesListAssignments(r -> r).isOk(), is(true));
        assertThat(methods.adminRolesRemoveAssignments(r -> r).isOk(), is(true));
    }

    @Test
    public void adminSlackbotSkills() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminSlackbotSkillsList(r -> r
                .category("productivity")
                .cursor("xxx")
                .limit(100)
                .creatorIds(Arrays.asList("U0123ABCD"))
                .publishStatus("published")
                .autoEnabledStatus("enabled")
                .sort("usage_count")
                .sortDir("desc")).isOk(), is(true));
        assertThat(methods.adminSlackbotSkillsPublish(r -> r.skillIds(Arrays.asList("F0123ABCD", "F0456EFGH"))).isOk(), is(true));
        assertThat(methods.adminSlackbotSkillsSetAutoEnabled(r -> r
                .skillId("F0123ABCD")
                .permissionType("named_entities")
                .usergroupIds(Arrays.asList("S0123ABCD"))).isOk(), is(true));
        assertThat(methods.adminSlackbotSkillsUnpublish(r -> r.skillIds(Arrays.asList("F0123ABCD", "F0456EFGH"))).isOk(), is(true));
    }

    @Test
    public void adminTeams() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminTeamsAdminsList(r -> r.teamId("T123").limit(1).cursor("xxx"))
                .isOk(), is(true));
        assertThat(methods.adminTeamsCreate(r ->
                r.teamName("foo").teamDescription("this is the team").teamDomain("awesome-domain"))
                .isOk(), is(true));
        assertThat(methods.adminTeamsList(r -> r.limit(1).cursor("xxx"))
                .isOk(), is(true));
        assertThat(methods.adminTeamsOwnersList(r -> r.teamId("T123").limit(1).cursor("xxx"))
                .isOk(), is(true));
        assertThat(methods.adminTeamsSettingsInfo(r -> r.teamId("T123"))
                .isOk(), is(true));
        assertThat(methods.adminTeamsSettingsSetDefaultChannels(r -> r.teamId("T123").channelIds(Arrays.asList("T123")))
                .isOk(), is(true));
        assertThat(methods.adminTeamsSettingsSetDescription(r -> r.teamId("T123").description("foo"))
                .isOk(), is(true));
        assertThat(methods.adminTeamsSettingsSetDiscoverability(r -> r.teamId("T123").discoverability("foo"))
                .isOk(), is(true));
        assertThat(methods.adminTeamsSettingsSetIcon(r -> r.teamId("T123").imageUrl("https://www.example.com"))
                .isOk(), is(true));
        assertThat(methods.adminTeamsSettingsSetName(r -> r.teamId("T123").name("new name"))
                .isOk(), is(true));
    }

    @Test
    public void adminUsers() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminUsersAssign(r -> r.teamId("T123").userId("U123").isRestricted(false))
                .isOk(), is(true));
        assertThat(methods.adminUsersDeactivate(r -> r.userId("W12345678"))
                .isOk(), is(true));
        assertThat(methods.adminUsersGetExpiration(r -> r.userId("U123").targetTeam("T123"))
                .isOk(), is(true));    
        assertThat(methods.adminUsersInvite(r ->
                r.teamId("T123").channelIds(Arrays.asList("C123")).email("who@example.com"))
                .isOk(), is(true));
        assertThat(methods.adminUsersList(r -> r.teamId("T123").limit(1).cursor("xxx"))
                .isOk(), is(true));
        assertThat(methods.adminUsersRemove(r -> r.teamId("T123").userId("U123"))
                .isOk(), is(true));
        assertThat(methods.adminUsersSetAdmin(r -> r.teamId("T123").userId("U123"))
                .isOk(), is(true));
        assertThat(methods.adminUsersSetOwner(r -> r.teamId("T123").userId("U123"))
                .isOk(), is(true));
        assertThat(methods.adminUsersSetRegular(r -> r.teamId("T123").userId("U123"))
                .isOk(), is(true));
        assertThat(methods.adminUsersSetExpiration(r -> r.teamId("T123").userId("U123").expirationTs(12345L))
                .isOk(), is(true));
        assertThat(methods.adminUsersAccessPause(r -> r.userIds(Arrays.asList("U1111AAA111", "U222BBB222")).reason("Seasonal break"))
                .isOk(), is(true));
        assertThat(methods.adminUsersAccessResume(r -> r.userIds(Arrays.asList("U1111AAA111", "U222BBB222")).reason("Back from break"))
                .isOk(), is(true));

        assertThat(methods.adminUsersSessionReset(r -> r.userId("U123").mobileOnly(false))
                .isOk(), is(true));
        assertThat(methods.adminUsersSessionResetBulk(r -> r.userIds(Arrays.asList("U123")).mobileOnly(false))
                .isOk(), is(true));
        assertThat(methods.adminUsersSessionList(r -> r.cursor("XXXX").limit(10).teamId("T123").userId("U123"))
                .isOk(), is(true));
        assertThat(methods.adminUsersSessionGetSettings(r -> r.userIds(Arrays.asList("U123")))
                .isOk(), is(true));
        assertThat(methods.adminUsersSessionSetSettings(r -> r.userIds(Arrays.asList("U123")))
                .isOk(), is(true));
        assertThat(methods.adminUsersSessionClearSettings(r -> r.userIds(Arrays.asList("U123")))
                .isOk(), is(true));

        assertThat(methods.adminUsersUnsupportedVersionsExport(r -> r).isOk(), is(true));
    }

    @Test
    public void adminUsersAccessPauseResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": false,\n" +
                "  \"error\": \"failed_for_some_users\",\n" +
                "  \"invalid_users\": [\n" +
                "    {\n" +
                "      \"user_id\": \"U222BBB222\",\n" +
                "      \"reason\": \"user_not_frontline_member\"\n" +
                "    }\n" +
                "  ]\n" +
                "}\n";
        AdminUsersAccessPauseResponse response = gson.fromJson(json, AdminUsersAccessPauseResponse.class);
        assertThat(response.isOk(), is(false));
        assertThat(response.getError(), is("failed_for_some_users"));
        assertThat(response.getInvalidUsers().get(0).getUserId(), is("U222BBB222"));
        assertThat(response.getInvalidUsers().get(0).getReason(), is("user_not_frontline_member"));
    }

    @Test
    public void adminUsersAccessResumeResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": false,\n" +
                "  \"error\": \"failed_for_some_users\",\n" +
                "  \"invalid_users\": [\n" +
                "    {\n" +
                "      \"user_id\": \"U222BBB222\",\n" +
                "      \"reason\": \"user_not_frontline_member\"\n" +
                "    }\n" +
                "  ]\n" +
                "}\n";
        AdminUsersAccessResumeResponse response = gson.fromJson(json, AdminUsersAccessResumeResponse.class);
        assertThat(response.isOk(), is(false));
        assertThat(response.getError(), is("failed_for_some_users"));
        assertThat(response.getInvalidUsers().get(0).getUserId(), is("U222BBB222"));
        assertThat(response.getInvalidUsers().get(0).getReason(), is("user_not_frontline_member"));
    }

    @Test
    public void adminUsergroups() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminUsergroupsAddChannels(r -> r.teamId("T123").usergroupId("S123").channelIds(Arrays.asList("C123", "C234")))
                .isOk(), is(true));
        assertThat(methods.adminUsergroupsListChannels(r -> r.teamId("T123").usergroupId("S123").includeNumMembers(true))
                .isOk(), is(true));
        assertThat(methods.adminUsergroupsRemoveChannels(r -> r.usergroupId("S123").channelIds(Arrays.asList("C123", "C234")))
                .isOk(), is(true));
        assertThat(methods.adminUsergroupsRemoveTeams(r -> r.usergroupId("S12345678").teamIds(Arrays.asList("T12345678", "T98765432")))
                .isOk(), is(true));
        assertThat(methods.adminUsergroupsRemoveUsers(r -> r.id("S0604QSJC").users(Arrays.asList("U060R4BJ4", "U060RNRCZ")))
                .isOk(), is(true));
        assertThat(methods.adminUsergroupsUpdate(r -> r.id("S0604QSJC").name("Marketing Team").handle("marketing-team").description("Marketing gurus, PR experts and product advocates.").isVisible(true))
                .isOk(), is(true));
        assertThat(methods.adminUsergroupsUploadUsers(r -> r.id("S0604QSJC").fileData("U060R4BJ4,\n".getBytes(StandardCharsets.UTF_8)))
                .isOk(), is(true));
        assertThat(methods.adminUsergroupsAddTeams(r -> r.usergroupId("S123").teamIds(Arrays.asList("T123", "T234")))
                .isOk(), is(true));
        assertThat(methods.adminUsergroupsAddUsers(r -> r.id("S0123ABC456").users(Arrays.asList("U1111AAA111", "U222BBB222")))
                .isOk(), is(true));
        assertThat(methods.adminUsergroupsCreate(r -> r.name("Marketing Team").handle("marketing-team").purpose("Marketing gurus, PR experts and product advocates.").isVisible(true))
                .isOk(), is(true));
        assertThat(methods.adminUsergroupsFetch(r -> r.id("S0604QSJC"))
                .isOk(), is(true));

    }

    @Test
    public void adminUsergroupsAddUsersResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"invalid_users\": [\n" +
                "    {\n" +
                "      \"user_id\": \"U222BBB222\",\n" +
                "      \"reason\": \"guest_user\"\n" +
                "    }\n" +
                "  ]\n" +
                "}\n";
        AdminUsergroupsAddUsersResponse response = gson.fromJson(json, AdminUsergroupsAddUsersResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getInvalidUsers().get(0).getUserId(), is("U222BBB222"));
        assertThat(response.getInvalidUsers().get(0).getReason(), is("guest_user"));
    }

    @Test
    public void adminUsergroupsCreateResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"subteam\": {\n" +
                "    \"id\": \"S0604QSJC\",\n" +
                "    \"team_id\": \"E060RNRCZ\",\n" +
                "    \"enterprise_id\": \"E060RNRCZ\",\n" +
                "    \"is_subteam\": true,\n" +
                "    \"is_usergroup\": true,\n" +
                "    \"name\": \"Marketing Team\",\n" +
                "    \"description\": \"\",\n" +
                "    \"handle\": \"marketing-team\",\n" +
                "    \"is_external\": false,\n" +
                "    \"date_create\": 1446746793,\n" +
                "    \"date_update\": 1446746793,\n" +
                "    \"date_delete\": 0,\n" +
                "    \"auto_type\": null,\n" +
                "    \"auto_provision\": false,\n" +
                "    \"enterprise_subteam_id\": \"\",\n" +
                "    \"created_by\": \"U060R4BJ4\",\n" +
                "    \"updated_by\": \"U060R4BJ4\",\n" +
                "    \"deleted_by\": null,\n" +
                "    \"is_section\": false,\n" +
                "    \"is_editing_restricted\": true,\n" +
                "    \"is_membership_locked\": true,\n" +
                "    \"is_idp_group\": false,\n" +
                "    \"is_visible\": true,\n" +
                "    \"is_org_level\": true,\n" +
                "    \"user_count\": 0,\n" +
                "    \"channel_count\": 0\n" +
                "  }\n" +
                "}\n";
        AdminUsergroupsCreateResponse response = gson.fromJson(json, AdminUsergroupsCreateResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSubteam().getId(), is("S0604QSJC"));
        assertThat(response.getSubteam().getTeamId(), is("E060RNRCZ"));
        assertThat(response.getSubteam().getEnterpriseId(), is("E060RNRCZ"));
        assertThat(response.getSubteam().getName(), is("Marketing Team"));
        assertThat(response.getSubteam().getHandle(), is("marketing-team"));
        assertThat(response.getSubteam().isVisible(), is(true));
        assertThat(response.getSubteam().isOrgLevel(), is(true));
        assertThat(response.getSubteam().getUserCount(), is(0));
    }

    @Test
    public void adminUsergroupsFetchResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"subteam\": {\n" +
                "    \"id\": \"S0604QSJC\",\n" +
                "    \"team_id\": \"E060RNRCZ\",\n" +
                "    \"enterprise_id\": \"E060RNRCZ\",\n" +
                "    \"is_subteam\": true,\n" +
                "    \"is_usergroup\": true,\n" +
                "    \"name\": \"Marketing Team\",\n" +
                "    \"description\": \"Marketing gurus, PR experts and product advocates.\",\n" +
                "    \"handle\": \"marketing-team\",\n" +
                "    \"is_external\": false,\n" +
                "    \"date_create\": 1446746793,\n" +
                "    \"date_update\": 1446746793,\n" +
                "    \"date_delete\": 0,\n" +
                "    \"auto_type\": null,\n" +
                "    \"auto_provision\": false,\n" +
                "    \"enterprise_subteam_id\": \"\",\n" +
                "    \"created_by\": \"U060R4BJ4\",\n" +
                "    \"updated_by\": \"U060R4BJ4\",\n" +
                "    \"deleted_by\": null,\n" +
                "    \"is_section\": false,\n" +
                "    \"is_editing_restricted\": true,\n" +
                "    \"is_membership_locked\": true,\n" +
                "    \"is_idp_group\": false,\n" +
                "    \"is_visible\": true,\n" +
                "    \"is_org_level\": true,\n" +
                "    \"teams\": [\n" +
                "      \"T060RNRCZ\"\n" +
                "    ],\n" +
                "    \"user_count\": 2,\n" +
                "    \"channel_count\": 1\n" +
                "  }\n" +
                "}\n";
        AdminUsergroupsFetchResponse response = gson.fromJson(json, AdminUsergroupsFetchResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSubteam().getId(), is("S0604QSJC"));
        assertThat(response.getSubteam().getEnterpriseId(), is("E060RNRCZ"));
        assertThat(response.getSubteam().getTeams(), is(Collections.singletonList("T060RNRCZ")));
        assertThat(response.getSubteam().getUserCount(), is(2));
        assertThat(response.getSubteam().getChannelCount(), is(1));
    }

    @Test
    public void adminUsergroupsUploadUsersResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"successful_user_count\": 2,\n" +
                "  \"invalid_users\": [\n" +
                "    {\n" +
                "      \"user_id\": \"U0G9QF9C6\",\n" +
                "      \"reason\": \"guest_user\"\n" +
                "    }\n" +
                "  ]\n" +
                "}\n";
        AdminUsergroupsUploadUsersResponse response = gson.fromJson(json, AdminUsergroupsUploadUsersResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSuccessfulUserCount(), is(2));
        assertThat(response.getInvalidUsers().get(0).getUserId(), is("U0G9QF9C6"));
        assertThat(response.getInvalidUsers().get(0).getReason(), is("guest_user"));
    }

    @Test
    public void adminWorkflowsTriggersTypesPermissions() throws Exception {
        MethodsClient methods = slack.methods(ValidToken);

        assertThat(methods.adminWorkflowsTriggersTypesPermissionsLookup(r -> r
                .triggerTypeIds(Arrays.asList("FTT01", "FTT02", "FTT03"))).isOk(), is(true));
        assertThat(methods.adminWorkflowsTriggersTypesPermissionsSet(r -> r
                .id("FTT01")
                .visibility("named_entities")
                .userIds(Arrays.asList("U00000001", "U00000002"))).isOk(), is(true));
    }

    @Test
    public void adminWorkflowsTriggersTypesPermissionsLookupResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"permissions\": {\n" +
                "    \"Ftt01\": {\n" +
                "      \"permission\": \"named_entities\",\n" +
                "      \"user_ids\": [\"U00000001\", \"U00000002\"],\n" +
                "      \"team_ids\": [\"T00000001\"]\n" +
                "    },\n" +
                "    \"Ftt02\": {\n" +
                "      \"permissions\": {\n" +
                "        \"trigger_type\": {\n" +
                "          \"permission\": \"everyone\"\n" +
                "        },\n" +
                "        \"private_channel_access\": {\n" +
                "          \"permission\": \"named_entities\",\n" +
                "          \"team_ids\": [\"T00000001\"]\n" +
                "        }\n" +
                "      }\n" +
                "    }\n" +
                "  },\n" +
                "  \"metadata\": {\n" +
                "    \"Ftt01\": {\n" +
                "      \"date_released\": 1700000000,\n" +
                "      \"workflows_using\": 3,\n" +
                "      \"available_in_workflow_builder\": true\n" +
                "    }\n" +
                "  }\n" +
                "}\n";
        AdminWorkflowsTriggersTypesPermissionsLookupResponse response = gson.fromJson(json, AdminWorkflowsTriggersTypesPermissionsLookupResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getPermissions().get("Ftt01").getPermission(), is("named_entities"));
        assertThat(response.getPermissions().get("Ftt01").getUserIds(), is(Arrays.asList("U00000001", "U00000002")));
        assertThat(response.getPermissions().get("Ftt01").getTeamIds(), is(Collections.singletonList("T00000001")));
        assertThat(response.getPermissions().get("Ftt02").getPermissions().get("trigger_type").getPermission(), is("everyone"));
        assertThat(response.getPermissions().get("Ftt02").getPermissions().get("private_channel_access").getPermission(), is("named_entities"));
        assertThat(response.getPermissions().get("Ftt02").getPermissions().get("private_channel_access").getTeamIds(), is(Collections.singletonList("T00000001")));
        assertThat(response.getMetadata().get("Ftt01").getDateReleased(), is(1700000000L));
        assertThat(response.getMetadata().get("Ftt01").getWorkflowsUsing(), is(3));
        assertThat(response.getMetadata().get("Ftt01").getAvailableInWorkflowBuilder(), is(true));
    }
}
