package com.slack.api.model.event;

import com.slack.api.model.User;
import lombok.Data;

/**
 * A user's guest status changed.
 * <p>
 * https://docs.slack.dev/reference/events/user_guest_status_changed
 */
@Data
public class UserGuestStatusChangedEvent implements Event {

    public static final String TYPE_NAME = "user_guest_status_changed";

    private final String type = TYPE_NAME;
    private User user;
    private Integer cacheTs;
    private String eventTs;
}
