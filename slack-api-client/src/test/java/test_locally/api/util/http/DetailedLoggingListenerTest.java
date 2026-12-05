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
            assertThat(logged, not(containsString("super-secret-client-secret")));
            assertThat(logged, not(containsString("xoxb-super-secret-token")));
            assertThat(logged, not(containsString("xoxe-1-super-secret-refresh")));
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
}
