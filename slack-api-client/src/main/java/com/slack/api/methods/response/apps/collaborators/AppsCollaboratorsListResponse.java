package com.slack.api.methods.response.apps.collaborators;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ResponseMetadata;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AppsCollaboratorsListResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private transient Map<String, List<String>> httpResponseHeaders;

    private List<Collaborator> collaborators;
    private ResponseMetadata responseMetadata;

    @Data
    public static class Collaborator {
        private String userId;
    }
}
