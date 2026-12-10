package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.response.apps.auth.external.AppsAuthExternalDeleteResponse;
import com.slack.api.methods.response.apps.auth.external.AppsAuthExternalGetResponse;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class apps_auth_external_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    static String botToken = System.getenv(Constants.SLACK_SDK_TEST_BOT_TOKEN);

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("apps.auth.external.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    @Test
    public void delete() throws Exception {
        if (botToken != null) {
            AppsAuthExternalDeleteResponse response = slack.methods(botToken).appsAuthExternalDelete(r -> r
                    .externalTokenId("Et12345ABCDE"));
            assertThat(response.getError(), is("token_not_found"));
        }
    }

    @Test
    public void get() throws Exception {
        if (botToken != null) {
            AppsAuthExternalGetResponse response = slack.methods(botToken).appsAuthExternalGet(r -> r
                    .externalTokenId("Et12345ABCDE")
                    .forceRefresh(true));
            assertThat(response.getError(), is("token_not_found"));
        }
    }
}
