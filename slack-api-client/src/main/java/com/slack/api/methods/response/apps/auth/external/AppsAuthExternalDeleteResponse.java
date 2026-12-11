package com.slack.api.methods.response.apps.auth.external;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ErrorResponseMetadata;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AppsAuthExternalDeleteResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private ErrorResponseMetadata responseMetadata;
    private transient Map<String, List<String>> httpResponseHeaders;
}
