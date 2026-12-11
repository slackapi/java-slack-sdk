package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.apps.collaborators.AppsCollaboratorsAddResponse;
import com.slack.api.methods.response.apps.collaborators.AppsCollaboratorsListResponse;
import com.slack.api.methods.response.apps.collaborators.AppsCollaboratorsRemoveResponse;
import com.slack.api.methods.response.apps.manifest.AppsManifestCreateResponse;
import com.slack.api.methods.response.apps.manifest.AppsManifestDeleteResponse;
import com.slack.api.model.manifest.AppManifestParams;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class apps_collaborators_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    static String managerAppToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);
    static String collaboratorUserId = System.getenv(Constants.SLACK_SDK_TEST_GRID_USER_ID_ADMIN_AUTH);

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("apps.collaborators.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    @Test
    public void add() throws Exception {
        if (managerAppToken != null && collaboratorUserId != null) {
            MethodsClient client = slack.methods(managerAppToken);
            AppManifestParams manifest = AppManifestParams.builder()
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("collaborators-test-app")
                            .build())
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                AppsCollaboratorsAddResponse addition = client.appsCollaboratorsAdd(r -> r
                        .appId(appId)
                        .userId(collaboratorUserId));
                assertThat(addition.getError(), is(nullValue()));
                assertThat(addition.isOk(), is(true));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                assertThat(deletion.getError(), is(nullValue()));
            }
        }
    }

    @Test
    public void list() throws Exception {
        if (managerAppToken != null && collaboratorUserId != null) {
            MethodsClient client = slack.methods(managerAppToken);
            AppManifestParams manifest = AppManifestParams.builder()
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("collaborators-test-app")
                            .build())
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                String userId = client.authTest(r -> r).getUserId();
                AppsCollaboratorsAddResponse addition = client.appsCollaboratorsAdd(r -> r
                        .appId(appId)
                        .userId(collaboratorUserId));
                assertThat(addition.getError(), is(nullValue()));
                AppsCollaboratorsListResponse firstPage = client.appsCollaboratorsList(r -> r
                        .appId(appId)
                        .limit(1));
                assertThat(firstPage.getError(), is(nullValue()));
                assertThat(firstPage.getCollaborators().size(), is(1));
                assertThat(firstPage.getResponseMetadata().getNextCursor(), is(not("")));
                AppsCollaboratorsListResponse secondPage = client.appsCollaboratorsList(r -> r
                        .appId(appId)
                        .limit(1)
                        .cursor(firstPage.getResponseMetadata().getNextCursor()));
                assertThat(secondPage.getError(), is(nullValue()));
                assertThat(secondPage.getCollaborators().size(), is(1));
                List<String> userIds = new ArrayList<>();
                userIds.add(firstPage.getCollaborators().get(0).getUserId());
                userIds.add(secondPage.getCollaborators().get(0).getUserId());
                assertThat(userIds, hasItems(userId, collaboratorUserId));
                AppsCollaboratorsListResponse everyone = slack.methodsAsync(managerAppToken).appsCollaboratorsList(r -> r
                        .appId(appId)).get();
                assertThat(everyone.getError(), is(nullValue()));
                assertThat(everyone.getCollaborators().size(), is(2));
                assertThat(everyone.getResponseMetadata().getNextCursor(), is(""));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                assertThat(deletion.getError(), is(nullValue()));
            }
        }
    }

    @Test
    public void remove() throws Exception {
        if (managerAppToken != null && collaboratorUserId != null) {
            MethodsClient client = slack.methods(managerAppToken);
            AppManifestParams manifest = AppManifestParams.builder()
                    .displayInformation(AppManifestParams.DisplayInformation.builder()
                            .name("collaborators-test-app")
                            .build())
                    .build();
            AppsManifestCreateResponse creation = client.appsManifestCreate(r -> r.manifest(manifest));
            assertThat(creation.getError(), is(nullValue()));
            String appId = creation.getAppId();
            try {
                String userId = client.authTest(r -> r).getUserId();
                AppsCollaboratorsAddResponse addition = client.appsCollaboratorsAdd(r -> r
                        .appId(appId)
                        .userId(collaboratorUserId));
                assertThat(addition.getError(), is(nullValue()));
                AppsCollaboratorsRemoveResponse removal = client.appsCollaboratorsRemove(r -> r
                        .appId(appId)
                        .userId(collaboratorUserId));
                assertThat(removal.getError(), is(nullValue()));
                assertThat(removal.getWarnings().isEmpty(), is(false));
                AppsCollaboratorsListResponse remaining = client.appsCollaboratorsList(r -> r.appId(appId));
                assertThat(remaining.getError(), is(nullValue()));
                List<String> userIds = new ArrayList<>();
                for (AppsCollaboratorsListResponse.Collaborator collaborator : remaining.getCollaborators()) {
                    userIds.add(collaborator.getUserId());
                }
                assertThat(userIds, is(Collections.singletonList(userId)));
            } finally {
                AppsManifestDeleteResponse deletion = client.appsManifestDelete(r -> r.appId(appId));
                assertThat(deletion.getError(), is(nullValue()));
            }
        }
    }
}
