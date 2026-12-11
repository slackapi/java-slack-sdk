package com.slack.api.methods.request.apps.auth.external;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/apps.auth.external.delete
 */
@Data
@Builder
public class AppsAuthExternalDeleteRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * The id of the app whose tokens you want to delete
     */
    private String appId;

    /**
     * The provider key of the provider whose tokens you want to delete
     */
    private String providerKey;

    /**
     * The id of the token that you want to delete
     */
    private String externalTokenId;

}
