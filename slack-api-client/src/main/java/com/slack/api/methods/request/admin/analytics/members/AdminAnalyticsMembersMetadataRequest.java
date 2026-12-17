package com.slack.api.methods.request.admin.analytics.members;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.analytics.members.metadata
 */
@Data
@Builder
public class AdminAnalyticsMembersMetadataRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * Also return members deactivated on or after this day, as `YYYY-MM-DD` in UTC. Without it, only active members are returned.
     */
    private String includeDeactivatedSince;

    /**
     * Workspace ID to scope the results to. With an organization-level token, omit it for organization-wide results. A workspace-level token may only pass its own workspace.
     */
    private String teamId;

    /**
     * Comma-separated list of member types to include. Omit to include every member type.
     * Acceptable values: `regular_members`, `single_channel_guests`, `multi_channel_guests`, `frontline_members`,
     * `org_owners`, `org_admins`, `workspace_owners`, `workspace_admins`, `invited`.
     */
    private List<String> memberTypes;

    /**
     * Space-delimited search terms matched against member names, and against email addresses when the organization shows them. When the organization hides email addresses, or hides guest email addresses, the search does not match on email at all, so a hidden address cannot be recovered by searching for it. Only matching members are returned.
     */
    private String query;

    /**
     * Paginate through collections of data by setting the `cursor` parameter to a `next_cursor` attribute returned by a previous request's `response_metadata`. Default value fetches the first "page" of the collection.
     */
    private String cursor;

    /**
     * Maximum number of members to return. Max allowed is 500.
     */
    private Integer limit;

}
