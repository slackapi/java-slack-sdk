package com.slack.api.methods.request.admin.conversations;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.conversations.bulkSetProperties
 */
@Data
@Builder
public class AdminConversationsBulkSetPropertiesRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * An array of channel IDs on which to set the property.
     */
    private List<String> channelIds;

    /**
     * The property for this channel in a key value format. Only one property can be updated at a time
     */
    private String property;

}
