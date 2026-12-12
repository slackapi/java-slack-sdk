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

    private String appId;
    private String teamId;
    private ApiAccessTokens apiAccessTokens;
    private String oauthAuthorizeUrl;
    private ErrorResponseMetadata responseMetadata;

    @Data
    public static class ApiAccessTokens {
        private String botAccessToken;
    }
}
