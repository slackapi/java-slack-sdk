package com.slack.api.methods.request.chat;

import com.slack.api.methods.SlackApiRequest;
import com.slack.api.model.chunk.Chunk;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/chat.startStream
 */
@Data
@Builder
public class ChatStartStreamRequest implements SlackApiRequest {

    /**
     * Authentication token. Requires scope: `chat:write`
     */
    private String token;

    /**
     * An encoded ID that represents a channel, thread, or DM.
     */
    private String channel;

    /**
     * Provide another message's `ts` value to reply to. Omit it to stream a top-level message instead of a thread reply; this is only supported in channels where the whole channel is one session, such as Slack Code, and returns `invalid_thread_ts` elsewhere. Passing `"0"` is equivalent to omitting it.
     */
    private String threadTs;

    /**
     * Accepts message text formatted in markdown. Limit this field to 12,000 characters.
     */
    private String markdownText;

    /**
     * Array of streaming chunks. Can include markdown text chunk objects, task update chunk objects, plan update chunks, or blocks chunks.
     */
    private List<Chunk> chunks;

    /**
     * The encoded ID of the user to receive the streaming text. Required when streaming to channels.
     */
    private String recipientUserId;

    /**
     * The encoded ID of the team the user receiving the streaming text belongs to. Required when streaming to channels.
     */
    private String recipientTeamId;

    /**
     * Specifies how tasks are displayed in the message. `timeline` task updates render as individual task cards interleaved with streamed text. `plan` task updates render together in a plan block.
     */
    private String taskDisplayMode;

    /**
     * Emoji to use as the icon for this message. Overrides icon_url.
     */
    private String iconEmoji;

    /**
     * Image URL to use as the icon for this message.
     */
    private String iconUrl;

    /**
     * The bot's username to display.
     */
    private String username;
}
