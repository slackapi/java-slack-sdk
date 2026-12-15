package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.methods.response.admin.apps.AdminAppsApproveResponse;
import com.slack.api.methods.response.apps.AppsManagedInstallResponse;
import com.slack.api.methods.response.apps.manifest.AppsManifestCreateResponse;
import com.slack.api.methods.response.apps.manifest.AppsManifestDeleteResponse;
import com.slack.api.methods.response.auth.AuthTestResponse;
import com.slack.api.methods.response.conversations.ConversationsListResponse;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsAddResponse;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsListResponse;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsRemoveResponse;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsSetResponse;
import com.slack.api.model.ConversationType;
import com.slack.api.model.manifest.AppManifestParams;
import config.Constants;
import config.SlackTestConfig;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;

@Slf4j
public class workflows_triggers_permissions_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    static String managerAppToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);
    static String gridTeamId = System.getenv(Constants.SLACK_SDK_TEST_GRID_TEAM_ID);
    static String namedUserId = System.getenv(Constants.SLACK_SDK_TEST_GRID_USER_ID_ADMIN_AUTH);

    @Data
    public static class WorkflowsTriggersCreateResponse implements SlackApiTextResponse {
        private boolean ok;
        private String warning;
        private String error;
        private String needed;
        private String provided;
        private transient Map<String, List<String>> httpResponseHeaders;

        private Trigger trigger;

        @Data
        public static class Trigger {
            private String id;
        }
    }

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("workflows.triggers.permissions.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    @Test
    public void add() throws Exception {
        if (managerAppToken != null && gridTeamId != null && namedUserId != null) {
            MethodsClient client = slack.methods(managerAppToken);
            AppManifestParams manifest = AppManifestParams.builder()
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("trigger-permissions-test-app")
                            .build())
                    .features(AppManifestParams.Features.builder()
                            .botUser(AppManifestParams.BotUser.builder()
                                    .displayName("trigger-permissions-test-app")
                                    .build())
                            .build())
                    .oauthConfig(AppManifestParams.OAuthConfig.builder()
                            .scopes(AppManifestParams.Scopes.builder()
                                    .bot(Arrays.asList("triggers:read", "triggers:write"))
                                    .build())
                            .build())
                    .settings(AppManifestParams.Settings.builder()
                            .orgDeployEnabled(true)
                            .functionRuntime("remote")
                            .build())
                    .workflows(Collections.singletonMap("delay_workflow", AppManifestParams.Workflow.builder()
                            .title("Delay")
                            .description("Waits a minute")
                            .steps(Collections.singletonList(AppManifestParams.WorkflowStep.builder()
                                    .id("0")
                                    .functionId("slack#/functions/delay")
                                    .inputs(Collections.singletonMap("minutes_to_delay", 1))
                                    .build()))
                            .build()))
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                AuthTestResponse auth = client.authTest(r -> r);
                String userId = auth.getUserId();
                String enterpriseId = auth.getEnterpriseId();
                AdminAppsApproveResponse approval = client.adminAppsApprove(r -> r
                        .appId(appId)
                        .enterpriseId(enterpriseId));
                assertThat(approval.getError(), is(nullValue()));
                AppsManagedInstallResponse installation = client.appsManagedInstall(r -> r
                        .appId(appId)
                        .teamId(gridTeamId));
                assertThat(installation.getError(), is(nullValue()));
                String botToken = installation.getApiAccessTokens().getBotAccessToken();
                WorkflowsTriggersCreateResponse trigger = Slack.getInstance().methods().postFormWithTokenAndParseResponse(f -> f
                                .add("type", "shortcut")
                                .add("name", "Delay")
                                .add("workflow", "#/workflows/delay_workflow"),
                        "workflows.triggers.create",
                        botToken,
                        WorkflowsTriggersCreateResponse.class);
                assertThat(trigger.getError(), is(nullValue()));
                String triggerId = trigger.getTrigger().getId();
                WorkflowsTriggersPermissionsSetResponse namedEntities = slack.methods(botToken).workflowsTriggersPermissionsSet(r -> r
                        .triggerId(triggerId)
                        .permissionType("named_entities")
                        .userIds(Collections.singletonList(namedUserId)));
                assertThat(namedEntities.getError(), is(nullValue()));
                ConversationsListResponse channels = client.conversationsList(r -> r
                        .teamId(gridTeamId)
                        .types(Collections.singletonList(ConversationType.PUBLIC_CHANNEL))
                        .excludeArchived(true)
                        .limit(1));
                assertThat(channels.getError(), is(nullValue()));
                String channelId = channels.getChannels().get(0).getId();
                WorkflowsTriggersPermissionsAddResponse addition = slack.methods(botToken).workflowsTriggersPermissionsAdd(r -> r
                        .triggerId(triggerId)
                        .userIds(Collections.singletonList(userId))
                        .channelIds(Collections.singletonList(channelId))
                        .teamIds(Collections.singletonList(gridTeamId))
                        .orgIds(Collections.singletonList(enterpriseId)));
                assertThat(addition.getError(), is(nullValue()));
                assertThat(addition.isOk(), is(true));
                assertThat(addition.getPermissionType(), is("named_entities"));
                assertThat(addition.getUserIds(), containsInAnyOrder(namedUserId, userId));
                assertThat(addition.getChannelIds(), is(Collections.singletonList(channelId)));
                assertThat(addition.getTeamIds(), is(Collections.singletonList(gridTeamId)));
                assertThat(addition.getOrgIds(), is(Collections.singletonList(enterpriseId)));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                if (deletion.getError() != null) {
                    log.error("Failed to delete the test app {}: {}", appId, deletion.getError());
                }
            }
        }
    }

    @Test
    public void list() throws Exception {
        if (managerAppToken != null && gridTeamId != null && namedUserId != null) {
            MethodsClient client = slack.methods(managerAppToken);
            AppManifestParams manifest = AppManifestParams.builder()
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("trigger-permissions-test-app")
                            .build())
                    .features(AppManifestParams.Features.builder()
                            .botUser(AppManifestParams.BotUser.builder()
                                    .displayName("trigger-permissions-test-app")
                                    .build())
                            .build())
                    .oauthConfig(AppManifestParams.OAuthConfig.builder()
                            .scopes(AppManifestParams.Scopes.builder()
                                    .bot(Arrays.asList("triggers:read", "triggers:write"))
                                    .build())
                            .build())
                    .settings(AppManifestParams.Settings.builder()
                            .orgDeployEnabled(true)
                            .functionRuntime("remote")
                            .build())
                    .workflows(Collections.singletonMap("delay_workflow", AppManifestParams.Workflow.builder()
                            .title("Delay")
                            .description("Waits a minute")
                            .steps(Collections.singletonList(AppManifestParams.WorkflowStep.builder()
                                    .id("0")
                                    .functionId("slack#/functions/delay")
                                    .inputs(Collections.singletonMap("minutes_to_delay", 1))
                                    .build()))
                            .build()))
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                AuthTestResponse auth = client.authTest(r -> r);
                String userId = auth.getUserId();
                String enterpriseId = auth.getEnterpriseId();
                AdminAppsApproveResponse approval = client.adminAppsApprove(r -> r
                        .appId(appId)
                        .enterpriseId(enterpriseId));
                assertThat(approval.getError(), is(nullValue()));
                AppsManagedInstallResponse installation = client.appsManagedInstall(r -> r
                        .appId(appId)
                        .teamId(gridTeamId));
                assertThat(installation.getError(), is(nullValue()));
                String botToken = installation.getApiAccessTokens().getBotAccessToken();
                WorkflowsTriggersCreateResponse trigger = Slack.getInstance().methods().postFormWithTokenAndParseResponse(f -> f
                                .add("type", "shortcut")
                                .add("name", "Delay")
                                .add("workflow", "#/workflows/delay_workflow"),
                        "workflows.triggers.create",
                        botToken,
                        WorkflowsTriggersCreateResponse.class);
                assertThat(trigger.getError(), is(nullValue()));
                String triggerId = trigger.getTrigger().getId();
                WorkflowsTriggersPermissionsListResponse everyone = slack.methodsAsync(botToken).workflowsTriggersPermissionsList(r -> r
                        .triggerId(triggerId)).get();
                assertThat(everyone.getError(), is(nullValue()));
                assertThat(everyone.getPermissionType(), is("everyone"));
                assertThat(everyone.getUserIds(), is(nullValue()));
                WorkflowsTriggersPermissionsSetResponse namedEntities = slack.methods(botToken).workflowsTriggersPermissionsSet(r -> r
                        .triggerId(triggerId)
                        .permissionType("named_entities")
                        .userIds(Collections.singletonList(namedUserId)));
                assertThat(namedEntities.getError(), is(nullValue()));
                ConversationsListResponse channels = client.conversationsList(r -> r
                        .teamId(gridTeamId)
                        .types(Collections.singletonList(ConversationType.PUBLIC_CHANNEL))
                        .excludeArchived(true)
                        .limit(1));
                assertThat(channels.getError(), is(nullValue()));
                String channelId = channels.getChannels().get(0).getId();
                WorkflowsTriggersPermissionsAddResponse addition = slack.methods(botToken).workflowsTriggersPermissionsAdd(r -> r
                        .triggerId(triggerId)
                        .userIds(Collections.singletonList(userId))
                        .channelIds(Collections.singletonList(channelId))
                        .teamIds(Collections.singletonList(gridTeamId))
                        .orgIds(Collections.singletonList(enterpriseId)));
                assertThat(addition.getError(), is(nullValue()));
                WorkflowsTriggersPermissionsListResponse named = slack.methods(botToken).workflowsTriggersPermissionsList(r -> r
                        .triggerId(triggerId));
                assertThat(named.getError(), is(nullValue()));
                assertThat(named.isOk(), is(true));
                assertThat(named.getPermissionType(), is("named_entities"));
                assertThat(named.getUserIds(), containsInAnyOrder(namedUserId, userId));
                assertThat(named.getChannelIds(), is(Collections.singletonList(channelId)));
                assertThat(named.getTeamIds(), is(Collections.singletonList(gridTeamId)));
                assertThat(named.getOrgIds(), is(Collections.singletonList(enterpriseId)));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                if (deletion.getError() != null) {
                    log.error("Failed to delete the test app {}: {}", appId, deletion.getError());
                }
            }
        }
    }

    @Test
    public void remove() throws Exception {
        if (managerAppToken != null && gridTeamId != null && namedUserId != null) {
            MethodsClient client = slack.methods(managerAppToken);
            AppManifestParams manifest = AppManifestParams.builder()
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("trigger-permissions-test-app")
                            .build())
                    .features(AppManifestParams.Features.builder()
                            .botUser(AppManifestParams.BotUser.builder()
                                    .displayName("trigger-permissions-test-app")
                                    .build())
                            .build())
                    .oauthConfig(AppManifestParams.OAuthConfig.builder()
                            .scopes(AppManifestParams.Scopes.builder()
                                    .bot(Arrays.asList("triggers:read", "triggers:write"))
                                    .build())
                            .build())
                    .settings(AppManifestParams.Settings.builder()
                            .orgDeployEnabled(true)
                            .functionRuntime("remote")
                            .build())
                    .workflows(Collections.singletonMap("delay_workflow", AppManifestParams.Workflow.builder()
                            .title("Delay")
                            .description("Waits a minute")
                            .steps(Collections.singletonList(AppManifestParams.WorkflowStep.builder()
                                    .id("0")
                                    .functionId("slack#/functions/delay")
                                    .inputs(Collections.singletonMap("minutes_to_delay", 1))
                                    .build()))
                            .build()))
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                AuthTestResponse auth = client.authTest(r -> r);
                String userId = auth.getUserId();
                String enterpriseId = auth.getEnterpriseId();
                AdminAppsApproveResponse approval = client.adminAppsApprove(r -> r
                        .appId(appId)
                        .enterpriseId(enterpriseId));
                assertThat(approval.getError(), is(nullValue()));
                AppsManagedInstallResponse installation = client.appsManagedInstall(r -> r
                        .appId(appId)
                        .teamId(gridTeamId));
                assertThat(installation.getError(), is(nullValue()));
                String botToken = installation.getApiAccessTokens().getBotAccessToken();
                WorkflowsTriggersCreateResponse trigger = Slack.getInstance().methods().postFormWithTokenAndParseResponse(f -> f
                                .add("type", "shortcut")
                                .add("name", "Delay")
                                .add("workflow", "#/workflows/delay_workflow"),
                        "workflows.triggers.create",
                        botToken,
                        WorkflowsTriggersCreateResponse.class);
                assertThat(trigger.getError(), is(nullValue()));
                String triggerId = trigger.getTrigger().getId();
                WorkflowsTriggersPermissionsSetResponse namedEntities = slack.methods(botToken).workflowsTriggersPermissionsSet(r -> r
                        .triggerId(triggerId)
                        .permissionType("named_entities")
                        .userIds(Collections.singletonList(namedUserId)));
                assertThat(namedEntities.getError(), is(nullValue()));
                ConversationsListResponse channels = client.conversationsList(r -> r
                        .teamId(gridTeamId)
                        .types(Collections.singletonList(ConversationType.PUBLIC_CHANNEL))
                        .excludeArchived(true)
                        .limit(1));
                assertThat(channels.getError(), is(nullValue()));
                String channelId = channels.getChannels().get(0).getId();
                WorkflowsTriggersPermissionsAddResponse addition = slack.methods(botToken).workflowsTriggersPermissionsAdd(r -> r
                        .triggerId(triggerId)
                        .userIds(Collections.singletonList(userId))
                        .channelIds(Collections.singletonList(channelId))
                        .teamIds(Collections.singletonList(gridTeamId))
                        .orgIds(Collections.singletonList(enterpriseId)));
                assertThat(addition.getError(), is(nullValue()));
                WorkflowsTriggersPermissionsRemoveResponse removal = slack.methods(botToken).workflowsTriggersPermissionsRemove(r -> r
                        .triggerId(triggerId)
                        .userIds(Collections.singletonList(userId))
                        .channelIds(Collections.singletonList(channelId))
                        .teamIds(Collections.singletonList(gridTeamId))
                        .orgIds(Collections.singletonList(enterpriseId)));
                assertThat(removal.getError(), is(nullValue()));
                assertThat(removal.isOk(), is(true));
                assertThat(removal.getPermissionType(), is("named_entities"));
                assertThat(removal.getUserIds(), is(Collections.singletonList(namedUserId)));
                assertThat(removal.getChannelIds(), is(nullValue()));
                assertThat(removal.getTeamIds(), is(nullValue()));
                assertThat(removal.getOrgIds(), is(nullValue()));
                WorkflowsTriggersPermissionsListResponse remaining = slack.methods(botToken).workflowsTriggersPermissionsList(r -> r
                        .triggerId(triggerId));
                assertThat(remaining.getError(), is(nullValue()));
                assertThat(remaining.getUserIds(), is(Collections.singletonList(namedUserId)));
                assertThat(remaining.getChannelIds(), is(nullValue()));
                assertThat(remaining.getTeamIds(), is(nullValue()));
                assertThat(remaining.getOrgIds(), is(nullValue()));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                if (deletion.getError() != null) {
                    log.error("Failed to delete the test app {}: {}", appId, deletion.getError());
                }
            }
        }
    }

    @Test
    public void set() throws Exception {
        if (managerAppToken != null && gridTeamId != null && namedUserId != null) {
            MethodsClient client = slack.methods(managerAppToken);
            AppManifestParams manifest = AppManifestParams.builder()
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("trigger-permissions-test-app")
                            .build())
                    .features(AppManifestParams.Features.builder()
                            .botUser(AppManifestParams.BotUser.builder()
                                    .displayName("trigger-permissions-test-app")
                                    .build())
                            .build())
                    .oauthConfig(AppManifestParams.OAuthConfig.builder()
                            .scopes(AppManifestParams.Scopes.builder()
                                    .bot(Arrays.asList("triggers:read", "triggers:write"))
                                    .build())
                            .build())
                    .settings(AppManifestParams.Settings.builder()
                            .orgDeployEnabled(true)
                            .functionRuntime("remote")
                            .build())
                    .workflows(Collections.singletonMap("delay_workflow", AppManifestParams.Workflow.builder()
                            .title("Delay")
                            .description("Waits a minute")
                            .steps(Collections.singletonList(AppManifestParams.WorkflowStep.builder()
                                    .id("0")
                                    .functionId("slack#/functions/delay")
                                    .inputs(Collections.singletonMap("minutes_to_delay", 1))
                                    .build()))
                            .build()))
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                AuthTestResponse auth = client.authTest(r -> r);
                String userId = auth.getUserId();
                String enterpriseId = auth.getEnterpriseId();
                AdminAppsApproveResponse approval = client.adminAppsApprove(r -> r
                        .appId(appId)
                        .enterpriseId(enterpriseId));
                assertThat(approval.getError(), is(nullValue()));
                AppsManagedInstallResponse installation = client.appsManagedInstall(r -> r
                        .appId(appId)
                        .teamId(gridTeamId));
                assertThat(installation.getError(), is(nullValue()));
                String botToken = installation.getApiAccessTokens().getBotAccessToken();
                WorkflowsTriggersCreateResponse trigger = Slack.getInstance().methods().postFormWithTokenAndParseResponse(f -> f
                                .add("type", "shortcut")
                                .add("name", "Delay")
                                .add("workflow", "#/workflows/delay_workflow"),
                        "workflows.triggers.create",
                        botToken,
                        WorkflowsTriggersCreateResponse.class);
                assertThat(trigger.getError(), is(nullValue()));
                String triggerId = trigger.getTrigger().getId();
                WorkflowsTriggersPermissionsSetResponse namedEntities = slack.methods(botToken).workflowsTriggersPermissionsSet(r -> r
                        .triggerId(triggerId)
                        .permissionType("named_entities")
                        .userIds(Arrays.asList(namedUserId, userId)));
                assertThat(namedEntities.getError(), is(nullValue()));
                assertThat(namedEntities.isOk(), is(true));
                assertThat(namedEntities.getPermissionType(), is("named_entities"));
                assertThat(namedEntities.getUserIds(), containsInAnyOrder(namedUserId, userId));
                WorkflowsTriggersPermissionsListResponse named = slack.methods(botToken).workflowsTriggersPermissionsList(r -> r
                        .triggerId(triggerId));
                assertThat(named.getError(), is(nullValue()));
                assertThat(named.getPermissionType(), is("named_entities"));
                assertThat(named.getUserIds(), containsInAnyOrder(namedUserId, userId));
                WorkflowsTriggersPermissionsSetResponse collaborators = slack.methodsAsync(botToken).workflowsTriggersPermissionsSet(r -> r
                        .triggerId(triggerId)
                        .permissionType("app_collaborators")).get();
                assertThat(collaborators.getError(), is(nullValue()));
                assertThat(collaborators.getPermissionType(), is("app_collaborators"));
                WorkflowsTriggersPermissionsSetResponse everyone = slack.methods(botToken).workflowsTriggersPermissionsSet(r -> r
                        .triggerId(triggerId)
                        .permissionType("everyone"));
                assertThat(everyone.getError(), is(nullValue()));
                assertThat(everyone.getPermissionType(), is("everyone"));
                WorkflowsTriggersPermissionsListResponse anyone = slack.methods(botToken).workflowsTriggersPermissionsList(r -> r
                        .triggerId(triggerId));
                assertThat(anyone.getError(), is(nullValue()));
                assertThat(anyone.getPermissionType(), is("everyone"));
                assertThat(anyone.getUserIds(), is(nullValue()));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                if (deletion.getError() != null) {
                    log.error("Failed to delete the test app {}: {}", appId, deletion.getError());
                }
            }
        }
    }
}
