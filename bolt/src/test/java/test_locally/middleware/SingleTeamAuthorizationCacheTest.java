package test_locally.middleware;

import com.slack.api.Slack;
import com.slack.api.bolt.AppConfig;
import com.slack.api.bolt.context.Context;
import com.slack.api.bolt.middleware.MiddlewareChain;
import com.slack.api.bolt.middleware.builtin.SingleTeamAuthorization;
import com.slack.api.bolt.model.Installer;
import com.slack.api.bolt.model.builtin.DefaultInstaller;
import com.slack.api.bolt.request.RequestHeaders;
import com.slack.api.bolt.request.builtin.SlashCommandRequest;
import com.slack.api.bolt.response.Response;
import com.slack.api.bolt.service.InstallationService;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.request.auth.AuthTestRequest;
import com.slack.api.methods.response.auth.AuthTestResponse;
import com.slack.api.RequestConfigurator;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class SingleTeamAuthorizationCacheTest {

    final MiddlewareChain chain = req -> Response.ok();
    final AppConfig config = AppConfig.builder().singleTeamBotToken("xoxb-bot").alwaysRequestUserTokenNeeded(true).build();
    final InstallationService service = mock(InstallationService.class);
    final SingleTeamAuthorization middleware = new SingleTeamAuthorization(config, service);
    final Slack slack = mock(Slack.class);

    // The tokens of the auth.test API calls
    final List<String> calls = new ArrayList<>();
    final Map<String, AuthTestResponse> responses = new HashMap<>();

    @Before
    @SuppressWarnings("unchecked")
    public void setUp() throws Exception {
        MethodsClient client = mock(MethodsClient.class);
        when(client.authTest(any(RequestConfigurator.class))).thenAnswer(invocation -> {
            RequestConfigurator<AuthTestRequest.AuthTestRequestBuilder> configurator = invocation.getArgument(0);
            String token = configurator.configure(AuthTestRequest.builder()).build().getToken();
            calls.add(token);
            return responses.get(token);
        });
        when(slack.methods(any(), any())).thenReturn(client);
        responses.put("xoxb-bot", authTest("UBOT", "commands,chat:write"));
        responses.put("xoxp-1", authTest("U1", "search:read"));
        responses.put("xoxp-2", authTest("U2", "users:write"));
        when(service.findInstaller(any(), any(), any())).thenAnswer(invocation -> {
            String userId = invocation.getArgument(2);
            Installer installer = new DefaultInstaller();
            installer.setInstallerUserAccessToken(userId.equals("U3") ? null : userId.replace("U", "xoxp-"));
            return installer;
        });
    }

    @Test
    public void userScopesBelongToTheUserToken() throws Exception {
        for (int i = 0; i < 2; i++) {
            Context context = run("U1", 200);
            assertEquals("xoxp-1", context.getRequestUserToken());
            assertEquals(Arrays.asList("search:read"), context.getRequestUserScopes());
            assertEquals(Arrays.asList("commands", "chat:write"), context.getBotScopes());
            assertEquals("UBOT", context.getBotUserId());

            assertEquals(Arrays.asList("users:write"), run("U2", 200).getRequestUserScopes());
        }
        // The results are cached
        assertEquals(Arrays.asList("xoxb-bot", "xoxp-1", "xoxp-2"), calls);
    }

    @Test
    public void installerWithoutUserToken() throws Exception {
        Context context = run("U3", 200);
        assertNull(context.getRequestUserToken());
        assertNull(context.getRequestUserScopes());
        assertEquals(Arrays.asList("xoxb-bot"), calls);
    }

    @Test
    public void errorIsNotCached() throws Exception {
        AuthTestResponse ok = responses.get("xoxb-bot");
        AuthTestResponse error = new AuthTestResponse();
        error.setOk(false);
        error.setError("internal_error");
        responses.put("xoxb-bot", error);
        run("U1", 401);

        responses.put("xoxb-bot", ok);
        run("U1", 200);
    }

    private Context run(String userId, int expectedStatus) throws Exception {
        String body = "command=%2Fhello&team_id=T1&user_id=" + userId;
        SlashCommandRequest req = new SlashCommandRequest(body, new RequestHeaders(Collections.emptyMap()));
        req.getContext().setSlack(slack);
        Response response = middleware.apply(req, Response.ok(), chain);
        assertEquals(expectedStatus, response.getStatusCode().intValue());
        return req.getContext();
    }

    private static AuthTestResponse authTest(String userId, String scopes) {
        AuthTestResponse response = new AuthTestResponse();
        response.setOk(true);
        response.setUserId(userId);
        response.setHttpResponseHeaders(Collections.singletonMap("x-oauth-scopes", Arrays.asList(scopes)));
        return response;
    }
}
