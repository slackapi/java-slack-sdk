package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.response.todos.TodosCreateResponse;
import com.slack.api.methods.response.todos.TodosListResponse;
import com.slack.api.methods.response.todos.TodosUpdateResponse;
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
public class todos_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    String userToken = System.getenv(Constants.SLACK_SDK_TEST_USER_TOKEN);

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("todos.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    @Test
    public void create() throws Exception {
        long dateDue = System.currentTimeMillis() / 1000 + 86400;
        TodosCreateResponse creation = slack.methods(userToken).todosCreate(r -> r
                .title("java-slack-sdk test to-do " + System.currentTimeMillis())
                .dateDue(dateDue));
        assertThat(creation.getError(), is(nullValue()));
        assertThat(creation.getTodo().getId(), is(notNullValue()));
        assertThat(creation.getTodo().getSourceType(), is("manual"));
        assertThat(creation.getTodo().getStatus(), is("pending"));
        assertThat(creation.getTodo().getDateDue(), is(dateDue));

        TodosUpdateResponse completion = slack.methods(userToken).todosUpdate(r -> r
                .todoId(creation.getTodo().getId())
                .status("completed"));
        assertThat(completion.getError(), is(nullValue()));
    }

    @Test
    public void list() throws Exception {
        TodosCreateResponse creation = slack.methods(userToken).todosCreate(r -> r
                .title("java-slack-sdk test to-do " + System.currentTimeMillis()));
        assertThat(creation.getError(), is(nullValue()));
        String todoId = creation.getTodo().getId();

        TodosListResponse todos = slack.methods(userToken).todosList(r -> r
                .sortBy("date_created")
                .sortDirection("desc")
                .limit(50));
        assertThat(todos.getError(), is(nullValue()));
        assertThat(todos.getTodos().stream().anyMatch(t -> t.getId().equals(todoId)), is(true));

        TodosUpdateResponse completion = slack.methods(userToken).todosUpdate(r -> r
                .todoId(todoId)
                .status("completed"));
        assertThat(completion.getError(), is(nullValue()));
    }

    @Test
    public void update() throws Exception {
        TodosCreateResponse creation = slack.methods(userToken).todosCreate(r -> r
                .title("java-slack-sdk test to-do " + System.currentTimeMillis()));
        assertThat(creation.getError(), is(nullValue()));
        String todoId = creation.getTodo().getId();

        TodosUpdateResponse completion = slack.methods(userToken).todosUpdate(r -> r
                .todoId(todoId)
                .status("completed"));
        assertThat(completion.getError(), is(nullValue()));
        assertThat(completion.getTodo().getId(), is(todoId));
        assertThat(completion.getTodo().getStatus(), is("completed"));
        assertThat(completion.getTodo().getDateCompleted(), is(notNullValue()));
    }
}
