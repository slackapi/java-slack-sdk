package com.slack.api.methods.request.admin.usergroups;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/admin.usergroups.update
 */
@Data
@Builder
public class AdminUsergroupsUpdateRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * ID of the usergroup to update
     */
    private String id;

    /**
     * The name of the group.
     */
    private String name;

    /**
     * The handle used for mentioning the group in a channel, must be unique.
     */
    private String handle;

    /**
     * The usergroup's purpose or description.
     */
    private String description;

    /**
     * Configure whether or not this usergroup should be visible in the client. On an Enterprise+ workspace usergroups are always visible, so `false` is rejected with `restricted_action`.
     */
    private Boolean isVisible;

}
