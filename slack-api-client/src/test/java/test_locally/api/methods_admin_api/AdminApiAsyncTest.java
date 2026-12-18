package test_locally.api.methods_admin_api;

import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.AsyncMethodsClient;
import com.slack.api.methods.MethodsConfig;
import com.slack.api.methods.MethodsCustomRateLimitResolver;
import com.slack.api.model.admin.AppConfig;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import util.MockSlackApiServer;

import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Optional;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static util.MockSlackApi.ValidToken;

public class AdminApiAsyncTest {

    MockSlackApiServer server = new MockSlackApiServer();
    SlackConfig config = new SlackConfig();
    Slack slack = Slack.getInstance(config);

    @Before
    public void setup() throws Exception {
        server.start();
        config.setMethodsEndpointUrlPrefix(server.getMethodsEndpointPrefix());
        MethodsConfig methodsConfig = new MethodsConfig();
        methodsConfig.setCustomRateLimitResolver(new MethodsCustomRateLimitResolver() {
            @Override
            public Optional<Integer> getCustomAllowedRequestsPerMinute(String teamId, String methodName) {
                return Optional.of(50);
            }

            @Override
            public Optional<Integer> getCustomAllowedRequestsForChatPostMessagePerMinute(String teamId, String channel) {
                return Optional.empty();
            }

            @Override
            public Optional<Integer> getCustomAllowedRequestsForAssistantThreadsSetStatusPerMinute(String teamId, String channel) {
                return Optional.empty();
            }
        });
        config.setMethodsConfig(methodsConfig);
    }

    @After
    public void tearDown() throws Exception {
        server.stop();
    }

    @Test
    public void adminAnalyticsChannels() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminAnalyticsChannelsActivity(r -> r
                .date("2026-09-30")
                .limit(100))
                .get().isOk(), is(true));
        assertThat(methods.adminAnalyticsChannelsMetadata(r -> r
                .query("launch")
                .limit(100))
                .get().isOk(), is(true));
    }

    @Test
    public void adminAnalyticsMembersActivity() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminAnalyticsMembersActivity(r -> r
                .date("2026-09-30")
                .memberTypes(Arrays.asList("regular_members", "org_admins"))
                .userIds(Arrays.asList("U0123ABCD", "U0456EFGH"))
                .limit(100)
                .cursor("xxx"))
                .get().isOk(), is(true));
    }

    @Test
    public void adminAnalyticsMembersMetadata() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminAnalyticsMembersMetadata(r -> r
                .includeDeactivatedSince("2026-09-30")
                .memberTypes(Arrays.asList("regular_members", "single_channel_guests"))
                .query("alex")
                .limit(100)
                .cursor("xxx"))
                .get().isOk(), is(true));
    }

    @Test
    public void adminAnalyticsMessages() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminAnalyticsMessagesActivity(r -> r
                .channel("C123ABC456")
                .limit(100))
                .get().isOk(), is(true));
        assertThat(methods.adminAnalyticsMessagesMetadata(r -> r
                .channel("C0123456789"))
                .get().isOk(), is(true));
    }

    @Test
    public void adminAnalyticsSlackbot() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminAnalyticsSlackbotSkills(r -> r
                .date("2026-09-13")
                .limit(500))
                .get().isOk(), is(true));
        assertThat(methods.adminAnalyticsSlackbotTools(r -> r
                .date("2026-09-13")
                .limit(500))
                .get().isOk(), is(true));
    }

    @Test
    public void adminApps() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminAppsApprove(r -> r.appId("A123").teamId("T123").requestId("test"))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsRestrict(r -> r.appId("A123").teamId("T123").requestId("test"))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsApprovedList(r -> r.teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsRequestsList(r -> r.teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsRequestsCancel(r -> r.requestId("XXX").enterpriseId("E123").teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsRestrictedList(r -> r.teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsUninstall(r -> r.appId("A111").enterpriseId("E111").teamIds(Arrays.asList("T123")))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsActivitiesList(r -> r.appId("A111")).get().isOk(), is(true));
        assertThat(methods.adminAppsConfigLookup(r -> r.appIds(Arrays.asList("A111"))).get().isOk(), is(true));
        assertThat(methods.adminAppsConfigSet(r -> r.appId("A111").domainRestrictions(new AppConfig.DomainRestrictions())).get().isOk(), is(true));
    }

    @Test
    public void adminAppsMcpServers() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminAppsMcpServersList(r -> r
                .limit(100)
                .cursor("xxx"))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsMcpServersPermissionsList(r -> r
                .appId("A0123ABCD"))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsMcpServersPermissionsSet(r -> r
                .appId("A0123ABCD")
                .serverId("Amcp0123ABCD")
                .permissionType("named_entities")
                .userIds(Arrays.asList("U0123ABCD", "U0456EFGH"))
                .usergroupIds(Arrays.asList("S0123ABCD")))
                .get().isOk(), is(true));
    }

    @Test
    public void adminAppsPermissions() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminAppsPermissionsAdd(r -> r
                .appId("A0000000001")
                .userIds(Arrays.asList("U00000001", "U00000002")))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsPermissionsList(r -> r
                .appId("A0000000001"))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsPermissionsRemove(r -> r
                .appId("A0000000001")
                .userIds(Arrays.asList("U00000001")))
                .get().isOk(), is(true));
        assertThat(methods.adminAppsPermissionsSet(r -> r
                .appId("A0000000001")
                .permissionType("everyone"))
                .get().isOk(), is(true));
    }

    @Test

    public void adminAuditAnomalyAllow() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminAuditAnomalyAllowGetItem(r -> r).get().isOk(), is(true));
        assertThat(methods.adminAuditAnomalyAllowUpdateItem(r -> r
                .trustedCidr(Arrays.asList("8.8.8.8/24", "8.8.4.4/22"))
                .trustedAsns(Arrays.asList(12345L, 12344L)))
                .get().isOk(), is(true));
    }

    @Test
    public void adminAuthPolicy() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminAuthPolicyAssignEntities(r -> r).get().isOk(), is(true));
        assertThat(methods.adminAuthPolicyGetEntities(r -> r).get().isOk(), is(true));
        assertThat(methods.adminAuthPolicyRemoveEntities(r -> r).get().isOk(), is(true));
    }

    @Test
    public void adminBarriers() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminBarriersCreate(r -> r).get().isOk(), is(true));
        assertThat(methods.adminBarriersDelete(r -> r).get().isOk(), is(true));
        assertThat(methods.adminBarriersList(r -> r).get().isOk(), is(true));
        assertThat(methods.adminBarriersUpdate(r -> r).get().isOk(), is(true));
    }

    @Test
    public void adminConversations() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminConversationsSetTeams(r ->
                r.channelId("C123").teamId("T123").targetTeamIds(Arrays.asList("T123", "T234")))
                .get().isOk(), is(true));

        assertThat(methods.adminConversationsArchive(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsConvertToPrivate(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsCreate(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsDelete(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsDisconnectShared(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsEkmListOriginalConnectedChannelInfo(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsGetConversationPrefs(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsGetTeams(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsInvite(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsKick(r -> r
                .channelId("C12345")
                .userIds(Arrays.asList("U12345", "U67890"))).get().isOk(), is(true));
        assertThat(methods.adminConversationsRename(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsSearch(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsSetConversationPrefs(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsSetTeams(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsUnarchive(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsBulkMove(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsBulkSetExcludeFromSlackAi(r -> r
                .channelIds(Arrays.asList("C12345", "C98765"))
                .exclude(true)).get().isOk(), is(true));
        assertThat(methods.adminConversationsBulkSetProperties(r -> r
                .channelIds(Arrays.asList("C12345", "C98765"))
                .property("{\"exclude_from_slack_ai\": true }")).get().isOk(), is(true));
        assertThat(methods.adminConversationsBulkDelete(r -> r).get().isOk(), is(true));
        assertThat(methods.adminConversationsBulkArchive(r -> r).get().isOk(), is(true));
    }

    @Test
    public void adminConversationsObjects() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminConversationsCreateForObjects(r -> r
                .objectId("0019000000DmehKAAR")
                .salesforceOrgId("00DGC00000024hsuWY")
                .inviteObjectTeam(true))
                .get().isOk(), is(true));
        assertThat(methods.adminConversationsLinkObjects(r -> r
                .channel("C123")
                .recordId("0019000000DmehKAAR")
                .salesforceOrgId("00DGC00000024hsuWY"))
                .get().isOk(), is(true));
        assertThat(methods.adminConversationsUnlinkObjects(r -> r
                .channel("C123")
                .newName("example-unlinked"))
                .get().isOk(), is(true));
    }

    @Test
    public void adminConversationsWhitelist() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminConversationsWhitelistAdd(r -> r.channelId("C123").teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminConversationsWhitelistRemove(r -> r.channelId("C123").teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminConversationsWhitelistListGroupsLinkedToChannel(r -> r.channelId("C123").teamId("T123"))
                .get().isOk(), is(true));
    }

    @Test
    public void adminConversationsCustomRetention() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminConversationsGetCustomRetention(r -> r.channelId("C123"))
                .get().isOk(), is(true));
        assertThat(methods.adminConversationsSetCustomRetention(r -> r.channelId("C123").durationDays(10))
                .get().isOk(), is(true));
        assertThat(methods.adminConversationsRemoveCustomRetention(r -> r.channelId("C123"))
                .get().isOk(), is(true));
    }

    @Test
    public void adminConversationsRestrictAccess() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminConversationsRestrictAccessAddGroup(r -> r.channelId("C123").teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminConversationsRestrictAccessRemoveGroup(r -> r.channelId("C123").teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminConversationsRestrictAccessListGroups(r -> r.channelId("C123").teamId("T123"))
                .get().isOk(), is(true));
    }

    @Test
    public void adminEmoji() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminEmojiAdd(r -> r.name("smile").url("https://www.example.com"))
                .get().isOk(), is(true));
        assertThat(methods.adminEmojiAddAlias(r -> r.name("happy").aliasFor("smiley"))
                .get().isOk(), is(true));
        assertThat(methods.adminEmojiList(r -> r.limit(1).cursor("xxx"))
                .get().isOk(), is(true));
        assertThat(methods.adminEmojiRemove(r -> r.name("smile"))
                .get().isOk(), is(true));
        assertThat(methods.adminEmojiRename(r -> r.name("smile").newName("smile2"))
                .get().isOk(), is(true));
    }

    @Test
    public void adminFunctions() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminFunctionsList(r -> r.appIds(Arrays.asList(""))).get().isOk(), is(true));
        assertThat(methods.adminFunctionsPermissionsSet(r -> r.userIds(Arrays.asList(""))).get().isOk(), is(true));
        assertThat(methods.adminFunctionsPermissionsLookup(r -> r.functionIds(Arrays.asList(""))).get().isOk(), is(true));
    }

    @Test
    public void adminInviteRequests() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminInviteRequestsApprove(r -> r.inviteRequestId("id").teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminInviteRequestsDeny(r -> r.inviteRequestId("id").teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminInviteRequestsList(r -> r.teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminInviteRequestsApprovedList(r -> r.teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminInviteRequestsDeniedList(r -> r.teamId("T123"))
                .get().isOk(), is(true));
    }

    @Test
    public void adminRoles() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminRolesAddAssignments(r -> r)
                .get().isOk(), is(true));
        assertThat(methods.adminRolesListAssignments(r -> r)
                .get().isOk(), is(true));
        assertThat(methods.adminRolesRemoveAssignments(r -> r)
                .get().isOk(), is(true));
    }

    @Test
    public void adminSlackbotSkills() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminSlackbotSkillsList(r -> r
                .category("productivity")
                .cursor("xxx")
                .limit(100)
                .creatorIds(Arrays.asList("U0123ABCD"))
                .publishStatus("published")
                .autoEnabledStatus("enabled")
                .sort("usage_count")
                .sortDir("desc"))
                .get().isOk(), is(true));
        assertThat(methods.adminSlackbotSkillsPublish(r -> r.skillIds(Arrays.asList("F0123ABCD", "F0456EFGH")))
                .get().isOk(), is(true));
        assertThat(methods.adminSlackbotSkillsSetAutoEnabled(r -> r
                .skillId("F0123ABCD")
                .permissionType("named_entities")
                .usergroupIds(Arrays.asList("S0123ABCD")))
                .get().isOk(), is(true));
        assertThat(methods.adminSlackbotSkillsUnpublish(r -> r.skillIds(Arrays.asList("F0123ABCD", "F0456EFGH")))
                .get().isOk(), is(true));
    }

    @Test
    public void adminTeams() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminTeamsAdminsList(r -> r.teamId("T123").limit(1).cursor("xxx"))
                .get().isOk(), is(true));
        assertThat(methods.adminTeamsCreate(r ->
                r.teamName("foo").teamDescription("this is the team").teamDomain("awesome-domain"))
                .get().isOk(), is(true));
        assertThat(methods.adminTeamsList(r -> r.limit(1).cursor("xxx"))
                .get().isOk(), is(true));
        assertThat(methods.adminTeamsOwnersList(r -> r.teamId("T123").limit(1).cursor("xxx"))
                .get().isOk(), is(true));
        assertThat(methods.adminTeamsSettingsInfo(r -> r.teamId("T123"))
                .get().isOk(), is(true));
        assertThat(methods.adminTeamsSettingsSetDefaultChannels(r -> r.teamId("T123").channelIds(Arrays.asList("T123")))
                .get().isOk(), is(true));
        assertThat(methods.adminTeamsSettingsSetDescription(r -> r.teamId("T123").description("foo"))
                .get().isOk(), is(true));
        assertThat(methods.adminTeamsSettingsSetDiscoverability(r -> r.teamId("T123").discoverability("foo"))
                .get().isOk(), is(true));
        assertThat(methods.adminTeamsSettingsSetIcon(r -> r.teamId("T123").imageUrl("https://www.example.com"))
                .get().isOk(), is(true));
        assertThat(methods.adminTeamsSettingsSetName(r -> r.teamId("T123").name("new name"))
                .get().isOk(), is(true));
    }

    @Test
    public void adminUsers() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminUsersAssign(r -> r.teamId("T123").userId("U123").isRestricted(false))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersDeactivate(r -> r.userId("W12345678"))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersInvite(r ->
                r.teamId("T123").channelIds(Arrays.asList("C123")).email("who@example.com"))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersList(r -> r.teamId("T123").limit(1).cursor("xxx"))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersRemove(r -> r.teamId("T123").userId("U123"))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersSetAdmin(r -> r.teamId("T123").userId("U123"))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersSetOwner(r -> r.teamId("T123").userId("U123"))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersSetRegular(r -> r.teamId("T123").userId("U123"))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersSetExpiration(r -> r.teamId("T123").userId("U123").expirationTs(12345L))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersAccessPause(r -> r.userIds(Arrays.asList("U1111AAA111", "U222BBB222")).reason("Seasonal break"))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersAccessResume(r -> r.userIds(Arrays.asList("U1111AAA111", "U222BBB222")).reason("Back from break"))
                .get().isOk(), is(true));

        assertThat(methods.adminUsersSessionReset(r -> r.userId("U123").mobileOnly(false))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersSessionList(r -> r.cursor("XXXX").limit(10).teamId("T123").userId("U123"))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersSessionGetSettings(r -> r.userIds(Arrays.asList("U123")))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersSessionSetSettings(r -> r.userIds(Arrays.asList("U123")))
                .get().isOk(), is(true));
        assertThat(methods.adminUsersSessionClearSettings(r -> r.userIds(Arrays.asList("U123")))
                .get().isOk(), is(true));

        assertThat(methods.adminUsersUnsupportedVersionsExport(r -> r).get().isOk(), is(true));
    }

    @Test
    public void adminUsergroups() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminUsergroupsAddChannels(r -> r.teamId("T123").usergroupId("S123").channelIds(Arrays.asList("C123", "C234")))
                .get().isOk(), is(true));
        assertThat(methods.adminUsergroupsListChannels(r -> r.teamId("T123").usergroupId("S123").includeNumMembers(true))
                .get().isOk(), is(true));
        assertThat(methods.adminUsergroupsRemoveChannels(r -> r.usergroupId("S123").channelIds(Arrays.asList("C123", "C234")))
                .get().isOk(), is(true));
        assertThat(methods.adminUsergroupsRemoveTeams(r -> r.usergroupId("S12345678").teamIds(Arrays.asList("T12345678", "T98765432")))
                .get().isOk(), is(true));
        assertThat(methods.adminUsergroupsRemoveUsers(r -> r.id("S0604QSJC").users(Arrays.asList("U060R4BJ4", "U060RNRCZ")))
                .get().isOk(), is(true));
        assertThat(methods.adminUsergroupsUpdate(r -> r.id("S0604QSJC").name("Marketing Team").handle("marketing-team").description("Marketing gurus, PR experts and product advocates.").isVisible(true))
                .get().isOk(), is(true));
        assertThat(methods.adminUsergroupsUploadUsers(r -> r.id("S0604QSJC").fileData("U060R4BJ4,\n".getBytes(StandardCharsets.UTF_8)))
                .get().isOk(), is(true));
        assertThat(methods.adminUsergroupsAddTeams(r -> r.usergroupId("S123").teamIds(Arrays.asList("T123", "T234")))
                .get().isOk(), is(true));
        assertThat(methods.adminUsergroupsAddUsers(r -> r.id("S0123ABC456").users(Arrays.asList("U1111AAA111", "U222BBB222")))
                .get().isOk(), is(true));
        assertThat(methods.adminUsergroupsCreate(r -> r.name("Marketing Team").handle("marketing-team").purpose("Marketing gurus, PR experts and product advocates.").isVisible(true))
                .get().isOk(), is(true));
        assertThat(methods.adminUsergroupsFetch(r -> r.id("S0604QSJC"))
                .get().isOk(), is(true));
    }

    @Test
    public void adminWorkflows() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminWorkflowsSearch(r -> r.collaboratorIds(Arrays.asList(""))).get().isOk(), is(true));
        assertThat(methods.adminWorkflowsCollaboratorsAdd(r -> r.workflowIds(Arrays.asList("")).collaboratorIds(Arrays.asList(""))).get().isOk(), is(true));
        assertThat(methods.adminWorkflowsCollaboratorsRemove(r -> r.workflowIds(Arrays.asList("")).collaboratorIds(Arrays.asList(""))).get().isOk(), is(true));
        assertThat(methods.adminWorkflowsPermissionsLookup(r -> r.workflowIds(Arrays.asList(""))).get().isOk(), is(true));
        assertThat(methods.adminWorkflowsUnpublish(r -> r.workflowIds(Arrays.asList(""))).get().isOk(), is(true));
    }

    @Test
    public void adminWorkflowsTriggersTypesPermissions() throws Exception {
        AsyncMethodsClient methods = slack.methodsAsync(ValidToken);

        assertThat(methods.adminWorkflowsTriggersTypesPermissionsLookup(r -> r
                .triggerTypeIds(Arrays.asList("FTT01", "FTT02", "FTT03")))
                .get().isOk(), is(true));
        assertThat(methods.adminWorkflowsTriggersTypesPermissionsSet(r -> r
                .id("FTT01")
                .visibility("everyone"))
                .get().isOk(), is(true));
    }
}
