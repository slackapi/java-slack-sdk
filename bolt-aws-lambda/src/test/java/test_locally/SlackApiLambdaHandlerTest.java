package test_locally;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import com.amazonaws.services.lambda.runtime.Context;
import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.app_backend.SlackSignature;
import com.slack.api.bolt.App;
import com.slack.api.bolt.AppConfig;
import com.slack.api.bolt.aws_lambda.SlackApiLambdaHandler;
import com.slack.api.bolt.aws_lambda.request.ApiGatewayRequest;
import com.slack.api.bolt.aws_lambda.request.RequestContext;
import com.slack.api.bolt.aws_lambda.response.ApiGatewayResponse;
import com.slack.api.bolt.response.Response;
import org.junit.Test;
import org.slf4j.LoggerFactory;
import util.AuthTestMockServer;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;
import static util.ObjectInitializer.initProperties;

public class SlackApiLambdaHandlerTest {

    String signingSecret = "secret";

    @Test
    public void invalidRequest() throws Exception {
        AuthTestMockServer slackApiServer = new AuthTestMockServer();
        slackApiServer.start();
        try {
            SlackConfig slackConfig = new SlackConfig();
            slackConfig.setMethodsEndpointUrlPrefix(slackApiServer.getMethodsEndpointPrefix());
            Slack slack = Slack.getInstance(slackConfig);
            App app = new App(AppConfig.builder().slack(slack)
                    .singleTeamBotToken(AuthTestMockServer.ValidToken)
                    .signingSecret(signingSecret)
                    .build()
            );
            SlackApiLambdaHandler handler = new SlackApiLambdaHandler(app) {
                @Override
                protected boolean isWarmupRequest(ApiGatewayRequest awsReq) {
                    return false;
                }
            };
            ApiGatewayRequest req = new ApiGatewayRequest();
            initProperties(req);
            req.setRequestContext(initProperties(new RequestContext()));
            req.setBody("payload={}");

            Context context = mock(Context.class);
            ApiGatewayResponse response = handler.handleRequest(req, context);
            assertEquals(400, response.getStatusCode());

        } finally {
            slackApiServer.stop();
        }
    }

    String blockActionsPayload = "{\n" +
            "  \"type\": \"block_actions\",\n" +
            "  \"team\": {\n" +
            "    \"id\": \"\"\n" +
            "  },\n" +
            "  \"user\": {\n" +
            "    \"id\": \"\"\n" +
            "  },\n" +
            "  \"api_app_id\": \"\",\n" +
            "  \"token\": \"\",\n" +
            "  \"container\": {\n" +
            "  },\n" +
            "  \"trigger_id\": \"\",\n" +
            "  \"channel\": {\n" +
            "    \"id\": \"\"\n" +
            "  },\n" +
            "  \"message\": {\n" +
            "    \"type\": \"\",\n" +
            "    \"subtype\": \"\",\n" +
            "    \"team\": \"\",\n" +
            "    \"channel\": \"\",\n" +
            "    \"user\": \"\",\n" +
            "    \"username\": \"\",\n" +
            "    \"text\": \"\",\n" +
            "    \"blocks\": []\n" +
            "  }," +
            "  \"actions\":[{\n" +
            "    \"type\":\"button\",\n" +
            "    \"block_id\":\"two-block\",\n" +
            "    \"action_id\":\"take-action\",\n" +
            "    \"text\":{\n" +
            "      \"type\":\"plain_text\",\n" +
            "      \"text\":\"Let's Go!\",\n" +
            "      \"emoji\":true\n" +
            "    },\n" +
            "    \"action_ts\":\"1571318425.267782\"\n" +
            "  }]\n" +
            "}";

    @Test
    public void warmup() throws Exception {
        AuthTestMockServer slackApiServer = new AuthTestMockServer();
        slackApiServer.start();
        try {
            SlackConfig slackConfig = new SlackConfig();
            slackConfig.setMethodsEndpointUrlPrefix(slackApiServer.getMethodsEndpointPrefix());
            Slack slack = Slack.getInstance(slackConfig);
            App app = new App(AppConfig.builder().slack(slack)
                    .singleTeamBotToken(AuthTestMockServer.ValidToken)
                    .signingSecret(signingSecret)
                    .build()
            );
            SlackApiLambdaHandler handler = new SlackApiLambdaHandler(app) {
                @Override
                protected boolean isWarmupRequest(ApiGatewayRequest awsReq) {
                    return awsReq.getBody().equals("warmup");
                }
            };
            ApiGatewayRequest req = new ApiGatewayRequest();
            initProperties(req);
            req.setRequestContext(initProperties(new RequestContext()));
            req.setBody("warmup");
            Context context = mock(Context.class);
            ApiGatewayResponse response = handler.handleRequest(req, context);
            assertNull(response);

        } finally {
            slackApiServer.stop();
        }
    }

    @Test
    public void signature_error() throws Exception {
        AuthTestMockServer slackApiServer = new AuthTestMockServer();
        slackApiServer.start();
        try {
            SlackConfig slackConfig = new SlackConfig();
            slackConfig.setMethodsEndpointUrlPrefix(slackApiServer.getMethodsEndpointPrefix());
            Slack slack = Slack.getInstance(slackConfig);
            App app = new App(AppConfig.builder().slack(slack)
                    .singleTeamBotToken(AuthTestMockServer.ValidToken)
                    .signingSecret(signingSecret)
                    .build()
            );
            SlackApiLambdaHandler handler = new SlackApiLambdaHandler(app) {
                @Override
                protected boolean isWarmupRequest(ApiGatewayRequest awsReq) {
                    return false;
                }
            };
            ApiGatewayRequest req = new ApiGatewayRequest();
            initProperties(req);
            req.setRequestContext(initProperties(new RequestContext()));
            req.setBody("payload=" + URLEncoder.encode(blockActionsPayload, "UTF-8"));
            Context context = mock(Context.class);
            ApiGatewayResponse response = handler.handleRequest(req, context);
            assertEquals(401, response.getStatusCode());

        } finally {
            slackApiServer.stop();
        }
    }

    @Test
    public void valid_but_unhandled() throws Exception {
        AuthTestMockServer slackApiServer = new AuthTestMockServer();
        slackApiServer.start();

        try {
            SlackConfig slackConfig = new SlackConfig();
            slackConfig.setMethodsEndpointUrlPrefix(slackApiServer.getMethodsEndpointPrefix());
            Slack slack = Slack.getInstance(slackConfig);
            App app = new App(AppConfig.builder().slack(slack)
                    .singleTeamBotToken(AuthTestMockServer.ValidToken)
                    .signingSecret(signingSecret)
                    .build()
            );

            // NOTE: no handlers in the App

            ApiGatewayRequest req = new ApiGatewayRequest();
            initProperties(req);
            Map<String, String> headers = new HashMap<>();
            String timestamp = String.valueOf((System.currentTimeMillis() / 1000));
            String requestBody = "payload=" + URLEncoder.encode(blockActionsPayload, "UTF-8");
            SlackSignature.Generator signatureGenerator = new SlackSignature.Generator(signingSecret);
            headers.put(SlackSignature.HeaderNames.X_SLACK_REQUEST_TIMESTAMP, timestamp);
            headers.put(SlackSignature.HeaderNames.X_SLACK_SIGNATURE, signatureGenerator.generate(timestamp, requestBody));
            req.setHeaders(headers);
            req.setRequestContext(initProperties(new RequestContext()));
            req.setBody(requestBody);

            Context context = mock(Context.class);

            SlackApiLambdaHandler handler = new SlackApiLambdaHandler(app) {
                @Override
                protected boolean isWarmupRequest(ApiGatewayRequest awsReq) {
                    return false;
                }
            };
            ApiGatewayResponse response = handler.handleRequest(req, context);

            assertEquals(404, response.getStatusCode());

        } finally {
            slackApiServer.stop();
        }
    }

    @Test
    public void valid_and_handled() throws Exception {
        AuthTestMockServer slackApiServer = new AuthTestMockServer();
        slackApiServer.start();

        try {
            String signingSecret = "secret";
            SlackConfig slackConfig = new SlackConfig();
            slackConfig.setMethodsEndpointUrlPrefix(slackApiServer.getMethodsEndpointPrefix());
            Slack slack = Slack.getInstance(slackConfig);
            App app = new App(AppConfig.builder().slack(slack)
                    .singleTeamBotToken(AuthTestMockServer.ValidToken)
                    .signingSecret(signingSecret)
                    .build()
            );

            AtomicBoolean called = new AtomicBoolean(false);
            app.blockAction("take-action", (req, ctx) -> {
                called.set(true);
                // return ctx.ack();
                Map<String, List<String>> headers = new HashMap<>();
                headers.put("additional-header", Arrays.asList("foo"));
                return Response.builder().statusCode(200).headers(headers).build();
            });

            ApiGatewayRequest req = new ApiGatewayRequest();
            initProperties(req);
            Map<String, String> headers = new HashMap<>();
            String timestamp = String.valueOf((System.currentTimeMillis() / 1000));
            String requestBody = "payload=" + URLEncoder.encode(blockActionsPayload, "UTF-8");
            SlackSignature.Generator signatureGenerator = new SlackSignature.Generator(signingSecret);
            headers.put(SlackSignature.HeaderNames.X_SLACK_REQUEST_TIMESTAMP, timestamp);
            headers.put(SlackSignature.HeaderNames.X_SLACK_SIGNATURE, signatureGenerator.generate(timestamp, requestBody));
            req.setHeaders(headers);
            req.setRequestContext(initProperties(new RequestContext()));
            req.setBody(requestBody);

            Context context = mock(Context.class);

            SlackApiLambdaHandler handler = new SlackApiLambdaHandler(app) {
                @Override
                protected boolean isWarmupRequest(ApiGatewayRequest awsReq) {
                    return false;
                }
            };
            ApiGatewayResponse response = handler.handleRequest(req, context);

            assertEquals(200, response.getStatusCode());
            assertTrue(called.get());

        } finally {
            slackApiServer.stop();
        }
    }

    @Test
    public void exception() throws Exception {
        AuthTestMockServer slackApiServer = new AuthTestMockServer();
        slackApiServer.start();

        try {
            String signingSecret = "secret";
            SlackConfig slackConfig = new SlackConfig();
            slackConfig.setMethodsEndpointUrlPrefix(slackApiServer.getMethodsEndpointPrefix());
            Slack slack = Slack.getInstance(slackConfig);
            App app = new App(AppConfig.builder().slack(slack)
                    .singleTeamBotToken(AuthTestMockServer.ValidToken)
                    .signingSecret(signingSecret)
                    .build()
            );

            AtomicBoolean called = new AtomicBoolean(false);
            app.blockAction("take-action", (req, ctx) -> {
                called.set(true);
                throw new RuntimeException("Something wrong");
            });

            ApiGatewayRequest req = new ApiGatewayRequest();
            initProperties(req);
            Map<String, String> headers = new HashMap<>();
            String timestamp = String.valueOf((System.currentTimeMillis() / 1000));
            String requestBody = "payload=" + URLEncoder.encode(blockActionsPayload, "UTF-8");
            SlackSignature.Generator signatureGenerator = new SlackSignature.Generator(signingSecret);
            headers.put(SlackSignature.HeaderNames.X_SLACK_REQUEST_TIMESTAMP, timestamp);
            headers.put(SlackSignature.HeaderNames.X_SLACK_SIGNATURE, signatureGenerator.generate(timestamp, requestBody));
            req.setHeaders(headers);
            req.setRequestContext(initProperties(new RequestContext()));
            req.setBody(requestBody);

            Context context = mock(Context.class);

            SlackApiLambdaHandler handler = new SlackApiLambdaHandler(app) {
                @Override
                protected boolean isWarmupRequest(ApiGatewayRequest awsReq) {
                    return false;
                }
            };
            ApiGatewayResponse response = handler.handleRequest(req, context);

            assertEquals(500, response.getStatusCode());
            assertTrue(called.get());

        } finally {
            slackApiServer.stop();
        }
    }

    @Test
    public void error_logsDoNotIncludeRequestBody() throws Exception {
        AuthTestMockServer slackApiServer = new AuthTestMockServer();
        slackApiServer.start();
        Logger logger = (Logger) LoggerFactory.getLogger(SlackApiLambdaHandler.class);
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        try {
            SlackConfig slackConfig = new SlackConfig();
            slackConfig.setMethodsEndpointUrlPrefix(slackApiServer.getMethodsEndpointPrefix());
            Slack slack = Slack.getInstance(slackConfig);
            App app = new App(AppConfig.builder().slack(slack)
                    .singleTeamBotToken(AuthTestMockServer.ValidToken)
                    .signingSecret(signingSecret)
                    .build()
            );
            SlackApiLambdaHandler handler = new SlackApiLambdaHandler(app) {
                @Override
                protected boolean isWarmupRequest(ApiGatewayRequest awsReq) {
                    return false;
                }

                @Override
                protected ApiGatewayResponse toApiGatewayResponse(Response slackResp) {
                    throw new IllegalStateException("simulated failure");
                }
            };
            ApiGatewayRequest req = new ApiGatewayRequest();
            initProperties(req);
            req.setPath("/slack/events");
            req.setRequestContext(initProperties(new RequestContext()));
            req.setBody("token=super-secret-token&command=/weather&text=body-secret");
            Context context = mock(Context.class);
            ApiGatewayResponse response = handler.handleRequest(req, context);
            assertEquals(500, response.getStatusCode());

            String logs = appender.list.stream()
                    .filter(e -> e.getLevel() == ch.qos.logback.classic.Level.ERROR)
                    .map(ILoggingEvent::getFormattedMessage)
                    .reduce("", (a, b) -> a + "\n" + b);
            assertTrue(logs, logs.contains("Failed to respond to a request (request URI: /slack/events"));
            assertFalse(logs, logs.contains("super-secret-token"));
            assertFalse(logs, logs.contains("body-secret"));
        } finally {
            logger.detachAppender(appender);
            appender.stop();
            slackApiServer.stop();
        }
    }

    @Test
    public void warmupAndDebug_logsDoNotIncludeRequestBodyOrHeaders() throws Exception {
        AuthTestMockServer slackApiServer = new AuthTestMockServer();
        slackApiServer.start();
        Logger logger = (Logger) LoggerFactory.getLogger(SlackApiLambdaHandler.class);
        ch.qos.logback.classic.Level originalLevel = logger.getLevel();
        logger.setLevel(ch.qos.logback.classic.Level.DEBUG);
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        try {
            SlackConfig slackConfig = new SlackConfig();
            slackConfig.setMethodsEndpointUrlPrefix(slackApiServer.getMethodsEndpointPrefix());
            Slack slack = Slack.getInstance(slackConfig);
            App app = new App(AppConfig.builder().slack(slack)
                    .singleTeamBotToken(AuthTestMockServer.ValidToken)
                    .signingSecret(signingSecret)
                    .build()
            );
            SlackApiLambdaHandler handler = new SlackApiLambdaHandler(app) {
                @Override
                protected boolean isWarmupRequest(ApiGatewayRequest awsReq) {
                    return awsReq.getBody().startsWith("warmup");
                }
            };
            Map<String, String> headers = new HashMap<>();
            headers.put("Authorization", "Bearer proxy-secret");

            ApiGatewayRequest warmupReq = new ApiGatewayRequest();
            initProperties(warmupReq);
            warmupReq.setPath("/warmup");
            warmupReq.setHeaders(headers);
            warmupReq.setRequestContext(initProperties(new RequestContext()));
            warmupReq.setBody("warmup&secret=warmup-secret");
            assertNull(handler.handleRequest(warmupReq, mock(Context.class)));

            ApiGatewayRequest req = new ApiGatewayRequest();
            initProperties(req);
            req.setPath("/slack/events");
            req.setHeaders(headers);
            req.setRequestContext(initProperties(new RequestContext()));
            req.setBody("token=super-secret-token&foo=bar");
            handler.handleRequest(req, mock(Context.class));

            String logs = appender.list.stream()
                    .map(ILoggingEvent::getFormattedMessage)
                    .reduce("", (a, b) -> a + "\n" + b);
            assertTrue(logs, logs.contains("Successfully responded to a warmup request (request URI: /warmup)"));
            assertTrue(logs, logs.contains("AWS API Gateway Request (request URI: /slack/events)"));
            assertFalse(logs, logs.contains("warmup-secret"));
            assertFalse(logs, logs.contains("super-secret-token"));
            assertFalse(logs, logs.contains("foo=bar"));
            assertFalse(logs, logs.contains("proxy-secret"));
        } finally {
            logger.detachAppender(appender);
            appender.stop();
            logger.setLevel(originalLevel);
            slackApiServer.stop();
        }
    }
}
