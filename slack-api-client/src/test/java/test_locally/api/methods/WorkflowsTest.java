package test_locally.api.methods;

import com.google.gson.Gson;
import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsAddResponse;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsListResponse;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsRemoveResponse;
import com.slack.api.methods.response.workflows.triggers.permissions.WorkflowsTriggersPermissionsSetResponse;
import com.slack.api.model.workflow.WorkflowStepInput;
import com.slack.api.model.workflow.WorkflowStepOutput;
import com.slack.api.util.json.GsonFactory;
import config.SlackTestConfig;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import util.MockSlackApiServer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static util.MockSlackApi.ValidToken;

public class WorkflowsTest {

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
        List<String> triggerIds = new ArrayList<>();
        triggerIds.add("dummy-trigger-id");

        List<String> channelIds = new ArrayList<>();
        channelIds.add("dummy-channel-id");

        Map<String, WorkflowStepInput> inputs = new HashMap<>();
        List<WorkflowStepOutput> outputs = new ArrayList<>();

        Map<String, Object> stepOutputs = new HashMap<>();
        Map<String, Object> error = new HashMap<>();
        error.put("message", "Something wrong!");

        assertThat(slack.methods(ValidToken).workflowsFeaturedAdd(r -> r
                .channelId("dummy-channel-id")
                .triggerIds(triggerIds)
        ).isOk(), is(true));

        assertThat(slack.methods(ValidToken).workflowsFeaturedList(r -> r
                .channelIds(channelIds)
        ).isOk(), is(true));

        assertThat(slack.methods(ValidToken).workflowsFeaturedRemove(r -> r
                .channelId("dummy-channel-id")
                .triggerIds(triggerIds)
        ).isOk(), is(true));

        assertThat(slack.methods(ValidToken).workflowsFeaturedSet(r -> r
                .channelId("dummy-channel-id")
                .triggerIds(triggerIds)
        ).isOk(), is(true));

        assertThat(slack.methods(ValidToken).workflowsUpdateStep(r -> r
                .workflowStepEditId("dummy")
                .inputs(inputs)
                .outputs(outputs)
        ).isOk(), is(true));

        assertThat(slack.methods(ValidToken).workflowsStepCompleted(r -> r
                .workflowStepExecuteId("dummy")
                .outputs(stepOutputs)
        ).isOk(), is(true));

        assertThat(slack.methods(ValidToken).workflowsStepFailed(r -> r
                .workflowStepExecuteId("dummy")
                .error(error)
        ).isOk(), is(true));
    }

    @Test
    public void test_async() throws Exception {
        List<String> triggerIds = new ArrayList<>();
        triggerIds.add("dummy-trigger-id");

        List<String> channelIds = new ArrayList<>();
        channelIds.add("dummy-channel-id");

        Map<String, WorkflowStepInput> inputs = new HashMap<>();
        List<WorkflowStepOutput> outputs = new ArrayList<>();

        Map<String, Object> stepOutputs = new HashMap<>();
        Map<String, Object> error = new HashMap<>();
        error.put("message", "Something wrong!");

        assertThat(slack.methodsAsync(ValidToken).workflowsFeaturedAdd(r -> r
                .channelId("dummy-channel-id")
                .triggerIds(triggerIds)
        ).get().isOk(), is(true));

        assertThat(slack.methodsAsync(ValidToken).workflowsFeaturedList(r -> r
                .channelIds(channelIds)
        ).get().isOk(), is(true));

        assertThat(slack.methodsAsync(ValidToken).workflowsFeaturedRemove(r -> r
                .channelId("dummy-channel-id")
                .triggerIds(triggerIds)
        ).get().isOk(), is(true));

        assertThat(slack.methodsAsync(ValidToken).workflowsFeaturedSet(r -> r
                .channelId("dummy-channel-id")
                .triggerIds(triggerIds)
        ).get().isOk(), is(true));

        assertThat(slack.methodsAsync(ValidToken).workflowsUpdateStep(r -> r
                .workflowStepEditId("dummy")
                .inputs(inputs)
                .outputs(outputs)
        ).get().isOk(), is(true));

        assertThat(slack.methodsAsync(ValidToken).workflowsStepCompleted(r -> r
                .workflowStepExecuteId("dummy")
                .outputs(stepOutputs)
        ).get().isOk(), is(true));

        assertThat(slack.methodsAsync(ValidToken).workflowsStepFailed(r -> r
                .workflowStepExecuteId("dummy")
                .error(error)
        ).get().isOk(), is(true));
    }

    @Test
    public void workflowsTriggersPermissionsAdd() throws Exception {
        assertThat(slack.methods(ValidToken).workflowsTriggersPermissionsAdd(r -> r
                .triggerId("Ft0000000001")
                .userIds(Arrays.asList("U0000000001", "U0000000002"))
                .channelIds(Arrays.asList("C0000000001", "C0000000002"))
                .teamIds(Arrays.asList("T0000000001", "T0000000002"))
                .orgIds(Arrays.asList("E00000001", "E00000002"))).isOk(), is(true));
    }

    @Test
    public void workflowsTriggersPermissionsAdd_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).workflowsTriggersPermissionsAdd(r -> r
                .triggerId("Ft0000000001")
                .userIds(Arrays.asList("U0000000001"))).get().isOk(), is(true));
    }

    @Test
    public void workflowsTriggersPermissionsAddResponse() {
        Gson gson = GsonFactory.createSnakeCase(SlackTestConfig.getInstance().getConfig());
        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"permission_type\": \"named_entities\",\n" +
                "  \"user_ids\": [\n" +
                "    \"U0000000001\",\n" +
                "    \"U0000000002\"\n" +
                "  ],\n" +
                "  \"channel_ids\": [\n" +
                "    \"C0000000001\"\n" +
                "  ]\n" +
                "}\n";
        WorkflowsTriggersPermissionsAddResponse response = gson.fromJson(json, WorkflowsTriggersPermissionsAddResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getPermissionType(), is("named_entities"));
        assertThat(response.getUserIds(), is(Arrays.asList("U0000000001", "U0000000002")));
        assertThat(response.getChannelIds(), is(Arrays.asList("C0000000001")));
    }

    @Test
    public void workflowsTriggersPermissionsList() throws Exception {
        assertThat(slack.methods(ValidToken).workflowsTriggersPermissionsList(r -> r
                .triggerId("Ft0000000001")).isOk(), is(true));
    }

    @Test
    public void workflowsTriggersPermissionsList_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).workflowsTriggersPermissionsList(r -> r
                .triggerId("Ft0000000001")).get().isOk(), is(true));
    }

    @Test
    public void workflowsTriggersPermissionsListResponse() {
        Gson gson = GsonFactory.createSnakeCase(SlackTestConfig.getInstance().getConfig());
        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"permission_type\": \"app_collaborators\",\n" +
                "  \"user_ids\": [\n" +
                "    \"U0000000001\"\n" +
                "  ]\n" +
                "}\n";
        WorkflowsTriggersPermissionsListResponse response = gson.fromJson(json, WorkflowsTriggersPermissionsListResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getPermissionType(), is("app_collaborators"));
        assertThat(response.getUserIds(), is(Arrays.asList("U0000000001")));
    }

    @Test
    public void workflowsTriggersPermissionsRemove() throws Exception {
        assertThat(slack.methods(ValidToken).workflowsTriggersPermissionsRemove(r -> r
                .triggerId("Ft0000000001")
                .userIds(Arrays.asList("U0000000001", "U0000000002"))
                .channelIds(Arrays.asList("C0000000001", "C0000000002"))
                .teamIds(Arrays.asList("T0000000001", "T0000000002"))
                .orgIds(Arrays.asList("E00000001", "E00000002"))).isOk(), is(true));
    }

    @Test
    public void workflowsTriggersPermissionsRemove_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).workflowsTriggersPermissionsRemove(r -> r
                .triggerId("Ft0000000001")
                .userIds(Arrays.asList("U0000000001"))).get().isOk(), is(true));
    }

    @Test
    public void workflowsTriggersPermissionsRemoveResponse() {
        Gson gson = GsonFactory.createSnakeCase(SlackTestConfig.getInstance().getConfig());
        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"permission_type\": \"named_entities\",\n" +
                "  \"user_ids\": [\n" +
                "    \"U0000000001\",\n" +
                "    \"U0000000002\"\n" +
                "  ],\n" +
                "  \"channel_ids\": [\n" +
                "    \"C0000000001\"\n" +
                "  ]\n" +
                "}\n";
        WorkflowsTriggersPermissionsRemoveResponse response = gson.fromJson(json, WorkflowsTriggersPermissionsRemoveResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getPermissionType(), is("named_entities"));
        assertThat(response.getUserIds(), is(Arrays.asList("U0000000001", "U0000000002")));
        assertThat(response.getChannelIds(), is(Arrays.asList("C0000000001")));
    }

    @Test
    public void workflowsTriggersPermissionsSet() throws Exception {
        assertThat(slack.methods(ValidToken).workflowsTriggersPermissionsSet(r -> r
                .triggerId("Ft0000000001")
                .permissionType("named_entities")
                .userIds(Arrays.asList("U0000000001", "U0000000002"))
                .channelIds(Arrays.asList("C0000000001", "C0000000002"))
                .teamIds(Arrays.asList("T0000000001", "T0000000002"))
                .orgIds(Arrays.asList("E00000001", "E00000002"))).isOk(), is(true));
    }

    @Test
    public void workflowsTriggersPermissionsSet_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).workflowsTriggersPermissionsSet(r -> r
                .triggerId("Ft0000000001")
                .permissionType("named_entities")
                .userIds(Arrays.asList("U0000000001"))).get().isOk(), is(true));
    }

    @Test
    public void workflowsTriggersPermissionsSetResponse() {
        Gson gson = GsonFactory.createSnakeCase(SlackTestConfig.getInstance().getConfig());
        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"permission_type\": \"named_entities\",\n" +
                "  \"user_ids\": [\n" +
                "    \"U0000000001\"\n" +
                "  ]\n" +
                "}\n";
        WorkflowsTriggersPermissionsSetResponse response = gson.fromJson(json, WorkflowsTriggersPermissionsSetResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getPermissionType(), is("named_entities"));
        assertThat(response.getUserIds(), is(Arrays.asList("U0000000001")));
    }

}

