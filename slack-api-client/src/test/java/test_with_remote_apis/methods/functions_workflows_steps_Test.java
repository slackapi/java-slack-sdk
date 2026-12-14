package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.functions.workflows.steps.FunctionsWorkflowsStepsListResponse;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class functions_workflows_steps_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("functions.workflows.steps.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    static String userToken = System.getenv(Constants.SLACK_SDK_TEST_USER_TOKEN);

    @Test
    public void list() throws Exception {
        if (userToken != null) {
            MethodsClient client = slack.methods(userToken);
            FunctionsWorkflowsStepsListResponse byWorkflowId = client.functionsWorkflowsStepsList(r -> r
                    .functionId("Fn010N")
                    .workflowId("WfABC123"));
            assertThat(byWorkflowId.isOk(), is(false));
            assertThat(byWorkflowId.getError(), is("unknown_workflow_id"));
            FunctionsWorkflowsStepsListResponse byReference = slack.methodsAsync(userToken).functionsWorkflowsStepsList(r -> r
                    .functionId("Fn010N")
                    .workflowAppId("AABC123")
                    .workflow("#/workflows/my_workflow_callback_id")).get();
            assertThat(byReference.isOk(), is(false));
            assertThat(byReference.getError(), is("unknown_workflow_id"));
        }
    }
}
