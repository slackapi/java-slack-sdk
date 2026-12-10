package test_locally.api.util.http;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import com.slack.api.SlackConfig;
import com.slack.api.util.http.listener.HttpResponseListener;
import com.slack.api.util.http.listener.ResponsePrettyPrintingListener;
import okhttp3.Request;
import okhttp3.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.slf4j.LoggerFactory;

import java.util.stream.Collectors;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ResponsePrettyPrintingListenerTest {

    private final Logger logger = (Logger) LoggerFactory.getLogger(ResponsePrettyPrintingListener.class);
    private final ListAppender<ILoggingEvent> appender = new ListAppender<>();

    @Before
    public void setUp() {
        appender.start();
        logger.addAppender(appender);
    }

    @After
    public void tearDown() {
        logger.detachAppender(appender);
        appender.stop();
    }

    private String runListener(String responseBody) {
        return runListener(null, responseBody);
    }

    private String runListener(String methodName, String responseBody) {
        ResponsePrettyPrintingListener listener = new ResponsePrettyPrintingListener();
        SlackConfig config = new SlackConfig();
        config.setPrettyResponseLoggingEnabled(true);
        Response response = mock(Response.class);
        if (methodName != null) {
            when(response.request()).thenReturn(new Request.Builder().url("https://slack.com/api/" + methodName).build());
        }
        HttpResponseListener.State state = new HttpResponseListener.State(config, response, responseBody);
        listener.accept(state);
        return appender.list.stream().map(ILoggingEvent::getFormattedMessage).collect(Collectors.joining("\n"));
    }

    @Test
    public void test() {
        String output = runListener("{\"text\":\"Hello!\", \"numbers\":[1,2,3]}");
        assertTrue(output, output.contains("Hello!"));
    }

    @Test
    public void redactOAuthV2AccessTokens() {
        String responseBody = "{\"ok\":true,\"access_token\":\"xoxb-secret-bot\",\"token_type\":\"bot\"," +
                "\"refresh_token\":\"xoxe-1-secret-refresh\",\"team\":{\"id\":\"T123\"}," +
                "\"authed_user\":{\"id\":\"U123\",\"access_token\":\"xoxp-secret-user\",\"refresh_token\":\"xoxe-1-secret-user-refresh\"}}";
        String output = runListener(responseBody);
        assertFalse(output, output.contains("secret"));
        assertTrue(output, output.contains("[REDACTED]"));
        assertTrue(output, output.contains("T123"));
        assertTrue(output, output.contains("U123"));
        assertTrue(output, output.contains("\"token_type\": \"bot\""));
    }

    @Test
    public void redactOAuthV2BeginShortTokenRotationNewToken() {
        String output = runListener("{\"ok\":true,\"new_token\":\"xoxp-1-2-3-secret-new\"}");
        assertFalse(output, output.contains("secret"));
        assertTrue(output, output.contains("\"new_token\": \"[REDACTED]\""));
    }

    @Test
    public void redactAppsManifestCreateCredentials() {
        String responseBody = "{\"ok\":true,\"app_id\":\"A123\",\"credentials\":{\"client_id\":\"111.222\"," +
                "\"client_secret\":\"secret-client\",\"verification_token\":\"secret-verification\"," +
                "\"signing_secret\":\"secret-signing\"},\"oauth_authorize_url\":\"https://slack.com/oauth/v2/authorize\"}";
        String output = runListener(responseBody);
        assertFalse(output, output.contains("secret-"));
        assertTrue(output, output.contains("111.222"));
        assertTrue(output, output.contains("A123"));
    }

    @Test
    public void redactSecretsInsideArrays() {
        String responseBody = "{\"ok\":true,\"items\":[{\"token\":\"xoxb-secret-1\"},{\"nested\":[{\"access_token\":\"xoxp-secret-2\"}]}]}";
        String output = runListener(responseBody);
        assertFalse(output, output.contains("secret"));
    }

    @Test
    public void redactIncomingWebhookUrlOnly() {
        String responseBody = "{\"ok\":true,\"url\":\"https://example.com/top-level\"," +
                "\"team\":{\"id\":\"T123\",\"url\":\"https://team.example.com/\"}," +
                "\"incoming_webhook\":{\"channel\":\"#general\",\"channel_id\":\"C123\"," +
                "\"configuration_url\":\"https://example.slack.com/services/B123\"," +
                "\"url\":\"https://hooks.slack.com/services/T123/B123/secret-webhook\"}}";
        String output = runListener(responseBody);
        assertFalse(output, output.contains("secret-webhook"));
        assertTrue(output, output.contains("\"url\": \"[REDACTED]\""));
        assertTrue(output, output.contains("https://example.com/top-level"));
        assertTrue(output, output.contains("https://team.example.com/"));
        assertTrue(output, output.contains("https://example.slack.com/services/B123"));
        assertTrue(output, output.contains("C123"));
    }

    @Test
    public void redactAppsConnectionsOpenUrl() {
        String responseBody = "{\"ok\":true,\"url\":\"wss://wss-primary.slack.com/link/?ticket=secret-ticket&app_id=A123\"}";
        String output = runListener("apps.connections.open", responseBody);
        assertFalse(output, output.contains("secret-ticket"));
        assertTrue(output, output.contains("\"url\": \"[REDACTED]\""));
    }

    @Test
    public void keepAuthTestUrl() {
        String responseBody = "{\"ok\":true,\"url\":\"https://example.slack.com/\",\"team\":\"Example\",\"team_id\":\"T123\"}";
        String output = runListener("auth.test", responseBody);
        assertTrue(output, output.contains("https://example.slack.com/"));
        assertFalse(output, output.contains("[REDACTED]"));
    }

    @Test
    public void redactObjectAndArrayValuesUnderSecretKeys() {
        String responseBody = "{\"ok\":true,\"token\":{\"value\":\"secret-object\"}," +
                "\"access_token\":[\"secret-array\"],\"refresh_token\":null,\"team\":{\"id\":\"T123\"}}";
        String output = runListener(responseBody);
        assertFalse(output, output.contains("secret-"));
        assertTrue(output, output.contains("\"token\": \"[REDACTED]\""));
        assertTrue(output, output.contains("\"access_token\": \"[REDACTED]\""));
        assertTrue(output, output.contains("T123"));
    }
}
