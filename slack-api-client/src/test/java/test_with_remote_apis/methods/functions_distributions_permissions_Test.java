package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.apps.manifest.AppsManifestCreateResponse;
import com.slack.api.methods.response.apps.manifest.AppsManifestDeleteResponse;
import com.slack.api.methods.response.auth.AuthTestResponse;
import com.slack.api.methods.response.functions.distributions.permissions.FunctionsDistributionsPermissionsAddResponse;
import com.slack.api.methods.response.functions.distributions.permissions.FunctionsDistributionsPermissionsListResponse;
import com.slack.api.methods.response.functions.distributions.permissions.FunctionsDistributionsPermissionsRemoveResponse;
import com.slack.api.methods.response.functions.distributions.permissions.FunctionsDistributionsPermissionsSetResponse;
import com.slack.api.model.event.FunctionExecutedEvent;
import com.slack.api.model.manifest.AppManifestParams;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class functions_distributions_permissions_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    static String orgAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);
    static String granteeUserId = System.getenv(Constants.SLACK_SDK_TEST_GRID_USER_ID_ADMIN_AUTH);
    static String teamId = System.getenv(Constants.SLACK_SDK_TEST_GRID_TEAM_ID);

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("functions.distributions.permissions.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    @Test
    public void add() throws Exception {
        if (orgAdminUserToken != null && granteeUserId != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            Map<String, AppManifestParams.ParameterProperty> properties = new HashMap<>();
            properties.put("message", AppManifestParams.ParameterProperty.builder()
                    .type("string")
                    .title("Message")
                    .build());
            Map<String, AppManifestParams.Function> functions = new HashMap<>();
            functions.put("distributions_test_function", AppManifestParams.Function.builder()
                    .title("Distributions test function")
                    .description("A function to share")
                    .inputParameters(AppManifestParams.InputParameters.builder().properties(properties).build())
                    .outputParameters(AppManifestParams.OutputParameters.builder().properties(properties).build())
                    .build());
            AppManifestParams manifest = AppManifestParams.builder()
                    .metadata(AppManifestParams.Metadata.builder().majorVersion(2).build())
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("distributions-test-app")
                            .build())
                    .settings(AppManifestParams.Settings.builder()
                            .functionRuntime("remote")
                            .eventSubscriptions(AppManifestParams.EventSubscriptions.builder()
                                    .botEvents(Arrays.asList(FunctionExecutedEvent.TYPE_NAME))
                                    .build())
                            .socketModeEnabled(true)
                            .orgDeployEnabled(true)
                            .build())
                    .features(AppManifestParams.Features.builder()
                            .botUser(AppManifestParams.BotUser.builder().displayName("distributions-test-app").build())
                            .build())
                    .functions(functions)
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                String userId = client.authTest(r -> r).getUserId();
                FunctionsDistributionsPermissionsSetResponse namedEntities = client.functionsDistributionsPermissionsSet(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function")
                        .permissionType("named_entities")
                        .userIds(Arrays.asList(userId)));
                assertThat(namedEntities.getError(), is(nullValue()));
                FunctionsDistributionsPermissionsAddResponse addition = client.functionsDistributionsPermissionsAdd(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function")
                        .userIds(Arrays.asList(granteeUserId)));
                assertThat(addition.getError(), is(nullValue()));
                assertThat(addition.isOk(), is(true));
                assertThat(addition.getPermissionType(), is("named_entities"));
                List<String> userIds = new ArrayList<>();
                for (FunctionsDistributionsPermissionsAddResponse.User user : addition.getUsers()) {
                    userIds.add(user.getUserId());
                }
                assertThat(userIds, hasItems(userId, granteeUserId));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                if (deletion.getError() != null) {
                    log.error("Failed to delete the test app: {}", deletion.getError());
                }
            }
        }
    }

    @Test
    public void list() throws Exception {
        if (orgAdminUserToken != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            Map<String, AppManifestParams.ParameterProperty> properties = new HashMap<>();
            properties.put("message", AppManifestParams.ParameterProperty.builder()
                    .type("string")
                    .title("Message")
                    .build());
            Map<String, AppManifestParams.Function> functions = new HashMap<>();
            functions.put("distributions_test_function", AppManifestParams.Function.builder()
                    .title("Distributions test function")
                    .description("A function to share")
                    .inputParameters(AppManifestParams.InputParameters.builder().properties(properties).build())
                    .outputParameters(AppManifestParams.OutputParameters.builder().properties(properties).build())
                    .build());
            AppManifestParams manifest = AppManifestParams.builder()
                    .metadata(AppManifestParams.Metadata.builder().majorVersion(2).build())
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("distributions-test-app")
                            .build())
                    .settings(AppManifestParams.Settings.builder()
                            .functionRuntime("remote")
                            .eventSubscriptions(AppManifestParams.EventSubscriptions.builder()
                                    .botEvents(Arrays.asList(FunctionExecutedEvent.TYPE_NAME))
                                    .build())
                            .socketModeEnabled(true)
                            .orgDeployEnabled(true)
                            .build())
                    .features(AppManifestParams.Features.builder()
                            .botUser(AppManifestParams.BotUser.builder().displayName("distributions-test-app").build())
                            .build())
                    .functions(functions)
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                String userId = client.authTest(r -> r).getUserId();
                FunctionsDistributionsPermissionsListResponse listing = client.functionsDistributionsPermissionsList(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function"));
                assertThat(listing.getError(), is(nullValue()));
                assertThat(listing.isOk(), is(true));
                assertThat(listing.getPermissionType(), is("app_collaborators"));
                List<String> userIds = new ArrayList<>();
                for (FunctionsDistributionsPermissionsListResponse.User user : listing.getUsers()) {
                    userIds.add(user.getUserId());
                }
                assertThat(userIds, is(Collections.singletonList(userId)));
                FunctionsDistributionsPermissionsListResponse asyncListing = slack.methodsAsync(orgAdminUserToken).functionsDistributionsPermissionsList(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function")).get();
                assertThat(asyncListing.getError(), is(nullValue()));
                assertThat(asyncListing.getPermissionType(), is("app_collaborators"));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                if (deletion.getError() != null) {
                    log.error("Failed to delete the test app: {}", deletion.getError());
                }
            }
        }
    }

    @Test
    public void remove() throws Exception {
        if (orgAdminUserToken != null && granteeUserId != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            Map<String, AppManifestParams.ParameterProperty> properties = new HashMap<>();
            properties.put("message", AppManifestParams.ParameterProperty.builder()
                    .type("string")
                    .title("Message")
                    .build());
            Map<String, AppManifestParams.Function> functions = new HashMap<>();
            functions.put("distributions_test_function", AppManifestParams.Function.builder()
                    .title("Distributions test function")
                    .description("A function to share")
                    .inputParameters(AppManifestParams.InputParameters.builder().properties(properties).build())
                    .outputParameters(AppManifestParams.OutputParameters.builder().properties(properties).build())
                    .build());
            AppManifestParams manifest = AppManifestParams.builder()
                    .metadata(AppManifestParams.Metadata.builder().majorVersion(2).build())
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("distributions-test-app")
                            .build())
                    .settings(AppManifestParams.Settings.builder()
                            .functionRuntime("remote")
                            .eventSubscriptions(AppManifestParams.EventSubscriptions.builder()
                                    .botEvents(Arrays.asList(FunctionExecutedEvent.TYPE_NAME))
                                    .build())
                            .socketModeEnabled(true)
                            .orgDeployEnabled(true)
                            .build())
                    .features(AppManifestParams.Features.builder()
                            .botUser(AppManifestParams.BotUser.builder().displayName("distributions-test-app").build())
                            .build())
                    .functions(functions)
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                String userId = client.authTest(r -> r).getUserId();
                FunctionsDistributionsPermissionsSetResponse namedEntities = client.functionsDistributionsPermissionsSet(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function")
                        .permissionType("named_entities")
                        .userIds(Arrays.asList(userId, granteeUserId)));
                assertThat(namedEntities.getError(), is(nullValue()));
                FunctionsDistributionsPermissionsRemoveResponse removal = client.functionsDistributionsPermissionsRemove(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function")
                        .userIds(Arrays.asList(granteeUserId)));
                assertThat(removal.getError(), is(nullValue()));
                assertThat(removal.isOk(), is(true));
                assertThat(removal.getPermissionType(), is("named_entities"));
                List<String> userIds = new ArrayList<>();
                for (FunctionsDistributionsPermissionsRemoveResponse.User user : removal.getUsers()) {
                    userIds.add(user.getUserId());
                }
                assertThat(userIds, is(Collections.singletonList(userId)));
                FunctionsDistributionsPermissionsListResponse remaining = client.functionsDistributionsPermissionsList(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function"));
                assertThat(remaining.getError(), is(nullValue()));
                List<String> remainingUserIds = new ArrayList<>();
                for (FunctionsDistributionsPermissionsListResponse.User user : remaining.getUsers()) {
                    remainingUserIds.add(user.getUserId());
                }
                assertThat(remainingUserIds, is(Collections.singletonList(userId)));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                if (deletion.getError() != null) {
                    log.error("Failed to delete the test app: {}", deletion.getError());
                }
            }
        }
    }

    @Test
    public void set() throws Exception {
        if (orgAdminUserToken != null && teamId != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            Map<String, AppManifestParams.ParameterProperty> properties = new HashMap<>();
            properties.put("message", AppManifestParams.ParameterProperty.builder()
                    .type("string")
                    .title("Message")
                    .build());
            Map<String, AppManifestParams.Function> functions = new HashMap<>();
            functions.put("distributions_test_function", AppManifestParams.Function.builder()
                    .title("Distributions test function")
                    .description("A function to share")
                    .inputParameters(AppManifestParams.InputParameters.builder().properties(properties).build())
                    .outputParameters(AppManifestParams.OutputParameters.builder().properties(properties).build())
                    .build());
            AppManifestParams manifest = AppManifestParams.builder()
                    .metadata(AppManifestParams.Metadata.builder().majorVersion(2).build())
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("distributions-test-app")
                            .build())
                    .settings(AppManifestParams.Settings.builder()
                            .functionRuntime("remote")
                            .eventSubscriptions(AppManifestParams.EventSubscriptions.builder()
                                    .botEvents(Arrays.asList(FunctionExecutedEvent.TYPE_NAME))
                                    .build())
                            .socketModeEnabled(true)
                            .orgDeployEnabled(true)
                            .build())
                    .features(AppManifestParams.Features.builder()
                            .botUser(AppManifestParams.BotUser.builder().displayName("distributions-test-app").build())
                            .build())
                    .functions(functions)
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                AuthTestResponse auth = client.authTest(r -> r);
                String userId = auth.getUserId();
                String orgId = auth.getEnterpriseId();
                FunctionsDistributionsPermissionsSetResponse namedUsers = client.functionsDistributionsPermissionsSet(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function")
                        .permissionType("named_entities")
                        .userIds(Arrays.asList(userId))
                        .teamIds(Arrays.asList(teamId)));
                assertThat(namedUsers.getError(), is(nullValue()));
                assertThat(namedUsers.isOk(), is(true));
                assertThat(namedUsers.getPermissionType(), is("named_entities"));
                assertThat(namedUsers.getUsers().get(0).getUserId(), is(userId));
                assertThat(namedUsers.getTeamIds(), is(Collections.singletonList(teamId)));
                FunctionsDistributionsPermissionsListResponse teamListing = client.functionsDistributionsPermissionsList(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function"));
                assertThat(teamListing.getError(), is(nullValue()));
                assertThat(teamListing.getUsers().get(0).getUserId(), is(userId));
                assertThat(teamListing.getTeamIds(), is(Collections.singletonList(teamId)));
                FunctionsDistributionsPermissionsSetResponse namedOrg = slack.methodsAsync(orgAdminUserToken).functionsDistributionsPermissionsSet(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function")
                        .permissionType("named_entities")
                        .orgIds(Arrays.asList(orgId))).get();
                assertThat(namedOrg.getError(), is(nullValue()));
                assertThat(namedOrg.getOrgIds(), is(Collections.singletonList(orgId)));
                FunctionsDistributionsPermissionsListResponse orgListing = client.functionsDistributionsPermissionsList(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function"));
                assertThat(orgListing.getError(), is(nullValue()));
                assertThat(orgListing.getPermissionType(), is("named_entities"));
                assertThat(orgListing.getOrgIds(), is(Collections.singletonList(orgId)));
                FunctionsDistributionsPermissionsSetResponse everyone = client.functionsDistributionsPermissionsSet(r -> r
                        .functionAppId(appId)
                        .functionCallbackId("distributions_test_function")
                        .permissionType("everyone"));
                assertThat(everyone.getError(), is(nullValue()));
                assertThat(everyone.getPermissionType(), is("everyone"));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                if (deletion.getError() != null) {
                    log.error("Failed to delete the test app: {}", deletion.getError());
                }
            }
        }
    }
}
