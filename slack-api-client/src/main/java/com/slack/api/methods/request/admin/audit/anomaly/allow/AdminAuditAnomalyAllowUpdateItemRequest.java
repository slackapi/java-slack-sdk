package com.slack.api.methods.request.admin.audit.anomaly.allow;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.audit.anomaly.allow.updateItem
 */
@Data
@Builder
public class AdminAuditAnomalyAllowUpdateItemRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * allow list of IPv4 addresses using cidr notation in the Enterprise organization configuration
     */
    private List<String> trustedCidr;

    /**
     * allow list of Autonomous System Numbers (ASN) in the Enterprise organization configuration
     */
    private List<Integer> trustedAsns;

}
