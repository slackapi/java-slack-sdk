package com.slack.api.methods.request.admin.conversations;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.conversations.bulkSetExcludeFromSlackAi
 */
@Data
@Builder
public class AdminConversationsBulkSetExcludeFromSlackAiRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * An array of channel IDs to exclude from Slack AI.
     */
    private List<String> channelIds;

    /**
     * Whether the channels should be excluded from Slack AI.
     */
    private Boolean exclude;

}
