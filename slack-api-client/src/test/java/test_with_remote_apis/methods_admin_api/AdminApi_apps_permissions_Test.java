package test_with_remote_apis.methods_admin_api;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.admin.apps.permissions.AdminAppsPermissionsAddResponse;
import com.slack.api.methods.response.admin.apps.permissions.AdminAppsPermissionsListResponse;
import com.slack.api.methods.response.admin.apps.permissions.AdminAppsPermissionsRemoveResponse;
import com.slack.api.methods.response.admin.apps.permissions.AdminAppsPermissionsSetResponse;
import com.slack.api.methods.response.apps.manifest.AppsManifestCreateResponse;
import com.slack.api.methods.response.apps.manifest.AppsManifestDeleteResponse;
import com.slack.api.methods.response.conversations.ConversationsListResponse;
import com.slack.api.model.Conversation;
import com.slack.api.model.ConversationType;
import com.slack.api.model.manifest.AppManifestParams;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;

@Slf4j
public class AdminApi_apps_permissions_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    static String orgAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);
    static String gridTeamId = System.getenv(Constants.SLACK_SDK_TEST_GRID_TEAM_ID);
    static String namedUserId = System.getenv(Constants.SLACK_SDK_TEST_GRID_USER_ID_ADMIN_AUTH);
    static String usergroupId = System.getenv(Constants.SLACK_SDK_TEST_GRID_IDP_USERGROUP_ID);

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("admin.apps.permissions.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    static String createApp(MethodsClient client) throws Exception {
        AppManifestParams manifest = AppManifestParams.builder()
                .displayInformation(AppManifestParams.DisplayInformation.builder()
                        .name("app-permissions-test-app")
                        .build())
                .build();
        AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
        assertThat(creation.getError(), is(nullValue()));
        return creation.getAppId();
    }

    static void deleteApp(MethodsClient client, String appId) throws Exception {
        AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
        if (deletion.getError() != null) {
            log.error("Failed to delete the test app {}: {}", appId, deletion.getError());
        }
    }

    static List<String> listChannelIds(MethodsClient client) throws Exception {
        ConversationsListResponse channels = client.conversationsList(r -> r
                .teamId(gridTeamId)
                .types(Collections.singletonList(ConversationType.PUBLIC_CHANNEL))
                .excludeArchived(true)
                .limit(2));
        assertThat(channels.getError(), is(nullValue()));
        assertThat(channels.getChannels().size(), is(2));
        return channels.getChannels().stream().map(Conversation::getId).collect(Collectors.toList());
    }

    @Test
    public void add() throws Exception {
        if (orgAdminUserToken != null && gridTeamId != null && namedUserId != null && usergroupId != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            String appId = createApp(client);
            try {
                List<String> channelIds = listChannelIds(client);
                AdminAppsPermissionsSetResponse namedEntities = client.adminAppsPermissionsSet(r -> r
                        .appId(appId)
                        .permissionType("named_entities")
                        .userIds(Collections.singletonList(namedUserId))
                        .channelRestrictionMode("specific_channels")
                        .channelIds(Collections.singletonList(channelIds.get(0))));
                assertThat(namedEntities.getError(), is(nullValue()));
                String userId = client.authTest(r -> r).getUserId();
                AdminAppsPermissionsAddResponse addition = client.adminAppsPermissionsAdd(r -> r
                        .appId(appId)
                        .userIds(Collections.singletonList(userId))
                        .usergroupIds(Collections.singletonList(usergroupId))
                        .channelIds(Collections.singletonList(channelIds.get(1))));
                assertThat(addition.getError(), is(nullValue()));
                assertThat(addition.isOk(), is(true));
                assertThat(addition.getPermissionType(), is("named_entities"));
                assertThat(addition.getUserIds(), containsInAnyOrder(namedUserId, userId));
                assertThat(addition.getUsergroupIds(), is(Collections.singletonList(usergroupId)));
                assertThat(addition.getChannelRestrictionMode(), is("specific_channels"));
                assertThat(addition.getChannelIds(), containsInAnyOrder(channelIds.get(0), channelIds.get(1)));
            } finally {
                deleteApp(client, appId);
            }
        }
    }

    @Test
    public void list() throws Exception {
        if (orgAdminUserToken != null && gridTeamId != null && namedUserId != null && usergroupId != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            String appId = createApp(client);
            try {
                AdminAppsPermissionsListResponse everyone = client.adminAppsPermissionsList(r -> r.appId(appId));
                assertThat(everyone.getError(), is(nullValue()));
                assertThat(everyone.isOk(), is(true));
                assertThat(everyone.getPermissionType(), is("everyone"));
                assertThat(everyone.getUserIds(), is(nullValue()));
                List<String> channelIds = listChannelIds(client);
                AdminAppsPermissionsSetResponse namedEntities = client.adminAppsPermissionsSet(r -> r
                        .appId(appId)
                        .permissionType("named_entities")
                        .userIds(Collections.singletonList(namedUserId))
                        .usergroupIds(Collections.singletonList(usergroupId))
                        .channelRestrictionMode("specific_channels")
                        .channelIds(Collections.singletonList(channelIds.get(0))));
                assertThat(namedEntities.getError(), is(nullValue()));
                AdminAppsPermissionsListResponse named = slack.methodsAsync(orgAdminUserToken).adminAppsPermissionsList(r -> r
                        .appId(appId)).get();
                assertThat(named.getError(), is(nullValue()));
                assertThat(named.getPermissionType(), is("named_entities"));
                assertThat(named.getUserIds(), is(Collections.singletonList(namedUserId)));
                assertThat(named.getUsergroupIds(), is(Collections.singletonList(usergroupId)));
                assertThat(named.getChannelRestrictionMode(), is("specific_channels"));
                assertThat(named.getChannelIds(), is(Collections.singletonList(channelIds.get(0))));
            } finally {
                deleteApp(client, appId);
            }
        }
    }

    @Test
    public void remove() throws Exception {
        if (orgAdminUserToken != null && gridTeamId != null && namedUserId != null && usergroupId != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            String appId = createApp(client);
            try {
                List<String> channelIds = listChannelIds(client);
                String userId = client.authTest(r -> r).getUserId();
                AdminAppsPermissionsSetResponse namedEntities = client.adminAppsPermissionsSet(r -> r
                        .appId(appId)
                        .permissionType("named_entities")
                        .userIds(Arrays.asList(namedUserId, userId))
                        .usergroupIds(Collections.singletonList(usergroupId))
                        .channelRestrictionMode("specific_channels")
                        .channelIds(channelIds));
                assertThat(namedEntities.getError(), is(nullValue()));
                AdminAppsPermissionsRemoveResponse removal = client.adminAppsPermissionsRemove(r -> r
                        .appId(appId)
                        .userIds(Collections.singletonList(userId))
                        .usergroupIds(Collections.singletonList(usergroupId))
                        .channelIds(Collections.singletonList(channelIds.get(1))));
                assertThat(removal.getError(), is(nullValue()));
                assertThat(removal.isOk(), is(true));
                assertThat(removal.getPermissionType(), is("named_entities"));
                assertThat(removal.getUserIds(), is(Collections.singletonList(namedUserId)));
                assertThat(removal.getUsergroupIds(), is(nullValue()));
                assertThat(removal.getChannelRestrictionMode(), is("specific_channels"));
                assertThat(removal.getChannelIds(), is(Collections.singletonList(channelIds.get(0))));
                AdminAppsPermissionsListResponse remaining = slack.methodsAsync(orgAdminUserToken).adminAppsPermissionsList(r -> r
                        .appId(appId)).get();
                assertThat(remaining.getError(), is(nullValue()));
                assertThat(remaining.getUserIds(), is(Collections.singletonList(namedUserId)));
                assertThat(remaining.getChannelIds(), is(Collections.singletonList(channelIds.get(0))));
            } finally {
                deleteApp(client, appId);
            }
        }
    }

    @Test
    public void set() throws Exception {
        if (orgAdminUserToken != null && gridTeamId != null && namedUserId != null && usergroupId != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            String appId = createApp(client);
            try {
                List<String> channelIds = listChannelIds(client);
                AdminAppsPermissionsSetResponse namedEntities = client.adminAppsPermissionsSet(r -> r
                        .appId(appId)
                        .permissionType("named_entities")
                        .userIds(Collections.singletonList(namedUserId))
                        .usergroupIds(Collections.singletonList(usergroupId))
                        .channelRestrictionMode("specific_channels")
                        .channelIds(channelIds));
                assertThat(namedEntities.getError(), is(nullValue()));
                assertThat(namedEntities.isOk(), is(true));
                assertThat(namedEntities.getPermissionType(), is("named_entities"));
                assertThat(namedEntities.getUserIds(), is(Collections.singletonList(namedUserId)));
                assertThat(namedEntities.getUsergroupIds(), is(Collections.singletonList(usergroupId)));
                assertThat(namedEntities.getChannelRestrictionMode(), is("specific_channels"));
                assertThat(namedEntities.getChannelIds(), containsInAnyOrder(channelIds.get(0), channelIds.get(1)));
                AdminAppsPermissionsListResponse named = client.adminAppsPermissionsList(r -> r.appId(appId));
                assertThat(named.getError(), is(nullValue()));
                assertThat(named.getPermissionType(), is("named_entities"));
                assertThat(named.getUserIds(), is(Collections.singletonList(namedUserId)));
                AdminAppsPermissionsSetResponse noOne = slack.methodsAsync(orgAdminUserToken).adminAppsPermissionsSet(r -> r
                        .appId(appId)
                        .permissionType("no_one")).get();
                assertThat(noOne.getError(), is(nullValue()));
                assertThat(noOne.getPermissionType(), is("no_one"));
                assertThat(noOne.getChannelRestrictionMode(), is("no_one"));
                assertThat(noOne.getUserIds(), is(nullValue()));
                AdminAppsPermissionsSetResponse everyone = client.adminAppsPermissionsSet(r -> r
                        .appId(appId)
                        .permissionType("everyone")
                        .channelRestrictionMode("all_channels"));
                assertThat(everyone.getError(), is(nullValue()));
                assertThat(everyone.getPermissionType(), is("everyone"));
                assertThat(everyone.getChannelRestrictionMode(), is("all_channels"));
                assertThat(everyone.getChannelIds(), is(nullValue()));
            } finally {
                deleteApp(client, appId);
            }
        }
    }
}
