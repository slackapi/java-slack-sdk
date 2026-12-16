package test_with_remote_apis.methods_admin_api;

import com.slack.api.Slack;
import com.slack.api.methods.response.admin.workflows.triggers.types.permissions.AdminWorkflowsTriggersTypesPermissionsLookupResponse;
import com.slack.api.methods.response.admin.workflows.triggers.types.permissions.AdminWorkflowsTriggersTypesPermissionsSetResponse;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.Collections;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class AdminApi_workflows_triggers_types_permissions_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    static String orgAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("admin.workflows.triggers.types.permissions.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    @Test
    public void lookup() throws Exception {
        if (orgAdminUserToken != null) {
            AdminWorkflowsTriggersTypesPermissionsLookupResponse response = slack.methods(orgAdminUserToken).adminWorkflowsTriggersTypesPermissionsLookup(r -> r
                    .triggerTypeIds(Collections.singletonList("Ftt0000000001")));
            assertThat(response.isOk(), is(false));
            assertThat(response.getError(), is("not_allowed_token_type"));
        }
    }

    @Test
    public void set() throws Exception {
        if (orgAdminUserToken != null) {
            AdminWorkflowsTriggersTypesPermissionsSetResponse response = slack.methods(orgAdminUserToken).adminWorkflowsTriggersTypesPermissionsSet(r -> r
                    .id("Ftt0000000001")
                    .visibility("everyone"));
            assertThat(response.isOk(), is(false));
            assertThat(response.getError(), is("not_allowed_token_type"));
        }
    }
}
