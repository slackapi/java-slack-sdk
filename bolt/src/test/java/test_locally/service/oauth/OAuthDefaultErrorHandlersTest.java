package test_locally.service.oauth;

import com.slack.api.app_backend.oauth.payload.VerificationCodePayload;
import com.slack.api.bolt.AppConfig;
import com.slack.api.bolt.request.RequestHeaders;
import com.slack.api.bolt.request.builtin.OAuthCallbackRequest;
import com.slack.api.bolt.response.Response;
import com.slack.api.bolt.service.builtin.oauth.default_impl.OAuthDefaultErrorHandler;
import com.slack.api.bolt.service.builtin.oauth.default_impl.OAuthDefaultStateErrorHandler;
import org.junit.Test;
import util.LogCaptor;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class OAuthDefaultErrorHandlersTest {

    private static OAuthCallbackRequest buildRequest(String error) {
        Map<String, List<String>> query = new HashMap<>();
        query.put("code", Arrays.asList("secret-oauth-code"));
        query.put("state", Arrays.asList("secret-oauth-state"));
        if (error != null) {
            query.put("error", Arrays.asList(error));
        }
        return new OAuthCallbackRequest(query, "", VerificationCodePayload.from(query), new RequestHeaders(new HashMap<>()));
    }

    @Test
    public void errorHandler_logsDoNotIncludeCodeOrState() {
        OAuthDefaultErrorHandler handler = new OAuthDefaultErrorHandler(new AppConfig());
        try (LogCaptor captor = new LogCaptor(OAuthDefaultErrorHandler.class)) {
            Response response = handler.handle(buildRequest("access_denied"), new Response());
            assertEquals(200L, response.getStatusCode().longValue());
            String logs = captor.getAllMessages();
            assertTrue(logs, logs.contains("access_denied"));
            assertFalse(logs, logs.contains("secret-oauth-code"));
            assertFalse(logs, logs.contains("secret-oauth-state"));
        }
    }

    @Test
    public void stateErrorHandler_logsDoNotIncludeCodeOrState() {
        OAuthDefaultStateErrorHandler handler = new OAuthDefaultStateErrorHandler(new AppConfig());
        try (LogCaptor captor = new LogCaptor(OAuthDefaultStateErrorHandler.class)) {
            Response response = handler.handle(buildRequest(null), new Response());
            assertEquals(200L, response.getStatusCode().longValue());
            String logs = captor.getAllMessages();
            assertTrue(logs, logs.contains("Invalid state parameter detected"));
            assertFalse(logs, logs.contains("secret-oauth-code"));
            assertFalse(logs, logs.contains("secret-oauth-state"));
        }
    }
}
