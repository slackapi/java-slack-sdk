package com.slack.api.methods.request.admin.users.access;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/admin.users.access.resume
 */
@Data
@Builder
public class AdminUsersAccessResumeRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * IDs of frontline members in the authenticated organization. Valid users are queued; rejected IDs are returned in invalid_users.
     */
    private List<String> userIds;

    /**
     * Optional explanation for the access change.
     */
    private String reason;

}
