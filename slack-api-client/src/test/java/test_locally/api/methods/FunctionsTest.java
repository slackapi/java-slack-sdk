package test_locally.api.methods;

import com.google.gson.Gson;
import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.response.functions.workflows.steps.FunctionsWorkflowsStepsListResponse;
import com.slack.api.util.json.GsonFactory;
import config.SlackTestConfig;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import util.MockSlackApiServer;

import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static util.MockSlackApi.ValidFunctionToken;
import static util.MockSlackApi.ValidToken;

public class FunctionsTest {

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
    public void test() throws Exception {
        assertThat(slack.methodsAsync(ValidFunctionToken).functionsCompleteSuccess(r -> r
                .functionExecutionId("Fn11111111")
                .outputs(new HashMap<>())
        ).get().getError(), is(""));

        assertThat(slack.methodsAsync(ValidFunctionToken).functionsCompleteError(r -> r
                .functionExecutionId("Fn11111111")
                .error("something wrong")
        ).get().getError(), is(""));
    }

    @Test
    public void functionsWorkflowsStepsList() throws Exception {
        assertThat(slack.methods(ValidToken).functionsWorkflowsStepsList(r -> r
                .functionId("Fn010N")
                .workflowId("WfABC123"))
                .isOk(), is(true));
    }

    @Test
    public void functionsWorkflowsStepsList_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).functionsWorkflowsStepsList(r -> r
                .functionId("Fn010N")
                .workflowAppId("AABC123")
                .workflow("#/workflows/my_workflow_callback_id"))
                .get().isOk(), is(true));
    }

    @Test
    public void functionsWorkflowsStepsListResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"steps_versions\": [\n" +
                "    {\n" +
                "      \"title\": \"Send a greeting\",\n" +
                "      \"workflow_id\": \"Wf014H7FCWG2\",\n" +
                "      \"step_id\": \"0\",\n" +
                "      \"is_deleted\": false,\n" +
                "      \"workflow_version_created\": \"1677282339978193\",\n" +
                "      \"inputs\": {\n" +
                "        \"title\": {\n" +
                "          \"value\": \"Send a greeting\",\n" +
                "          \"hidden\": false,\n" +
                "          \"locked\": false\n" +
                "        }\n" +
                "      }\n" +
                "    }\n" +
                "  ]\n" +
                "}\n";
        FunctionsWorkflowsStepsListResponse response = gson.fromJson(json, FunctionsWorkflowsStepsListResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getStepsVersions().get(0).getTitle(), is("Send a greeting"));
        assertThat(response.getStepsVersions().get(0).getWorkflowId(), is("Wf014H7FCWG2"));
        assertThat(response.getStepsVersions().get(0).getStepId(), is("0"));
        assertThat(response.getStepsVersions().get(0).getIsDeleted(), is(false));
        assertThat(response.getStepsVersions().get(0).getWorkflowVersionCreated(), is("1677282339978193"));
        Map<?, ?> title = (Map<?, ?>) response.getStepsVersions().get(0).getInputs().get("title");
        assertThat(title.get("value"), is("Send a greeting"));
    }

    @Test
    public void functionsWorkflowsStepsResponsesExport() throws Exception {
        assertThat(slack.methods(ValidToken).functionsWorkflowsStepsResponsesExport(r -> r
                .stepId("0")
                .workflowId("WfABC123"))
                .isOk(), is(true));
    }

    @Test
    public void functionsWorkflowsStepsResponsesExport_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).functionsWorkflowsStepsResponsesExport(r -> r
                .stepId("0")
                .workflowAppId("AABC123")
                .workflow("#/workflows/my_workflow_callback_id"))
                .get().isOk(), is(true));
    }
}
