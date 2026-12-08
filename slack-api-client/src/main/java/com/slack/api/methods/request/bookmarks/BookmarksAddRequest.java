package com.slack.api.methods.request.bookmarks;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/bookmarks.add
 */
@Data
@Builder
public class BookmarksAddRequest implements SlackApiRequest {

    /**
     * Authentication token. Requires scope: `bookmarks:write`
     */
    private String token;

    /**
     * Channel to add bookmark in.
     */
    private String channelId;

    /**
     * Title for the bookmark.
     */
    private String title;

    /**
     * Type of the bookmark: `link`, or `local_folder` to create a folder.
     */
    private String type;

    /**
     * Emoji tag to apply to the link.
     */
    private String emoji;

    /**
     * ID of the entity being bookmarked. Only applies to message and file types.
     */
    private String entityId;

    /**
     * Link to bookmark.
     */
    private String link;

    /**
     * ID of the folder to add this link to. Must be a `local_folder` bookmark.
     */
    private String parentId;

}
