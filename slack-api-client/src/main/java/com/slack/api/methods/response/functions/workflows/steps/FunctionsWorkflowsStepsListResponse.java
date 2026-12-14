package com.slack.api.methods.response.functions.workflows.steps;

import com.slack.api.methods.SlackApiTextResponse;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class FunctionsWorkflowsStepsListResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private transient Map<String, List<String>> httpResponseHeaders;

    private List<StepVersion> stepsVersions;

    @Data
    public static class StepVersion {
        private String title;
        private String workflowId;
        private String stepId;
        private Boolean isDeleted;
        private String workflowVersionCreated;
        private Map<String, Object> inputs;
    }
}
