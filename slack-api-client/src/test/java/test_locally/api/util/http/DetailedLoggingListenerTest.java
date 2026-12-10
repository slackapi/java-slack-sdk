package test_locally.api.util.http;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import com.slack.api.SlackConfig;
import com.slack.api.util.http.listener.DetailedLoggingListener;
import com.slack.api.util.http.listener.HttpResponseListener;
import okhttp3.FormBody;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import org.junit.Test;
import org.slf4j.LoggerFactory;

import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.MatcherAssert.assertThat;

public class DetailedLoggingListenerTest {

    @Test
    public void redactsOAuthSecretsInRequestBody() {
        Logger logger = (Logger) LoggerFactory.getLogger(DetailedLoggingListener.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        logger.setLevel(Level.DEBUG);
        try {
            DetailedLoggingListener listener = new DetailedLoggingListener();
            SlackConfig config = new SlackConfig();

            FormBody formBody = new FormBody.Builder()
                    .add("client_id", "12345.67890")
                    .add("client_secret", "super-secret-client-secret")
                    .add("token", "xoxb-super-secret-token")
                    .add("refresh_token", "xoxe-1-super-secret-refresh")
                    .add("code", "super-secret-oauth-code")
                    .add("code_verifier", "super-secret-pkce-verifier")
                    .add("assertion", "eyJhbGciOiJSUzI1NiJ9.super-secret-jwt")
                    .build();
            Request request = new Request.Builder()
                    .url("https://slack.com/api/oauth.v2.exchange")
                    .post(formBody)
                    .build();
            Response response = new Response.Builder()
                    .request(request)
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .build();

            HttpResponseListener.State state = new HttpResponseListener.State(config, response, "{\"ok\":true}");
            listener.accept(state);

            String logged = appender.list.get(0).getFormattedMessage();
            assertThat(logged, containsString("client_id=12345.67890"));
            assertThat(logged, containsString("client_secret=(redacted)"));
            assertThat(logged, containsString("token=(redacted)"));
            assertThat(logged, containsString("refresh_token=(redacted)"));
            assertThat(logged, containsString("code=(redacted)"));
            assertThat(logged, containsString("code_verifier=(redacted)"));
            assertThat(logged, containsString("assertion=(redacted)"));
            assertThat(logged, not(containsString("super-secret-client-secret")));
            assertThat(logged, not(containsString("xoxb-super-secret-token")));
            assertThat(logged, not(containsString("xoxe-1-super-secret-refresh")));
            assertThat(logged, not(containsString("super-secret-oauth-code")));
            assertThat(logged, not(containsString("super-secret-pkce-verifier")));
            assertThat(logged, not(containsString("eyJhbGciOiJSUzI1NiJ9.super-secret-jwt")));
        } finally {
            logger.detachAppender(appender);
            logger.setLevel(originalLevel);
        }
    }

    @Test
    public void redactsTokenAtStartOfRequestBody() {
        Logger logger = (Logger) LoggerFactory.getLogger(DetailedLoggingListener.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        logger.setLevel(Level.DEBUG);
        try {
            DetailedLoggingListener listener = new DetailedLoggingListener();
            SlackConfig config = new SlackConfig();

            FormBody formBody = new FormBody.Builder()
                    .add("token", "xoxp-leading-secret-token")
                    .add("channel", "C12345")
                    .build();
            Request request = new Request.Builder()
                    .url("https://slack.com/api/oauth.v2.exchange")
                    .post(formBody)
                    .build();
            Response response = new Response.Builder()
                    .request(request)
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .build();

            HttpResponseListener.State state = new HttpResponseListener.State(config, response, "{\"ok\":true}");
            listener.accept(state);

            String logged = appender.list.get(0).getFormattedMessage();
            assertThat(logged, containsString("token=(redacted)"));
            assertThat(logged, containsString("channel=C12345"));
            assertThat(logged, not(containsString("xoxp-leading-secret-token")));
        } finally {
            logger.detachAppender(appender);
            logger.setLevel(originalLevel);
        }
    }

    @Test
    public void doesNotRedactInLibraryMaintainerMode() {
        Logger logger = (Logger) LoggerFactory.getLogger(DetailedLoggingListener.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        logger.setLevel(Level.DEBUG);
        try {
            DetailedLoggingListener listener = new DetailedLoggingListener();
            SlackConfig config = new SlackConfig();
            config.setLibraryMaintainerMode(true);

            FormBody formBody = new FormBody.Builder()
                    .add("client_secret", "maintainer-secret")
                    .add("token", "xoxb-maintainer-token")
                    .build();
            Request request = new Request.Builder()
                    .url("https://slack.com/api/oauth.v2.exchange")
                    .post(formBody)
                    .build();
            Response response = new Response.Builder()
                    .request(request)
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .build();

            HttpResponseListener.State state = new HttpResponseListener.State(config, response, "{\"ok\":true}");
            listener.accept(state);

            String logged = appender.list.get(0).getFormattedMessage();
            assertThat(logged, containsString("client_secret=maintainer-secret"));
            assertThat(logged, containsString("token=xoxb-maintainer-token"));
        } finally {
            logger.detachAppender(appender);
            logger.setLevel(originalLevel);
        }
    }

    @Test
    public void redactsRepeatedSecretKeysInRequestBody() {
        Logger logger = (Logger) LoggerFactory.getLogger(DetailedLoggingListener.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        logger.setLevel(Level.DEBUG);
        try {
            DetailedLoggingListener listener = new DetailedLoggingListener();
            SlackConfig config = new SlackConfig();

            FormBody formBody = new FormBody.Builder()
                    .add("token", "xoxb-first-secret-token")
                    .add("token", "xoxb-second-secret-token")
                    .add("client_secret", "first-client-secret")
                    .add("client_secret", "second-client-secret")
                    .build();
            Request request = new Request.Builder()
                    .url("https://slack.com/api/oauth.v2.exchange")
                    .post(formBody)
                    .build();
            Response response = new Response.Builder()
                    .request(request)
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .build();

            HttpResponseListener.State state = new HttpResponseListener.State(config, response, "{\"ok\":true}");
            listener.accept(state);

            String logged = appender.list.get(0).getFormattedMessage();
            assertThat(logged, containsString("token=(redacted)&token=(redacted)"));
            assertThat(logged, containsString("client_secret=(redacted)&client_secret=(redacted)"));
            assertThat(logged, not(containsString("xoxb-first-secret-token")));
            assertThat(logged, not(containsString("xoxb-second-secret-token")));
            assertThat(logged, not(containsString("first-client-secret")));
            assertThat(logged, not(containsString("second-client-secret")));
        } finally {
            logger.detachAppender(appender);
            logger.setLevel(originalLevel);
        }
    }

    @Test
    public void redactsMultipleTokensInOAuthV2AccessResponseBody() {
        Logger logger = (Logger) LoggerFactory.getLogger(DetailedLoggingListener.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        logger.setLevel(Level.DEBUG);
        try {
            DetailedLoggingListener listener = new DetailedLoggingListener();
            SlackConfig config = new SlackConfig();

            FormBody formBody = new FormBody.Builder()
                    .add("client_id", "12345.67890")
                    .add("code", "super-secret-oauth-code")
                    .build();
            Request request = new Request.Builder()
                    .url("https://slack.com/api/oauth.v2.access")
                    .post(formBody)
                    .build();
            Response response = new Response.Builder()
                    .request(request)
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .build();

            String responseBody = "{\"ok\":true,\"access_token\":\"xoxb-bot-secret-token\","
                    + "\"refresh_token\":\"xoxe-1-bot-refresh-token\","
                    + "\"authed_user\":{\"id\":\"U12345\","
                    + "\"access_token\":\"xoxp-user-secret-token\","
                    + "\"refresh_token\":\"xoxe-1-user-refresh-token\"}}";
            HttpResponseListener.State state = new HttpResponseListener.State(config, response, responseBody);
            listener.accept(state);

            String logged = appender.list.get(0).getFormattedMessage();
            assertThat(logged, not(containsString("xoxb-bot-secret-token")));
            assertThat(logged, not(containsString("xoxe-1-bot-refresh-token")));
            assertThat(logged, not(containsString("xoxp-user-secret-token")));
            assertThat(logged, not(containsString("xoxe-1-user-refresh-token")));
            assertThat(logged, containsString("\"access_token\":\"(redacted)\""));
            assertThat(logged, containsString("\"refresh_token\":\"(redacted)\""));
            assertThat(logged, containsString("\"id\":\"U12345\""));
        } finally {
            logger.detachAppender(appender);
            logger.setLevel(originalLevel);
        }
    }

    @Test
    public void redactsSecretFieldsInResponseBody() {
        String logged = logResponse("https://slack.com/api/apps.manifest.create",
                "{\"ok\":true,\"token\":\"xoxe.xoxp-1\",\"id_token\":\"secret-id-token\","
                        + "\"bot\":{\"bot_access_token\":\"xoxb-secret-bot\"},"
                        + "\"credentials\":{\"client_id\":\"111.222\",\"client_secret\":\"secret-client\","
                        + "\"signing_secret\":\"secret-signing\",\"verification_token\":\"secret-verification\"},"
                        + "\"incoming_webhook\":{\"channel\":\"#general\","
                        + "\"configuration_url\":\"https://example.slack.com/services/B1\","
                        + "\"url\":\"https://hooks.slack.com/services/T1/B1/secret-webhook\"}}");

        assertThat(logged, not(containsString("xoxe.xoxp-1")));
        assertThat(logged, not(containsString("secret-id-token")));
        assertThat(logged, not(containsString("xoxb-secret-bot")));
        assertThat(logged, not(containsString("secret-client")));
        assertThat(logged, not(containsString("secret-signing")));
        assertThat(logged, not(containsString("secret-verification")));
        assertThat(logged, not(containsString("secret-webhook")));
        assertThat(logged, containsString("\"token\":\"(redacted)\""));
        assertThat(logged, containsString("\"client_id\":\"111.222\""));
        assertThat(logged, containsString("\"configuration_url\":\"https://example.slack.com/services/B1\""));
        assertThat(logged, containsString("\"url\":\"(redacted)\""));
    }

    @Test
    public void redactsSocketModeUrlOnlyForAppsConnectionsOpen() {
        String body = "{\"ok\":true,\"url\":\"wss://wss-primary.slack.com/link/?ticket=secret-ticket\"}";

        String logged = logResponse("https://slack.com/api/apps.connections.open", body);
        assertThat(logged, not(containsString("secret-ticket")));
        assertThat(logged, containsString("\"url\":\"(redacted)\""));

        assertThat(logResponse("https://slack.com/api/auth.test", body), containsString("secret-ticket"));
    }

    @Test
    public void redactsNewTokenInBeginShortTokenRotationResponseBody() {
        Logger logger = (Logger) LoggerFactory.getLogger(DetailedLoggingListener.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        logger.setLevel(Level.DEBUG);
        try {
            DetailedLoggingListener listener = new DetailedLoggingListener();
            SlackConfig config = new SlackConfig();

            FormBody formBody = new FormBody.Builder()
                    .add("client_id", "12345.67890")
                    .add("client_secret", "super-secret-client-secret")
                    .build();
            Request request = new Request.Builder()
                    .url("https://slack.com/api/oauth.v2.beginShortTokenRotation")
                    .post(formBody)
                    .build();
            Response response = new Response.Builder()
                    .request(request)
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .build();

            String responseBody = "{\"ok\":true,\"new_token\":\"xoxp-1-2-3-new-secret-token\"}";
            HttpResponseListener.State state = new HttpResponseListener.State(config, response, responseBody);
            listener.accept(state);

            String logged = appender.list.get(0).getFormattedMessage();
            assertThat(logged, not(containsString("xoxp-1-2-3-new-secret-token")));
            assertThat(logged, containsString("\"new_token\":\"(redacted)\""));
        } finally {
            logger.detachAppender(appender);
            logger.setLevel(originalLevel);
        }
    }

    @Test
    public void redactsNewTokenAndTokenInCompleteShortTokenRotation() {
        Logger logger = (Logger) LoggerFactory.getLogger(DetailedLoggingListener.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        logger.setLevel(Level.DEBUG);
        try {
            DetailedLoggingListener listener = new DetailedLoggingListener();
            SlackConfig config = new SlackConfig();

            FormBody formBody = new FormBody.Builder()
                    .add("client_id", "12345.67890")
                    .add("client_secret", "super-secret-client-secret")
                    .add("new_token", "xoxp-1-2-3-new-secret-request-token")
                    .build();
            Request request = new Request.Builder()
                    .url("https://slack.com/api/oauth.v2.completeShortTokenRotation")
                    .post(formBody)
                    .build();
            Response response = new Response.Builder()
                    .request(request)
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .build();

            String responseBody = "{\"ok\":true,\"token\":\"xoxp-1-2-3-new-secret-response-token\"}";
            HttpResponseListener.State state = new HttpResponseListener.State(config, response, responseBody);
            listener.accept(state);

            String logged = appender.list.get(0).getFormattedMessage();
            assertThat(logged, containsString("new_token=(redacted)"));
            assertThat(logged, containsString("\"token\":\"(redacted)\""));
            assertThat(logged, not(containsString("xoxp-1-2-3-new-secret-request-token")));
            assertThat(logged, not(containsString("xoxp-1-2-3-new-secret-response-token")));
        } finally {
            logger.detachAppender(appender);
            logger.setLevel(originalLevel);
        }
    }

    private static String logResponse(String url, String responseBody) {
        Logger logger = (Logger) LoggerFactory.getLogger(DetailedLoggingListener.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        logger.setLevel(Level.DEBUG);
        try {
            Response response = new Response.Builder()
                    .request(new Request.Builder().url(url).build())
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .build();
            new DetailedLoggingListener().accept(
                    new HttpResponseListener.State(new SlackConfig(), response, responseBody));
            return appender.list.get(0).getFormattedMessage();
        } finally {
            logger.detachAppender(appender);
            logger.setLevel(originalLevel);
        }
    }
}
