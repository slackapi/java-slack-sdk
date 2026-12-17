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
     * ID of the team that the session belongs to
     *
     * @deprecated Slack does not use this. Use {@code userId} instead.
     */
    @Deprecated
    private String teamId;

}