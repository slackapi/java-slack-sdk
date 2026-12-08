package com.slack.api.methods.request.agents.conversations;

import com.slack.api.methods.SlackApiRequest;
import com.slack.api.model.block.LayoutBlock;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/agents.conversations.setView
 */
@Data
@Builder
public class AgentsConversationsSetViewRequest implements SlackApiRequest {

    private String token;

    /**
     * ID of the code channel to render the view in.
     */
    private String channelId;

    /**
     * The kind of view to create or update: html, diff, block_kit, canvas, list, or pull_request. Defaults to html.
     * Determines which other arguments are required: html requires exactly one of content or file_id, diff requires
     * content, block_kit requires blocks, canvas requires canvas_id, list requires list_id, and pull_request requires
     * pr_url and view_key.
     */
    private String type;

    /**
     * Agent-assigned stable identity for the view (for example, the source file path on the agent's machine, or
     * owner/repo#number for a pull request). Used as the upsert key: calls with the same view_key and type update the
     * same view. Required for html, block_kit, and pull_request views. Optional for diff: omit it to write the
     * channel's Code tab diff, or pass one to create or update a keyed diff with its own tab. Ignored for canvas and
     * list (the canvas or list identifies the view).
     */
    private String viewKey;

    /**
     * View content. For html, a full self-contained HTML document; for diff, raw unified diff text. Capped at
     * 1,000,000 bytes; larger content returns content_too_large. The cap is enforced by the handler (not schema
     * maxLength) so the documented error code actually surfaces instead of a generic argument-validation failure.
     * Required when type is diff. For html, pass exactly one of content or file_id.
     */
    private String content;

    /**
     * For html views: ID of an HTML file your bot uploaded, attached as the view instead of content. Subject to the
     * same 1,000,000 byte cap as content, and can't be combined with csp. Your app owns the file: to change the view,
     * upload a new file and call again with the same view_key. Ignored for other view types.
     */
    private String fileId;

    /**
     * Block Kit blocks to render in the view tab. Required when type is block_kit; ignored otherwise.
     */
    private List<LayoutBlock> blocks;

    /**
     * Block Kit blocks to render in the view tab, as a JSON-encoded string. Required when type is block_kit; ignored
     * otherwise.
     */
    private String blocksAsString;

    /**
     * Encoded ID of the canvas to attach as the view. Required when type is canvas; ignored otherwise.
     */
    private String canvasId;

    /**
     * Encoded ID of the Slack List to attach as the view. Required when type is list; ignored otherwise. The list must
     * be one the calling agent created or one already shared in the channel. If the list already has a tab in the
     * channel, that tab is reused and keeps its access level.
     */
    private String listId;

    /**
     * For canvas and list views: access level granted to the channel for the canvas or list tab. Defaults to write.
     * Use 'comment' to grant channel members comment access (read and comment, no editing) so the agent remains the
     * sole author of the canvas text. For a list your agent didn't create, the level is capped at your agent's own
     * access to the list.
     */
    private String accessLevel;

    /**
     * For canvas views: hash of the canvas-derived markdown the agent last wrote, recorded so the agent can later
     * detect human edits to the canvas. Opaque to the server.
     */
    private String agentContentHash;

    /**
     * For pull_request views: the pull request's URL. Required when type is pull_request; ignored otherwise.
     */
    private String prUrl;

    /**
     * For diff views: base branch name for display purposes.
     */
    private String baseBranch;

    /**
     * For diff views: head branch name for display purposes.
     */
    private String headBranch;

    /**
     * Display label for the view tab. Defaults to the last path segment of view_key, stripped of any .html/.htm
     * extension.
     */
    private String name;

    /**
     * Content-Security-Policy domain declarations for the view. Domains are validated server-side (https-only, no
     * private/internal hosts) and persisted. Only resource_domains is honored at render time today; connect_domains is
     * accepted and stored for forward-compatibility but NOT honored yet.
     */
    private Csp csp;

    @Data
    @Builder
    public static class Csp {
        private List<String> connectDomains;
        private List<String> resourceDomains;
    }

}
