package com.slack.api.methods.request.admin.workflows;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.workflows.search
 */
@Data
@Builder
public class AdminWorkflowsSearchRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes.
     */
    private String token;

    private String appId;
    private List<String> collaboratorIds;
    private String cursor;
    private Integer limit;
    private Boolean noCollaborators;
    private Integer numTriggerIds;
    private String query;
    private String sort;
    private String sortDir;
    private String source;

    /**
     * Filter workflows by their Sales Elevate status
     */
    private Boolean isSalesElevate;

    /**
     * Only include workflows with this trigger type
     */
    private String triggerTypeId;

    /**
     * Filter workflows by their published status
     * Acceptable values: `all`, `published`, `unpublished`
     */
    private String publishStatus;

    /**
     * Only include workflows that use all of the provided step function ids
     */
    private List<String> stepFunctionIds;
}
