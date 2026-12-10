package com.slack.api.methods.request.slackbot.feedback;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/slackbot.feedback.list
 */
@Data
@Builder
public class SlackbotFeedbackListRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * Start of the window in unix seconds, included. Must be within the last 30 days on the first page. Later pages with a `cursor` keep the same `since`.
     */
    private Long since;

    /**
     * End of the window in unix seconds, included.
     */
    private Long until;

    /**
     * Maximum number of feedback items to return. Must be between 1 and 200 both inclusive.
     */
    private Integer limit;

    /**
     * Set `cursor` to `next_cursor` returned by the previous call to get the next page.
     */
    private String cursor;

}
