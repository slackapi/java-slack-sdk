package com.slack.api.methods.response.apps;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ErrorResponseMetadata;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AppsManagedInstallResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private transient Map<String, List<String>> httpResponseHeaders;

    private ApiAccessTokens apiAccessTokens;
    private String appId;
    private String signingSecret;
    private String teamId;
    private List<String> teamIds;
    private String oauthAuthorizeUrl;
    private String requestId;
    private List<Error> errors;
    private ErrorResponseMetadata responseMetadata;

    @Data
    public static class ApiAccessTokens {
        private String appLevelToken;
        private String botAccessToken;
        private String botRefreshToken;
        private Integer botTokenExpiresIn;
        private String userAccessToken;
        private String userRefreshToken;
        private Integer userTokenExpiresIn;
    }

    @Data
    public static class Error {
        private String code;
        private String message;
        private String pointer;
    }
}
