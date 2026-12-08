package test_locally.api.methods;

import com.google.gson.Gson;
import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.response.todos.TodosCreateResponse;
import com.slack.api.methods.response.todos.TodosListResponse;
import com.slack.api.methods.response.todos.TodosUpdateResponse;
import com.slack.api.util.json.GsonFactory;
import config.SlackTestConfig;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import util.MockSlackApiServer;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static util.MockSlackApi.ValidToken;

public class TodosTest {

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
    public void todosCreate() throws Exception {
        assertThat(slack.methods(ValidToken).todosCreate(r -> r
                .title("Book travel for the offsite")
                .dateDue(1753142400L)).isOk(), is(true));
    }

    @Test
    public void todosCreate_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).todosCreate(r -> r
                .channelId("C0123456789")
                .messageTs("1752969600.000200")).get().isOk(), is(true));
    }

    @Test
    public void todosCreateResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"todo\": {\n" +
                "    \"id\": \"bWVzc2FnZTpDMDEyMzQ1Njc4OToxNzUyOTY5NjAwLjAwMDIwMDo\",\n" +
                "    \"title\": \"Can we sync on the Q3 planning thread tomorrow?\",\n" +
                "    \"status\": \"pending\",\n" +
                "    \"date_created\": 1753056000,\n" +
                "    \"date_due\": 1753142400,\n" +
                "    \"source_type\": \"message\",\n" +
                "    \"channel_id\": \"C0123456789\",\n" +
                "    \"message_ts\": \"1752969600.000200\",\n" +
                "    \"permalink\": \"https://example.slack.com/archives/C0123456789/p1752969600000200\"\n" +
                "  }\n" +
                "}\n";
        TodosCreateResponse response = gson.fromJson(json, TodosCreateResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getTodo().getId(), is("bWVzc2FnZTpDMDEyMzQ1Njc4OToxNzUyOTY5NjAwLjAwMDIwMDo"));
        assertThat(response.getTodo().getTitle(), is("Can we sync on the Q3 planning thread tomorrow?"));
        assertThat(response.getTodo().getStatus(), is("pending"));
        assertThat(response.getTodo().getDateCreated(), is(1753056000L));
        assertThat(response.getTodo().getDateDue(), is(1753142400L));
        assertThat(response.getTodo().getDateCompleted(), is(nullValue()));
        assertThat(response.getTodo().getDateSnoozedUntil(), is(nullValue()));
        assertThat(response.getTodo().getSourceType(), is("message"));
        assertThat(response.getTodo().getChannelId(), is("C0123456789"));
        assertThat(response.getTodo().getMessageTs(), is("1752969600.000200"));
        assertThat(response.getTodo().getPermalink(), is("https://example.slack.com/archives/C0123456789/p1752969600000200"));
    }

    @Test
    public void todosList() throws Exception {
        assertThat(slack.methods(ValidToken).todosList(r -> r
                .status("all")
                .sortBy("date_created")
                .sortDirection("desc")
                .limit(50)
                .cursor("dXNlcjpVMDYxTkZUVDI=")).isOk(), is(true));
    }

    @Test
    public void todosList_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).todosList(r -> r
                .status("completed")).get().isOk(), is(true));
    }

    @Test
    public void todosListResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"todos\": [\n" +
                "    {\n" +
                "      \"id\": \"bWVzc2FnZTpDMDEyMzQ1Njc4OToxNzUyODk5OTk5LjAwMDEwMDo\",\n" +
                "      \"title\": \"Review the gizmo launch doc\",\n" +
                "      \"status\": \"pending\",\n" +
                "      \"date_created\": 1752900000,\n" +
                "      \"date_due\": 1753056000,\n" +
                "      \"source_type\": \"message\",\n" +
                "      \"channel_id\": \"C0123456789\",\n" +
                "      \"message_ts\": \"1752899999.000100\",\n" +
                "      \"permalink\": \"https://example.slack.com/archives/C0123456789/p1752899999000100\"\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": \"bWFudWFsOlRkMDlBQkNERUY\",\n" +
                "      \"title\": \"Book travel for the offsite\",\n" +
                "      \"status\": \"pending\",\n" +
                "      \"date_created\": 1752812400,\n" +
                "      \"source_type\": \"manual\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"response_metadata\": {\n" +
                "    \"next_cursor\": \"\"\n" +
                "  }\n" +
                "}\n";
        TodosListResponse response = gson.fromJson(json, TodosListResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getTodos().size(), is(2));
        assertThat(response.getTodos().get(0).getId(), is("bWVzc2FnZTpDMDEyMzQ1Njc4OToxNzUyODk5OTk5LjAwMDEwMDo"));
        assertThat(response.getTodos().get(0).getSourceType(), is("message"));
        assertThat(response.getTodos().get(0).getDateDue(), is(1753056000L));
        assertThat(response.getTodos().get(0).getMessageTs(), is("1752899999.000100"));
        assertThat(response.getTodos().get(1).getId(), is("bWFudWFsOlRkMDlBQkNERUY"));
        assertThat(response.getTodos().get(1).getTitle(), is("Book travel for the offsite"));
        assertThat(response.getTodos().get(1).getSourceType(), is("manual"));
        assertThat(response.getTodos().get(1).getDateCreated(), is(1752812400L));
        assertThat(response.getTodos().get(1).getDateDue(), is(nullValue()));
        assertThat(response.getTodos().get(1).getChannelId(), is(nullValue()));
        assertThat(response.getTodos().get(1).getPermalink(), is(nullValue()));
        assertThat(response.getResponseMetadata().getNextCursor(), is(""));
    }

    @Test
    public void todosUpdate() throws Exception {
        assertThat(slack.methods(ValidToken).todosUpdate(r -> r
                .todoId("bWVzc2FnZTpDMDEyMzQ1Njc4OToxNzUyODk5OTk5LjAwMDEwMDo")
                .status("completed")).isOk(), is(true));
    }

    @Test
    public void todosUpdate_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).todosUpdate(r -> r
                .todoId("bWVzc2FnZTpDMDEyMzQ1Njc4OToxNzUyODk5OTk5LjAwMDEwMDo")
                .status("snoozed")
                .dateSnoozedUntil(1753142400L)).get().isOk(), is(true));
    }

    @Test
    public void todosUpdateResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());

        String json = "{\n" +
                "  \"ok\": true,\n" +
                "  \"todo\": {\n" +
                "    \"id\": \"bWVzc2FnZTpDMDEyMzQ1Njc4OToxNzUyODk5OTk5LjAwMDEwMDo\",\n" +
                "    \"title\": \"Review the gizmo launch doc\",\n" +
                "    \"status\": \"completed\",\n" +
                "    \"date_created\": 1752900000,\n" +
                "    \"date_due\": 1753056000,\n" +
                "    \"date_completed\": 1753060000,\n" +
                "    \"source_type\": \"message\",\n" +
                "    \"channel_id\": \"C0123456789\",\n" +
                "    \"message_ts\": \"1752899999.000100\",\n" +
                "    \"permalink\": \"https://example.slack.com/archives/C0123456789/p1752899999000100\"\n" +
                "  }\n" +
                "}\n";
        TodosUpdateResponse response = gson.fromJson(json, TodosUpdateResponse.class);
        assertThat(response.isOk(), is(true));
        assertThat(response.getTodo().getId(), is("bWVzc2FnZTpDMDEyMzQ1Njc4OToxNzUyODk5OTk5LjAwMDEwMDo"));
        assertThat(response.getTodo().getStatus(), is("completed"));
        assertThat(response.getTodo().getDateCompleted(), is(1753060000L));
        assertThat(response.getTodo().getDateSnoozedUntil(), is(nullValue()));
    }

}
