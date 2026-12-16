package com.slack.api.methods.request.admin.apps;

import com.slack.api.methods.SlackApiRequest;
import com.slack.api.model.admin.AppConfig;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/admin.apps.config.set
 */
@Data
@Builder
public class AdminAppsConfigSetRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes.
     */
    private String token;

    private String appId;
    private AppConfig.DomainRestrictions domainRestrictions;
    private String workflowAuthStrategy;

    /**
     * Indicates the app-level override for rich link preview. Unsupported for free teams.
     * Acceptable values: `all_details`, `limited_details`, `no_preview`, `default_to_global_setting`
     */
    private String richLinkPreviewType;
}
