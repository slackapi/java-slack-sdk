package com.slack.api.methods.request.apps.managed.team_access;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/apps.managed.teamAccess.revoke
 */
@Data
@Builder
public class AppsManagedTeamAccessRevokeRequest implements SlackApiRequest {

    /**
     * An org-level user token or bot token issued to the manager app.
     */
    private String token;

    /**
     * Encoded ID of the managed app to revoke workspace access from. Must be an app the calling manager app manages.
     */
    private String appId;

    /**
     * The workspaces to revoke the app's access on. Workspace IDs only: an enterprise ID is rejected, so this method can never revoke the app across the whole org, and it never clears the org-wide install or the setting that grants workspaces created later. A workspace the app has no grant on is accepted and ignored, so the same request can safely be sent again.
     */
    private List<String> teamIds;

    /**
     * Set to `true` to also stop the app being granted automatically on workspaces created later. An org-wide `apps.managedInstall` marks the app for that, and revoking workspaces does not undo it, so an app revoked everywhere otherwise comes back on the next workspace the org creates. Applied before any grant is removed, so a failed request leaves the app's current grants untouched and is safe to retry.
     */
    private Boolean excludeFutureWorkspaces;

}
