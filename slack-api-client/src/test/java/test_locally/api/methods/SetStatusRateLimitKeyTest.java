package test_locally.api.methods;

import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.AsyncMethodsClient;
import com.slack.api.methods.Methods;
import com.slack.api.rate_limits.metrics.RequestStats;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import util.MockSlackApiServer;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static util.MockSlackApi.ValidToken;

public class SetStatusRateLimitKeyTest {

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
    public void agentsSessionsSetStatus_is_keyed_by_channel_id() throws Exception {
        AsyncMethodsClient client = slack.methodsAsync(ValidToken);
        assertThat(client.agentsSessionsSetStatus(r -> r.channelId("C111").status("active")).get().isOk(), is(true));
        assertThat(client.agentsSessionsSetStatus(r -> r.channelId("C222").status("active")).get().isOk(), is(true));

        RequestStats stats = config.getMethodsConfig().getMetricsDatastore().getStats("T1234567");
        assertThat(stats.getCurrentQueueSize().containsKey(Methods.AGENTS_SESSIONS_SET_STATUS + "_C111"), is(true));
        assertThat(stats.getCurrentQueueSize().containsKey(Methods.AGENTS_SESSIONS_SET_STATUS + "_C222"), is(true));
        assertThat(stats.getCurrentQueueSize().containsKey(Methods.AGENTS_SESSIONS_SET_STATUS), is(false));
    }

    @Test
    public void assistantThreadsSetStatus_is_keyed_by_channel_id() throws Exception {
        AsyncMethodsClient client = slack.methodsAsync(ValidToken);
        assertThat(client.assistantThreadsSetStatus(r -> r.channelId("C333").threadTs("123.456").status("is typing...")).get().isOk(), is(true));

        RequestStats stats = config.getMethodsConfig().getMetricsDatastore().getStats("T1234567");
        assertThat(stats.getCurrentQueueSize().containsKey(Methods.ASSISTANT_THREADS_SET_STATUS + "_C333"), is(true));
    }
}
