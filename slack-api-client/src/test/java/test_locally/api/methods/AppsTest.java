package test_locally.api.methods;

import com.google.gson.Gson;
import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.metrics.MemoryMetricsDatastore;
import com.slack.api.methods.request.apps.user.connection.AppsUserConnectionRequestAuthRequest;
import com.slack.api.methods.response.apps.AppsManagedInstallResponse;
import com.slack.api.methods.response.apps.auth.external.AppsAuthExternalGetResponse;
import com.slack.api.methods.response.apps.collaborators.AppsCollaboratorsListResponse;
import com.slack.api.methods.response.apps.collaborators.AppsCollaboratorsRemoveResponse;
import com.slack.api.methods.response.apps.managed.permissions.AppsManagedPermissionsSetResponse;
import com.slack.api.methods.response.apps.user.connection.AppsUserConnectionBulkUpdateResponse;
import com.slack.api.methods.response.apps.user.connection.AppsUserConnectionRequestAuthResponse;
import com.slack.api.model.block.composition.OptionObject;
import com.slack.api.model.block.composition.PlainTextObject;
import com.slack.api.model.block.element.OverflowMenuElement;
import com.slack.api.util.json.GsonFactory;
import config.SlackTestConfig;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import util.MockSlackApiServer;

import java.util.Arrays;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static test_locally.api.status.ApiTest.ValidToken;

public class AppsTest {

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
    public void appsAuthExternalDelete() throws Exception {
        assertThat(slack.methods(ValidToken).appsAuthExternalDelete(r -> r
                .externalTokenId("Et12345ABCDE")).isOk(), is(true));
    }

    @Test
    public void appsAuthExternalDelete_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsAuthExternalDelete(r -> r
                .appId("A12345")
                .providerKey("google")).get().isOk(), is(true));
    }

    @Test
    public void appsAuthExternalGet() throws Exception {
        assertThat(slack.methods(ValidToken).appsAuthExternalGet(r -> r
                .externalTokenId("Et12345ABCDE")
                .forceRefresh(true)).isOk(), is(true));
    }

    @Test
    public void appsAuthExternalGet_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsAuthExternalGet(r -> r
                .externalTokenId("Et12345ABCDE")).get().isOk(), is(true));
    }

    @Test
    public void appsAuthExternalGetResponse() {
        Gson gson = GsonFactory.createSnakeCase(SlackTestConfig.getInstance().getConfig());
        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"external_token\": \"example-access-token\"\n" +
                "}\n";
        AppsAuthExternalGetResponse response = gson.fromJson(json, AppsAuthExternalGetResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getExternalToken(), is("example-access-token"));
    }

    @Test
    public void appsCollaboratorsAdd() throws Exception {
        assertThat(slack.methods(ValidToken).appsCollaboratorsAdd(r -> r
                .appId("A12345")
                .userId("U12345")).isOk(), is(true));
    }

    @Test
    public void appsCollaboratorsAdd_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsCollaboratorsAdd(r -> r
                .appId("A12345")
                .userId("U12345")).get().isOk(), is(true));
    }

    @Test
    public void appsCollaboratorsList() throws Exception {
        assertThat(slack.methods(ValidToken).appsCollaboratorsList(r -> r
                .appId("A12345")
                .limit(1)
                .cursor("dXNlcjpVMDYxTkZUVDI=")).isOk(), is(true));
    }

    @Test
    public void appsCollaboratorsList_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsCollaboratorsList(r -> r
                .appId("A12345")).get().isOk(), is(true));
    }

    @Test
    public void appsCollaboratorsListResponse() {
        Gson gson = GsonFactory.createSnakeCase(SlackTestConfig.getInstance().getConfig());
        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"collaborators\": [\n" +
                "    {\n" +
                "      \"user_id\": \"U12345678\"\n" +
                "    },\n" +
                "    {\n" +
                "      \"user_id\": \"U87654321\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"\"\n" +
                "  }\n" +
                "}\n";
        AppsCollaboratorsListResponse response = gson.fromJson(json, AppsCollaboratorsListResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getCollaborators().size(), is(2));
        assertThat(response.getCollaborators().get(0).getUserId(), is("U12345678"));
        assertThat(response.getCollaborators().get(1).getUserId(), is("U87654321"));
        assertThat(response.getResponseMetadata().getNextCursor(), is(""));
    }

    @Test
    public void appsCollaboratorsRemove() throws Exception {
        assertThat(slack.methods(ValidToken).appsCollaboratorsRemove(r -> r
                .appId("A12345")
                .userId("U12345")).isOk(), is(true));
    }

    @Test
    public void appsCollaboratorsRemove_async() throws Exception {
        config.getMethodsConfig().setExecutorName("appsCollaboratorsRemove_async");
        assertThat(slack.methodsAsync(ValidToken).appsCollaboratorsRemove(r -> r
                .appId("A12345")
                .userId("U12345")).get().isOk(), is(true));
    }

    @Test
    public void appsCollaboratorsRemoveResponse() {
        Gson gson = GsonFactory.createSnakeCase(SlackTestConfig.getInstance().getConfig());
        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"warnings\": [\n" +
                "    \"Remember to rotate any secrets including app-level tokens that the removed app collaborator may have had access to\"\n" +
                "  ]\n" +
                "}\n";
        AppsCollaboratorsRemoveResponse response = gson.fromJson(json, AppsCollaboratorsRemoveResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getWarnings().size(), is(1));
        assertThat(response.getWarnings().get(0), is("Remember to rotate any secrets including app-level tokens that the removed app collaborator may have had access to"));
    }

    @Test
    public void appsConnectManager() throws Exception {
        assertThat(slack.methods(ValidToken).appsConnectManager(r -> r
                .appId("A12345678")).isOk(), is(true));
    }

    @Test
    public void appsConnectManager_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsConnectManager(r -> r
                .appId("A12345678")).get().isOk(), is(true));
    }

    @Test
    public void appsDisconnectManager() throws Exception {
        assertThat(slack.methods(ValidToken).appsDisconnectManager(r -> r
                .appId("A12345678")).isOk(), is(true));
    }

    @Test
    public void appsDisconnectManager_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsDisconnectManager(r -> r
                .appId("A12345678")).get().isOk(), is(true));
    }

    @Test
    public void appsUserConnectionUpdate() throws Exception {
        assertThat(slack.methods(ValidToken).appsUserConnectionUpdate(r -> r
                .userId("U12345678").status("connected")).isOk(), is(true));
    }

    @Test
    public void appsUserConnectionUpdate_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsUserConnectionUpdate(r -> r
                .userId("U12345678").status("connected")).get().isOk(), is(true));
    }

    @Test
    public void appsUserConnectionBulkUpdate() throws Exception {
        AppsUserConnectionBulkUpdateResponse response = slack.methods(ValidToken).appsUserConnectionBulkUpdate(r -> r
                .connectedUserIds(Arrays.asList("U12345678"))
                .disconnectedUserIds(Arrays.asList("U87654321")));
        assertThat(response.isOk(), is(true));
        assertThat(response.getChangedUserIds(), is(Arrays.asList("U00000000")));
        assertThat(response.getFailures().get(0).getUserId(), is("U00000000"));
        assertThat(response.getResponseMetadata().getMessages(), is(Arrays.asList("")));
    }

    @Test
    public void appsUserConnectionBulkUpdate_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsUserConnectionBulkUpdate(r -> r
                .connectedUserIds(Arrays.asList("U12345678"))).get().isOk(), is(true));
    }

    @Test
    public void appsUserConnectionRequestAuth() throws Exception {
        AppsUserConnectionRequestAuthResponse response = slack.methods(ValidToken).appsUserConnectionRequestAuth(r -> r
                .triggerId("1234567890.1234567890.abcdef0123456789")
                .primaryProvider(githubProvider()));
        assertThat(response.isOk(), is(true));
        assertThat(response.getResponseMetadata().getWarnings(), is(Arrays.asList("")));
    }

    @Test
    public void appsUserConnectionRequestAuth_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsUserConnectionRequestAuth(r -> r
                .userId("U12345678")
                .primaryProvider(githubProvider())).get().isOk(), is(true));
    }

    private static AppsUserConnectionRequestAuthRequest.PrimaryProvider githubProvider() {
        return AppsUserConnectionRequestAuthRequest.PrimaryProvider.builder()
                .value("github")
                .name(PlainTextObject.builder().text("GitHub").build())
                .isConnected(true)
                .connectedIdentity(PlainTextObject.builder().text("octocat").build())
                .accessory(OverflowMenuElement.builder()
                        .actionId("provider-menu")
                        .options(Arrays.asList(
                                OptionObject.builder().text(PlainTextObject.builder().text("Switch accounts").build()).value("switch").build(),
                                OptionObject.builder().text(PlainTextObject.builder().text("Disconnect").build()).value("disconnect").build()))
                        .build())
                .build();
    }

    @Test
    public void appsUninstall_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsUninstall(r -> r.clientId("x").clientSecret("y"))
                .get().isOk(), is(true));
    }

    @Test
    public void appsManifest_async() throws Exception {
        slack.getConfig().getMethodsConfig().setMetricsDatastore(new MemoryMetricsDatastore(1));
        String token = ValidToken + "-2222";
        assertThat(slack.methodsAsync(token).appsManifestCreate(r -> r).get().isOk(), is(true));
        assertThat(slack.methodsAsync(token).appsManifestDelete(r -> r).get().isOk(), is(true));
        assertThat(slack.methodsAsync(token).appsManifestExport(r -> r).get().isOk(), is(true));
        assertThat(slack.methodsAsync(token).appsManifestValidate(r -> r).get().isOk(), is(true));
        assertThat(slack.methodsAsync(token).appsManifestUpdate(r -> r).get().isOk(), is(true));
        // TODO: add tests that pass for tooling.tokens.rotate API
        // assertThat(slack.methodsAsync().toolingTokensRotate(r -> r).get().isOk(), is(true));
    }

    @Test
    public void appsIconSet() throws Exception {
        assertThat(slack.methods(ValidToken).appsIconSet(r -> r
                .appId("A12345678")
                .fileData(new byte[]{1, 2, 3})).isOk(), is(true));
    }

    @Test
    public void appsIconSet_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsIconSet(r -> r
                .appId("A12345678")
                .url("https://www.example.com/icon.png")).get().isOk(), is(true));
    }

    @Test
    public void appsManagedInstall() throws Exception {
        assertThat(slack.methods(ValidToken).appsManagedInstall(r -> r
                .appId("A12345678")
                .teamIds(Arrays.asList("T00000001", "T00000002"))
                .botScopes(Arrays.asList("chat:write"))).isOk(), is(true));
    }

    @Test
    public void appsManagedInstall_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsManagedInstall(r -> r
                .appId("A12345678")
                .requestApproval(true)
                .approvalRequestReason("Install the example app")).get().isOk(), is(true));
    }

    @Test
    public void appsManagedInstallResponse() {
        Gson gson = GsonFactory.createSnakeCase(SlackTestConfig.getInstance().getConfig());
        String json = "{\n" +
                "  \"ok\": false,\n" +
                "  \"error\": \"app_approval_request_eligible\",\n" +
                "  \"oauth_authorize_url\": \"https://slack.com/oauth/v2/authorize?client_id=12345.67890&scope=chat:write&user_scope=&team=T00000001\"\n" +
                "}\n";
        AppsManagedInstallResponse response = gson.fromJson(json, AppsManagedInstallResponse.class);
        assertThat(response.isOk(), is(false));
        assertThat(response.getError(), is("app_approval_request_eligible"));
        assertThat(response.getOauthAuthorizeUrl(), is("https://slack.com/oauth/v2/authorize?client_id=12345.67890&scope=chat:write&user_scope=&team=T00000001"));
    }

    @Test
    public void appsManagedInstallResponse_approvalRequestPending() {
        Gson gson = GsonFactory.createSnakeCase(SlackTestConfig.getInstance().getConfig());
        String json = "{\n" +
                "  \"ok\": false,\n" +
                "  \"error\": \"app_approval_request_pending\",\n" +
                "  \"request_id\": \"Ar00000001\",\n" +
                "  \"errors\": [\n" +
                "    {\n" +
                "      \"code\": \"app_approval_request_pending\",\n" +
                "      \"message\": \"This actor's admin approval request is in pending state.\",\n" +
                "      \"pointer\": \"\"\n" +
                "    }\n" +
                "  ]\n" +
                "}\n";
        AppsManagedInstallResponse response = gson.fromJson(json, AppsManagedInstallResponse.class);
        assertThat(response.isOk(), is(false));
        assertThat(response.getError(), is("app_approval_request_pending"));
        assertThat(response.getRequestId(), is("Ar00000001"));
        assertThat(response.getErrors().size(), is(1));
        assertThat(response.getErrors().get(0).getCode(), is("app_approval_request_pending"));
        assertThat(response.getErrors().get(0).getMessage(), is("This actor's admin approval request is in pending state."));
        assertThat(response.getErrors().get(0).getPointer(), is(""));
    }

    @Test
    public void appsManagedPermissionsSet() throws Exception {
        AppsManagedPermissionsSetResponse response = slack.methods(ValidToken).appsManagedPermissionsSet(r -> r
                .appId("A12345678")
                .permissions("everyone"));
        assertThat(response.isOk(), is(true));
        assertThat(response.getPermissionType(), is(""));
        assertThat(response.getChannelRestrictionMode(), is(""));
        assertThat(response.getUserIds(), is(Arrays.asList("U00000000")));
    }

    @Test
    public void appsManagedPermissionsSet_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsManagedPermissionsSet(r -> r
                .appId("A12345678")
                .permissions("app_owner")).get().isOk(), is(true));
    }

    @Test
    public void appsManagedTeamAccessRevoke() throws Exception {
        assertThat(slack.methods(ValidToken).appsManagedTeamAccessRevoke(r -> r
                .appId("A12345678")
                .teamIds(Arrays.asList("T00000001", "T00000002"))).isOk(), is(true));
    }

    @Test
    public void appsManagedTeamAccessRevoke_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).appsManagedTeamAccessRevoke(r -> r
                .appId("A12345678")
                .teamIds(Arrays.asList("T00000001"))
                .excludeFutureWorkspaces(true)).get().isOk(), is(true));
    }

}
