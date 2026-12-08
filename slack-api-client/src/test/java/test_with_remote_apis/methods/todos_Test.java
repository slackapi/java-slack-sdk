package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.response.todos.TodosCreateResponse;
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
    }
}
