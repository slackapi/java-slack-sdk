package com.slack.api.methods.request.functions.distributions.permissions;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/functions.distributions.permissions.remove
 */
@Data
@Builder
public class FunctionsDistributionsPermissionsRemoveRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * The encoded ID of the function
     */
    private String functionId;

    /**
     * The callback ID defined in the function's definition file
     */
    private String functionCallbackId;

    /**
     * The encoded ID of the app.
     */
    private String functionAppId;

    /**
     * List of encoded user IDs
     */
    private List<String> userIds;

}
