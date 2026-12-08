package test_locally;

import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.bolt.App;
import com.slack.api.bolt.AppConfig;
import com.slack.api.bolt.response.Response;
import com.slack.api.bolt.socket_mode.SocketModeApp;
import com.slack.api.model.event.AppMentionEvent;
import com.slack.api.socket_mode.SocketModeClient;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import util.socket_mode.MockWebApiServer;
import util.socket_mode.MockWebSocketServer;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.*;

public class SocketModeAppTest {

    static final String VALID_BOT_TOKEN = "xoxb-valid-123123123123123123123123123123123123";
    static final String VALID_APP_TOKEN = "xapp-valid-123123123123123123123123123123123123";
    static final long HANDLER_TIMEOUT_SECONDS = 30L;

    MockWebSocketServer wsServer = new MockWebSocketServer();
    MockWebApiServer webApiServer = new MockWebApiServer();
    SlackConfig config = new SlackConfig();
    Slack slack = Slack.getInstance(config);

    @Before
    public void setup() throws Exception {
        webApiServer.start();
        wsServer.start();
        config.setMethodsEndpointUrlPrefix(webApiServer.getMethodsEndpointPrefix());
    }

    @After
    public void tearDown() throws Exception {
        webApiServer.stop();
        wsServer.stop();
    }

    // -------------------------------------------------
    // Default implementation
    // -------------------------------------------------

    @Test
    public void payloadHandling() throws Exception {
        App app = new App(AppConfig.builder()
                .slack(slack)
                .singleTeamBotToken(VALID_BOT_TOKEN)
                .build());
        CountDownLatch commandCalled = new CountDownLatch(1);
        CountDownLatch actionCalled = new CountDownLatch(1);
        CountDownLatch eventCalled = new CountDownLatch(1);
        app.command("/hi-socket-mode", (req, ctx) -> {
            commandCalled.countDown();
            return ctx.ack("Hello!");
        });
        app.blockAction("a", (req, ctx) -> {
            actionCalled.countDown();
            return Response.builder().body("Thanks").build();
        });
        app.event(AppMentionEvent.class, (req, ctx) -> {
            if (ctx.getRetryNum() == 2 && ctx.getRetryReason().equals("timeout")) {
                eventCalled.countDown();
            }
            return ctx.ack();
        });
        SocketModeApp socketModeApp = new SocketModeApp(VALID_APP_TOKEN, app);
        socketModeApp.startAsync();
        try {
            assertTrue(commandCalled.await(HANDLER_TIMEOUT_SECONDS, TimeUnit.SECONDS));
            assertTrue(actionCalled.await(HANDLER_TIMEOUT_SECONDS, TimeUnit.SECONDS));
            assertTrue(eventCalled.await(HANDLER_TIMEOUT_SECONDS, TimeUnit.SECONDS));
        } finally {
            socketModeApp.stop();
        }
    }

    @Test
    public void issue_937_it_should_not_be_connected_before_start_method_call() throws Exception {
        App app = new App(AppConfig.builder()
                .slack(slack)
                .singleTeamBotToken(VALID_BOT_TOKEN)
                .build());
        SocketModeApp socketModeApp = new SocketModeApp(VALID_APP_TOKEN, app);
        try {
            assertTrue(socketModeApp.isClientStopped());
            assertNull(socketModeApp.getClient());

            // Check again to make sure if the auto-connection does not work in this scenario
            Thread.sleep(3_000L);
            assertTrue(socketModeApp.isClientStopped());
            assertNull(socketModeApp.getClient());
        } finally {
            socketModeApp.close();
        }
    }

    // -------------------------------------------------
    // JavaWebSocket implementation
    // -------------------------------------------------

    @Test
    public void payloadHandling_JavaWebSocket() throws Exception {
        App app = new App(AppConfig.builder()
                .slack(slack)
                .singleTeamBotToken(VALID_BOT_TOKEN)
                .build());
        CountDownLatch commandCalled = new CountDownLatch(1);
        CountDownLatch actionCalled = new CountDownLatch(1);
        app.command("/hi-socket-mode", (req, ctx) -> {
            commandCalled.countDown();
            return ctx.ack("Hello!");
        });
        app.blockAction("a", (req, ctx) -> {
            actionCalled.countDown();
            return Response.builder().body("Thanks").build();
        });
        SocketModeApp socketModeApp = new SocketModeApp(
                VALID_APP_TOKEN,
                SocketModeClient.Backend.JavaWebSocket,
                app
        );
        socketModeApp.startAsync();
        try {
            assertTrue(commandCalled.await(HANDLER_TIMEOUT_SECONDS, TimeUnit.SECONDS));
            assertTrue(actionCalled.await(HANDLER_TIMEOUT_SECONDS, TimeUnit.SECONDS));
        } finally {
            socketModeApp.stop();
        }
    }

}
