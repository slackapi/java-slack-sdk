package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.response.admin.apps.AdminAppsApproveResponse;
import com.slack.api.methods.response.apps.AppsConnectManagerResponse;
import com.slack.api.methods.response.apps.AppsDisconnectManagerResponse;
import com.slack.api.methods.response.apps.AppsManagedInstallResponse;
import com.slack.api.methods.response.apps.AppsUninstallResponse;
import com.slack.api.methods.response.apps.connections.AppsConnectionsOpenResponse;
import com.slack.api.methods.response.apps.event.authorizations.AppsEventAuthorizationsListResponse;
import com.slack.api.methods.response.apps.manifest.AppsManifestCreateResponse;
import com.slack.api.methods.response.apps.manifest.AppsManifestDeleteResponse;
import com.slack.api.model.manifest.AppManifestParams;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.ExecutionException;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.isEmptyOrNullString;

@Slf4j
public class apps_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    String appLevelToken = System.getenv(Constants.SLACK_SDK_TEST_APP_TOKEN);
    String socketModeToken = System.getenv(Constants.SLACK_SDK_TEST_SOCKET_MODE_APP_TOKEN);
    String botToken = System.getenv(Constants.SLACK_SDK_TEST_BOT_TOKEN);
    String userToken = System.getenv(Constants.SLACK_SDK_TEST_USER_TOKEN);
    String managerAppToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);
    String gridTeamId = System.getenv(Constants.SLACK_SDK_TEST_GRID_TEAM_ID);

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("apps.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    @Test
    public void appsUninstall_bot() throws IOException, SlackApiException {
        AppsUninstallResponse response = slack.methods().appsUninstall(req -> req.token(botToken));
        assertThat(response.getError(), is(notNullValue()));
    }

    @Ignore
    @Test
    public void appsUninstall_user() throws IOException, SlackApiException {
        AppsUninstallResponse response = slack.methods().appsUninstall(req -> req.token(userToken));
        assertThat(response.getError(), is("not_allowed_token_type"));
        assertThat(response.isOk(), is(false));
    }

    @Ignore
    @Test
    public void appsUninstall_async_user() throws Exception {
        AppsUninstallResponse response = slack.methodsAsync().appsUninstall(req -> req.token(userToken)).get();
        assertThat(response.getError(), is("not_allowed_token_type"));
        assertThat(response.isOk(), is(false));
    }

    @Test
    public void appsEventAuthorizationsList() throws ExecutionException, InterruptedException {
        AppsEventAuthorizationsListResponse response = slack.methodsAsync(appLevelToken).appsEventAuthorizationsList(req -> req
                .eventContext("dummy")
                .cursor("dummy-cursor")
                .limit(120)
        ).get();
        assertThat(response.getError(), is(notNullValue()));
    }

    @Test
    public void appsConnectionsOpen() throws Exception {
        AppsConnectionsOpenResponse response = slack.methodsAsync(socketModeToken).appsConnectionsOpen(req -> req).get();
        assertThat(response.getError(), is(nullValue()));
    }

    @Test
    public void connectManager_reconnectsAnAppTheManagerCreated() throws Exception {
        if (managerAppToken != null) {
            MethodsClient client = slack.methods(managerAppToken);
            AppManifestParams manifest = AppManifestParams.builder()
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("connect-manager-test-app")
                            .build())
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                AppsDisconnectManagerResponse disconnection = client.appsDisconnectManager(r -> r.appId(appId));
                assertThat(disconnection.getError(), is(nullValue()));
                AppsConnectManagerResponse connection = client.appsConnectManager(r -> r.appId(appId));
                assertThat(connection.getError(), is(nullValue()));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                assertThat(deletion.getError(), is(nullValue()));
            }
        }
    }

    @Test
    public void disconnectManager() throws Exception {
        if (managerAppToken != null) {
            MethodsClient client = slack.methods(managerAppToken);
            AppManifestParams manifest = AppManifestParams.builder()
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("disconnect-manager-test-app")
                            .build())
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                AppsDisconnectManagerResponse disconnection = client.appsDisconnectManager(r -> r.appId(appId));
                assertThat(disconnection.getError(), is(nullValue()));
            } finally {
                reconnectSoTheManagerCanDelete(client, appId);
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                assertThat(deletion.getError(), is(nullValue()));
            }
        }
    }

    @Test
    public void managedInstall() throws Exception {
        if (managerAppToken != null && gridTeamId != null) {
            MethodsClient client = slack.methods(managerAppToken);
            AppManifestParams manifest = AppManifestParams.builder()
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("managed-install-test-app")
                            .build())
                    .features(AppManifestParams.Features.builder()
                            .botUser(AppManifestParams.BotUser.builder()
                                    .displayName("managed-install-test-app")
                                    .build())
                            .build())
                    .oauthConfig(AppManifestParams.OAuthConfig.builder()
                            .scopes(AppManifestParams.Scopes.builder()
                                    .bot(Collections.singletonList("chat:write"))
                                    .build())
                            .build())
                    .settings(AppManifestParams.Settings.builder()
                            .orgDeployEnabled(true)
                            .build())
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                approveSoTheOrgAllowsInstall(client, appId);
                AppsManagedInstallResponse installation = client.appsManagedInstall(r -> r
                        .appId(appId)
                        .teamId(gridTeamId));
                assertThat(installation.getError(), is(nullValue()));
                assertThat(installation.getAppId(), is(appId));
                assertThat(installation.getApiAccessTokens().getBotAccessToken(), not(isEmptyOrNullString()));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                assertThat(deletion.getError(), is(nullValue()));
            }
        }
    }

    private static void approveSoTheOrgAllowsInstall(MethodsClient client, String appId) throws Exception {
        String enterpriseId = client.authTest(r -> r).getEnterpriseId();
        AdminAppsApproveResponse approval = client.adminAppsApprove(r -> r
                .appId(appId)
                .enterpriseId(enterpriseId));
        assertThat(approval.getError(), is(nullValue()));
    }

    private static void reconnectSoTheManagerCanDelete(MethodsClient client, String appId) throws Exception {
        client.appsConnectManager(r -> r.appId(appId));
    }

}
