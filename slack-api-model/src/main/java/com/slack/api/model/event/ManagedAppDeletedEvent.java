package com.slack.api.model.event;

import lombok.Data;

/**
 * A managed app was deleted
 * <p>
 * https://docs.slack.dev/reference/events/managed_app_deleted
 */
@Data
public class ManagedAppDeletedEvent implements Event {

    public static final String TYPE_NAME = "managed_app_deleted";

    private final String type = TYPE_NAME;
    private String appId;
    private String eventTs;
}
