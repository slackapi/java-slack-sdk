package com.slack.api.methods;

import com.slack.api.methods.request.chat.ChatAppendStreamRequest;
import com.slack.api.methods.request.chat.ChatStartStreamRequest;
import com.slack.api.methods.request.chat.ChatStopStreamRequest;
import com.slack.api.methods.response.chat.ChatAppendStreamResponse;
import com.slack.api.methods.response.chat.ChatStartStreamResponse;
import com.slack.api.methods.response.chat.ChatStopStreamResponse;
import com.slack.api.model.Message;
import com.slack.api.model.block.LayoutBlock;
import lombok.Builder;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.List;

/**
 * A helper class for streaming markdown text into a conversation using the chat streaming APIs.
 * <p>
 * This class provides a convenient interface for the chat.startStream, chat.appendStream, and chat.stopStream API
 * methods, with automatic buffering and state management.
 * <p>
 * Typical usage is to use the {@link MethodsClient#chatStream} method:
 *
 * <pre>
 * {@code
 * MethodsClient client = Slack.getInstance().methods(token);
 * ChatStreamHelper stream = client.chatStream(req -> req
 *     .channel("C0123456789")
 *     .threadTs("1700000001.123456")
 *     .recipientTeamId("T0123456789")
 *     .recipientUserId("U0123456789")
 *     .bufferSize(100));
 *
 * stream.append("**hello wo");
 * stream.append("rld!**");
 * ChatStopStreamResponse response = stream.stop();
 * }
 * </pre>
 * <p>
 * This class is not thread-safe.
 */
@Slf4j
@Getter
public class ChatStreamHelper {

    private static final int DEFAULT_BUFFER_SIZE = 256;

    private enum StreamState {
        STARTING,
        IN_PROGRESS,
        COMPLETED
    }

    private final MethodsClient client;
    private final String channel;
    private final String threadTs;
    private final String recipientTeamId;
    private final String recipientUserId;
    private final String iconEmoji;
    private final String iconUrl;
    private final String username;

    /**
     * The length of markdown_text to buffer in-memory before calling a method.
     * Increasing this value decreases the number of method calls made for the same amount of text,
     * which is useful to avoid rate limits.
     * Default is 256.
     */
    private final int bufferSize;

    @Getter(lombok.AccessLevel.NONE)
    private final StringBuilder buffer = new StringBuilder();
    @Getter(lombok.AccessLevel.NONE)
    private StreamState state = StreamState.STARTING;
    @Getter(lombok.AccessLevel.NONE)
    private String streamTs;

    @Builder
    private ChatStreamHelper(
            MethodsClient client,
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
     * <p>
     * This method can be called multiple times. After the stream is stopped, this method cannot be called.
     *
     * @param markdownText Accepts message text formatted in markdown. Limit this field to 12,000 characters.
     *                     This text is what will be appended to the message received so far.
     * @return ChatAppendStreamResponse if the buffer was flushed, null if buffering
     * @throws SlackChatStreamException if the stream is already completed or an API error occurs
     * @throws IOException              if a network error occurs
     * @throws SlackApiException        if a Slack API error occurs
     */
    public ChatAppendStreamResponse append(String markdownText) throws IOException, SlackApiException {
        if (state == StreamState.COMPLETED) {
            throw new SlackChatStreamException("Cannot append to stream: stream state is " + state);
        }

        buffer.append(markdownText);

        if (buffer.length() >= bufferSize) {
            return flushBuffer();
        }

        if (log.isDebugEnabled()) {
            log.debug("ChatStream appended to buffer: bufferLength={}, bufferSize={}, channel={}, " +
                            "recipientTeamId={}, recipientUserId={}, threadTs={}",
                    buffer.length(), bufferSize, channel, recipientTeamId, recipientUserId, threadTs);
        }

        return null;
    }

    /**
     * Stop the stream and finalize the message.
     *
     * @return ChatStopStreamResponse from the chat.stopStream API call
     * @throws SlackChatStreamException if the stream is already completed or an API error occurs
     * @throws IOException              if a network error occurs
     * @throws SlackApiException        if a Slack API error occurs
     */
    public ChatStopStreamResponse stop() throws IOException, SlackApiException {
        return stop(null, null, null, null);
    }

    /**
     * Stop the stream and finalize the message.
     *
     * @param markdownText Additional text to append before stopping
     * @return ChatStopStreamResponse from the chat.stopStream API call
     * @throws SlackChatStreamException if the stream is already completed or an API error occurs
     * @throws IOException              if a network error occurs
     * @throws SlackApiException        if a Slack API error occurs
     */
    public ChatStopStreamResponse stop(String markdownText) throws IOException, SlackApiException {
        return stop(markdownText, null, null, null);
    }

    /**
     * Stop the stream and finalize the message.
     *
     * @param markdownText Additional text to append before stopping (can be null)
     * @param blocks       A list of blocks that will be rendered at the bottom of the finalized message (can be null)
     * @param metadata     Metadata to attach to the message (can be null)
     * @return ChatStopStreamResponse from the chat.stopStream API call
     * @throws SlackChatStreamException if the stream is already completed or an API error occurs
     * @throws IOException              if a network error occurs
     * @throws SlackApiException        if a Slack API error occurs
     */
    public ChatStopStreamResponse stop(
            String markdownText,
            List<LayoutBlock> blocks,
            Message.Metadata metadata
    ) throws IOException, SlackApiException {
        return stop(markdownText, blocks, metadata, null);
    }

    /**
     * Stop the stream and finalize the message.
     *
     * @param markdownText  Additional text to append before stopping (can be null)
     * @param blocks        A list of blocks that will be rendered at the bottom of the finalized message (can be null)
     * @param metadata      Metadata to attach to the message (can be null)
     * @param sessionStatus The session status to set after stopping the stream (can be null)
     * @return ChatStopStreamResponse from the chat.stopStream API call
     * @throws SlackChatStreamException if the stream is already completed or an API error occurs
     * @throws IOException              if a network error occurs
     * @throws SlackApiException        if a Slack API error occurs
     */
    public ChatStopStreamResponse stop(
            String markdownText,
            List<LayoutBlock> blocks,
            Message.Metadata metadata,
            String sessionStatus
    ) throws IOException, SlackApiException {
        if (state == StreamState.COMPLETED) {
            throw new SlackChatStreamException("Cannot stop stream: stream state is " + state);
        }

        if (markdownText != null) {
            buffer.append(markdownText);
        }

        if (streamTs == null) {
            startStream(null);
        }

        ChatStopStreamResponse response = client.chatStopStream(ChatStopStreamRequest.builder()
                .channel(channel)
                .ts(streamTs)
                .markdownText(buffer.toString())
                .blocks(blocks)
                .metadata(metadata)
                .sessionStatus(sessionStatus)
                .build());

        if (!response.isOk()) {
            SlackChatStreamException ex = new SlackChatStreamException("Failed to stop stream: " + response.getError());
            ex.setStopResponse(response);
            throw ex;
        }

        buffer.setLength(0);
        state = StreamState.COMPLETED;
        return response;
    }

    private ChatAppendStreamResponse flushBuffer() throws IOException, SlackApiException {
        ChatAppendStreamResponse response;
        if (streamTs == null) {
            response = toAppendResponse(startStream(buffer.toString()));
        } else {
            response = appendStream(buffer.toString());
        }
        buffer.setLength(0);
        return response;
    }

    private ChatStartStreamResponse startStream(String markdownText) throws IOException, SlackApiException {
        ChatStartStreamResponse response = client.chatStartStream(ChatStartStreamRequest.builder()
                .channel(channel)
                .threadTs(threadTs)
                .recipientTeamId(recipientTeamId)
                .recipientUserId(recipientUserId)
                .iconEmoji(iconEmoji)
                .iconUrl(iconUrl)
                .username(username)
                .markdownText(markdownText)
                .build());

        if (!response.isOk() || response.getTs() == null) {
            SlackChatStreamException ex = new SlackChatStreamException("Failed to start stream: " + response.getError());
            ex.setStartResponse(response);
            throw ex;
        }

        streamTs = response.getTs();
        state = StreamState.IN_PROGRESS;
        return response;
    }

    private ChatAppendStreamResponse appendStream(String markdownText) throws IOException, SlackApiException {
        ChatAppendStreamResponse response = client.chatAppendStream(ChatAppendStreamRequest.builder()
                .channel(channel)
                .ts(streamTs)
                .markdownText(markdownText)
                .build());

        if (!response.isOk()) {
            SlackChatStreamException ex = new SlackChatStreamException("Failed to append to stream: " + response.getError());
            ex.getAppendResponses().add(response);
            throw ex;
        }
        return response;
    }

    static ChatAppendStreamResponse toAppendResponse(ChatStartStreamResponse startResponse) {
        ChatAppendStreamResponse response = new ChatAppendStreamResponse();
        response.setOk(startResponse.isOk());
        response.setChannel(startResponse.getChannel());
        response.setTs(startResponse.getTs());
        response.setWarning(startResponse.getWarning());
        response.setError(startResponse.getError());
        return response;
    }
}
