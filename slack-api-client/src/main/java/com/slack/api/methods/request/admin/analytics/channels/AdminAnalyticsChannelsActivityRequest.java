package com.slack.api.methods.request.admin.analytics.channels;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.analytics.channels.activity
 */
@Data
@Builder
public class AdminAnalyticsChannelsActivityRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * The day to report on, as `YYYY-MM-DD` in UTC. Each metric counts that day's activity. Defaults to the most recent day with data. The response's `available_date_range` gives the earliest and latest days you can request.
     */
    private String date;

    /**
     * Workspace ID to scope the results to. With an organization-level token, omit it for organization-wide results. A workspace-level token may only pass its own workspace.
     */
    private String teamId;

    /**
     * Which channels to include: `public` (the default), `private`, or `all`. `private` and `all` need permission to view private channel analytics.
     */
    private String privacy;

    /**
     * Comma-separated list of channel IDs to return, up to 500. Use `admin.analytics.channels.metadata`, which supports searching by name, to find them. Slack Connect channels count as channels of each organization connected to them. IDs that are not channels of the token's organization or workspace, such as a channel of another organization, a group direct message, or an ID that is not a channel, are left out of the results, as are channels outside `team_id` or `privacy`. If none of the IDs is a channel of the token's organization or workspace, the method returns `invalid_arguments`. Omit to return every channel.
     */
    private List<String> channelIds;

    /**
     * Paginate through collections of data by setting the `cursor` parameter to a `next_cursor` attribute returned by a previous request's `response_metadata`. Default value fetches the first "page" of the collection.
     */
    private String cursor;

    /**
     * Maximum number of channels to return. Max allowed is 500. A page can hold fewer, even none, before the last one; keep paging while `response_metadata.next_cursor` is present.
     */
    private Integer limit;

}
