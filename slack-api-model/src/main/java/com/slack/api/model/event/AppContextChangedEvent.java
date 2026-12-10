package com.slack.api.model.event;

import com.slack.api.model.AppContext;
import lombok.Data;

/**
 * The context changed while an app was visible.
 * <p>
 * https://docs.slack.dev/reference/events/app_context_changed
 */
@Data
public class AppContextChangedEvent implements Event {

    public static final String TYPE_NAME = "app_context_changed";

    private final String type = TYPE_NAME;
    private String channel;
    private String user;
    private AppContext context;
    private String eventTs;
}
