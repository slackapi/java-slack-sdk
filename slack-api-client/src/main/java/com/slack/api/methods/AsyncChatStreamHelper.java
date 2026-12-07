package com.slack.api.methods;

import com.slack.api.methods.request.chat.ChatAppendStreamRequest;
import com.slack.api.methods.request.chat.ChatStartStreamRequest;
import com.slack.api.methods.request.chat.ChatStopStreamRequest;
import com.slack.api.methods.response.chat.ChatAppendStreamResponse;
import com.slack.api.methods.response.chat.ChatStartStreamResponse;
import com.slack.api.methods.response.chat.ChatStopStreamResponse;
import com.slack.api.model.Message;
import com.slack.api.model.block.LayoutBlock;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * Async variant of {@link ChatStreamHelper} for {@link AsyncMethodsClient}.
 * <p>
 * This helper buffers markdown text and flushes via chat.startStream / chat.appendStream, then finalizes via
 * chat.stopStream. Each API call is chained onto the previous one, so calls are sent in order even when
 * {@link #append(String)} or {@link #stop()} is called before an earlier flush completes.
 *
 * <pre>
 * {@code
 * AsyncMethodsClient client = Slack.getInstance().methodsAsync(token);
 * AsyncChatStreamHelper stream = client.chatStream(req -> req
 *     .channel("C0123456789")
 *     .threadTs("1700000001.123456"));
 *
 * stream.append("**hello wo");
 * stream.append("rld!**");
 * CompletableFuture<ChatStopStreamResponse> response = stream.stop();
 * }
 * </pre>
 */
@Slf4j
@Getter
public class AsyncChatStreamHelper {

    private static final int DEFAULT_BUFFER_SIZE = 256;

    private enum StreamState {
        STARTING,
        IN_PROGRESS,
        STOPPING,
        COMPLETED
    }

    private final AsyncMethodsClient client;
    private final String channel;
    private final String threadTs;
    private final String recipientTeamId;
    private final String recipientUserId;
    private final String iconEmoji;
    private final String iconUrl;
    private final String username;

    /**
     * The length of markdown_text to buffer in-memory before calling a method.
     * Default is 256.
     */
    private final int bufferSize;

    @Getter(AccessLevel.NONE)
    private final StringBuilder buffer = new StringBuilder();
    @Getter(AccessLevel.NONE)
    private volatile StreamState state = StreamState.STARTING;
    @Getter(AccessLevel.NONE)
    private volatile String streamTs;
    @Getter(AccessLevel.NONE)
    private CompletableFuture<?> pending = CompletableFuture.completedFuture(null);

    @Builder
    private AsyncChatStreamHelper(
            AsyncMethodsClient client,
            String channel,
            String threadTs,
            String recipientTeamId,
            String recipientUserId,
            String iconEmoji,
            String iconUrl,
            String username,
            Integer bufferSize
    ) {
        this.client = client;
        this.channel = channel;
        this.threadTs = threadTs;
        this.recipientTeamId = recipientTeamId;
        this.recipientUserId = recipientUserId;
        this.iconEmoji = iconEmoji;
        this.iconUrl = iconUrl;
        this.username = username;
        this.bufferSize = bufferSize != null ? bufferSize : DEFAULT_BUFFER_SIZE;
    }

    /**
     * Append text to the stream.
     *
     * @param markdownText markdown text to append
     * @return a future that completes with a response if the buffer was flushed; completes with null if buffering
     */
    public synchronized CompletableFuture<ChatAppendStreamResponse> append(String markdownText) {
        if (state == StreamState.STOPPING || state == StreamState.COMPLETED) {
            return failed(new SlackChatStreamException("Cannot append to stream: stream state is " + state));
        }

        buffer.append(markdownText);

        if (buffer.length() >= bufferSize) {
            String text = takeBuffer();
            return enqueue(() -> streamTs == null
                    ? startStream(text).thenApply(ChatStreamHelper::toAppendResponse)
                    : appendStream(text));
        }

        if (log.isDebugEnabled()) {
            log.debug("AsyncChatStream appended to buffer: bufferLength={}, bufferSize={}, channel={}, " +
                            "recipientTeamId={}, recipientUserId={}, threadTs={}",
                    buffer.length(), bufferSize, channel, recipientTeamId, recipientUserId, threadTs);
        }
        return CompletableFuture.completedFuture(null);
    }

    /**
     * Stop the stream and finalize the message.
     *
     * @return a future that completes with the chat.stopStream response
     */
    public CompletableFuture<ChatStopStreamResponse> stop() {
        return stop(null, null, null, null);
    }

    /**
     * Stop the stream and finalize the message.
     *
     * @param markdownText Additional text to append before stopping
     * @return a future that completes with the chat.stopStream response
     */
    public CompletableFuture<ChatStopStreamResponse> stop(String markdownText) {
        return stop(markdownText, null, null, null);
    }

    /**
     * Stop the stream and finalize the message.
     *
     * @param markdownText Additional text to append before stopping (can be null)
     * @param blocks       A list of blocks that will be rendered at the bottom of the finalized message (can be null)
     * @param metadata     Metadata to attach to the message (can be null)
     * @return a future that completes with the chat.stopStream response
     */
    public CompletableFuture<ChatStopStreamResponse> stop(
            String markdownText,
            List<LayoutBlock> blocks,
            Message.Metadata metadata
    ) {
        return stop(markdownText, blocks, metadata, null);
    }

    /**
     * Stop the stream and finalize the message.
     * <p>
     * If the stop fails, the stream can be stopped again: the unsent text is kept for the next attempt.
     *
     * @param markdownText  Additional text to append before stopping (can be null)
     * @param blocks        A list of blocks that will be rendered at the bottom of the finalized message (can be null)
     * @param metadata      Metadata to attach to the message (can be null)
     * @param sessionStatus The session status to set after stopping the stream (can be null)
     * @return a future that completes with the chat.stopStream response
     */
    public synchronized CompletableFuture<ChatStopStreamResponse> stop(
            String markdownText,
            List<LayoutBlock> blocks,
            Message.Metadata metadata,
            String sessionStatus
    ) {
        if (state == StreamState.STOPPING || state == StreamState.COMPLETED) {
            return failed(new SlackChatStreamException("Cannot stop stream: stream state is " + state));
        }

        if (markdownText != null) {
            buffer.append(markdownText);
        }
        String text = takeBuffer();
        StreamState previousState = state;
        state = StreamState.STOPPING;

        CompletableFuture<ChatStopStreamResponse> result = enqueue(() -> {
            CompletableFuture<?> started = streamTs == null
                    ? startStream(null)
                    : CompletableFuture.completedFuture(null);
            return started.thenCompose(ignored -> stopStream(text, blocks, metadata, sessionStatus));
        });
        return result.whenComplete((response, error) -> {
            synchronized (this) {
                if (error == null) {
                    state = StreamState.COMPLETED;
                } else {
                    buffer.insert(0, text);
                    state = streamTs == null ? previousState : StreamState.IN_PROGRESS;
                }
            }
        });
    }

    private <T> CompletableFuture<T> enqueue(Supplier<CompletableFuture<T>> call) {
        // A failed call doesn't block the ones after it; its own future carries the error.
        CompletableFuture<T> next = pending
                .handle((ignored, error) -> null)
                .thenCompose(ignored -> call.get());
        pending = next;
        return next;
    }

    private String takeBuffer() {
        String text = buffer.toString();
        buffer.setLength(0);
        return text;
    }

    private CompletableFuture<ChatStartStreamResponse> startStream(String markdownText) {
        return client.chatStartStream(ChatStartStreamRequest.builder()
                        .channel(channel)
                        .threadTs(threadTs)
                        .recipientTeamId(recipientTeamId)
                        .recipientUserId(recipientUserId)
                        .iconEmoji(iconEmoji)
                        .iconUrl(iconUrl)
                        .username(username)
                        .markdownText(markdownText)
                        .build())
                .thenApply(response -> {
                    if (!response.isOk() || response.getTs() == null) {
                        SlackChatStreamException ex = new SlackChatStreamException(
                                "Failed to start stream: " + response.getError());
                        ex.setStartResponse(response);
                        throw ex;
                    }
                    streamTs = response.getTs();
                    if (state == StreamState.STARTING) {
                        state = StreamState.IN_PROGRESS;
                    }
                    return response;
                });
    }

    private CompletableFuture<ChatAppendStreamResponse> appendStream(String markdownText) {
        return client.chatAppendStream(ChatAppendStreamRequest.builder()
                        .channel(channel)
                        .ts(streamTs)
                        .markdownText(markdownText)
                        .build())
                .thenApply(response -> {
                    if (!response.isOk()) {
                        SlackChatStreamException ex = new SlackChatStreamException(
                                "Failed to append to stream: " + response.getError());
                        ex.getAppendResponses().add(response);
                        throw ex;
                    }
                    return response;
                });
    }

    private CompletableFuture<ChatStopStreamResponse> stopStream(
            String markdownText,
            List<LayoutBlock> blocks,
            Message.Metadata metadata,
            String sessionStatus
    ) {
        return client.chatStopStream(ChatStopStreamRequest.builder()
                        .channel(channel)
                        .ts(streamTs)
                        .markdownText(markdownText)
                        .blocks(blocks)
                        .metadata(metadata)
                        .sessionStatus(sessionStatus)
                        .build())
                .thenApply(response -> {
                    if (!response.isOk()) {
                        SlackChatStreamException ex = new SlackChatStreamException(
                                "Failed to stop stream: " + response.getError());
                        ex.setStopResponse(response);
                        throw ex;
                    }
                    return response;
                });
    }

    private static <T> CompletableFuture<T> failed(Throwable error) {
        CompletableFuture<T> f = new CompletableFuture<>();
        f.completeExceptionally(error);
        return f;
    }
}
