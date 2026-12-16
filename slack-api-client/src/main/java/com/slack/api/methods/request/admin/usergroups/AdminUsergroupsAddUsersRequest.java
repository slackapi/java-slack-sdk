package com.slack.api.methods.request.admin.usergroups;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.usergroups.addUsers
 */
@Data
@Builder
public class AdminUsergroupsAddUsersRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * ID of the usergroup to add users to
     */
    private String id;

    /**
     * The encoded user IDs to add to the usergroup, provided as a JSON array or a comma-separated string.
     */
    private List<String> users;

}
