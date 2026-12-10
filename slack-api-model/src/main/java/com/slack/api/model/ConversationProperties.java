package com.slack.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConversationProperties {

    private Canvas canvas;
    private PostingRestrictedTo postingRestrictedTo;
    private ThreadsRestrictedTo threadsRestrictedTo;
    private Boolean huddlesRestricted;
    private Boolean atHereRestricted;
    private Boolean atChannelRestricted;
    private List<Tab> tabs;
    private List<Tabz> tabz;
    private MeetingNotes meetingNotes;
    private String useCase;
    private List<ChannelWorkflow> channelWorkflows;
    private Boolean isDormant;
    private Boolean hasSlackConnectInviteCreated;
    private RecordChannel recordChannel;
    private CodeChannel codeChannel;
    private AgentSession agentSession;
    private Boolean isChannelSetupEligible;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PostingRestrictedTo {
        private List<String> type;
        private List<String> user;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ThreadsRestrictedTo {
        private List<String> type;
        private List<String> user;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Canvas {
        private String fileId;
        private String quipThreadId;
        private Boolean isEmpty;
        private Boolean isMigrated;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Tab {
        private String id;
        private String label;
        private String type;
        private TabData data;
        private Boolean isDisabled;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Tabz {
        private String id;
        private String label;
        private String type;
        private TabData data;
        private Boolean isDisabled;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MeetingNotes {
        private String fileId;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TabData {
        private String fileId;
        private String viewId;
        private String accessLevel;
        private String sharedTs;
        private String recordRelatedListId;
        private String salesforceListViewId;
        private String listsChannelTabDefaultRefineViewId;
        private String objectType;
        private String folderBookmarkId;
        private String botUserId;
        private String appId;
        private Boolean muteEditUpdates;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ChannelWorkflow {
        private String workflowTriggerId;
        private String title;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RecordChannel {
        private String recordId;
        private String recordType;
        private String recordLabel;
        private String recordLabelPlural;
        private Boolean nameSync;
        private Boolean nameOverride;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CodeChannel {
        private List<ContextBarItem> contextBarItems;
        private String prStatus;

        public CodeChannel(List<ContextBarItem> contextBarItems) {
            this(contextBarItems, null);
        }
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ContextBarItem {
        private String key;
        private String label;
        private String icon;
        private String url;
        private String botUserId;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AgentSession {
        private String status;
        private List<String> agentBotUserIds;
        private List<String> encodedAgentBotUserIds;
        private String title;
        private OriginLink originLink;
        private String encodedInitiatorUserId;
        private Long dateStatusProcessingExpire;
        private List<AgentStatus> agentStatuses;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OriginLink {
        private String channelId;
        private String ts;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AgentStatus {
        private String agentBotUserId;
        private String status;
    }
}
