package com.slack.api.methods.response.admin.analytics.channels;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ResponseMetadata;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AdminAnalyticsChannelsMetadataResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private transient Map<String, List<String>> httpResponseHeaders;

    private String date;
    private List<Channel> channels;
    private Integer totalCount;
    private ResponseMetadata responseMetadata;

    @Data
    public static class Channel {
        private String channelId;
        private String teamId;
        private String name;
        private String topic;
        private String purpose;
        private Integer dateCreated;
        private Boolean isPrivate;
        private Boolean isExtShared;
        private Boolean isOrgShared;
        private Integer totalMemberCount;
        private Integer fullMemberCount;
        private Integer guestMemberCount;
        private Integer dateLastMessagePosted;
    }
}
