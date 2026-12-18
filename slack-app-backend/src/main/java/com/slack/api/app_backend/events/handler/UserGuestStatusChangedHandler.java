package com.slack.api.app_backend.events.handler;

import com.slack.api.app_backend.events.EventHandler;
import com.slack.api.app_backend.events.payload.UserGuestStatusChangedPayload;
import com.slack.api.model.event.UserGuestStatusChangedEvent;

public abstract class UserGuestStatusChangedHandler extends EventHandler<UserGuestStatusChangedPayload> {

    @Override
    public String getEventType() {
        return UserGuestStatusChangedEvent.TYPE_NAME;
    }
}
