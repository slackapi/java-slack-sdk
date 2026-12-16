package com.slack.api.methods.request.admin.audit.anomaly.allow;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/admin.audit.anomaly.allow.getItem
 */
@Data
@Builder
public class AdminAuditAnomalyAllowGetItemRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

}
