package test_locally.middleware;

import com.slack.api.RequestConfigurator;
import com.slack.api.Slack;
import com.slack.api.bolt.AppConfig;
import com.slack.api.bolt.middleware.builtin.MultiTeamsAuthorization;
import com.slack.api.bolt.model.Bot;
import com.slack.api.bolt.model.builtin.DefaultBot;
import com.slack.api.bolt.request.RequestHeaders;
import com.slack.api.bolt.request.builtin.SlashCommandRequest;
import com.slack.api.bolt.response.Response;
import com.slack.api.bolt.service.InstallationService;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.auth.AuthTestResponse;
import org.junit.Test;

import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class MultiTeamsAuthorizationCacheTest {

    final Slack slack = mock(Slack.class);
    final InstallationService service = mock(InstallationService.class);
    final AppConfig config = AppConfig.builder().authTestCacheEnabled(true).build();
    final MultiTeamsAuthorization middleware = new MultiTeamsAuthorization(config, service);

    @Test
    @SuppressWarnings("unchecked")
    public void errorIsNotCached() throws Exception {
        AuthTestResponse error = new AuthTestResponse();
        error.setOk(false);
        error.setError("internal_error");
        AuthTestResponse ok = new AuthTestResponse();
        ok.setOk(true);
        ok.setUserId("UBOT");
        MethodsClient client = mock(MethodsClient.class);
        when(client.authTest(any(RequestConfigurator.class))).thenReturn(error, ok);
        when(slack.methods(any(), any())).thenReturn(client);
        when(slack.methods(any())).thenReturn(client);
        Bot bot = new DefaultBot();
        bot.setTeamId("T1");
        bot.setBotAccessToken("xoxb-bot");
        when(service.findBot(any(), any())).thenReturn(bot);

        assertEquals(401, run());
        assertEquals(200, run());
        assertEquals(200, run());
        // Only the successful response is cached
        verify(client, times(2)).authTest(any(RequestConfigurator.class));
    }

    private int run() throws Exception {
        String body = "command=%2Fhello&team_id=T1&user_id=U1";
        SlashCommandRequest req = new SlashCommandRequest(body, new RequestHeaders(Collections.emptyMap()));
        req.getContext().setSlack(slack);
        return middleware.apply(req, Response.ok(), r -> Response.ok()).getStatusCode();
    }
}
