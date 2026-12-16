package com.slack.api.methods.request.admin.usergroups;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/admin.usergroups.create
 */
@Data
@Builder
public class AdminUsergroupsCreateRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * Unique name for the usergroup
     */
    private String name;

    /**
     * Optional handle used to mention the usergroup in channel, must be unique
     */
    private String handle;

    /**
     * Optional purpose that describes what the usergroup is about
     */
    private String purpose;

    /**
     * Configure whether or not this usergroup should be visible in the client. On an Enterprise+ workspace usergroups are always visible, so `false` is rejected with `restricted_action`.
     */
    private Boolean isVisible;

}
