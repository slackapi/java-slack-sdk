package com.slack.api.methods.request.apps;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/apps.disconnectManager
 */
@Data
@Builder
public class AppsDisconnectManagerRequest implements SlackApiRequest {

    /**
     * A manager app token, either its user token or its bot token. This method can only disconnect apps that are currently managed by the calling manager app and that are reachable from this token: a token on an org, or on a workspace that belongs to an org, reaches apps developed in that org; a token on a standalone workspace reaches only apps developed on that workspace.
     */
    private String token;

    /**
     * The ID of the managed app to disconnect from its manager.
     */
    private String appId;

}
