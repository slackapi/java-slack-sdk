package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.admin.workflows.AdminWorkflowsSearchResponse;
import com.slack.api.methods.response.functions.workflows.steps.FunctionsWorkflowsStepsListResponse;
import com.slack.api.methods.response.functions.workflows.steps.responses.FunctionsWorkflowsStepsResponsesExportResponse;
import com.slack.api.model.admin.AppWorkflow;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.CoreMatchers.nullValue;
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

    static String orgAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);

    @Test
    public void list() throws Exception {
        if (orgAdminUserToken != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            AppWorkflow workflow = findFormWorkflow();
            String workflowId = workflow.getId();
            FunctionsWorkflowsStepsListResponse byWorkflowId = client.functionsWorkflowsStepsList(r -> r
                    .functionId("Fn010N")
                    .workflowId(workflowId));
            assertThat(byWorkflowId.getError(), is(nullValue()));
            assertThat(byWorkflowId.getStepsVersions().isEmpty(), is(false));
            FunctionsWorkflowsStepsListResponse.StepVersion stepVersion = byWorkflowId.getStepsVersions().get(0);
            assertThat(stepVersion.getWorkflowId(), is(workflowId));
            assertThat(stepVersion.getStepId(), is(notNullValue()));
            assertThat(stepVersion.getIsDeleted(), is(notNullValue()));
            assertThat(stepVersion.getWorkflowVersionCreated(), is(notNullValue()));
            assertThat(stepVersion.getInputs().containsKey("fields"), is(true));
            String appId = workflow.getAppId();
            String reference = "#/workflows/" + workflow.getCallbackId();
            FunctionsWorkflowsStepsListResponse byReference = slack.methodsAsync(orgAdminUserToken).functionsWorkflowsStepsList(r -> r
                    .functionId("Fn010N")
                    .workflowAppId(appId)
                    .workflow(reference)).get();
            assertThat(byReference.getError(), is(nullValue()));
            assertThat(byReference.getStepsVersions().isEmpty(), is(false));
            assertThat(byReference.getStepsVersions().get(0).getStepId(), is(stepVersion.getStepId()));
            AdminWorkflowsSearchResponse search = Slack.getInstance().methods(orgAdminUserToken).adminWorkflowsSearch(r -> r.limit(50));
            assertThat(search.getError(), is(nullValue()));
            AppWorkflow arrayWorkflow = null;
            String arrayFunctionId = null;
            for (AppWorkflow candidate : search.getWorkflows()) {
                if (arrayWorkflow != null || candidate.getSteps() == null) {
                    continue;
                }
                for (AppWorkflow.Step step : candidate.getSteps()) {
                    if (step.getInputs() != null && step.getInputs().values().stream().anyMatch(input -> input.getValue() != null && input.getValue().getStringValues() != null)) {
                        arrayWorkflow = candidate;
                        arrayFunctionId = step.getFunctionId();
                        break;
                    }
                }
            }
            assertThat(arrayWorkflow, is(notNullValue()));
            String arrayWorkflowId = arrayWorkflow.getId();
            String listedFunctionId = arrayFunctionId;
            FunctionsWorkflowsStepsListResponse withArray = client.functionsWorkflowsStepsList(r -> r
                    .functionId(listedFunctionId)
                    .workflowId(arrayWorkflowId));
            assertThat(withArray.getError(), is(nullValue()));
            assertThat(withArray.getStepsVersions().isEmpty(), is(false));
            assertThat(withArray.getStepsVersions().get(0).getInputs().values().stream().anyMatch(input -> ((Map<?, ?>) input).get("value") instanceof List), is(true));
        }
    }

    @Test
    public void responsesExport() throws Exception {
        if (orgAdminUserToken != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            AppWorkflow workflow = findFormWorkflow();
            String workflowId = workflow.getId();
            FunctionsWorkflowsStepsListResponse steps = client.functionsWorkflowsStepsList(r -> r
                    .functionId("Fn010N")
                    .workflowId(workflowId));
            assertThat(steps.getError(), is(nullValue()));
            assertThat(steps.getStepsVersions().isEmpty(), is(false));
            String stepId = steps.getStepsVersions().get(0).getStepId();
            FunctionsWorkflowsStepsResponsesExportResponse export = client.functionsWorkflowsStepsResponsesExport(r -> r
                    .stepId(stepId)
                    .workflowId(workflowId));
            assertThat(export.getError(), is(nullValue()));
            assertThat(export.isOk(), is(true));
        }
    }

    private static AppWorkflow findFormWorkflow() throws Exception {
        AdminWorkflowsSearchResponse search = Slack.getInstance().methods(orgAdminUserToken).adminWorkflowsSearch(r -> r.limit(50));
        assertThat(search.getError(), is(nullValue()));
        AppWorkflow workflow = search.getWorkflows().stream()
                .filter(candidate -> candidate.getSteps() != null && candidate.getSteps().stream().anyMatch(step -> "Fn010N".equals(step.getFunctionId())))
                .findFirst()
                .orElse(null);
        assertThat(workflow, is(notNullValue()));
        return workflow;
    }
}
