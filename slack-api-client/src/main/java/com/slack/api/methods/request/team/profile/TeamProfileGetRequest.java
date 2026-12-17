package com.slack.api.methods.request.team.profile;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/team.profile.get
 */
@Data
@Builder
public class TeamProfileGetRequest implements SlackApiRequest {

    /**
     * Authentication token. Requires scope: `users.profile:read`
     */
    private String token;

    /**
     * Filter by visibility.
     */
    private String visibility;

    /**
     * @deprecated Slack does not use this, including for org-wide apps.
     */
    @Deprecated
    private String teamId;

}