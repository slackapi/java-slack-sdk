package test_locally.api.methods.impl;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import com.slack.api.methods.impl.MethodsClientImpl;
import com.slack.api.methods.impl.TeamIdCache;
import com.slack.api.util.http.SlackHttpClient;
import org.junit.Test;
import org.slf4j.LoggerFactory;
import util.MockSlackApiServer;

import java.util.stream.Collectors;

import static org.junit.Assert.*;
import static util.MockSlackApi.ValidToken;

public class TeamIdCacheTest {

    // https://github.com/slackapi/java-slack-sdk/issues/566
    @Test
    public void shouldNotRevealAuthorizationHeaderEvenIfItIsInvalid() {
        String token = "xoxb-111-222-zzz";
        try {
            TeamIdCache teamIdCache = new TeamIdCache(new MethodsClientImpl(new SlackHttpClient()));
            teamIdCache.lookupOrResolve("xoxb-111-222-zzz\nsomething wrong");
            fail();
        } catch (Exception e) {
            assertFalse(e.getMessage(), e.getMessage().contains(token));
        }
    }

    @Test
    public void shouldNotLogTokenWhenCreatingCache() throws Exception {
        MockSlackApiServer server = new MockSlackApiServer();
        Logger logger = (Logger) LoggerFactory.getLogger(TeamIdCache.class);
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        server.start();
        try {
            MethodsClientImpl methods = new MethodsClientImpl(new SlackHttpClient(), ValidToken);
            methods.setEndpointUrlPrefix(server.getMethodsEndpointPrefix());
            // A unique token so that the static cache does not already contain it
            String token = ValidToken + "-team-id-cache-log-test";
            String teamId = new TeamIdCache(methods).lookupOrResolve(token);
            assertEquals("T1234567", teamId);

            String logs = appender.list.stream()
                    .map(ILoggingEvent::getFormattedMessage)
                    .collect(Collectors.joining("\n"));
            assertTrue(logs, logs.contains("Created cache for an auth.test API call"));
            assertTrue(logs, logs.contains("xoxb-"));
            assertFalse(logs, logs.contains("this-is"));
        } finally {
            server.stop();
            logger.detachAppender(appender);
            appender.stop();
        }
    }
}
