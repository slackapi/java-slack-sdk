package test_locally.api.methods;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.request.slackbot.skills.SlackbotSkillsCreateRequest;
import com.slack.api.methods.response.admin.slackbot.skills.AdminSlackbotSkillsListResponse;
import com.slack.api.methods.response.admin.slackbot.skills.AdminSlackbotSkillsPublishResponse;
import com.slack.api.methods.response.admin.slackbot.skills.AdminSlackbotSkillsSetAutoEnabledResponse;
import com.slack.api.methods.response.admin.slackbot.skills.AdminSlackbotSkillsUnpublishResponse;
import com.slack.api.methods.response.slackbot.feedback.SlackbotFeedbackListResponse;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsCreateResponse;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsInfoResponse;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsListResponse;
import com.slack.api.methods.response.slackbot.skill_sets.SlackbotSkillSetsUpdateResponse;
import com.slack.api.methods.response.slackbot.skill_sets.items.SlackbotSkillSetsItemsAddResponse;
import com.slack.api.methods.response.slackbot.skill_sets.items.SlackbotSkillSetsItemsRemoveResponse;
import com.slack.api.methods.response.slackbot.skills.SlackbotSkillsCreateResponse;
import com.slack.api.methods.response.slackbot.skills.SlackbotSkillsInfoResponse;
import com.slack.api.methods.response.slackbot.skills.SlackbotSkillsListResponse;
import com.slack.api.methods.response.slackbot.skills.SlackbotSkillsUpdateResponse;
import com.slack.api.methods.response.slackbot.traces.SlackbotTracesListResponse;
import com.slack.api.util.json.GsonFactory;
import config.SlackTestConfig;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import util.MockSlackApiServer;

import java.util.Arrays;
import java.util.Collections;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static util.MockSlackApi.ValidToken;

public class SlackbotTest {

    MockSlackApiServer server = new MockSlackApiServer();
    SlackConfig config = new SlackConfig();
    Slack slack = Slack.getInstance(config);

    @Before
    public void setup() throws Exception {
        server.start();
        config.setMethodsEndpointUrlPrefix(server.getMethodsEndpointPrefix());
        config.getMethodsConfig().setStatsEnabled(false);
    }

    @After
    public void tearDown() throws Exception {
        server.stop();
    }

    @Test
    public void test() throws Exception {
        assertThat(slack.methods(ValidToken).slackbotSkillsCreate(r -> r
                .displayName("Daily priorities")
                .instructions("# Purpose\nSuggest the three most important things to work on today.")
                .description("Reviews information from Slack and your calendar to suggest priorities for the day.")
                .category("productivity")
                .examplePrompt("Run {skill} for today")
                .mcpServers(Arrays.asList(SlackbotSkillsCreateRequest.McpServer.builder()
                        .serviceType("app")
                        .appId("A0123ABCD")
                        .serverId("Amcp0456EFGH")
                        .build()))
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillsCreate(r -> r
                .displayName("Daily priorities")
                .canvasId("F0123ABCD")
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillsDelete(r -> r
                .skillId("F0123ABCD")
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillsInfo(r -> r
                .skillId("F0123ABCD")
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillsLibraryAdd(r -> r
                .skillId("F0123ABCD")
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillsLibraryRemove(r -> r
                .skillId("F0123ABCD")
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillsList(r -> r
                .filter("owned")
                .category("productivity")
                .cursor("dGVhbTpDMDYxRkE1UEI=")
                .limit(100)
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillsUpdate(r -> r
                .skillId("F0123ABCD")
                .displayName("Daily priorities")
                .instructions("# Purpose\nSuggest the three most important things to work on today.")
                .description("")
                .category("")
                .examplePrompt("")
                .mcpServers(Collections.emptyList())
        ).isOk(), is(true));
    }

    @Test
    public void test_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillsCreate(r -> r
                .displayName("Daily priorities")
                .instructions("# Purpose\nSuggest the three most important things to work on today.")
                .description("Reviews information from Slack and your calendar to suggest priorities for the day.")
                .category("productivity")
                .examplePrompt("Run {skill} for today")
                .mcpServers(Arrays.asList(SlackbotSkillsCreateRequest.McpServer.builder()
                        .serviceType("app")
                        .appId("A0123ABCD")
                        .serverId("Amcp0456EFGH")
                        .build()))
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillsCreate(r -> r
                .displayName("Daily priorities")
                .canvasId("F0123ABCD")
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillsDelete(r -> r
                .skillId("F0123ABCD")
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillsInfo(r -> r
                .skillId("F0123ABCD")
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillsLibraryAdd(r -> r
                .skillId("F0123ABCD")
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillsLibraryRemove(r -> r
                .skillId("F0123ABCD")
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillsList(r -> r
                .filter("owned")
                .category("productivity")
                .cursor("dGVhbTpDMDYxRkE1UEI=")
                .limit(100)
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillsUpdate(r -> r
                .skillId("F0123ABCD")
                .displayName("Daily priorities")
                .instructions("# Purpose\nSuggest the three most important things to work on today.")
                .description("")
                .category("")
                .examplePrompt("")
                .mcpServers(Collections.emptyList())
        ).get().isOk(), is(true));
    }

    @Test
    public void adminSlackbotSkillsListResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"skills\": [\n" +
                "    {\n" +
                "      \"id\": \"F0123ABCD\",\n" +
                "      \"display_name\": \"Daily priorities\",\n" +
                "      \"description\": null,\n" +
                "      \"category\": null,\n" +
                "      \"creator_id\": \"U0123ABCD\",\n" +
                "      \"date_created\": 1794467171,\n" +
                "      \"date_updated\": 1794467171,\n" +
                "      \"visibility\": \"anyone_can_view\",\n" +
                "      \"is_official\": true,\n" +
                "      \"usage_count\": 0,\n" +
                "      \"library_count\": 1,\n" +
                "      \"auto_enabled\": {\n" +
                "        \"permission_type\": \"named_entities\",\n" +
                "        \"usergroup_ids\": [\n" +
                "          \"S0123ABCD\"\n" +
                "        ]\n" +
                "      }\n" +
                "    }\n" +
                "  ],\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"dGVhbTpDMDYxRkE1UEI=\"\n" +
                "  }\n" +
                "}\n";
        AdminSlackbotSkillsListResponse response = gson.fromJson(json, AdminSlackbotSkillsListResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSkills().get(0).getId(), is("F0123ABCD"));
        assertThat(response.getSkills().get(0).getDescription(), is(nullValue()));
        assertThat(response.getSkills().get(0).getVisibility(), is("anyone_can_view"));
        assertThat(response.getSkills().get(0).getIsOfficial(), is(true));
        assertThat(response.getSkills().get(0).getLibraryCount(), is(1));
        assertThat(response.getSkills().get(0).getAutoEnabled().getPermissionType(), is("named_entities"));
        assertThat(response.getSkills().get(0).getAutoEnabled().getUsergroupIds(), is(Collections.singletonList("S0123ABCD")));
        assertThat(response.getResponseMetadata().getNextCursor(), is("dGVhbTpDMDYxRkE1UEI="));
    }

    @Test
    public void adminSlackbotSkillsPublishResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": false,\n" +
                "  \"error\": \"failed_for_some_skills\",\n" +
                "  \"failed_skills\": [\n" +
                "    {\n" +
                "      \"skill_id\": \"F0456EFGH\",\n" +
                "      \"error\": \"skill_not_found\"\n" +
                "    }\n" +
                "  ]\n" +
                "}\n";
        AdminSlackbotSkillsPublishResponse response = gson.fromJson(json, AdminSlackbotSkillsPublishResponse.class);
        assertThat(response.isOk(), is(false));
        assertThat(response.getError(), is("failed_for_some_skills"));
        assertThat(response.getFailedSkills().get(0).getSkillId(), is("F0456EFGH"));
        assertThat(response.getFailedSkills().get(0).getError(), is("skill_not_found"));
    }

    @Test
    public void adminSlackbotSkillsSetAutoEnabledResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"skill_id\": \"F0123ABCD\",\n" +
                "  \"permission_type\": \"named_entities\",\n" +
                "  \"usergroup_ids\": [\n" +
                "    \"S0123ABCD\"\n" +
                "  ]\n" +
                "}\n";
        AdminSlackbotSkillsSetAutoEnabledResponse response = gson.fromJson(json, AdminSlackbotSkillsSetAutoEnabledResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSkillId(), is("F0123ABCD"));
        assertThat(response.getPermissionType(), is("named_entities"));
        assertThat(response.getUsergroupIds(), is(Collections.singletonList("S0123ABCD")));

        String errorJson = "{\n" +
                "  \"ok\": false,\n" +
                "  \"error\": \"usergroup_not_found\",\n" +
                "  \"invalid_usergroup_ids\": [\n" +
                "    \"S0456EFGH\"\n" +
                "  ]\n" +
                "}\n";
        AdminSlackbotSkillsSetAutoEnabledResponse errorResponse = gson.fromJson(errorJson, AdminSlackbotSkillsSetAutoEnabledResponse.class);
        assertThat(errorResponse.isOk(), is(false));
        assertThat(errorResponse.getError(), is("usergroup_not_found"));
        assertThat(errorResponse.getInvalidUsergroupIds(), is(Collections.singletonList("S0456EFGH")));
    }

    @Test
    public void adminSlackbotSkillsUnpublishResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": false,\n" +
                "  \"error\": \"failed_for_some_skills\",\n" +
                "  \"failed_skills\": [\n" +
                "    {\n" +
                "      \"skill_id\": \"F0456EFGH\",\n" +
                "      \"error\": \"skill_not_found\"\n" +
                "    }\n" +
                "  ]\n" +
                "}\n";
        AdminSlackbotSkillsUnpublishResponse response = gson.fromJson(json, AdminSlackbotSkillsUnpublishResponse.class);
        assertThat(response.isOk(), is(false));
        assertThat(response.getError(), is("failed_for_some_skills"));
        assertThat(response.getFailedSkills().get(0).getSkillId(), is("F0456EFGH"));
        assertThat(response.getFailedSkills().get(0).getError(), is("skill_not_found"));
    }

    @Test
    public void slackbotSkillsCreateResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"skill\": {\n" +
                "    \"id\": \"F0123ABCD\",\n" +
                "    \"type\": \"canvas\",\n" +
                "    \"display_name\": \"Daily priorities\",\n" +
                "    \"name\": null,\n" +
                "    \"description\": \"Reviews information from Slack and your calendar to suggest priorities for the day.\",\n" +
                "    \"category\": \"productivity\",\n" +
                "    \"example_prompt\": \"Run {skill} for today\",\n" +
                "    \"instructions\": null,\n" +
                "    \"visibility\": \"invite_only\",\n" +
                "    \"is_official\": false,\n" +
                "    \"access\": \"owner\",\n" +
                "    \"mcp_servers\": [\n" +
                "      {\n" +
                "        \"service_type\": \"app\",\n" +
                "        \"display_name\": \"Google Calendar\",\n" +
                "        \"is_available\": true,\n" +
                "        \"app_id\": \"A0123ABCD\",\n" +
                "        \"server_id\": \"Amcp0456EFGH\"\n" +
                "      }\n" +
                "    ],\n" +
                "    \"usage_count\": 0,\n" +
                "    \"library_count\": 0,\n" +
                "    \"creator_id\": \"U0123ABCD\",\n" +
                "    \"date_created\": 1794467151,\n" +
                "    \"date_updated\": null,\n" +
                "    \"permalink\": \"https://example.slack.com/skills/F0123ABCD\"\n" +
                "  }\n" +
                "}\n";
        SlackbotSkillsCreateResponse response = gson.fromJson(json, SlackbotSkillsCreateResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSkill().getId(), is("F0123ABCD"));
        assertThat(response.getSkill().getType(), is("canvas"));
        assertThat(response.getSkill().getDisplayName(), is("Daily priorities"));
        assertThat(response.getSkill().getName(), is(nullValue()));
        assertThat(response.getSkill().getInstructions(), is(nullValue()));
        assertThat(response.getSkill().getVisibility(), is("invite_only"));
        assertThat(response.getSkill().getIsOfficial(), is(false));
        assertThat(response.getSkill().getAccess(), is("owner"));
        assertThat(response.getSkill().getMcpServers().get(0).getServiceType(), is("app"));
        assertThat(response.getSkill().getMcpServers().get(0).getAppId(), is("A0123ABCD"));
        assertThat(response.getSkill().getMcpServers().get(0).getServerId(), is("Amcp0456EFGH"));
        assertThat(response.getSkill().getMcpServers().get(0).getDisplayName(), is("Google Calendar"));
        assertThat(response.getSkill().getMcpServers().get(0).getIsAvailable(), is(true));
        assertThat(response.getSkill().getUsageCount(), is(0));
        assertThat(response.getSkill().getCreatorId(), is("U0123ABCD"));
        assertThat(response.getSkill().getDateCreated(), is(1794467151));
        assertThat(response.getSkill().getDateUpdated(), is(nullValue()));
        assertThat(response.getSkill().getPermalink(), is("https://example.slack.com/skills/F0123ABCD"));
    }

    @Test
    public void slackbotSkillsInfoResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"skill\": {\n" +
                "    \"id\": \"F0123ABCD\",\n" +
                "    \"type\": \"canvas\",\n" +
                "    \"display_name\": \"Daily priorities\",\n" +
                "    \"name\": null,\n" +
                "    \"description\": \"Reviews information from Slack and your calendar to suggest priorities for the day.\",\n" +
                "    \"category\": \"productivity\",\n" +
                "    \"example_prompt\": \"Run {skill} for today\",\n" +
                "    \"instructions\": \"# Daily priorities\\n\\n# Purpose\\n\\nSuggest the three most important things to work on today.\",\n" +
                "    \"visibility\": \"invite_only\",\n" +
                "    \"is_official\": false,\n" +
                "    \"access\": \"owner\",\n" +
                "    \"mcp_servers\": [\n" +
                "      {\n" +
                "        \"service_type\": \"app\",\n" +
                "        \"display_name\": \"Google Calendar\",\n" +
                "        \"is_available\": true,\n" +
                "        \"app_id\": \"A0123ABCD\",\n" +
                "        \"server_id\": \"Amcp0456EFGH\"\n" +
                "      }\n" +
                "    ],\n" +
                "    \"usage_count\": 0,\n" +
                "    \"library_count\": 0,\n" +
                "    \"creator_id\": \"U0123ABCD\",\n" +
                "    \"date_created\": 1794467151,\n" +
                "    \"date_updated\": 1794467151,\n" +
                "    \"permalink\": \"https://example.slack.com/skills/F0123ABCD\"\n" +
                "  }\n" +
                "}\n";
        SlackbotSkillsInfoResponse response = gson.fromJson(json, SlackbotSkillsInfoResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSkill().getId(), is("F0123ABCD"));
        assertThat(response.getSkill().getInstructions(), is("# Daily priorities\n\n# Purpose\n\nSuggest the three most important things to work on today."));
        assertThat(response.getSkill().getDateUpdated(), is(1794467151));
        assertThat(response.getSkill().getMcpServers().get(0).getServiceType(), is("app"));
        assertThat(response.getSkill().getMcpServers().get(0).getAppId(), is("A0123ABCD"));
        assertThat(response.getSkill().getMcpServers().get(0).getServerId(), is("Amcp0456EFGH"));
        assertThat(response.getSkill().getMcpServers().get(0).getDisplayName(), is("Google Calendar"));
        assertThat(response.getSkill().getMcpServers().get(0).getIsAvailable(), is(true));
    }

    @Test
    public void slackbotSkillsListResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"skills\": [\n" +
                "    {\n" +
                "      \"id\": \"F0123ABCD\",\n" +
                "      \"type\": \"canvas\",\n" +
                "      \"display_name\": \"Daily priorities\",\n" +
                "      \"name\": null,\n" +
                "      \"description\": \"Reviews information from Slack and your calendar to suggest priorities for the day.\",\n" +
                "      \"category\": null,\n" +
                "      \"example_prompt\": \"Run {skill} for today\",\n" +
                "      \"instructions\": null,\n" +
                "      \"visibility\": \"invite_only\",\n" +
                "      \"is_official\": false,\n" +
                "      \"access\": \"owner\",\n" +
                "      \"mcp_servers\": [],\n" +
                "      \"usage_count\": 0,\n" +
                "      \"library_count\": 1,\n" +
                "      \"creator_id\": \"U0123ABCD\",\n" +
                "      \"date_created\": 1794467151,\n" +
                "      \"date_updated\": 1794467151,\n" +
                "      \"permalink\": \"https://example.slack.com/skills/F0123ABCD\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"dGVhbTpDMDYxRkE1UEI=\"\n" +
                "  }\n" +
                "}\n";
        SlackbotSkillsListResponse response = gson.fromJson(json, SlackbotSkillsListResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSkills().get(0).getId(), is("F0123ABCD"));
        assertThat(response.getSkills().get(0).getCategory(), is(nullValue()));
        assertThat(response.getSkills().get(0).getMcpServers(), is(Collections.emptyList()));
        assertThat(response.getSkills().get(0).getLibraryCount(), is(1));
        assertThat(response.getResponseMetadata().getNextCursor(), is("dGVhbTpDMDYxRkE1UEI="));
    }

    @Test
    public void slackbotSkillsUpdateResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"skill\": {\n" +
                "    \"id\": \"F0123ABCD\",\n" +
                "    \"type\": \"canvas\",\n" +
                "    \"display_name\": \"Daily priorities\",\n" +
                "    \"name\": null,\n" +
                "    \"description\": \"Suggests priorities for the day.\",\n" +
                "    \"category\": \"productivity\",\n" +
                "    \"example_prompt\": \"Run {skill} for today\",\n" +
                "    \"instructions\": null,\n" +
                "    \"visibility\": \"invite_only\",\n" +
                "    \"is_official\": false,\n" +
                "    \"access\": \"owner\",\n" +
                "    \"mcp_servers\": [\n" +
                "      {\n" +
                "        \"service_type\": \"app\",\n" +
                "        \"display_name\": \"Google Calendar\",\n" +
                "        \"is_available\": true,\n" +
                "        \"app_id\": \"A0123ABCD\",\n" +
                "        \"server_id\": \"Amcp0456EFGH\"\n" +
                "      }\n" +
                "    ],\n" +
                "    \"usage_count\": 0,\n" +
                "    \"library_count\": 0,\n" +
                "    \"creator_id\": \"U0123ABCD\",\n" +
                "    \"date_created\": 1794467151,\n" +
                "    \"date_updated\": 1794467151,\n" +
                "    \"permalink\": \"https://example.slack.com/skills/F0123ABCD\"\n" +
                "  }\n" +
                "}\n";
        SlackbotSkillsUpdateResponse response = gson.fromJson(json, SlackbotSkillsUpdateResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSkill().getDescription(), is("Suggests priorities for the day."));
        assertThat(response.getSkill().getInstructions(), is(nullValue()));
        assertThat(response.getSkill().getDateUpdated(), is(1794467151));
        assertThat(response.getSkill().getMcpServers().get(0).getServiceType(), is("app"));
        assertThat(response.getSkill().getMcpServers().get(0).getAppId(), is("A0123ABCD"));
        assertThat(response.getSkill().getMcpServers().get(0).getServerId(), is("Amcp0456EFGH"));
        assertThat(response.getSkill().getMcpServers().get(0).getDisplayName(), is("Google Calendar"));
        assertThat(response.getSkill().getMcpServers().get(0).getIsAvailable(), is(true));
    }

    @Test
    public void skillSets() throws Exception {
        assertThat(slack.methods(ValidToken).slackbotSkillSetsCreate(r -> r
                .displayName("Sales toolkit")
                .description("Skills for preparing customer calls and following up on deals.")
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillSetsDelete(r -> r
                .skillSetId("F0789IJKL")
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillSetsInfo(r -> r
                .skillSetId("F0789IJKL")
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillSetsItemsAdd(r -> r
                .skillSetId("F0789IJKL")
                .skillIds(Arrays.asList("F0123ABCD", "F0456EFGH"))
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillSetsItemsRemove(r -> r
                .skillSetId("F0789IJKL")
                .skillIds(Collections.singletonList("F0123ABCD"))
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillSetsLibraryAdd(r -> r
                .skillSetId("F0789IJKL")
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillSetsLibraryRemove(r -> r
                .skillSetId("F0789IJKL")
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillSetsList(r -> r
                .filter("editable")
                .cursor("dGVhbTpDMDYxRkE1UEI=")
                .limit(100)
        ).isOk(), is(true));
        assertThat(slack.methods(ValidToken).slackbotSkillSetsUpdate(r -> r
                .skillSetId("F0789IJKL")
                .displayName("Sales toolkit")
                .description("")
        ).isOk(), is(true));
    }

    @Test
    public void skillSets_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillSetsCreate(r -> r
                .displayName("Sales toolkit")
                .description("Skills for preparing customer calls and following up on deals.")
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillSetsDelete(r -> r
                .skillSetId("F0789IJKL")
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillSetsInfo(r -> r
                .skillSetId("F0789IJKL")
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillSetsItemsAdd(r -> r
                .skillSetId("F0789IJKL")
                .skillIds(Arrays.asList("F0123ABCD", "F0456EFGH"))
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillSetsItemsRemove(r -> r
                .skillSetId("F0789IJKL")
                .skillIds(Collections.singletonList("F0123ABCD"))
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillSetsLibraryAdd(r -> r
                .skillSetId("F0789IJKL")
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillSetsLibraryRemove(r -> r
                .skillSetId("F0789IJKL")
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillSetsList(r -> r
                .filter("editable")
                .cursor("dGVhbTpDMDYxRkE1UEI=")
                .limit(100)
        ).get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).slackbotSkillSetsUpdate(r -> r
                .skillSetId("F0789IJKL")
                .displayName("Sales toolkit")
                .description("")
        ).get().isOk(), is(true));
    }

    @Test
    public void slackbotSkillSetsCreateResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"skill_set\": {\n" +
                "    \"id\": \"F0789IJKL\",\n" +
                "    \"display_name\": \"Sales toolkit\",\n" +
                "    \"description\": \"Skills for preparing customer calls and following up on deals.\",\n" +
                "    \"access\": \"owner\",\n" +
                "    \"is_in_library\": true,\n" +
                "    \"skill_count\": 0,\n" +
                "    \"creator_id\": \"U0123ABCD\",\n" +
                "    \"date_created\": 1790000000,\n" +
                "    \"date_updated\": 1790000000,\n" +
                "    \"permalink\": \"https://example.slack.com/docs/T0123ABCD/F0789IJKL\"\n" +
                "  }\n" +
                "}\n";
        SlackbotSkillSetsCreateResponse response = gson.fromJson(json, SlackbotSkillSetsCreateResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSkillSet().getId(), is("F0789IJKL"));
        assertThat(response.getSkillSet().getDisplayName(), is("Sales toolkit"));
        assertThat(response.getSkillSet().getDescription(), is("Skills for preparing customer calls and following up on deals."));
        assertThat(response.getSkillSet().getAccess(), is("owner"));
        assertThat(response.getSkillSet().getIsInLibrary(), is(true));
        assertThat(response.getSkillSet().getSkillCount(), is(0));
        assertThat(response.getSkillSet().getCreatorId(), is("U0123ABCD"));
        assertThat(response.getSkillSet().getDateCreated(), is(1790000000));
        assertThat(response.getSkillSet().getDateUpdated(), is(1790000000));
        assertThat(response.getSkillSet().getPermalink(), is("https://example.slack.com/docs/T0123ABCD/F0789IJKL"));
    }

    @Test
    public void slackbotSkillSetsInfoResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"skill_set\": {\n" +
                "    \"id\": \"F0789IJKL\",\n" +
                "    \"display_name\": \"Sales toolkit\",\n" +
                "    \"description\": null,\n" +
                "    \"access\": \"write\",\n" +
                "    \"is_in_library\": false,\n" +
                "    \"skill_count\": 2,\n" +
                "    \"creator_id\": \"U0123ABCD\",\n" +
                "    \"date_created\": 1790000000,\n" +
                "    \"date_updated\": 1790100000,\n" +
                "    \"permalink\": \"https://example.slack.com/docs/T0123ABCD/F0789IJKL\"\n" +
                "  },\n" +
                "  \"items\": [\n" +
                "    {\n" +
                "      \"skill_id\": \"F0123ABCD\",\n" +
                "      \"skill\": {\n" +
                "        \"id\": \"F0123ABCD\",\n" +
                "        \"type\": \"canvas\",\n" +
                "        \"display_name\": \"Daily priorities\",\n" +
                "        \"name\": null,\n" +
                "        \"description\": \"Suggests priorities for the day.\",\n" +
                "        \"category\": \"productivity\",\n" +
                "        \"example_prompt\": \"Run {skill} for today\",\n" +
                "        \"instructions\": null,\n" +
                "        \"visibility\": \"anyone_can_view\",\n" +
                "        \"is_official\": false,\n" +
                "        \"access\": \"read\",\n" +
                "        \"mcp_servers\": [\n" +
                "          {\n" +
                "            \"service_type\": \"app\",\n" +
                "            \"display_name\": \"Google Calendar\",\n" +
                "            \"is_available\": true,\n" +
                "            \"app_id\": \"A0123ABCD\",\n" +
                "            \"server_id\": \"Amcp0456EFGH\"\n" +
                "          }\n" +
                "        ],\n" +
                "        \"usage_count\": 3,\n" +
                "        \"library_count\": 1,\n" +
                "        \"creator_id\": \"U0123ABCD\",\n" +
                "        \"date_created\": 1794467151,\n" +
                "        \"date_updated\": 1794467151,\n" +
                "        \"permalink\": \"https://example.slack.com/skills/F0123ABCD\"\n" +
                "      }\n" +
                "    },\n" +
                "    {\n" +
                "      \"skill_id\": \"F0456EFGH\",\n" +
                "      \"skill\": null\n" +
                "    }\n" +
                "  ]\n" +
                "}\n";
        SlackbotSkillSetsInfoResponse response = gson.fromJson(json, SlackbotSkillSetsInfoResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSkillSet().getId(), is("F0789IJKL"));
        assertThat(response.getSkillSet().getDescription(), is(nullValue()));
        assertThat(response.getSkillSet().getAccess(), is("write"));
        assertThat(response.getSkillSet().getIsInLibrary(), is(false));
        assertThat(response.getSkillSet().getSkillCount(), is(2));
        assertThat(response.getItems().size(), is(2));
        assertThat(response.getItems().get(0).getSkillId(), is("F0123ABCD"));
        assertThat(response.getItems().get(0).getSkill().getId(), is("F0123ABCD"));
        assertThat(response.getItems().get(0).getSkill().getInstructions(), is(nullValue()));
        assertThat(response.getItems().get(0).getSkill().getAccess(), is("read"));
        assertThat(response.getItems().get(0).getSkill().getMcpServers().get(0).getAppId(), is("A0123ABCD"));
        assertThat(response.getItems().get(0).getSkill().getMcpServers().get(0).getIsAvailable(), is(true));
        assertThat(response.getItems().get(1).getSkillId(), is("F0456EFGH"));
        assertThat(response.getItems().get(1).getSkill(), is(nullValue()));
    }

    @Test
    public void slackbotSkillSetsItemsResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": false,\n" +
                "  \"error\": \"failed_for_some_skills\",\n" +
                "  \"failed_skills\": [\n" +
                "    {\n" +
                "      \"skill_id\": \"F0456EFGH\",\n" +
                "      \"error\": \"skill_set_full\"\n" +
                "    }\n" +
                "  ]\n" +
                "}\n";
        SlackbotSkillSetsItemsAddResponse addition = gson.fromJson(json, SlackbotSkillSetsItemsAddResponse.class);
        assertThat(addition.isOk(), is(false));
        assertThat(addition.getError(), is("failed_for_some_skills"));
        assertThat(addition.getFailedSkills().get(0).getSkillId(), is("F0456EFGH"));
        assertThat(addition.getFailedSkills().get(0).getError(), is("skill_set_full"));

        SlackbotSkillSetsItemsRemoveResponse removal = gson.fromJson(json, SlackbotSkillSetsItemsRemoveResponse.class);
        assertThat(removal.isOk(), is(false));
        assertThat(removal.getError(), is("failed_for_some_skills"));
        assertThat(removal.getFailedSkills().get(0).getSkillId(), is("F0456EFGH"));
        assertThat(removal.getFailedSkills().get(0).getError(), is("skill_set_full"));
    }

    @Test
    public void slackbotSkillSetsListResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"skill_sets\": [\n" +
                "    {\n" +
                "      \"id\": \"F0789IJKL\",\n" +
                "      \"display_name\": \"Sales toolkit\",\n" +
                "      \"description\": \"Skills for preparing customer calls and following up on deals.\",\n" +
                "      \"access\": \"write\",\n" +
                "      \"is_in_library\": true,\n" +
                "      \"skill_count\": 2,\n" +
                "      \"creator_id\": \"U0123ABCD\",\n" +
                "      \"date_created\": 1790000000,\n" +
                "      \"date_updated\": null,\n" +
                "      \"permalink\": \"https://example.slack.com/docs/T0123ABCD/F0789IJKL\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"dGVhbTpDMDYxRkE1UEI=\"\n" +
                "  }\n" +
                "}\n";
        SlackbotSkillSetsListResponse response = gson.fromJson(json, SlackbotSkillSetsListResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSkillSets().get(0).getId(), is("F0789IJKL"));
        assertThat(response.getSkillSets().get(0).getAccess(), is("write"));
        assertThat(response.getSkillSets().get(0).getIsInLibrary(), is(true));
        assertThat(response.getSkillSets().get(0).getSkillCount(), is(2));
        assertThat(response.getSkillSets().get(0).getDateUpdated(), is(nullValue()));
        assertThat(response.getResponseMetadata().getNextCursor(), is("dGVhbTpDMDYxRkE1UEI="));
    }

    @Test
    public void slackbotSkillSetsUpdateResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"skill_set\": {\n" +
                "    \"id\": \"F0789IJKL\",\n" +
                "    \"display_name\": \"Sales toolkit\",\n" +
                "    \"description\": null,\n" +
                "    \"access\": \"owner\",\n" +
                "    \"is_in_library\": true,\n" +
                "    \"skill_count\": 2,\n" +
                "    \"creator_id\": \"U0123ABCD\",\n" +
                "    \"date_created\": 1790000000,\n" +
                "    \"date_updated\": 1790100000,\n" +
                "    \"permalink\": \"https://example.slack.com/docs/T0123ABCD/F0789IJKL\"\n" +
                "  }\n" +
                "}\n";
        SlackbotSkillSetsUpdateResponse response = gson.fromJson(json, SlackbotSkillSetsUpdateResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getSkillSet().getDisplayName(), is("Sales toolkit"));
        assertThat(response.getSkillSet().getDescription(), is(nullValue()));
        assertThat(response.getSkillSet().getDateUpdated(), is(1790100000));
    }

    @Test
    public void feedback() throws Exception {
        assertThat(slack.methods(ValidToken).slackbotFeedbackList(r -> r
                .since(1790000000L)
                .until(1791221500L)
                .limit(100)
                .cursor("dGVhbTpDMDYxRkE1UEI=")
        ).isOk(), is(true));
    }

    @Test
    public void feedback_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).slackbotFeedbackList(r -> r
                .since(1790000000L)
                .until(1791221500L)
        ).get().isOk(), is(true));
    }

    @Test
    public void slackbotFeedbackListResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"feedback\": [\n" +
                "    {\n" +
                "      \"rating\": \"negative\",\n" +
                "      \"date_created\": 1791221500,\n" +
                "      \"team_id\": \"T0123ABCD\",\n" +
                "      \"user_id\": \"U0123ABCD\",\n" +
                "      \"user_comments\": \"It used last quarter's numbers.\",\n" +
                "      \"unique_id\": \"aQ3x7Kp2mZ9vB4nL8cR1tY6w\",\n" +
                "      \"conversation_id\": \"1791221475379849\",\n" +
                "      \"messages_status\": \"shared\",\n" +
                "      \"messages\": [\n" +
                "        {\n" +
                "          \"role\": \"user\",\n" +
                "          \"text\": \"What were our Q3 sales numbers?\"\n" +
                "        },\n" +
                "        {\n" +
                "          \"role\": \"assistant\",\n" +
                "          \"text\": \"Q3 sales were $4.2M, up 8% from Q2.\"\n" +
                "        }\n" +
                "      ],\n" +
                "      \"feedback_selections\": [\n" +
                "        \"inaccurate_information\"\n" +
                "      ]\n" +
                "    },\n" +
                "    {\n" +
                "      \"rating\": \"positive\",\n" +
                "      \"date_created\": 1791200000,\n" +
                "      \"team_id\": \"T0123ABCD\",\n" +
                "      \"user_id\": \"U0456EFGH\",\n" +
                "      \"user_comments\": null,\n" +
                "      \"unique_id\": null,\n" +
                "      \"conversation_id\": null,\n" +
                "      \"messages_status\": \"not_shared\",\n" +
                "      \"messages\": null,\n" +
                "      \"feedback_selections\": []\n" +
                "    }\n" +
                "  ],\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"dGVhbTpDMDYxRkE1UEI=\"\n" +
                "  }\n" +
                "}\n";
        SlackbotFeedbackListResponse response = gson.fromJson(json, SlackbotFeedbackListResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getFeedback().size(), is(2));
        assertThat(response.getFeedback().get(0).getRating(), is("negative"));
        assertThat(response.getFeedback().get(0).getDateCreated(), is(1791221500L));
        assertThat(response.getFeedback().get(0).getTeamId(), is("T0123ABCD"));
        assertThat(response.getFeedback().get(0).getUserId(), is("U0123ABCD"));
        assertThat(response.getFeedback().get(0).getUserComments(), is("It used last quarter's numbers."));
        assertThat(response.getFeedback().get(0).getUniqueId(), is("aQ3x7Kp2mZ9vB4nL8cR1tY6w"));
        assertThat(response.getFeedback().get(0).getConversationId(), is("1791221475379849"));
        assertThat(response.getFeedback().get(0).getMessagesStatus(), is("shared"));
        assertThat(response.getFeedback().get(0).getMessages().get(0).getRole(), is("user"));
        assertThat(response.getFeedback().get(0).getMessages().get(1).getRole(), is("assistant"));
        assertThat(response.getFeedback().get(0).getMessages().get(1).getText(), is("Q3 sales were $4.2M, up 8% from Q2."));
        assertThat(response.getFeedback().get(0).getFeedbackSelections(), is(Collections.singletonList("inaccurate_information")));
        assertThat(response.getFeedback().get(1).getUserComments(), is(nullValue()));
        assertThat(response.getFeedback().get(1).getMessagesStatus(), is("not_shared"));
        assertThat(response.getFeedback().get(1).getMessages(), is(nullValue()));
        assertThat(response.getFeedback().get(1).getFeedbackSelections(), is(Collections.emptyList()));
        assertThat(response.getResponseMetadata().getNextCursor(), is("dGVhbTpDMDYxRkE1UEI="));
    }

    @Test
    public void traces() throws Exception {
        assertThat(slack.methods(ValidToken).slackbotTracesList(r -> r
                .since(1790000000L)
                .until(1791221500L)
                .limit(500)
                .cursor("dGVhbTpDMDYxRkE1UEI=")
        ).isOk(), is(true));
    }

    @Test
    public void traces_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).slackbotTracesList(r -> r
                .since(1790000000L)
                .until(1791221500L)
        ).get().isOk(), is(true));
    }

    @Test
    public void slackbotTracesListResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String tracesData = "{\n" +
                "    \"resourceSpans\": [\n" +
                "      {\n" +
                "        \"resource\": {\n" +
                "          \"attributes\": [\n" +
                "            {\n" +
                "              \"key\": \"service.name\",\n" +
                "              \"value\": {\n" +
                "                \"stringValue\": \"slackbot\"\n" +
                "              }\n" +
                "            }\n" +
                "          ]\n" +
                "        },\n" +
                "        \"scopeSpans\": [\n" +
                "          {\n" +
                "            \"scope\": {\n" +
                "              \"name\": \"slack.slackbot\",\n" +
                "              \"version\": \"1\"\n" +
                "            },\n" +
                "            \"spans\": [\n" +
                "              {\n" +
                "                \"traceId\": \"4bf92f3577b34da6a3ce929d0e0e4736\",\n" +
                "                \"spanId\": \"a1b2c3d4e5f60718\",\n" +
                "                \"parentSpanId\": \"00f067aa0ba902b7\",\n" +
                "                \"name\": \"execute_tool mcp_search\",\n" +
                "                \"kind\": 1,\n" +
                "                \"startTimeUnixNano\": \"1791221477000000000\",\n" +
                "                \"endTimeUnixNano\": \"1791221479400000000\",\n" +
                "                \"attributes\": [\n" +
                "                  {\n" +
                "                    \"key\": \"gen_ai.slack.unique_id\",\n" +
                "                    \"value\": {\n" +
                "                      \"stringValue\": \"aQ3x7Kp2mZ9vB4nL8cR1tY6w\"\n" +
                "                    }\n" +
                "                  }\n" +
                "                ],\n" +
                "                \"status\": {\n" +
                "                  \"code\": 2\n" +
                "                }\n" +
                "              }\n" +
                "            ]\n" +
                "          }\n" +
                "        ]\n" +
                "      }\n" +
                "    ]\n" +
                "  }";
        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"traces_data\": " + tracesData + ",\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"dGVhbTpDMDYxRkE1UEI=\"\n" +
                "  }\n" +
                "}\n";
        SlackbotTracesListResponse response = gson.fromJson(json, SlackbotTracesListResponse.class);
        assertThat(response.isOk(), is(true));
        JsonObject span = response.getTracesData()
                .getAsJsonArray("resourceSpans").get(0).getAsJsonObject()
                .getAsJsonArray("scopeSpans").get(0).getAsJsonObject()
                .getAsJsonArray("spans").get(0).getAsJsonObject();
        assertThat(span.get("traceId").getAsString(), is("4bf92f3577b34da6a3ce929d0e0e4736"));
        assertThat(span.get("parentSpanId").getAsString(), is("00f067aa0ba902b7"));
        assertThat(span.get("startTimeUnixNano").getAsString(), is("1791221477000000000"));
        assertThat(gson.toJson(response.getTracesData()), is(gson.toJson(JsonParser.parseString(tracesData))));
        assertThat(response.getResponseMetadata().getNextCursor(), is("dGVhbTpDMDYxRkE1UEI="));
    }
}
