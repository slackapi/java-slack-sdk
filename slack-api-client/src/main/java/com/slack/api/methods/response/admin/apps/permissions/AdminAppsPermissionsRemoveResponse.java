package com.slack.api.methods.response.admin.apps.permissions;

import com.slack.api.methods.SlackApiTextResponse;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AdminAppsPermissionsRemoveResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private transient Map<String, List<String>> httpResponseHeaders;

    private String permissionType;
    private List<String> userIds;
    private List<String> usergroupIds;
    private String channelRestrictionMode;
    private List<String> channelIds;
}
