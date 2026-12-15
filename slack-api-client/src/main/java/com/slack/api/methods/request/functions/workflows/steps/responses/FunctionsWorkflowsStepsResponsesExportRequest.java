package com.slack.api.methods.request.functions.workflows.steps.responses;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/functions.workflows.steps.responses.export
 */
@Data
@Builder
public class FunctionsWorkflowsStepsResponsesExportRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * The ID of the OpenForm step to export.
     */
    private String stepId;

    /**
     * The workflow ID, starts with Wf*
     */
    private String workflowId;

    /**
     * The workflow encoded ID or workflow reference
     */
    private String workflow;

    /**
     * The app tied to the workflow reference.
     */
    private String workflowAppId;

}
