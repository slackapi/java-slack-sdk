package com.slack.api.methods.request.admin.conversations;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.conversations.kick
 */
@Data
@Builder
public class AdminConversationsKickRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * ID of conversation to remove users from.
     */
    private String channelId;

    /**
     * The users to remove from the channel.
     */
    private List<String> userIds;

}
