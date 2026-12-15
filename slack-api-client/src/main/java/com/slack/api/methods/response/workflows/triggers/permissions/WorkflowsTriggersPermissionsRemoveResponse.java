package com.slack.api.methods.response.workflows.triggers.permissions;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ErrorResponseMetadata;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class WorkflowsTriggersPermissionsRemoveResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private ErrorResponseMetadata responseMetadata;
    private transient Map<String, List<String>> httpResponseHeaders;

    private String permissionType;
    private List<String> userIds;
    private List<String> channelIds;
    private List<String> teamIds;
    private List<String> orgIds;
}
