package com.slack.api.methods.request.slack_lists;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/slackLists.download.start
 */
@Data
@Builder
public class SlackListsDownloadStartRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.`
     */
    private String token;

    /**
     * ID of the List to export.
     */
    private String listId;
    
    /**
     * Include archived rows. (Optional)
     */
    private Boolean includeArchived;

    /**
     * Format of the export. Defaults to `csv` for backward compatibility. Use `json` for a complete, hierarchical export.
     */
    private String format;

    /**
     * Include each item's conversation thread in the export. Only applies when `format` is `json`.
     */
    private Boolean includeThreads;

    /**
     * Include file attachment metadata and access paths in the export. Only applies when `format` is `json`.
     */
    private Boolean includeAttachments;
}