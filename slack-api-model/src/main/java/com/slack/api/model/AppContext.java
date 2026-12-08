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
        /**
         * slack#/types/channel_id, slack#/types/canvas_id, slack#/types/list_id or slack#/types/message_context
         */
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
