package com.slack.api.methods.response.admin.analytics.channels;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ResponseMetadata;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AdminAnalyticsChannelsActivityResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private transient Map<String, List<String>> httpResponseHeaders;

    private String date;
    private AvailableDateRange availableDateRange;
    private List<Channel> channels;
    private Integer totalCount;
    private ResponseMetadata responseMetadata;

    @Data
    public static class AvailableDateRange {
        private String startDate;
        private String endDate;
    }

    @Data
    public static class Channel {
        private String channelId;
        private String teamId;
        private Integer messageCount;
        private Integer memberMessageCount;
        private Integer membersWhoPostedCount;
        private Integer reactionCount;
        private Integer membersWhoReactedCount;
        private Integer membersWhoViewedCount;
        private Integer huddleCount;
    }
}
