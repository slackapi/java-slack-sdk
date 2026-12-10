package com.slack.api.methods.request.todos;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/todos.list
 */
@Data
@Builder
public class TodosListRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * Filter to-dos by status. Defaults to pending.
     * Acceptable values: `pending`, `completed`, `snoozed`, `all`
     */
    private String status;

    /**
     * Sort order for to-dos. One of `date_due`, `date_created`. Defaults to date_due.
     */
    private String sortBy;

    /**
     * Sort direction. `asc` or `desc`. Defaults to asc.
     */
    private String sortDirection;

    /**
     * Number of to-dos per page, between 1 and 50. Defaults to 20.
     */
    private Integer limit;

    /**
     * Paginate through collections of data by setting the cursor parameter to a next_cursor attribute returned by a previous request.
     */
    private String cursor;

}
