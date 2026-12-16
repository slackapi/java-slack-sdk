package com.slack.api.methods.response.admin.usergroups;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ErrorResponseMetadata;
import com.slack.api.model.Usergroup;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AdminUsergroupsUpdateResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private ErrorResponseMetadata responseMetadata;
    private transient Map<String, List<String>> httpResponseHeaders;

    private Usergroup subteam;
}
