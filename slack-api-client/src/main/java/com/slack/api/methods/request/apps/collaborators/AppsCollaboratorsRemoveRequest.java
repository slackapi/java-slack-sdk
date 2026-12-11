package com.slack.api.methods.request.apps.collaborators;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/apps.collaborators.remove
 */
@Data
@Builder
public class AppsCollaboratorsRemoveRequest implements SlackApiRequest {

    /**
     * A user token issued to the manager app, or a configuration token. With a manager app's token, this method only works on apps the manager app manages. A configuration token skips that check and works on any app its user can manage.
     */
    private String token;

    /**
     * The ID of the app the user is a collaborator on.
     */
    private String appId;

    /**
     * The ID of the user to remove as a collaborator.
     */
    private String userId;

}
