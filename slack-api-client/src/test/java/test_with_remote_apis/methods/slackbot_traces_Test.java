package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.response.slackbot.traces.SlackbotTracesListResponse;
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
public class slackbot_traces_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    static String orgAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("slackbot.traces.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    @Test
    public void list() throws Exception {
        if (orgAdminUserToken != null) {
            long until = System.currentTimeMillis() / 1000 - 86400;
            SlackbotTracesListResponse traces = slack.methods(orgAdminUserToken).slackbotTracesList(r -> r
                    .since(until - 7 * 86400)
                    .until(until)
                    .limit(1));
            assertThat(traces.getError(), is(nullValue()));
            assertThat(traces.getTracesData(), is(notNullValue()));
        }
    }
}
