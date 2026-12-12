package test_with_remote_apis.methods;

import com.google.gson.JsonParser;
import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.apps.managed.team_access.AppsManagedTeamAccessRevokeResponse;
import com.slack.api.methods.response.apps.manifest.AppsManifestCreateResponse;
import com.slack.api.methods.response.apps.manifest.AppsManifestDeleteResponse;
import com.slack.api.model.manifest.AppManifestParams;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import okhttp3.FormBody;
import okhttp3.Response;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.Collections;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class apps_managed_team_access_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    static String managerAppToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);
    static String teamId = System.getenv(Constants.SLACK_SDK_TEST_GRID_TEAM_ID);

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("apps.managed.teamAccess.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    @Test
    public void revoke() throws Exception {
        if (managerAppToken != null && teamId != null) {
            MethodsClient client = slack.methods(managerAppToken);
            AppManifestParams manifest = AppManifestParams.builder()
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("managed-team-access-test-app")
                            .build())
                    .features(AppManifestParams.Features.builder()
                            .botUser(AppManifestParams.BotUser.builder()
                                    .displayName("managed-team-access-test-app")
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
                // Workspace access is revoked from an app the manager app installed on the org and granted on a workspace
                FormBody.Builder installForm = new FormBody.Builder()
                        .add("app_id", appId)
                        .add("team_id", teamId);
                try (Response installation = client.runPostFormWithToken(installForm, "apps.managedInstall", managerAppToken)) {
                    assertThat(JsonParser.parseString(installation.body().string()).getAsJsonObject().get("ok").getAsBoolean(), is(true));
                }
                AppsManagedTeamAccessRevokeResponse revocation = client.appsManagedTeamAccessRevoke(r -> r
                        .appId(appId)
                        .teamIds(Collections.singletonList(teamId)));
                assertThat(revocation.getError(), is(nullValue()));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                assertThat(deletion.getError(), is(nullValue()));
            }
        }
    }
}
