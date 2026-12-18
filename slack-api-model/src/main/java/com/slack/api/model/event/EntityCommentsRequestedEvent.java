package com.slack.api.model.event;

import lombok.Data;

/**
 * This event is sent to your app when a user opens the comments tab of a Work Object flexpane, refreshes the comments, or requests the next page of comments
 * <p>
 * https://docs.slack.dev/reference/events/entity_comments_requested
 */
@Data
public class EntityCommentsRequestedEvent implements Event {

    public static final String TYPE_NAME = "entity_comments_requested";

    private final String type = TYPE_NAME;
    private String user;
    private EntityDetailsRequestedEvent.ExternalRef externalRef;
    private String entityUrl;
    private EntityDetailsRequestedEvent.Link link;
    private String cursor;
    private Integer limit;
    private String threadRootId;
    private String eventTs;
    private String triggerId;
}
