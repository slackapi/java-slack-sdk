package com.slack.api.methods.request.slack_lists;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/slackLists.download.get
 */
@Data
@Builder
public class SlackListsDownloadGetRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.`
     */
    private String token;

    /**
     * ID of the List to export.
     */
    private String listId;
    
    /**
     * The ID of the recently started job to export the List.
     */
    private String jobId;

    /**
     * Format the export was started with. Must match the `format` passed to `slackLists.download.start`. Defaults to `csv`.
     */
    private String format;

    /**
     * Must match the `include_threads` passed to `slackLists.download.start`. The returned `download_url` carries this through so the served export matches what was generated. Only applies when `format` is `json`.
     */
    private Boolean includeThreads;

    /**
     * Must match the `include_attachments` passed to `slackLists.download.start`. The returned `download_url` carries this through so the served export matches what was generated. Only applies when `format` is `json`.
     */
    private Boolean includeAttachments;

    /**
     * Must match the `include_archived` passed to `slackLists.download.start`. The returned `download_url` carries this through so the served export includes archived items when they were requested.
     */
    private Boolean includeArchived;
}