package com.slack.api.methods.request.admin.analytics.slackbot;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/admin.analytics.slackbot.skills
 */
@Data
@Builder
public class AdminAnalyticsSlackbotSkillsRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * The date to retrieve the analytics data for, expressed as `YYYY-MM-DD` in UTC. If not provided, defaults to the latest date with available data. The response's `available_date_range` gives the earliest and latest dates you can request.
     */
    private String date;

    /**
     * Paginate through collections of data by setting the `cursor` parameter to a `next_cursor` attribute returned by a previous request's `response_metadata`. Default value fetches the first "page" of the collection.
     */
    private String cursor;

    /**
     * Maximum number of skill entries to return per page, counted across all rows. Defaults to 500. Max allowed is 1000.
     */
    private Integer limit;

}
