package com.slack.api.methods.request.admin.apps;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.apps.config.lookup
 */
@Data
@Builder
public class AdminAppsConfigLookupRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes.
     */
    private String token;

    private List<String> appIds;

    /**
     * return apps with the corresponding rich link preview layouts
     * Acceptable values: `all_details`, `limited_details`, `no_preview`, `default_to_global_setting`
     */
    private List<String> richLinkPreviewTypes;
}
