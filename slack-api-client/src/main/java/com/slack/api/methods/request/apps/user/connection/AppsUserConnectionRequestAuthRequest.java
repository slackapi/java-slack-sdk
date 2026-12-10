package com.slack.api.methods.request.apps.user.connection;

import com.slack.api.methods.SlackApiRequest;
import com.slack.api.model.block.composition.PlainTextObject;
import com.slack.api.model.block.element.OverflowMenuElement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * https://docs.slack.dev/reference/methods/apps.user.connection.requestAuth
 */
@Data
@Builder
public class AppsUserConnectionRequestAuthRequest implements SlackApiRequest {

    private String token;

    /**
     * Opens a new authorization modal. Required unless `user_id` is provided.
     */
    private String triggerId;

    /**
     * Updates the authorization modal already open for this user. Ignored when `trigger_id` is provided.
     * Slack records `is_connected` for the user even when no modal is open, and reports that in `response_metadata.warnings`.
     */
    private String userId;

    /**
     * The provider the user is asked to connect. Required.
     */
    private PrimaryProvider primaryProvider;
    private String primaryProviderAsString;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PrimaryProvider {

        /**
         * Unique identifier for this provider within the app. Sent as the `value` of the Connect button and the
         * standalone Disconnect button in interaction payloads, which identifies the provider. Their `action_id`s are
         * always `auth_provider_connect` and `auth_provider_disconnect`. A Disconnect folded into your `accessory`
         * overflow menu arrives on that overflow's `action_id` instead. Maximum 150 characters. Required.
         */
        private String value;

        /**
         * Human-readable name of the provider. Maximum 75 characters. Required.
         */
        private PlainTextObject name;

        /**
         * Whether this provider is currently connected or disconnected. Slack records this state for the user, so an
         * omitted value would be indistinguishable from an explicit `false` and silently mark the user as disconnected.
         * Required.
         */
        private Boolean isConnected;

        /**
         * Brief description of what this connection enables. Shown only while the user isn't connected. Maximum 150
         * characters.
         */
        private PlainTextObject description;

        /**
         * URL for the provider icon image. Must be HTTPs format. Falls back to the app's avatar when absent. If the
         * image fails to load, Slack shows a default icon. Maximum 3,000 characters.
         */
        private String iconUrl;

        /**
         * OAuth redirect URL opened when the user clicks Connect. Must be HTTPs format on a host listed in
         * `features.user_connections.auth_hosts`, or
         * <a href="https://docs.slack.dev/authentication/standardized-auth#local-development">localhost while you develop</a>.
         * Maximum 3,000 characters.
         */
        private String authUrl;

        /**
         * URL opened when the user clicks Disconnect. Must be HTTPs format on a host listed in
         * `features.user_connections.auth_hosts`, or
         * <a href="https://docs.slack.dev/authentication/standardized-auth#local-development">localhost while you develop</a>.
         * Maximum 3,000 characters.
         */
        private String disconnectUrl;

        /**
         * Display name of the connected account, shown when `is_connected` is `true`. Slack keeps it for up to an hour
         * to show your views and never saves it with a view, so send it every time you publish or update a view, and
         * republish a Home tab to keep showing it. Maximum 75 characters.
         */
        private PlainTextObject connectedIdentity;

        /**
         * Additional context about the connection, such as an org, tenant, or workspace name. Kept the same way as
         * `connected_identity`. Maximum 75 characters.
         */
        private PlainTextObject connectedContext;

        /**
         * Overflow menu shown when connected (e.g., Switch accounts). Slack adds Disconnect as its first option, so up
         * to four of your own options are shown. Picking Disconnect arrives on this overflow's `action_id` with a
         * `selected_option.value` of `auth_provider_disconnect` and no provider `value`. Options of your own that use
         * that value are dropped. Don't use `auth_provider_connect` or `auth_provider_disconnect` as the overflow's
         * `action_id`.
         */
        private OverflowMenuElement accessory;
    }
}
