package com.slack.api.methods.request.admin.workflows.triggers.types.permissions;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.workflows.triggers.types.permissions.lookup
 */
@Data
@Builder
public class AdminWorkflowsTriggersTypesPermissionsLookupRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * The trigger type IDs for which to get the permissions.
     */
    private List<String> triggerTypeIds;

}
