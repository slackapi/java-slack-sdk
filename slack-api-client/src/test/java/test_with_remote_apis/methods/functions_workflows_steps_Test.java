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
            AdminWorkflowsSearchResponse search = Slack.getInstance().methods(orgAdminUserToken).adminWorkflowsSearch(r -> r.limit(50));
            assertThat(search.getError(), is(nullValue()));
            AppWorkflow workflow = null;
            String functionId = null;
            FunctionsWorkflowsStepsListResponse byWorkflowId = null;
            for (AppWorkflow candidate : search.getWorkflows()) {
                if (candidate.getSteps() == null || candidate.getSteps().isEmpty()) {
                    continue;
                }
                String candidateFunctionId = candidate.getSteps().get(0).getFunctionId();
                FunctionsWorkflowsStepsListResponse response = client.functionsWorkflowsStepsList(r -> r
                        .functionId(candidateFunctionId)
                        .workflowId(candidate.getId()));
                if (response.isOk()) {
                    workflow = candidate;
                    functionId = candidateFunctionId;
                    byWorkflowId = response;
                    break;
                }
            }
            assertThat(byWorkflowId, is(notNullValue()));
            assertThat(byWorkflowId.getStepsVersions().isEmpty(), is(false));
            FunctionsWorkflowsStepsListResponse.StepVersion stepVersion = byWorkflowId.getStepsVersions().get(0);
            assertThat(stepVersion.getWorkflowId(), is(workflow.getId()));
            assertThat(stepVersion.getStepId(), is(notNullValue()));
            assertThat(stepVersion.getIsDeleted(), is(notNullValue()));
            assertThat(stepVersion.getWorkflowVersionCreated(), is(notNullValue()));
            String appId = workflow.getAppId();
            String reference = "#/workflows/" + workflow.getCallbackId();
            String referencedFunctionId = functionId;
            FunctionsWorkflowsStepsListResponse byReference = slack.methodsAsync(orgAdminUserToken).functionsWorkflowsStepsList(r -> r
                    .functionId(referencedFunctionId)
                    .workflowAppId(appId)
                    .workflow(reference)).get();
            assertThat(byReference.getError(), is(nullValue()));
            assertThat(byReference.getStepsVersions().get(0).getStepId(), is(stepVersion.getStepId()));
        }
    }

    @Test
    public void responsesExport() throws Exception {
        if (orgAdminUserToken != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            AdminWorkflowsSearchResponse search = Slack.getInstance().methods(orgAdminUserToken).adminWorkflowsSearch(r -> r.limit(50));
            assertThat(search.getError(), is(nullValue()));
            AppWorkflow workflow = null;
            FunctionsWorkflowsStepsListResponse steps = null;
            for (AppWorkflow candidate : search.getWorkflows()) {
                if (candidate.getSteps() == null || candidate.getSteps().isEmpty()) {
                    continue;
                }
                FunctionsWorkflowsStepsListResponse response = client.functionsWorkflowsStepsList(r -> r
                        .functionId(candidate.getSteps().get(0).getFunctionId())
                        .workflowId(candidate.getId()));
                if (response.isOk() && !response.getStepsVersions().isEmpty()) {
                    workflow = candidate;
                    steps = response;
                    break;
                }
            }
            assertThat(steps, is(notNullValue()));
            String workflowId = workflow.getId();
            String stepId = steps.getStepsVersions().get(0).getStepId();
            FunctionsWorkflowsStepsResponsesExportResponse export = client.functionsWorkflowsStepsResponsesExport(r -> r
                    .stepId(stepId)
                    .workflowId(workflowId));
            assertThat(export.getError(), is(nullValue()));
            assertThat(export.isOk(), is(true));
        }
    }
}
