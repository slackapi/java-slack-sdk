package com.slack.api.methods.request.admin.analytics.messages;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/admin.analytics.messages.activity
 */
@Data
@Builder
public class AdminAnalyticsMessagesActivityRequest implements SlackApiRequest {

    private String token;

    /**
     * Channel ID for channel of the message activity to query.
     */
    private String channel;

    /**
     * Oldest timestamp to include in the results. Defaults to 7 days before current time. If not passed while still passing the `latest_ts` parameter, defaults to 7 days before `latest_ts`.
     */
    private String oldestTs;

    /**
     * Most recent timestamp to include in results. Defaults to current time. If not passed while still passing the `oldest_ts` parameter, defaults to 7 days after `oldest_ts`.
     */
    private String latestTs;

    /**
     * Paginate through collections of data by setting the `cursor` parameter to a `next_cursor` attribute returned by a previous request's `response_metadata`. Default value fetches the first "page" of the collection.
     */
    private String cursor;

    /**
     * Maximum number of entries to return. Defaults to 50 if not passed. Max allowed is 100.
     */
    private Integer limit;

}
