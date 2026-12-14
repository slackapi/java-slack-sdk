package com.slack.api.methods.request.admin.analytics.channels;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/admin.analytics.channels.metadata
 */
@Data
@Builder
public class AdminAnalyticsChannelsMetadataRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * Workspace ID to scope the results to. With an organization-level token, omit it for organization-wide results. A workspace-level token may only pass its own workspace.
     */
    private String teamId;

    /**
     * Which channels to include: `public` (the default), `private`, or `all`. `private` and `all` need permission to view private channel analytics.
     */
    private String privacy;

    /**
     * Space-delimited search terms matched against channel names. Only matching channels are returned.
     */
    private String query;

    /**
     * Paginate through collections of data by setting the `cursor` parameter to a `next_cursor` attribute returned by a previous request's `response_metadata`. Default value fetches the first "page" of the collection.
     */
    private String cursor;

    /**
     * Maximum number of channels to return. Max allowed is 500. A page can hold fewer, even none, before the last one; keep paging while `response_metadata.next_cursor` is present.
     */
    private Integer limit;

}
