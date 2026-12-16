package com.slack.api.methods.request.admin.apps.permissions;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.apps.permissions.set
 */
@Data
@Builder
public class AdminAppsPermissionsSetRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * Encoded ID of the app
     */
    private String appId;

    /**
     * The type of permission that defines who can access the app
     */
    private String permissionType;

    /**
     * List of user IDs to allow for named_entities visibility
     */
    private List<String> userIds;

    /**
     * List of encoded usergroup IDs the permission applies to. With named_entities the listed groups may access the app; with named_entities_exclude they may not
     */
    private List<String> usergroupIds;

    /**
     * The mode that defines where the app can be used in channels
     */
    private String channelRestrictionMode;

    /**
     * List of encoded channel IDs for channel restrictions. Semantics depend on channel_restriction_mode: allowlist for specific_channels, exclusion list for all_channels_except
     */
    private List<String> channelIds;

}
