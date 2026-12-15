package com.slack.api.methods.request.workflows.triggers.permissions;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/workflows.triggers.permissions.list
 */
@Data
@Builder
public class WorkflowsTriggersPermissionsListRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * Encoded ID of the trigger
     */
    private String triggerId;

}
