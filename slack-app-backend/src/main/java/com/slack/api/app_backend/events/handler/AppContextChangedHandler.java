package com.slack.api.app_backend.events.handler;

import com.slack.api.app_backend.events.EventHandler;
import com.slack.api.app_backend.events.payload.AppContextChangedPayload;
import com.slack.api.model.event.AppContextChangedEvent;

public abstract class AppContextChangedHandler extends EventHandler<AppContextChangedPayload> {

    @Override
    public String getEventType() {
        return AppContextChangedEvent.TYPE_NAME;
    }
}
