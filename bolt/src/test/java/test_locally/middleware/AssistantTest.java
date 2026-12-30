package test_locally.middleware;

import com.slack.api.RequestConfigurator;
import com.slack.api.Slack;
import com.slack.api.bolt.middleware.MiddlewareChain;
import com.slack.api.bolt.middleware.builtin.Assistant;
import com.slack.api.bolt.request.RequestHeaders;
import com.slack.api.bolt.request.builtin.EventRequest;
import com.slack.api.bolt.response.Response;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.conversations.ConversationsRepliesResponse;
import com.slack.api.model.Message;
import com.slack.api.model.assistant.AssistantThreadContext;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class AssistantTest {

    final MiddlewareChain chain = req -> Response.error(404);
    final Slack slack = mock(Slack.class);

    @Test
    public void defaultThreadContextServiceUsesTheTokenOfEachRequest() throws Exception {
        installWorkspace("T1");
        installWorkspace("T2");
        LinkedBlockingQueue<AssistantThreadContext> contexts = new LinkedBlockingQueue<>();
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            Assistant assistant = new Assistant(executor);
            assistant.userMessage((req, ctx) -> contexts.add(ctx.getThreadContext()));

            for (String teamId : Arrays.asList("T1", "T2", "T1")) {
                assertEquals(200, assistant.apply(userMessage(teamId), Response.ok(), chain).getStatusCode().intValue());
                AssistantThreadContext context = contexts.poll(5, TimeUnit.SECONDS);
                assertNotNull(context);
                assertEquals(teamId, context.getTeamId());
                assertEquals("C-" + teamId, context.getChannelId());
            }
        } finally {
            executor.shutdown();
        }
    }

    // The first reply of the bot in the thread has the context in its metadata
    @SuppressWarnings("unchecked")
    private void installWorkspace(String teamId) throws Exception {
        Map<String, Object> payload = new HashMap<>();
        payload.put("teamId", teamId);
        payload.put("channelId", "C-" + teamId);
        Message reply = new Message();
        reply.setUser("UBOT-" + teamId);
        reply.setMetadata(Message.Metadata.builder().eventType("assistant_thread").eventPayload(payload).build());
        ConversationsRepliesResponse replies = new ConversationsRepliesResponse();
        replies.setOk(true);
        replies.setMessages(Arrays.asList(reply));

        MethodsClient client = mock(MethodsClient.class);
        when(client.conversationsReplies(any(RequestConfigurator.class))).thenReturn(replies);
        when(slack.methods(eq("xoxb-" + teamId), any())).thenReturn(client);
    }

    private EventRequest userMessage(String teamId) {
        String body = "{\"type\":\"event_callback\",\"team_id\":\"" + teamId + "\",\"event\":{" +
                "\"type\":\"message\",\"user\":\"W222\",\"text\":\"Hi\",\"ts\":\"1726133700.887259\"," +
                "\"thread_ts\":\"1726133698.626339\",\"parent_user_id\":\"W222\"," +
                "\"channel\":\"D111\",\"channel_type\":\"im\"}}";
        EventRequest req = new EventRequest(body, new RequestHeaders(Collections.emptyMap()));
        req.getContext().setSlack(slack);
        req.getContext().setBotToken("xoxb-" + teamId);
        req.getContext().setBotUserId("UBOT-" + teamId);
        return req;
    }
}
