package com.slack.api.methods.response.admin.workflows.triggers.types.permissions;

import com.slack.api.methods.SlackApiTextResponse;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AdminWorkflowsTriggersTypesPermissionsLookupResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private transient Map<String, List<String>> httpResponseHeaders;

    private Map<String, TriggerTypePermissions> permissions;
    private Map<String, TriggerTypeMetadata> metadata;

    @Data
    public static class TriggerTypePermissions {
        private String permission;
        private List<String> userIds;
        private List<String> teamIds;
        private List<String> orgIds;
        private Map<String, Permission> permissions;
    }

    @Data
    public static class Permission {
        private String permission;
        private List<String> userIds;
        private List<String> teamIds;
        private List<String> orgIds;
    }

    @Data
    public static class TriggerTypeMetadata {
        private Integer dateReleased;
        private Integer workflowsUsing;
        private Boolean availableInWorkflowBuilder;
    }
}
