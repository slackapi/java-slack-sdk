package com.slack.api.methods.response.admin.conversations;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ErrorResponseMetadata;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AdminConversationsKickResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private transient Map<String, List<String>> httpResponseHeaders;

    private List<String> removedUserIds;
    private List<FailedUserId> failedUserIds;
    private ErrorResponseMetadata responseMetadata;

    @Data
    public static class FailedUserId {
        private String userId;
        private String error;
    }
}
