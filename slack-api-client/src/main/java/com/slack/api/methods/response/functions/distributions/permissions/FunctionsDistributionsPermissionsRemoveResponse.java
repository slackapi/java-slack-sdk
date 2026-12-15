package com.slack.api.methods.response.functions.distributions.permissions;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ErrorResponseMetadata;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class FunctionsDistributionsPermissionsRemoveResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private ErrorResponseMetadata responseMetadata;
    private transient Map<String, List<String>> httpResponseHeaders;

    private String permissionType;
    private String distributionType;
    private List<User> users;
    private List<String> teamIds;
    private List<String> orgIds;

    @Data
    public static class User {
        private String userId;
        private String username;
        private String email;
    }
}
