package com.slack.api.methods.request.admin.usergroups;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.usergroups.removeTeams
 */
@Data
@Builder
public class AdminUsergroupsRemoveTeamsRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * An encoded usergroup (IDP Group) ID.
     */
    private String usergroupId;

    /**
     * A comma separated list of encoded team (workspace) IDs. Each workspace MUST belong to the organization associated with the token.
     */
    private List<String> teamIds;

}
