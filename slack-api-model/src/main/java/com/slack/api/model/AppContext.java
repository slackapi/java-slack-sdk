package com.slack.api.model;

import lombok.Data;

import java.util.List;

/**
 * What the user is currently viewing, sent to agent apps that subscribe to the app_context_changed event.
 * <p>
 * https://docs.slack.dev/reference/events/app_context_changed
 */
@Data
public class AppContext {

    /**
     * The entities the user is viewing, ordered by relevance.
     */
    private List<Entity> entities;

    @Data
    public static class Entity {
        public static final String TYPE_CHANNEL_ID = "slack#/types/channel_id";
        public static final String TYPE_CANVAS_ID = "slack#/types/canvas_id";
        public static final String TYPE_LIST_ID = "slack#/types/list_id";
        public static final String TYPE_MESSAGE_CONTEXT = "slack#/types/message_context";

        private String type;
        private EntityValue value;
        private String teamId;
        private String enterpriseId;
    }

    @Data
    public static class EntityValue {
        /**
         * The channel, canvas or list ID.
         */
        private String stringValue;
        /**
         * The message timestamp of a slack#/types/message_context entity.
         */
        private String messageTs;
        /**
         * The channel ID of a slack#/types/message_context entity.
         */
        private String channelId;
    }
}
