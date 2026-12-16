package com.slack.api.methods.request.apps.managed.permissions;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/apps.managed.permissions.set
 */
@Data
@Builder
public class AppsManagedPermissionsSetRequest implements SlackApiRequest {

    /**
     * A user token or bot token issued to the manager app. Either way, this method can only set permissions for apps that were created by that manager app.
     */
    private String token;

    /**
     * Encoded ID of the managed app to configure
     */
    private String appId;

    /**
     * Who can interact with the app. Use everyone to allow all members, or app_owner to restrict access to the app's owner.
     */
    private String permissions;

    /**
     * The members who may interact with the app. With specific_users, pass user_ids, usergroup_ids, or both; neither is allowed with any other value. The lists don't include the app's owner unless you list them. user_ids and usergroup_ids together may hold at most 200 entries.
     */
    private List<String> userIds;

    /**
     * The user groups whose members may interact with the app. Each must be an org-level or IdP-synced user group in the app's organization. Allowed only with specific_users, alongside or instead of user_ids, and only in Enterprise orgs.
     */
    private List<String> usergroupIds;

}
