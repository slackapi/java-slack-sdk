package com.slack.api.model.manifest;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppManifestParams {

    @SerializedName("_metadata")
    private Metadata metadata;
    private AppDirectory appDirectory;
    private DisplayInformation displayInformation;
    private Settings settings;
    private Features features;
    private OAuthConfig oauthConfig;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Metadata {
        private Integer majorVersion;
        private Integer minorVersion;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AppDirectory {
        private List<String> appDirectoryCategories;
        private Boolean useDirectInstall;
        private String directInstallUrl;
        private String installationLandingPage;
        private String privacyPolicyUrl;
        private String supportUrl;
        private String supportEmail;
        private List<String> supportedLanguages;
        private String pricing;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DisplayInformation {
        private String name;
        private String longDescription;
        private String description;
        private String backgroundColor;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Settings {
        /**
         * @deprecated The app manifest reference has no settings.description. Use DisplayInformation#getDescription() instead.
         */
        @Deprecated
        private String description;
        /**
         * @deprecated The app manifest reference has no settings.long_description. Use DisplayInformation#getLongDescription() instead.
         */
        @Deprecated
        private String longDescription;
        /**
         * @deprecated The app manifest reference has no settings.background_color. Use DisplayInformation#getBackgroundColor() instead.
         */
        @Deprecated
        private String backgroundColor;
        private EventSubscriptions eventSubscriptions;
        private Interactivity interactivity;
        private List<String> allowedIpAddressRanges;
        private Boolean orgDeployEnabled;
        private Boolean socketModeEnabled;
        private Boolean tokenRotationEnabled;
        private Boolean appLevelTokenRotationEnabled;
        // Automation platform
        private String functionRuntime;
        private Boolean isMcpEnabled;
        private Boolean isHosted;
        private SiwsLinks siwsLinks;
        /**
         * An object with a single boolean property, {@code incoming_webhooks_enabled}. Manifest validation accepts
         * this field, but it has no effect: it doesn't turn on incoming webhooks, and it isn't included when the
         * manifest is exported. Turn on incoming webhooks in your app settings instead.
         */
        private IncomingWebhooks incomingWebhooks;
        /**
         * A subgroup of settings that describe how a managed app installs. Only the manager app can set them, with its
         * user or bot token, and the app's users can't change or remove them.
         */
        private ManagedAppSettings managedAppSettings;

        public Settings(String description, String longDescription, String backgroundColor,
                EventSubscriptions eventSubscriptions, Interactivity interactivity, List<String> allowedIpAddressRanges,
                Boolean orgDeployEnabled, Boolean socketModeEnabled, Boolean tokenRotationEnabled,
                Boolean appLevelTokenRotationEnabled, String functionRuntime, Boolean isMcpEnabled, Boolean isHosted,
                SiwsLinks siwsLinks, IncomingWebhooks incomingWebhooks) {
            this(description, longDescription, backgroundColor, eventSubscriptions, interactivity,
                    allowedIpAddressRanges, orgDeployEnabled, socketModeEnabled, tokenRotationEnabled,
                    appLevelTokenRotationEnabled, functionRuntime, isMcpEnabled, isHosted, siwsLinks, incomingWebhooks,
                    null);
        }

        public Settings(String description, String longDescription, String backgroundColor,
                EventSubscriptions eventSubscriptions, Interactivity interactivity, List<String> allowedIpAddressRanges,
                Boolean orgDeployEnabled, Boolean socketModeEnabled, Boolean tokenRotationEnabled,
                String functionRuntime) {
            this(description, longDescription, backgroundColor, eventSubscriptions, interactivity,
                    allowedIpAddressRanges, orgDeployEnabled, socketModeEnabled, tokenRotationEnabled, null,
                    functionRuntime, null, null, null, null, null);
        }
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SiwsLinks {
        private String initiateUri;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ManagedAppSettings {
        private String externalAppManagementUrl;
        private Boolean isInstallFromSlackDisabled;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class IncomingWebhooks {
        private Boolean incomingWebhooksEnabled;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Interactivity {
        private Boolean isEnabled;
        private String requestUrl;
        private String messageMenuOptionsUrl;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EventSubscriptions {
        private List<String> botEvents;
        private List<String> userEvents;
        private String requestUrl;
        private List<MetadataSubscription> metadataSubscriptions;

        public EventSubscriptions(List<String> botEvents, List<String> userEvents, String requestUrl) {
            this(botEvents, userEvents, requestUrl, null);
        }
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MetadataSubscription {
        private String appId;
        private String eventType;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Features {
        private AgentView agentView;
        private AppHome appHome;
        private AssistantView assistantView;
        private BotUser botUser;
        private CodeChannels codeChannels;
        private RichPreviews richPreviews;
        private Search search;
        private List<Shortcut> shortcuts;
        private List<SlashCommand> slashCommands;
        private List<String> unfurlDomains;
        private UserConnections userConnections;

        public Features(AppHome appHome, BotUser botUser, List<Shortcut> shortcuts, List<SlashCommand> slashCommands,
                List<String> unfurlDomains, UserConnections userConnections) {
            this(null, appHome, null, botUser, null, null, null, shortcuts, slashCommands, unfurlDomains,
                    userConnections);
        }
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AgentView {
        private String agentDescription;
        private List<SuggestedPrompt> suggestedPrompts;
        private List<Action> actions;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AppHome {
        private Boolean agentTasksEnabled;
        private Boolean homeTabEnabled;
        private Boolean messagesTabEnabled;
        private Boolean messagesTabReadOnlyEnabled;

        public AppHome(Boolean homeTabEnabled, Boolean messagesTabEnabled, Boolean messagesTabReadOnlyEnabled) {
            this(null, homeTabEnabled, messagesTabEnabled, messagesTabReadOnlyEnabled);
        }
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AssistantView {
        private String assistantDescription;
        private List<SuggestedPrompt> suggestedPrompts;
        private List<Action> actions;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SuggestedPrompt {
        private String title;
        private String message;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Action {
        private String name;
        private String description;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BotUser {
        private String displayName;
        private Boolean alwaysOnline;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CodeChannels {
        private Boolean enabled;
        private String slashCommandUrl;
        private Boolean suppressMentionEphemeral;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RichPreviews {
        private Boolean allowSameOrigin;
        private List<String> domainAllowlist;
        private List<String> entityTypes;
        private Boolean isActive;
        private RichPreviewsSlug slug;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RichPreviewsSlug {
        private Boolean hideDisplayId;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Search {
        private String searchFiltersFunctionCallbackId;
        private String searchFunctionCallbackId;
        private SearchSlackbotMetadata slackbotMetadata;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SearchSlackbotMetadata {
        private String description;
        private List<String> examples;
        private String exampleQuery;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserConnections {
        private Boolean isEnabled;
        private List<String> authHosts;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Shortcut {
        private String type; // message / global
        private String callbackId;
        private String name;
        private String description;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SlashCommand {
        private String command;
        private String description;
        private String usageHint;
        private String url;
        private Boolean shouldEscape;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OAuthConfig {
        private Scopes scopes;
        private List<String> redirectUrls;
        private Boolean tokenManagementEnabled; // run-on-slack
        private Boolean pkceEnabled;
        private Boolean isEnterpriseManagedAuthSupported;

        public OAuthConfig(Scopes scopes, List<String> redirectUrls, Boolean tokenManagementEnabled) {
            this(scopes, redirectUrls, tokenManagementEnabled, null, null);
        }
    }
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Scopes {
        private List<String> bot;
        private List<String> user;
        private List<String> botOptional;
        private List<String> userOptional;

        public Scopes(List<String> bot, List<String> user) {
            this(bot, user, null, null);
        }
    }

    // Automation platform
    private Map<String, Function> functions;
    private Map<String, Workflow> workflows;
    private Map<String, Datastore> datastores;
    private List<String> outgoingDomains;
    private Map<String, Type> types;
    private Map<String, Event> events;
    private ExternalAuthProviders externalAuthProviders;
    private Compliance compliance;
    private Map<String, McpServer> mcpServers;

    public AppManifestParams(Metadata metadata, DisplayInformation displayInformation, Settings settings,
            Features features, OAuthConfig oauthConfig, Map<String, Function> functions) {
        this(metadata, null, displayInformation, settings, features, oauthConfig, functions,
                null, null, null, null, null, null, null, null);
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Function {
        private String title;
        private String description;
        private InputParameters inputParameters;
        private OutputParameters outputParameters;
    }
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class InputParameters {
        private Map<String, ParameterProperty> properties;
        private List<String> required;
    }
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OutputParameters {
        private Map<String, ParameterProperty> properties;
        private List<String> required;
    }
    /**
     * A function input or output parameter. The integer {@code minimum} and {@code maximum} fields are
     * deprecated in favor of {@link #minimumDecimal} and {@link #maximumDecimal}, which keep decimal bounds.
     * Integral bounds still populate the integer fields.
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonAdapter(ParameterPropertyAdapters.AppManifestParamsAdapter.class)
    public static class ParameterProperty {
        // TODO: this type definition does not cover all the available options yet
        private String type; // "string", "slack#/types/interactivity" etc.
        private String description; // optional
        private String title; // optional
        private String hint; // optional
        private String name;
        @SerializedName("is_required")
        private Boolean required;
        @SerializedName("minLength")
        private Integer minLength; // type: string
        @SerializedName("maxLength")
        private Integer maxLength; // type: string
        /**
         * @deprecated Use {@link #minimumDecimal} instead. This field only holds integral bounds.
         */
        @Deprecated
        private Integer minimum; // type: number
        /**
         * @deprecated Use {@link #maximumDecimal} instead. This field only holds integral bounds.
         */
        @Deprecated
        private Integer maximum; // type: number
        private BigDecimal minimumDecimal; // type: number
        private BigDecimal maximumDecimal; // type: number

        public ParameterProperty(String type, String description, String title, String hint, Integer minLength,
                Integer maxLength, Integer minimum, Integer maximum) {
            this(type, description, title, hint, null, null, minLength, maxLength, minimum, maximum, null, null);
        }

        public ParameterProperty(String type, String description, String title, String hint, String name,
                Boolean required, Integer minLength, Integer maxLength, Integer minimum, Integer maximum) {
            this(type, description, title, hint, name, required, minLength, maxLength, minimum, maximum, null, null);
        }
    }

    /**
     * A workflow with the fields the app manifest reference documents. Step inputs and trigger inputs stay loose maps.
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Workflow {
        private String title;
        private String description;
        private WorkflowInputParameters inputParameters;
        private List<WorkflowStep> steps;
        private List<SuggestedTrigger> suggestedTriggers;
    }

    /**
     * Workflow input parameters with the fields of {@link InputParameters}, keyed to {@link WorkflowParameterProperty}.
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WorkflowInputParameters {
        private Map<String, WorkflowParameterProperty> properties;
        private List<String> required;
    }

    /**
     * A workflow input parameter with the fields of {@link ParameterProperty}, and {@code minimum} and
     * {@code maximum} bounds that keep decimals.
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WorkflowParameterProperty {
        private String type;
        private String description;
        private String title;
        private String hint;
        private String name;
        @SerializedName("is_required")
        private Boolean required;
        @SerializedName("minLength")
        private Integer minLength;
        @SerializedName("maxLength")
        private Integer maxLength;
        private BigDecimal minimum;
        private BigDecimal maximum;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WorkflowStep {
        private String id;
        private String functionId;
        private Map<String, Object> inputs;
        private String type;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SuggestedTrigger {
        private String type;
        private Map<String, Object> inputs;
        private String name;
        private String description;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Datastore {
        private String primaryKey;
        private String timeToLiveAttribute;
        private Map<String, DatastoreAttribute> attributes;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DatastoreAttribute {
        private String type;
        private Map<String, Object> items;
        private Map<String, Object> properties;
    }

    /**
     * A custom type with the fields the app manifest reference documents. Other fields, like an object type's
     * {@code properties} or an array type's {@code items}, aren't kept.
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Type {
        private String type;
        private String title;
        private String description;
        @SerializedName("is_required")
        private Boolean required;
        @SerializedName("is_hidden")
        private Boolean hidden;
        private String hint;
    }

    /**
     * A message metadata event with the fields the app manifest reference documents. The {@code properties} and
     * {@code render_condition} conditions stay loose maps.
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Event {
        private String type;
        private String title;
        private String description;
        @SerializedName("default")
        private Object defaultValue;
        private List<Object> examples;
        private Boolean nullable;
        @SerializedName("is_required")
        private Boolean required;
        @SerializedName("is_hidden")
        private Boolean hidden;
        private String hint;
        @SerializedName("required")
        private List<String> requiredProperties;
        @SerializedName("additionalProperties")
        private Boolean additionalProperties;
        private Map<String, Object> properties;
        private List<Choice> choices;
        private RenderCondition renderCondition;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Choice {
        private Object value;
        private String title;
        private String description;
        @SerializedName("is_hidden")
        private Boolean hidden;
        private String hint;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RenderCondition {
        private String operator;
        @SerializedName("is_required")
        private Boolean required;
        private List<Map<String, Object>> conditions;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ExternalAuthProviders {
        private Map<String, OAuth2Provider> oauth2;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OAuth2Provider {
        private String providerType;
        private OAuth2ProviderOptions options;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OAuth2ProviderOptions {
        private String clientId;
        private String providerName;
        private String authorizationUrl;
        private String tokenUrl;
        private List<String> scope;
        private Map<String, ScopeGroup> scopeGroups;
        private Map<String, Object> authorizationUrlExtras;
        private IdentityConfig identityConfig;
        private Boolean usePkce;
        private Boolean useAppAwareRedirectCallback;
        private TokenUrlConfig tokenUrlConfig;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ScopeGroup {
        private List<String> scope;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class IdentityConfig {
        private String url;
        private String accountIdentifier;
        private Map<String, Object> headers;
        private Map<String, Object> body;
        private String httpMethodType;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TokenUrlConfig {
        private Boolean useBasicAuthScheme;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Compliance {
        private String fedrampAuthorization;
        private String dodSrgIlx;
        private String itarCompliant;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class McpServer {
        private String authProviderKey;
        private String authType;
        private String description;
        private Map<String, String> headers;
        private String iconEmoji;
        private String url;
    }
}
