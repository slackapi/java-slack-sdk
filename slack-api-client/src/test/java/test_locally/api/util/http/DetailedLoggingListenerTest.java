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
    public void redactsWebhookPathInRequestUrl() {
        Logger logger = (Logger) LoggerFactory.getLogger(DetailedLoggingListener.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        logger.setLevel(Level.DEBUG);
        try {
            DetailedLoggingListener listener = new DetailedLoggingListener();
            SlackConfig config = new SlackConfig();

            String[] urls = {
                    "https://hooks.slack.com/services/T123/B123/secret-webhook",
                    "https://hooks.slack-gov.com/services/T123/B123/secret-webhook",
                    "https://slack.com/api/auth.test"
            };
            for (String url : urls) {
                Response response = new Response.Builder()
                        .request(new Request.Builder().url(url).build())
                        .protocol(Protocol.HTTP_1_1)
                        .code(200)
                        .message("OK")
                        .build();
                listener.accept(new HttpResponseListener.State(config, response, "ok"));
            }

            String webhook = appender.list.get(0).getFormattedMessage();
            assertThat(webhook, containsString("GET https://hooks.slack.com/(redacted)\n"));
            assertThat(webhook, not(containsString("secret-webhook")));
            String govWebhook = appender.list.get(1).getFormattedMessage();
            assertThat(govWebhook, containsString("GET https://hooks.slack-gov.com/(redacted)\n"));
            assertThat(govWebhook, not(containsString("secret-webhook")));
            assertThat(appender.list.get(2).getFormattedMessage(),
                    containsString("GET https://slack.com/api/auth.test\n"));
        } finally {
            logger.detachAppender(appender);
            logger.setLevel(originalLevel);
        }
    }

    @Test
    public void redactsWebhookPathInLocationResponseHeader() {
        Logger logger = (Logger) LoggerFactory.getLogger(DetailedLoggingListener.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        logger.setLevel(Level.DEBUG);
        try {
            DetailedLoggingListener listener = new DetailedLoggingListener();
            SlackConfig config = new SlackConfig();

            Response webhookRedirect = new Response.Builder()
                    .request(new Request.Builder().url("http://hooks.slack.com/services/T123/B123/secret-webhook").build())
                    .protocol(Protocol.HTTP_1_1)
                    .code(301)
                    .message("Moved Permanently")
                    .addHeader("Location", "https://hooks.slack.com:443/services/T123/B123/secret-webhook")
                    .addHeader("Set-Cookie", "d=secret-cookie")
                    .build();
            listener.accept(new HttpResponseListener.State(config, webhookRedirect, ""));

            Response govRedirect = new Response.Builder()
                    .request(new Request.Builder().url("http://hooks.slack-gov.com/services/T123/B123/secret-webhook").build())
                    .protocol(Protocol.HTTP_1_1)
                    .code(301)
                    .message("Moved Permanently")
                    .addHeader("Location", "https://hooks.slack-gov.com:443/services/T123/B123/secret-webhook")
                    .build();
            listener.accept(new HttpResponseListener.State(config, govRedirect, ""));

            Response apiRedirect = new Response.Builder()
                    .request(new Request.Builder().url("https://slack.com/api/auth.test").build())
                    .protocol(Protocol.HTTP_1_1)
                    .code(301)
                    .message("Moved Permanently")
                    .addHeader("Location", "https://slack.com/api/auth.test?v=2")
                    .build();
            listener.accept(new HttpResponseListener.State(config, apiRedirect, ""));

            SlackConfig maintainerConfig = new SlackConfig();
            maintainerConfig.setLibraryMaintainerMode(true);
            listener.accept(new HttpResponseListener.State(maintainerConfig, webhookRedirect, ""));

            String webhook = appender.list.get(0).getFormattedMessage();
            assertThat(webhook, containsString("GET http://hooks.slack.com/(redacted)\n"));
            assertThat(webhook, containsString("Location: https://hooks.slack.com/(redacted)\n"));
            assertThat(webhook, containsString("Set-Cookie: ██\n"));
            assertThat(webhook, not(containsString("secret-webhook")));
            assertThat(webhook, not(containsString("secret-cookie")));

            String govWebhook = appender.list.get(1).getFormattedMessage();
            assertThat(govWebhook, containsString("Location: https://hooks.slack-gov.com/(redacted)\n"));
            assertThat(govWebhook, not(containsString("secret-webhook")));

            assertThat(appender.list.get(2).getFormattedMessage(),
                    containsString("Location: https://slack.com/api/auth.test?v=2\n"));

            assertThat(appender.list.get(3).getFormattedMessage(),
                    containsString("Location: https://hooks.slack.com:443/services/T123/B123/secret-webhook\n"));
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
}
