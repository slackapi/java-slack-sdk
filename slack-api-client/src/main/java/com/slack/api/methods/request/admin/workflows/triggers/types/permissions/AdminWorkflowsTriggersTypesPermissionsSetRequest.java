package com.slack.api.methods.request.admin.workflows.triggers.types.permissions;

import com.slack.api.methods.SlackApiRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * https://docs.slack.dev/reference/methods/admin.workflows.triggers.types.permissions.set
 */
@Data
@Builder
public class AdminWorkflowsTriggersTypesPermissionsSetRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * The trigger type ID for which to set the permissions
     */
    private String id;

    /**
     * The function visibility
     */
    private String visibility;

    /**
     * List of user IDs to allow for named_entities visibility
     */
    private List<String> userIds;

    private Permissions permissions;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Permissions {
        private Map<String, Permission> permissions;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Permission {
        private String visibility;
        private List<String> userIds;
    }

}
