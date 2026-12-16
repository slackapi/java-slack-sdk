package com.slack.api.methods.request.admin.apps.permissions;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.apps.permissions.add
 */
@Data
@Builder
public class AdminAppsPermissionsAddRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * Encoded ID of the app
     */
    private String appId;

    /**
     * List of user IDs to allow for named_entities visibility
     */
    private List<String> userIds;

    /**
     * List of encoded usergroup IDs
     */
    private List<String> usergroupIds;

    /**
     * List of encoded channel IDs to add to the channel restriction list. Interpretation depends on the app's `channel_restriction_mode`, which is configured via the `admin.apps.permissions.set` method.
     */
    private List<String> channelIds;

}
