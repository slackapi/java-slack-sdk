package com.slack.api.methods.request.todos;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/todos.create
 */
@Data
@Builder
public class TodosCreateRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * Plain-text title for the to-do, between 1 and 500 characters. Required for a free-text to-do. Optional for a message-sourced to-do (`channel_id` + `message_ts`), whose title is the source message's preview text; a `title` passed with one is ignored.
     */
    private String title;

    /**
     * When the to-do is due, as a Unix timestamp in seconds. Omit to create a to-do with no due date. Timestamps below 2 are reserved internally and are rejected, and so are timestamps above 4294967295 (a timestamp in milliseconds, usually).
     */
    private Long dateDue;

    /**
     * Channel of the source message. Provide together with message_ts to create a message-sourced to-do; omit both for a free-text to-do.
     */
    private String channelId;

    /**
     * Timestamp of the source message. Provide together with `channel_id`; passing only one of the two returns `invalid_arguments`.
     */
    private String messageTs;

}
