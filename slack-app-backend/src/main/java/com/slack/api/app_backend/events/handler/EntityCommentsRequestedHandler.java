package com.slack.api.app_backend.events.handler;

import com.slack.api.app_backend.events.EventHandler;
import com.slack.api.app_backend.events.payload.EntityCommentsRequestedPayload;
import com.slack.api.model.event.EntityCommentsRequestedEvent;

public abstract class EntityCommentsRequestedHandler extends EventHandler<EntityCommentsRequestedPayload> {

    @Override
    public String getEventType() {
        return EntityCommentsRequestedEvent.TYPE_NAME;
    }
}
