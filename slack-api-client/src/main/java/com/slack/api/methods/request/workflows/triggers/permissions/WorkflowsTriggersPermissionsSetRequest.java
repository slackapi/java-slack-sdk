package com.slack.api.methods.request.workflows.triggers.permissions;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/workflows.triggers.permissions.set
 */
@Data
@Builder
public class WorkflowsTriggersPermissionsSetRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * Encoded ID of the trigger
     */
    private String triggerId;

    /**
     * The type of permission that defines who can run a trigger
     * Acceptable values: `everyone`, `app_collaborators`, `named_entities`
     */
    private String permissionType;

    /**
     * List of encoded user IDs
     */
    private List<String> userIds;

    /**
     * List of encoded channel IDs
     */
    private List<String> channelIds;

    /**
     * List of encoded workspace IDs
     */
    private List<String> teamIds;

    /**
     * List of encoded organization IDs
     */
    private List<String> orgIds;

}
