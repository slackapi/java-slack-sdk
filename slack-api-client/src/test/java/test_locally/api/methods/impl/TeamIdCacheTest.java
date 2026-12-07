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

import java.lang.reflect.Method;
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
            String uncachedToken = ValidToken + "-team-id-cache-log-test";
            String teamId = new TeamIdCache(methods).lookupOrResolve(uncachedToken);
            assertEquals("T1234567", teamId);

            String logs = appender.list.stream()
                    .map(ILoggingEvent::getFormattedMessage)
                    .collect(Collectors.joining("\n"));
            assertTrue(logs, logs.contains("Created cache for an auth.test API call"));
            assertTrue(logs, logs.contains("xoxb-"));
            assertFalse(logs, logs.contains(uncachedToken.substring("xoxb-".length())));
        } finally {
            server.stop();
            logger.detachAppender(appender);
            appender.stop();
        }
    }

    private static String toTokenTypeHint(String token) throws Exception {
        Method method = TeamIdCache.class.getDeclaredMethod("toTokenTypeHint", String.class);
        method.setAccessible(true);
        return (String) method.invoke(null, token);
    }

    @Test
    public void tokenTypeHint() throws Exception {
        assertEquals("xoxb-", toTokenTypeHint("xoxb-111-222-secret"));
        assertEquals("xoxp-", toTokenTypeHint("xoxp-111-222-secret"));
        assertEquals("xapp-", toTokenTypeHint("xapp-1-A111-222-secret"));
        assertEquals("xoxe.xoxp-", toTokenTypeHint("xoxe.xoxp-1-secret"));
        assertEquals("xoxe-", toTokenTypeHint("xoxe-1-secret"));
        assertEquals("(unknown)", toTokenTypeHint(null));
        assertEquals("(unknown)", toTokenTypeHint("nodashsecret"));
        assertEquals("(unknown)", toTokenTypeHint("-secret"));
        assertEquals("(unknown)", toTokenTypeHint("longsecretvalue-111"));
        assertEquals("(unknown)", toTokenTypeHint("abcdefgh-secret"));
        assertEquals("(unknown)", toTokenTypeHint("xoxe.abcd-secret"));
    }
}
