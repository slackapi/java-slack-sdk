package com.slack.api.methods.request.admin.apps;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/admin.apps.approve
 */
@Data
@Builder
public class AdminAppsApproveRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes.
     */
    private String token;

    /**
     * The id of the app to approve.
     */
    private String appId;

    /**
     * The id of the request to approve.
     */
    private String requestId;

    /**
     * The ID of the enterprise to approve the app on
     */
    private String enterpriseId;

    /**
     * The ID of the workspace to approve the app on
     */
    private String teamId;

    /**
     * Auto-create an Admin-Approved App automation rule that pre-approves future child app installs from this manager app.
     */
    private Boolean allowChildAutoInstall;

    /**
     * User scopes to approve for the app
     */
    private String userScopes;

    /**
     * Bot scopes to approve for the app
     */
    private String botScopes;

}
