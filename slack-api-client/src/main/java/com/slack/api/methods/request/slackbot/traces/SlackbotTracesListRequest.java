package com.slack.api.methods.request.slackbot.traces;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/slackbot.traces.list
 */
@Data
@Builder
public class SlackbotTracesListRequest implements SlackApiRequest {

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
     * Maximum number of spans to return. Must be between 1 and 1,000 both inclusive. A trace's spans can be split across pages; OTel tools join them by `traceId`.
     */
    private Integer limit;

    /**
     * Set `cursor` to `next_cursor` returned by the previous call to get the next page.
     */
    private String cursor;

}
