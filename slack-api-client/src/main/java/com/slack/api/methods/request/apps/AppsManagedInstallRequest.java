package com.slack.api.methods.request.apps;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/apps.managedInstall
 */
@Data
@Builder
public class AppsManagedInstallRequest implements SlackApiRequest {

    /**
     * A user token or bot token issued to the manager app. A bot token can only reinstall a managed app that's already installed.
     */
    private String token;

    /**
     * The ID of the app.
     */
    private String appId;

    /**
     * When called with an org token, one can specify a single workspace within that org to create a grant on, or provide the enterprise ID to grant to all workspaces. Mutually exclusive with `team_ids`. This field will be ignored if the API call is sent using a workspace-level token.
     */
    private String teamId;

    /**
     * When called with an org token, the workspaces within that org to create grants on. Workspace IDs only: unlike `team_id`, an enterprise ID is rejected, so this argument can never fan the install out to the whole org and never marks the app for future workspaces. Mutually exclusive with `team_id`. Ignored if the API call is sent using a workspace-level token.
     */
    private List<String> teamIds;

    /**
     * Only applies when the install grants the app to every workspace in the org (an org token with no `team_id`, or the enterprise ID passed as `team_id`). By default such an install also marks the app to be granted automatically on workspaces created later. Set to `true` to grant only the workspaces that exist now, leaving later ones to a subsequent `apps.managedInstall` call. Ignored when `team_id` names a single workspace or when `team_ids` is used, neither of which grants future workspaces.
     */
    private Boolean excludeFutureWorkspaces;

    /**
     * List of bot scopes to request for the managed app. Must be a subset of the app's configured bot scopes. Defaults to all configured bot scopes if omitted.
     */
    private List<String> botScopes;

    /**
     * List of user scopes to request for the managed app, for a user token issued to the calling user. Must be a subset of the app's configured user scopes. Defaults to all configured user scopes if omitted. Only for manager apps enabled for user scopes, and only with a user token: rejected with `user_scopes_not_allowed_for_bot_token` on a bot token.
     */
    private List<String> userScopes;

    /**
     * Set to `true` to file an admin approval request for the calling user when the install would return `app_approval_request_eligible`; returns `app_approval_request_pending` with `request_id` instead. Scope and app errors are checked first. User tokens only.
     */
    private Boolean requestApproval;

    /**
     * Reason shown to admins on the request filed by `request_approval`. Plain text: `&lt;` and `&gt;` are rejected. Defaults to one naming the manager app and the user.
     */
    private String approvalRequestReason;

}
