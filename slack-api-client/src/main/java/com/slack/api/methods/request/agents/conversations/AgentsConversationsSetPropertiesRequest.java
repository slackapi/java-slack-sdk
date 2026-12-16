package com.slack.api.methods.request.agents.conversations;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/agents.conversations.setProperties
 */
@Data
@Builder
public class AgentsConversationsSetPropertiesRequest implements SlackApiRequest {

    private String token;

    /**
     * ID of the code channel to update.
     */
    private String channelId;

    /**
     * New display title for the agent session.
     */
    private String title;

    /**
     * New status for the agent session.
     * Acceptable values: `active`, `processing`, `suspended`, `closed`
     */
    private String status;

    /**
     * Code channel properties to set. Only provided fields are updated.
     */
    private CodeChannel codeChannel;

    /**
     * Agent resource properties to set. Only provided fields are updated.
     */
    private AgentResource agentResource;

    @Data
    @Builder
    public static class CodeChannel {
        private List<ContextBarItem> contextBarItems;
        private SummaryMessage summaryMessage;

        /**
         * The PR status of the channel as a whole, a rollup of all of its pull requests: open, draft, merged, closed,
         * or blocked, or an empty string to clear it. Your app sets it, and Slack never changes it.
         */
        private String prStatus;
    }

    @Data
    @Builder
    public static class ContextBarItem {
        private String key;
        private String label;
        private String icon;
        private String url;
        private String itemType;
    }

    @Data
    @Builder
    public static class SummaryMessage {
        private String messageTs;
        private String threadTs;
    }

    @Data
    @Builder
    public static class AgentResource {
        private String url;
        private String resourceType;
        private String title;
        private String provider;
    }

}
