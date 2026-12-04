package test_locally.api.methods;

import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.AsyncChatStreamHelper;
import com.slack.api.methods.AsyncMethodsClient;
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
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import static com.slack.api.model.block.Blocks.section;
import static com.slack.api.model.block.composition.BlockCompositions.plainText;
import static org.hamcrest.CoreMatchers.instanceOf;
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
import static test_locally.api.methods.ChatStreamHelperTest.appendResponse;
import static test_locally.api.methods.ChatStreamHelperTest.startResponse;
import static test_locally.api.methods.ChatStreamHelperTest.stopResponse;
import static util.MockSlackApi.ValidToken;

public class AsyncChatStreamHelperTest {

    private static final String TS = "1700000002.000001";

    private final MockSlackApiServer server = new MockSlackApiServer();
    private final SlackConfig config = new SlackConfig();
    private final Slack slack = Slack.getInstance(config);

    private AsyncMethodsClient client;

    @Before
    public void setup() throws Exception {
        server.start();
        config.setMethodsEndpointUrlPrefix(server.getMethodsEndpointPrefix());

        client = mock(AsyncMethodsClient.class);
        when(client.chatStartStream(any(ChatStartStreamRequest.class)))
                .thenAnswer(i -> CompletableFuture.completedFuture(startResponse(true)));
        when(client.chatAppendStream(any(ChatAppendStreamRequest.class)))
                .thenAnswer(i -> CompletableFuture.completedFuture(appendResponse(true)));
        when(client.chatStopStream(any(ChatStopStreamRequest.class)))
                .thenAnswer(i -> CompletableFuture.completedFuture(stopResponse(true)));
    }

    @After
    public void tearDown() throws Exception {
        server.stop();
    }

    private AsyncChatStreamHelper stream(int bufferSize) {
        return AsyncChatStreamHelper.builder()
                .client(client)
                .channel("C123")
                .threadTs("123.123")
                .bufferSize(bufferSize)
                .build();
    }

    private static Throwable causeOf(CompletableFuture<?> future) throws InterruptedException {
        try {
            future.get();
            fail("expected the future to fail");
            return null;
        } catch (ExecutionException e) {
            return e.getCause();
        }
    }

    @Test
    public void chatStream_builds_a_helper_from_the_async_methods_client() throws Exception {
        AsyncChatStreamHelper stream = slack.methodsAsync(ValidToken).chatStream(req -> req
                .channel("C123")
                .threadTs("123.123"));

        assertThat(stream.getChannel(), is("C123"));
        assertThat(stream.getBufferSize(), is(256));
        assertThat(stream.append("hello").get(), is(nullValue()));
        assertThat(stream.stop().get().isOk(), is(true));
    }

    @Test
    public void append_buffers_when_under_bufferSize() throws Exception {
        AsyncChatStreamHelper stream = stream(256);

        assertThat(stream.append("hello").get(), is(nullValue()));
        verifyNoInteractions(client);
    }

    @Test
    public void append_starts_then_appends_with_the_stream_ts() throws Exception {
        AsyncChatStreamHelper stream = stream(1);

        ChatAppendStreamResponse first = stream.append("a").get();
        stream.append("b").get();

        assertThat(first.getTs(), is(TS));
        ArgumentCaptor<ChatStartStreamRequest> start = ArgumentCaptor.forClass(ChatStartStreamRequest.class);
        verify(client).chatStartStream(start.capture());
        assertThat(start.getValue().getMarkdownText(), is("a"));
        ArgumentCaptor<ChatAppendStreamRequest> append = ArgumentCaptor.forClass(ChatAppendStreamRequest.class);
        verify(client).chatAppendStream(append.capture());
        assertThat(append.getValue().getTs(), is(TS));
        assertThat(append.getValue().getMarkdownText(), is("b"));
    }

    @Test
    public void append_during_an_in_flight_start_waits_and_keeps_its_text() throws Exception {
        CompletableFuture<ChatStartStreamResponse> inFlight = new CompletableFuture<>();
        when(client.chatStartStream(any(ChatStartStreamRequest.class))).thenReturn(inFlight);
        AsyncChatStreamHelper stream = stream(1);

        CompletableFuture<ChatAppendStreamResponse> first = stream.append("a");
        CompletableFuture<ChatAppendStreamResponse> second = stream.append("b");
        verify(client, never()).chatAppendStream(any(ChatAppendStreamRequest.class));

        inFlight.complete(startResponse(true));
        first.get();
        second.get();

        verify(client, times(1)).chatStartStream(any(ChatStartStreamRequest.class));
        ArgumentCaptor<ChatAppendStreamRequest> append = ArgumentCaptor.forClass(ChatAppendStreamRequest.class);
        verify(client).chatAppendStream(append.capture());
        assertThat(append.getValue().getTs(), is(TS));
        assertThat(append.getValue().getMarkdownText(), is("b"));
    }

    @Test
    public void stop_during_an_in_flight_start_stops_that_stream() throws Exception {
        CompletableFuture<ChatStartStreamResponse> inFlight = new CompletableFuture<>();
        when(client.chatStartStream(any(ChatStartStreamRequest.class))).thenReturn(inFlight);
        AsyncChatStreamHelper stream = stream(1);

        stream.append("a");
        CompletableFuture<ChatStopStreamResponse> stopped = stream.stop("b");
        verify(client, never()).chatStopStream(any(ChatStopStreamRequest.class));

        inFlight.complete(startResponse(true));
        assertThat(stopped.get().isOk(), is(true));

        verify(client, times(1)).chatStartStream(any(ChatStartStreamRequest.class));
        ArgumentCaptor<ChatStopStreamRequest> stop = ArgumentCaptor.forClass(ChatStopStreamRequest.class);
        verify(client).chatStopStream(stop.capture());
        assertThat(stop.getValue().getTs(), is(TS));
        assertThat(stop.getValue().getMarkdownText(), is("b"));
    }

    @Test
    public void stop_starts_the_stream_first_when_nothing_flushed() throws Exception {
        AsyncChatStreamHelper stream = stream(1000);

        stream.append("hello ");
        assertThat(stream.stop("world!").get().isOk(), is(true));

        ArgumentCaptor<ChatStartStreamRequest> start = ArgumentCaptor.forClass(ChatStartStreamRequest.class);
        verify(client).chatStartStream(start.capture());
        assertThat(start.getValue().getMarkdownText(), is(nullValue()));
        ArgumentCaptor<ChatStopStreamRequest> stop = ArgumentCaptor.forClass(ChatStopStreamRequest.class);
        verify(client).chatStopStream(stop.capture());
        assertThat(stop.getValue().getTs(), is(TS));
        assertThat(stop.getValue().getMarkdownText(), is("hello world!"));
    }

    @Test
    public void stop_forwards_blocks_metadata_and_session_status() throws Exception {
        AsyncChatStreamHelper stream = stream(1000);
        Message.Metadata metadata = new Message.Metadata();
        metadata.setEventType("test_event");
        metadata.setEventPayload(Collections.singletonMap("key", "value"));
        List<LayoutBlock> blocks = Collections.singletonList(section(s -> s.text(plainText("Block text"))));

        stream.stop("final text", blocks, metadata, "idle").get();

        ArgumentCaptor<ChatStopStreamRequest> stop = ArgumentCaptor.forClass(ChatStopStreamRequest.class);
        verify(client).chatStopStream(stop.capture());
        assertThat(stop.getValue().getBlocks(), is(blocks));
        assertThat(stop.getValue().getMetadata(), is(metadata));
        assertThat(stop.getValue().getSessionStatus(), is("idle"));
    }

    @Test
    public void append_and_stop_fail_after_stop_is_called() throws Exception {
        AsyncChatStreamHelper stream = stream(1000);
        stream.stop().get();

        assertThat(causeOf(stream.append("nope")), is(instanceOf(SlackChatStreamException.class)));
        assertThat(causeOf(stream.stop()), is(instanceOf(SlackChatStreamException.class)));
    }

    @Test
    public void append_fails_when_startStream_fails() throws Exception {
        ChatStartStreamResponse failure = startResponse(false);
        when(client.chatStartStream(any(ChatStartStreamRequest.class)))
                .thenReturn(CompletableFuture.completedFuture(failure));
        AsyncChatStreamHelper stream = stream(1);

        SlackChatStreamException e = (SlackChatStreamException) causeOf(stream.append("a"));
        assertThat(e.getMessage(), is("Failed to start stream: invalid_auth"));
        assertThat(e.getStartResponse(), is(sameInstance(failure)));
    }

    @Test
    public void append_fails_when_appendStream_fails() throws Exception {
        ChatAppendStreamResponse failure = appendResponse(false);
        when(client.chatAppendStream(any(ChatAppendStreamRequest.class)))
                .thenReturn(CompletableFuture.completedFuture(failure));
        AsyncChatStreamHelper stream = stream(1);
        stream.append("a").get();

        SlackChatStreamException e = (SlackChatStreamException) causeOf(stream.append("b"));
        assertThat(e.getMessage(), is("Failed to append to stream: invalid_auth"));
        assertThat(e.getAppendResponses(), is(Collections.singletonList(failure)));
    }

    @Test
    public void stop_fails_when_stopStream_fails_and_can_be_retried() throws Exception {
        ChatStopStreamResponse failure = stopResponse(false);
        when(client.chatStopStream(any(ChatStopStreamRequest.class)))
                .thenReturn(CompletableFuture.completedFuture(failure))
                .thenReturn(CompletableFuture.completedFuture(stopResponse(true)));
        AsyncChatStreamHelper stream = stream(1000);
        stream.append("hello");

        SlackChatStreamException e = (SlackChatStreamException) causeOf(stream.stop());
        assertThat(e.getMessage(), is("Failed to stop stream: invalid_auth"));
        assertThat(e.getStopResponse(), is(sameInstance(failure)));

        assertThat(stream.stop().get().isOk(), is(true));
        ArgumentCaptor<ChatStopStreamRequest> stop = ArgumentCaptor.forClass(ChatStopStreamRequest.class);
        verify(client, times(2)).chatStopStream(stop.capture());
        assertThat(stop.getAllValues().get(1).getMarkdownText(), is("hello"));
        verify(client, times(1)).chatStartStream(any(ChatStartStreamRequest.class));
    }
}
