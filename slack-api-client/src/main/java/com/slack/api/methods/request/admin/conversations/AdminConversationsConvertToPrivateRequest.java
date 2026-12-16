package com.slack.api.methods.request.admin.conversations;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/admin.conversations.convertToPrivate
 */
@Data
@Builder
public class AdminConversationsConvertToPrivateRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes.
     */
    private String token;

    /**
     * The channel to convert to private.
     */
    private String channelId;

    /**
     * Name of private channel to create. Only respected when converting an MPIM.
     */
    private String name;

}
