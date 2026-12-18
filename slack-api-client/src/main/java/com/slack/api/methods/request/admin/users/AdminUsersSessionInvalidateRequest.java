package com.slack.api.methods.request.admin.users;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/admin.users.session.invalidate
 */
@Data
@Builder
public class AdminUsersSessionInvalidateRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. (admin.users:write)
     */
    private String token;

    /**
     * ID of the user that the session belongs to.
     */
    private String userId;

    /**
     *
     */
    private String sessionId;

    /**
     * @deprecated No longer listed in the method reference. Use {@code userId} instead.
     */
    @Deprecated
    private String teamId;

}