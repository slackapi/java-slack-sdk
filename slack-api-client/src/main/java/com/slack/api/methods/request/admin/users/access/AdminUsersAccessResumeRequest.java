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

    private String token;

    /**
     * IDs of frontline members in the authenticated organization. Valid users are queued; rejected IDs are returned in invalid_users.
     */
    private List<String> userIds;

    private String reason;

}
