package com.slack.api.app_backend.events.handler;

import com.slack.api.app_backend.events.EventHandler;
import com.slack.api.app_backend.events.payload.ManagedAppDeletedPayload;
import com.slack.api.model.event.ManagedAppDeletedEvent;

public abstract class ManagedAppDeletedHandler extends EventHandler<ManagedAppDeletedPayload> {

    @Override
    public String getEventType() {
        return ManagedAppDeletedEvent.TYPE_NAME;
    }
}
