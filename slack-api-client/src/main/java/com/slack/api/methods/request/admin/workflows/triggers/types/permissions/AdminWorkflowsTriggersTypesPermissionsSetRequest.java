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
     * Authentication token bearing required scopes.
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
     * List of user IDs to allow for named_entities visibility (max 50 items)
     */
    private List<String> userIds;

    /**
     * List of workspace IDs to allow access (max 50 items)
     */
    private List<String> teamIds;

    /**
     * List of enterprise IDs to allow access
     */
    private List<String> orgIds;

    /**
     * Permissions keyed by permission type: trigger_type, private_channel_access, private_channel_message_access or agent_task
     */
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
        private List<String> teamIds;
        private List<String> orgIds;
    }

}
