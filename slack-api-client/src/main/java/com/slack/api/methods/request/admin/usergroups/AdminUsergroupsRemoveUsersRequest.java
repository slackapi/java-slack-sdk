package com.slack.api.methods.request.admin.usergroups;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.usergroups.removeUsers
 */
@Data
@Builder
public class AdminUsergroupsRemoveUsersRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * ID of the usergroup to remove users from
     */
    private String id;

    /**
     * The encoded user IDs to remove from the usergroup, provided as a JSON array or a comma-separated string.
     */
    private List<String> users;

}
