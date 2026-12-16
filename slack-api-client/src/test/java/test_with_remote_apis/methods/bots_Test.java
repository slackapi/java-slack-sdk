package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.response.bots.BotsInfoResponse;
import com.slack.api.model.User;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutionException;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class bots_Test {

    static String botToken = System.getenv(Constants.SLACK_SDK_TEST_BOT_TOKEN);

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("bots.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    static SlackConfig invalidConfig = new SlackConfig();

    static {
        invalidConfig.setMethodsEndpointUrlPrefix("https://127.0.0.1:9999/");
    }

    Slack brokenSlack = Slack.getInstance(invalidConfig);

    private static String cachedBotId = null;

    @BeforeClass
    public static void loadBotId() throws Exception {
        if (cachedBotId == null) {
            // Using async client to avoid an exception due to rate limited errors
            List<User> users = slack.methodsAsync(botToken).usersList(req -> req).get().getMembers();
            User user = null;
            for (User u : users) {
                if (u.isBot() && !u.isDeleted() && !"USLACKBOT".equals(u.getId())) {
                    user = u;
                    break;
                }
            }
            cachedBotId = user.getProfile().getBotId();
        }
    }

    String findBotId() throws Exception {
        if (cachedBotId == null) {
            loadBotId();
        }
        return cachedBotId;
    }

    @Test
    public void botsInfoError() throws IOException, SlackApiException {
        BotsInfoResponse response = slack.methods().botsInfo(req -> req);
        assertThat(response.getError(), is(notNullValue()));
        assertThat(response.isOk(), is(false));
    }

    @Test
    public void botsInfo() throws Exception {
        String botId = findBotId();
        BotsInfoResponse response = slack.methods(botToken).botsInfo(req -> req.bot(botId));
        assertThat(response.getError(), is(nullValue()));
        assertThat(response.isOk(), is(true));
        assertThat(response.getBot(), is(notNullValue()));
    }

    @Test
    public void botsInfo_async() throws Exception {
        String botId = findBotId();
        BotsInfoResponse response = slack.methodsAsync(botToken).botsInfo(req -> req.bot(botId)).get();
        assertThat(response.getError(), is(nullValue()));
        assertThat(response.isOk(), is(true));
        assertThat(response.getBot(), is(notNullValue()));
    }

    @Test(expected = ExecutionException.class)
    public void botsInfo_async_error() throws Exception {
        String botId = findBotId();
        brokenSlack.methodsAsync(botToken).botsInfo(req -> req.bot(botId)).get();
    }

    @Test
    public void botsInfo_connectorBot() throws Exception {
        // is_connector_bot is only returned by bots.info (not users.list/users.info) and
        // only for Slack-certified Workflow Builder connector apps. Find such a bot, if the
        // workspace has one installed, so the recorded bots.info sample carries the property.
        List<User> users = slack.methodsAsync(botToken).usersList(req -> req).get().getMembers();
        BotsInfoResponse.Bot connectorBot = null;
        for (User u : users) {
            if (!u.isBot() || u.isDeleted() || "USLACKBOT".equals(u.getId())) {
                continue;
            }
            String botId = u.getProfile() != null ? u.getProfile().getBotId() : null;
            if (botId == null) {
                continue;
            }
            BotsInfoResponse response = slack.methodsAsync(botToken).botsInfo(req -> req.bot(botId)).get();
            if (response.isOk() && response.getBot() != null
                    && Boolean.TRUE.equals(response.getBot().getIsConnectorBot())) {
                connectorBot = response.getBot();
                break;
            }
        }
        if (connectorBot == null) {
            log.info("No connector bot installed in this workspace; skipping is_connector_bot assertion");
            return;
        }
        assertThat(connectorBot.getIsConnectorBot(), is(true));
    }

}