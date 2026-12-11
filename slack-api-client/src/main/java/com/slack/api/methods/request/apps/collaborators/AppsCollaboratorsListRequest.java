package com.slack.api.methods.request.apps.collaborators;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/apps.collaborators.list
 */
@Data
@Builder
public class AppsCollaboratorsListRequest implements SlackApiRequest {

    /**
     * A user token issued to the manager app, or a configuration token. With a manager app's token, this method only works on apps the manager app manages. A configuration token skips that check and works on any app its user can manage.
     */
    private String token;

    /**
     * The ID of the app to list collaborators for.
     */
    private String appId;

    /**
     * The maximum number of items to return. Must be between 1 - 1000 both inclusive.
     */
    private Integer limit;

    /**
     * Set `cursor` to `next_cursor` returned by the previous call to list items in the next page
     */
    private String cursor;

}
