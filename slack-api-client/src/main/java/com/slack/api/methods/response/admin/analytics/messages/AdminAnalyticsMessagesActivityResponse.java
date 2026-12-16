package com.slack.api.methods.response.admin.analytics.messages;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ResponseMetadata;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AdminAnalyticsMessagesActivityResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private transient Map<String, List<String>> httpResponseHeaders;

    private List<MessageActivity> messageActivities;
    private ResponseMetadata responseMetadata;

    @Data
    public static class MessageActivity {
        private String channelId;
        private String timestamp;
        private Integer uniqueUserReactionsCount;
        private Integer uniqueUserSharesCount;
        private Integer uniqueUserViewsCount;
        private Integer uniqueUserClicksCount;
        private UniqueViewsClient uniqueViewsClient;
        private List<UniqueStatsByDepartment> uniqueStatsByDepartment;
        private List<UniqueStatsByOrg> uniqueStatsByOrg;
    }

    @Data
    public static class UniqueViewsClient {
        private Integer desktopViewsCount;
        private Integer mobileViewsCount;
        private Integer webViewsCount;
    }

    @Data
    public static class UniqueStatsByDepartment {
        private String department;
        private Integer views;
        private Integer reactions;
        private Integer shares;
        private Integer clicks;
    }

    @Data
    public static class UniqueStatsByOrg {
        private String teamId;
        private Integer views;
        private Integer reactions;
        private Integer shares;
        private Integer clicks;
    }
}
