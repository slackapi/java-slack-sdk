package test_locally.api.methods;

import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.ChatStreamHelper;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackChatStreamException;
import com.slack.api.methods.request.chat.ChatAppendStreamRequest;
import com.slack.api.methods.request.chat.ChatStartStreamRequest;
import com.slack.api.methods.request.chat.ChatStopStreamRequest;
import com.slack.api.methods.response.chat.ChatAppendStreamResponse;
import com.slack.api.methods.response.chat.ChatStartStreamResponse;
import com.slack.api.methods.response.chat.ChatStopStreamResponse;
import com.slack.api.model.Message;
import com.slack.api.model.block.LayoutBlock;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;
import util.MockSlackApiServer;

import java.util.Collections;
import java.util.List;

import static com.slack.api.model.block.Blocks.section;
import static com.slack.api.model.block.composition.BlockCompositions.plainText;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.CoreMatchers.sameInstance;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static util.MockSlackApi.ValidToken;

public class ChatStreamHelperTest {

    private static final String TS = "1700000002.000001";

    private final MockSlackApiServer server = new MockSlackApiServer();
    private final SlackConfig config = new SlackConfig();
    private final Slack slack = Slack.getInstance(config);

    private MethodsClient client;

    @Before
    public void setup() throws Exception {
        server.start();
        config.setMethodsEndpointUrlPrefix(server.getMethodsEndpointPrefix());

        client = mock(MethodsClient.class);
        when(client.chatStartStream(any(ChatStartStreamRequest.class))).thenReturn(startResponse(true));
        when(client.chatAppendStream(any(ChatAppendStreamRequest.class))).thenReturn(appendResponse(true));
        when(client.chatStopStream(any(ChatStopStreamRequest.class))).thenReturn(stopResponse(true));
    }

    @After
    public void tearDown() throws Exception {
        server.stop();
    }

    private ChatStreamHelper stream(int bufferSize) {
        return ChatStreamHelper.builder()
                .client(client)
                .channel("C123")
                .threadTs("123.123")
                .recipientTeamId("T123")
                .recipientUserId("U123")
                .bufferSize(bufferSize)
                .build();
    }

    @Test
    public void chatStream_builds_a_helper_from_the_methods_client() throws Exception {
        ChatStreamHelper stream = slack.methods(ValidToken).chatStream(req -> req
                .channel("C123")
                .threadTs("123.123"));

        assertThat(stream.getChannel(), is("C123"));
        assertThat(stream.getBufferSize(), is(256));
        assertThat(stream.append("hello"), is(nullValue()));
        assertThat(stream.stop().isOk(), is(true));
    }

    @Test
    public void append_buffers_when_under_bufferSize() throws Exception {
        ChatStreamHelper stream = stream(256);

        assertThat(stream.append("hello"), is(nullValue()));
        assertThat(stream.append(" world"), is(nullValue()));
        verifyNoInteractions(client);
    }

    @Test
    public void append_starts_the_stream_with_the_buffered_text_on_first_flush() throws Exception {
        ChatStreamHelper stream = ChatStreamHelper.builder()
                .client(client)
                .channel("C123")
                .threadTs("123.123")
                .recipientTeamId("T123")
                .recipientUserId("U123")
                .iconEmoji(":robot_face:")
                .iconUrl("https://example.com/icon.png")
                .username("bot")
                .bufferSize(5)
                .build();

        stream.append("he");
        ChatAppendStreamResponse resp = stream.append("llo");

        assertThat(resp.isOk(), is(true));
        assertThat(resp.getTs(), is(TS));
        ArgumentCaptor<ChatStartStreamRequest> start = ArgumentCaptor.forClass(ChatStartStreamRequest.class);
        verify(client).chatStartStream(start.capture());
        assertThat(start.getValue().getMarkdownText(), is("hello"));
        assertThat(start.getValue().getChannel(), is("C123"));
        assertThat(start.getValue().getThreadTs(), is("123.123"));
        assertThat(start.getValue().getRecipientTeamId(), is("T123"));
        assertThat(start.getValue().getRecipientUserId(), is("U123"));
        assertThat(start.getValue().getIconEmoji(), is(":robot_face:"));
        assertThat(start.getValue().getIconUrl(), is("https://example.com/icon.png"));
        assertThat(start.getValue().getUsername(), is("bot"));
        verify(client, never()).chatAppendStream(any(ChatAppendStreamRequest.class));
    }

    @Test
    public void append_uses_appendStream_with_the_stream_ts_after_started() throws Exception {
        ChatStreamHelper stream = stream(1);

        stream.append("a");
        stream.append("b");

        ArgumentCaptor<ChatAppendStreamRequest> append = ArgumentCaptor.forClass(ChatAppendStreamRequest.class);
        verify(client, times(1)).chatStartStream(any(ChatStartStreamRequest.class));
        verify(client).chatAppendStream(append.capture());
        assertThat(append.getValue().getTs(), is(TS));
        assertThat(append.getValue().getChannel(), is("C123"));
        assertThat(append.getValue().getMarkdownText(), is("b"));
    }

    @Test
    public void stop_starts_the_stream_first_when_nothing_flushed() throws Exception {
        ChatStreamHelper stream = stream(1000);

        stream.append("hello ");
        ChatStopStreamResponse resp = stream.stop("world!");

        assertThat(resp.isOk(), is(true));
        ArgumentCaptor<ChatStartStreamRequest> start = ArgumentCaptor.forClass(ChatStartStreamRequest.class);
        verify(client).chatStartStream(start.capture());
        assertThat(start.getValue().getMarkdownText(), is(nullValue()));
        ArgumentCaptor<ChatStopStreamRequest> stop = ArgumentCaptor.forClass(ChatStopStreamRequest.class);
        verify(client).chatStopStream(stop.capture());
        assertThat(stop.getValue().getTs(), is(TS));
        assertThat(stop.getValue().getMarkdownText(), is("hello world!"));
    }

    @Test
    public void stop_after_started_sends_only_the_unflushed_text() throws Exception {
        ChatStreamHelper stream = stream(3);

        stream.append("abc");
        stream.append("d");
        stream.stop();

        verify(client, times(1)).chatStartStream(any(ChatStartStreamRequest.class));
        ArgumentCaptor<ChatStopStreamRequest> stop = ArgumentCaptor.forClass(ChatStopStreamRequest.class);
        verify(client).chatStopStream(stop.capture());
        assertThat(stop.getValue().getTs(), is(TS));
        assertThat(stop.getValue().getMarkdownText(), is("d"));
    }

    @Test
    public void stop_forwards_blocks_metadata_and_session_status() throws Exception {
        ChatStreamHelper stream = stream(1000);
        Message.Metadata metadata = new Message.Metadata();
        metadata.setEventType("test_event");
        metadata.setEventPayload(Collections.singletonMap("key", "value"));
        List<LayoutBlock> blocks = Collections.singletonList(section(s -> s.text(plainText("Block text"))));

        stream.stop("final text", blocks, metadata, "idle");

        ArgumentCaptor<ChatStopStreamRequest> stop = ArgumentCaptor.forClass(ChatStopStreamRequest.class);
        verify(client).chatStopStream(stop.capture());
        assertThat(stop.getValue().getMarkdownText(), is("final text"));
        assertThat(stop.getValue().getBlocks(), is(blocks));
        assertThat(stop.getValue().getMetadata(), is(metadata));
        assertThat(stop.getValue().getSessionStatus(), is("idle"));
    }

    @Test(expected = SlackChatStreamException.class)
    public void append_throws_after_completed() throws Exception {
        ChatStreamHelper stream = stream(1000);
        stream.stop();
        stream.append("nope");
    }

    @Test(expected = SlackChatStreamException.class)
    public void stop_throws_after_completed() throws Exception {
        ChatStreamHelper stream = stream(1000);
        stream.stop();
        stream.stop();
    }

    @Test
    public void append_throws_when_startStream_fails() throws Exception {
        ChatStartStreamResponse failure = startResponse(false);
        when(client.chatStartStream(any(ChatStartStreamRequest.class))).thenReturn(failure);
        ChatStreamHelper stream = stream(1);

        try {
            stream.append("a");
            fail("expected SlackChatStreamException");
        } catch (SlackChatStreamException e) {
            assertThat(e.getMessage(), is("Failed to start stream: invalid_auth"));
            assertThat(e.getStartResponse(), is(sameInstance(failure)));
        }
    }

    @Test
    public void append_throws_when_appendStream_fails() throws Exception {
        ChatAppendStreamResponse failure = appendResponse(false);
        when(client.chatAppendStream(any(ChatAppendStreamRequest.class))).thenReturn(failure);
        ChatStreamHelper stream = stream(1);
        stream.append("a");

        try {
            stream.append("b");
            fail("expected SlackChatStreamException");
        } catch (SlackChatStreamException e) {
            assertThat(e.getMessage(), is("Failed to append to stream: invalid_auth"));
            assertThat(e.getAppendResponses(), is(Collections.singletonList(failure)));
        }
    }

    @Test
    public void stop_throws_when_stopStream_fails_and_can_be_retried() throws Exception {
        ChatStopStreamResponse failure = stopResponse(false);
        when(client.chatStopStream(any(ChatStopStreamRequest.class)))
                .thenReturn(failure)
                .thenReturn(stopResponse(true));
        ChatStreamHelper stream = stream(1000);
        stream.append("hello");

        try {
            stream.stop();
            fail("expected SlackChatStreamException");
        } catch (SlackChatStreamException e) {
            assertThat(e.getMessage(), is("Failed to stop stream: invalid_auth"));
            assertThat(e.getStopResponse(), is(sameInstance(failure)));
        }

        assertThat(stream.stop().isOk(), is(true));
        ArgumentCaptor<ChatStopStreamRequest> stop = ArgumentCaptor.forClass(ChatStopStreamRequest.class);
        verify(client, times(2)).chatStopStream(stop.capture());
        assertThat(stop.getAllValues().get(1).getMarkdownText(), is("hello"));
        verify(client, times(1)).chatStartStream(any(ChatStartStreamRequest.class));
    }

    @Test
    public void stop_throws_when_startStream_fails() throws Exception {
        ChatStartStreamResponse failure = startResponse(false);
        when(client.chatStartStream(any(ChatStartStreamRequest.class))).thenReturn(failure);
        ChatStreamHelper stream = stream(1000);

        try {
            stream.stop("hello");
            fail("expected SlackChatStreamException");
        } catch (SlackChatStreamException e) {
            assertThat(e.getStartResponse(), is(sameInstance(failure)));
        }
        verify(client, never()).chatStopStream(any(ChatStopStreamRequest.class));
    }

    static ChatStartStreamResponse startResponse(boolean ok) {
        ChatStartStreamResponse response = new ChatStartStreamResponse();
        response.setOk(ok);
        if (ok) {
            response.setChannel("C123");
            response.setTs(TS);
        } else {
            response.setError("invalid_auth");
        }
        return response;
    }

    static ChatAppendStreamResponse appendResponse(boolean ok) {
        ChatAppendStreamResponse response = new ChatAppendStreamResponse();
        response.setOk(ok);
        if (ok) {
            response.setChannel("C123");
            response.setTs(TS);
        } else {
            response.setError("invalid_auth");
        }
        return response;
    }

    static ChatStopStreamResponse stopResponse(boolean ok) {
        ChatStopStreamResponse response = new ChatStopStreamResponse();
        response.setOk(ok);
        if (ok) {
            response.setChannel("C123");
            response.setTs(TS);
        } else {
            response.setError("invalid_auth");
        }
        return response;
    }
}
