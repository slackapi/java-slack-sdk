package com.slack.api.methods.request.apps.auth.external;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/apps.auth.external.get
 */
@Data
@Builder
public class AppsAuthExternalGetRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * The id of the token you want to get the token for
     */
    private String externalTokenId;

    /**
     * Always refresh existing token before returning even when the token has not expired
     */
    private Boolean forceRefresh;

}
