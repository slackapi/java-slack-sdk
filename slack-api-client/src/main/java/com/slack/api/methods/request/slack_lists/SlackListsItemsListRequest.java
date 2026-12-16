package com.slack.api.methods.request.slack_lists;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/slackLists.items.list
 */
@Data
@Builder
public class SlackListsItemsListRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.`
     */
    private String token;

    /**
     * ID of the List.
     */
    private String listId;
    

    /**
     * The maximum number of records to return. (Optional)
     */
    private Integer limit;
    
    /**
     * Next cursor for pagination. (Optional)
     */
    private String cursor;

    /**
     * Boolean indicating whether archived items or normal items should be returned. (Optional)
     */
    private Boolean archived;

    /**
     * ID of a view on the list, from `list_metadata.views`. Returns only the items that view shows, in its order: its filters, sorts and completed-items setting apply, and subtasks are left out, as they are from a view's count. Page with `cursor` as usual; a cursor from one view does not work for another or without `view_id`. Can't be combined with `archived`. Pages are positions in the view when each is read, so items that change between pages can be skipped or repeated.
     */
    private String viewId;
}
