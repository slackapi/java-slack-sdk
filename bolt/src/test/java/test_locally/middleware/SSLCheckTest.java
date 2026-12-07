package test_locally.middleware;

import com.slack.api.bolt.middleware.MiddlewareChain;
import com.slack.api.bolt.middleware.builtin.SSLCheck;
import com.slack.api.bolt.request.RequestHeaders;
import com.slack.api.bolt.request.builtin.BlockActionRequest;
import com.slack.api.bolt.request.builtin.SSLCheckRequest;
import com.slack.api.bolt.response.Response;
import org.junit.Test;
import util.LogCaptor;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class SSLCheckTest {

    final MiddlewareChain chain = req -> Response.error(404);

    @Test
    public void validRequest() throws Exception {
        SSLCheck middleware = new SSLCheck("expected");
        Map<String, List<String>> rawHeaders = new HashMap<>();
        RequestHeaders headers = new RequestHeaders(rawHeaders);
        SSLCheckRequest req = new SSLCheckRequest("token=expected&ssl_check=1", headers);
        Response resp = new Response();
        Response result = middleware.apply(req, resp, chain);
        assertEquals(200L, result.getStatusCode().longValue());
    }

    @Test
    public void invalidToken() throws Exception {
        SSLCheck middleware = new SSLCheck("expected");
        Map<String, List<String>> rawHeaders = new HashMap<>();
        RequestHeaders headers = new RequestHeaders(rawHeaders);
        SSLCheckRequest req = new SSLCheckRequest("token=invalid&ssl_check=1", headers);
        Response resp = new Response();
        Response result = middleware.apply(req, resp, chain);
        assertEquals(401L, result.getStatusCode().longValue());
    }

    @Test
    public void otherRequests() throws Exception {
        SSLCheck middleware = new SSLCheck("expected");
        Map<String, List<String>> rawHeaders = new HashMap<>();
        RequestHeaders headers = new RequestHeaders(rawHeaders);
        BlockActionRequest req = new BlockActionRequest("payload={}", "{\"team\":{},\"user\":{}}", headers);
        Response resp = new Response();
        Response result = middleware.apply(req, resp, chain);
        assertEquals(404L, result.getStatusCode().longValue());
    }

    private static RequestHeaders sensitiveHeaders() {
        Map<String, List<String>> rawHeaders = new HashMap<>();
        rawHeaders.put("Authorization", Arrays.asList("Bearer proxy-secret"));
        rawHeaders.put("Cookie", Arrays.asList("session=cookie-secret"));
        return new RequestHeaders(rawHeaders);
    }

    private static void assertNoSecrets(String logs) {
        assertFalse(logs, logs.contains("super-secret-token"));
        assertFalse(logs, logs.contains("expected"));
        assertFalse(logs, logs.contains("proxy-secret"));
        assertFalse(logs, logs.contains("cookie-secret"));
        assertFalse(logs, logs.contains("ssl_check=1"));
    }

    @Test
    public void invalidToken_logsDoNotIncludeTokenOrHeaders() throws Exception {
        SSLCheck middleware = new SSLCheck("expected");
        SSLCheckRequest req = new SSLCheckRequest("token=super-secret-token&ssl_check=1", sensitiveHeaders());
        try (LogCaptor captor = new LogCaptor(SSLCheck.class)) {
            Response result = middleware.apply(req, new Response(), chain);
            assertEquals(401L, result.getStatusCode().longValue());
            String logs = captor.getAllMessages();
            assertTrue(logs, logs.contains("invalid verification token"));
            assertNoSecrets(logs);
        }
    }

    @Test
    public void missingToken_logsDoNotIncludeBodyOrHeaders() throws Exception {
        SSLCheck middleware = new SSLCheck("expected");
        SSLCheckRequest req = new SSLCheckRequest("ssl_check=1", sensitiveHeaders());
        try (LogCaptor captor = new LogCaptor(SSLCheck.class)) {
            Response result = middleware.apply(req, new Response(), chain);
            assertEquals(401L, result.getStatusCode().longValue());
            String logs = captor.getAllMessages();
            assertTrue(logs, logs.contains("missing verification token"));
            assertNoSecrets(logs);
        }
    }

    @Test
    public void validRequest_logsDoNotIncludeTokenOrHeaders() throws Exception {
        SSLCheck middleware = new SSLCheck("expected");
        SSLCheckRequest req = new SSLCheckRequest("token=expected&ssl_check=1", sensitiveHeaders());
        try (LogCaptor captor = new LogCaptor(SSLCheck.class)) {
            Response result = middleware.apply(req, new Response(), chain);
            assertEquals(200L, result.getStatusCode().longValue());
            String logs = captor.getAllMessages();
            assertTrue(logs, logs.contains("Received a valid ssl_check request"));
            assertNoSecrets(logs);
        }
    }

    @Test
    public void invalidSslCheckValue_logsReason() throws Exception {
        SSLCheck middleware = new SSLCheck("expected");
        SSLCheckRequest req = new SSLCheckRequest("token=expected&ssl_check=0", sensitiveHeaders());
        try (LogCaptor captor = new LogCaptor(SSLCheck.class)) {
            Response result = middleware.apply(req, new Response(), chain);
            assertEquals(401L, result.getStatusCode().longValue());
            String logs = captor.getAllMessages();
            assertTrue(logs, logs.contains("invalid ssl_check value"));
            assertNoSecrets(logs);
            assertFalse(logs, logs.contains("ssl_check=0"));
        }
    }
}
