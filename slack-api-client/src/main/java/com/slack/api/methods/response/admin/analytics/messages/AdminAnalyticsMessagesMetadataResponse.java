package com.slack.api.methods.response.admin.analytics.messages;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ResponseMetadata;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AdminAnalyticsMessagesMetadataResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private transient Map<String, List<String>> httpResponseHeaders;

    private List<Message> messages;
    private ResponseMetadata responseMetadata;

    @Data
    public static class Message {
        private String type;
        private String ts;
        private String userId;
        private String subtype;
        private String threadTs;
        private Boolean displayAsBot;
        private String clientMsgId;
        private Integer textCharacterCount;
        private List<Reaction> reactions;
        private List<File> files;
    }

    @Data
    public static class Reaction {
        private String name;
        private Integer count;
    }

    @Data
    public static class File {
        private String id;
        private Integer created;
        private Integer timestamp;
        private String mimetype;
        private String filetype;
        private String subtype;
        private String prettyType;
        private Boolean isExternal;
        private String externalType;
        private Boolean isPublic;
        private Boolean publicUrlShared;
        private Boolean displayAsBot;
        private Integer durationMs;
        private String mediaDisplayType;
    }
}
