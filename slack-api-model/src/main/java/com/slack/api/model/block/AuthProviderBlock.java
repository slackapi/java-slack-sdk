package com.slack.api.model.block;

import com.slack.api.model.block.composition.PlainTextObject;
import com.slack.api.model.block.element.OverflowMenuElement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Displays authentication provider information, including its icon, name, and connection state.
 *
 * https://docs.slack.dev/reference/block-kit/blocks/auth-provider-block
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthProviderBlock implements LayoutBlock {
    public static final String TYPE = "auth_provider";
    private final String type = TYPE;

    /**
     * Unique identifier for this provider within the app. Sent as the {@code value} of the Connect button and the
     * standalone Disconnect button in interaction payloads, which identifies the provider. Their {@code action_id}s are
     * always {@code auth_provider_connect} and {@code auth_provider_disconnect}. A Disconnect folded into your
     * {@code accessory} overflow menu arrives on that overflow's {@code action_id} instead. Maximum 150 characters.
     */
    private String value;

    /**
     * Human-readable name of the provider. Maximum 75 characters.
     */
    private PlainTextObject name;

    /**
     * Whether this provider is currently connected or disconnected. Slack records this state for the user, so an
     * omitted value would be indistinguishable from an explicit {@code false} and silently mark the user as
     * disconnected.
     */
    private Boolean isConnected;

    /**
     * Brief description of what this connection enables. Shown only while the user isn't connected. Maximum 150
     * characters.
     */
    private PlainTextObject description;

    /**
     * URL for the provider icon image. Must be HTTPs format. Falls back to the app's avatar when absent. If the image
     * fails to load, Slack shows a default icon. Maximum 3,000 characters.
     */
    private String iconUrl;

    /**
     * OAuth redirect URL opened when the user clicks Connect. Must be HTTPs format on a host listed in
     * {@code features.user_connections.auth_hosts}, or
     * <a href="https://docs.slack.dev/authentication/standardized-auth#local-development">localhost while you develop</a>.
     * Maximum 3,000 characters.
     */
    private String authUrl;

    /**
     * URL opened when the user clicks Disconnect. Must be HTTPs format on a host listed in
     * {@code features.user_connections.auth_hosts}, or
     * <a href="https://docs.slack.dev/authentication/standardized-auth#local-development">localhost while you develop</a>.
     * Maximum 3,000 characters.
     */
    private String disconnectUrl;

    /**
     * Display name of the connected account, shown when {@code is_connected} is {@code true}. Slack keeps it for up to
     * an hour to show your views and never saves it with a view, so send it every time you publish or update a view,
     * and republish a Home tab to keep showing it. Maximum 75 characters.
     */
    private PlainTextObject connectedIdentity;

    /**
     * Additional context about the connection, such as an org, tenant, or workspace name. Kept the same way as
     * {@code connected_identity}. Maximum 75 characters.
     */
    private PlainTextObject connectedContext;

    /**
     * Overflow menu shown when connected (e.g., Switch accounts). Slack adds Disconnect as its first option, so up to
     * four of your own options are shown. Picking Disconnect arrives on this overflow's {@code action_id} with a
     * {@code selected_option.value} of {@code auth_provider_disconnect} and no provider {@code value}. Options of your
     * own that use that value are dropped. Don't use {@code auth_provider_connect} or {@code auth_provider_disconnect}
     * as the overflow's {@code action_id}.
     */
    private OverflowMenuElement accessory;

    /**
     * Stable blocks rendered by clients that don't recognize {@code auth_provider}, spliced into the parent blocks
     * array.
     */
    private List<LayoutBlock> fallback;

    private String blockId;
}
