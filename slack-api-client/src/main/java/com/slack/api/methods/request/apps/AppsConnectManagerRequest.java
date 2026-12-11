package com.slack.api.methods.request.apps;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/apps.connectManager
 */
@Data
@Builder
public class AppsConnectManagerRequest implements SlackApiRequest {

    /**
     * A manager app user token. The user it belongs to must be an owner of the app named by app_id. The token must be on the manager app's own org (or, for a manager app developed on a standalone workspace, that workspace). Within it, a token on an org, or on a workspace that belongs to an org, can connect any app developed in that org; a token on a standalone workspace can only connect apps developed on that workspace.
     */
    private String token;

    /**
     * The ID of the app to connect to the calling manager app.
     */
    private String appId;

}
