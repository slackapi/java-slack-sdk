package com.slack.api.methods.request.admin.usergroups;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

import java.io.File;

/**
 * https://docs.slack.dev/reference/methods/admin.usergroups.uploadUsers
 */
@Data
@Builder
public class AdminUsergroupsUploadUsersRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * ID of the usergroup to upload users to
     */
    private String id;

    /**
     * Csv of users to upload in format member id, email
     */
    private File file;
    private byte[] fileData;

}
