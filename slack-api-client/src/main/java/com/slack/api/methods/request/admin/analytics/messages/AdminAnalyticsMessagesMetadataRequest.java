package com.slack.api.methods.request.admin.analytics.messages;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/admin.analytics.messages.metadata
 */
@Data
@Builder
public class AdminAnalyticsMessagesMetadataRequest implements SlackApiRequest {

    private String token;

    /**
     * Channel ID for channel containing the messages to query.
     */
    private String channel;

    /**
     * Oldest timestamp to include in the results
     */
    private String oldestTs;

    /**
     * Most recent timestamp to include in the results. If not passed, defaults to current time.
     */
    private String latestTs;

    /**
     * Paginate through collections of data by setting the `cursor` parameter to a `next_cursor` attribute returned by a previous request's `response_metadata`. Default value fetches the first "page" of the collection. See [pagination](https://docs.slack.dev/apis/web-api/pagination) for more detail.
     */
    private String cursor;

}
