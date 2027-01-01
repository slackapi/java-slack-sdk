package test_locally.api.model;

import com.google.gson.Gson;
import com.slack.api.model.manifest.AppManifest;
import com.slack.api.model.manifest.AppManifestParams;
import org.junit.Test;
import test_locally.unit.GsonFactory;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.CoreMatchers.sameInstance;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class AppManifestTest {

    @Test
    public void parser() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"manifest-sandbox\"\n" +
                "    },\n" +
                "    \"features\": {\n" +
                "        \"app_home\": {\n" +
                "            \"home_tab_enabled\": true,\n" +
                "            \"messages_tab_enabled\": false,\n" +
                "            \"messages_tab_read_only_enabled\": false\n" +
                "        },\n" +
                "        \"bot_user\": {\n" +
                "            \"display_name\": \"manifest-sandbox\",\n" +
                "            \"always_online\": true\n" +
                "        },\n" +
                "        \"shortcuts\": [\n" +
                "            {\n" +
                "                \"name\": \"message one\",\n" +
                "                \"type\": \"message\",\n" +
                "                \"callback_id\": \"m\",\n" +
                "                \"description\": \"message\"\n" +
                "            },\n" +
                "            {\n" +
                "                \"name\": \"global one\",\n" +
                "                \"type\": \"global\",\n" +
                "                \"callback_id\": \"g\",\n" +
                "                \"description\": \"global\"\n" +
                "            }\n" +
                "        ],\n" +
                "        \"slash_commands\": [\n" +
                "            {\n" +
                "                \"command\": \"/hey\",\n" +
                "                \"url\": \"https://www.example.com/\",\n" +
                "                \"description\": \"What's up?\",\n" +
                "                \"usage_hint\": \"What's up?\",\n" +
                "                \"should_escape\": true\n" +
                "            }\n" +
                "        ],\n" +
                "        \"unfurl_domains\": [\n" +
                "            \"example.com\"\n" +
                "        ]\n" +
                "    },\n" +
                "    \"oauth_config\": {\n" +
                "        \"redirect_urls\": [\n" +
                "            \"https://www.example.com/foo\"\n" +
                "        ],\n" +
                "        \"scopes\": {\n" +
                "            \"user\": [\n" +
                "                \"search:read\",\n" +
                "                \"channels:read\",\n" +
                "                \"groups:read\",\n" +
                "                \"mpim:read\"\n" +
                "            ],\n" +
                "            \"bot\": [\n" +
                "                \"commands\",\n" +
                "                \"incoming-webhook\",\n" +
                "                \"app_mentions:read\",\n" +
                "                \"links:read\"\n" +
                "            ]\n" +
                "        }\n" +
                "    },\n" +
                "    \"settings\": {\n" +
                "        \"allowed_ip_address_ranges\": [\n" +
                "            \"123.123.123.123/32\"\n" +
                "        ],\n" +
                "        \"event_subscriptions\": {\n" +
                "            \"request_url\": \"https://www.example.com/slack/events\",\n" +
                "            \"user_events\": [\n" +
                "                \"member_joined_channel\"\n" +
                "            ],\n" +
                "            \"bot_events\": [\n" +
                "                \"app_mention\",\n" +
                "                \"link_shared\"\n" +
                "            ]\n" +
                "        },\n" +
                "        \"interactivity\": {\n" +
                "            \"is_enabled\": true,\n" +
                "            \"request_url\": \"https://www.example.com/\",\n" +
                "            \"message_menu_options_url\": \"https://www.example.com/\"\n" +
                "        },\n" +
                "        \"org_deploy_enabled\": true,\n" +
                "        \"socket_mode_enabled\": false,\n" +
                "        \"token_rotation_enabled\": true\n" +
                "    }\n" +
                "}";

        AppManifest appManifest = GsonFactory.createSnakeCase(true, true)
                .fromJson(json, AppManifest.class);
        assertThat(appManifest.getSettings(), is(notNullValue()));
    }

    @Test
    public void releasedSettingsConstructor() {
        AppManifest.EventSubscriptions eventSubscriptions = new AppManifest.EventSubscriptions();
        AppManifest.Interactivity interactivity = new AppManifest.Interactivity();
        List<String> allowedIpAddressRanges = Arrays.asList("192.0.2.0/24");
        AppManifest.Settings settings = new AppManifest.Settings("description", "long description", "#000000",
                eventSubscriptions, interactivity, allowedIpAddressRanges, true, false, true, false, "hermes",
                "remote", true);
        assertThat(settings.getDescription(), is("description"));
        assertThat(settings.getLongDescription(), is("long description"));
        assertThat(settings.getBackgroundColor(), is("#000000"));
        assertThat(settings.getEventSubscriptions(), sameInstance(eventSubscriptions));
        assertThat(settings.getInteractivity(), sameInstance(interactivity));
        assertThat(settings.getAllowedIpAddressRanges(), sameInstance(allowedIpAddressRanges));
        assertThat(settings.getOrgDeployEnabled(), is(true));
        assertThat(settings.getSocketModeEnabled(), is(false));
        assertThat(settings.getTokenRotationEnabled(), is(true));
        assertThat(settings.getAppLevelTokenRotationEnabled(), is(false));
        assertThat(settings.getHermesAppType(), is("hermes"));
        assertThat(settings.getFunctionRuntime(), is("remote"));
        assertThat(settings.getIsMcpEnabled(), is(true));
        assertThat(settings.getIsHosted(), is(nullValue()));
        assertThat(settings.getSiwsLinks(), is(nullValue()));
    }

    @Test
    public void releasedEventSubscriptionsConstructor() {
        AppManifest.EventSubscriptions eventSubscriptions = new AppManifest.EventSubscriptions(
                Arrays.asList("app_mention"), Arrays.asList("reaction_added"), "https://example.com/slack/events");
        assertThat(eventSubscriptions.getBotEvents(), is(Arrays.asList("app_mention")));
        assertThat(eventSubscriptions.getUserEvents(), is(Arrays.asList("reaction_added")));
        assertThat(eventSubscriptions.getRequestUrl(), is("https://example.com/slack/events"));
        assertThat(eventSubscriptions.getMetadataSubscriptions(), is(nullValue()));
    }

    @Test
    public void releasedFeaturesConstructor() {
        AppManifest.AppHome appHome = new AppManifest.AppHome();
        AppManifest.BotUser botUser = new AppManifest.BotUser();
        List<AppManifest.Shortcut> shortcuts = Collections.singletonList(new AppManifest.Shortcut());
        List<AppManifest.SlashCommand> slashCommands = Collections.singletonList(new AppManifest.SlashCommand());
        List<String> unfurlDomains = Arrays.asList("example.com");
        AppManifest.UserConnections userConnections = new AppManifest.UserConnections();
        AppManifest.Features features = new AppManifest.Features(appHome, botUser, shortcuts, slashCommands,
                unfurlDomains, userConnections);
        assertThat(features.getAppHome(), sameInstance(appHome));
        assertThat(features.getBotUser(), sameInstance(botUser));
        assertThat(features.getShortcuts(), sameInstance(shortcuts));
        assertThat(features.getSlashCommands(), sameInstance(slashCommands));
        assertThat(features.getUnfurlDomains(), sameInstance(unfurlDomains));
        assertThat(features.getUserConnections(), sameInstance(userConnections));
        assertThat(features.getAgentView(), is(nullValue()));
        assertThat(features.getAssistantView(), is(nullValue()));
        assertThat(features.getCodeChannels(), is(nullValue()));
        assertThat(features.getRichPreviews(), is(nullValue()));
        assertThat(features.getSearch(), is(nullValue()));
    }

    @Test
    public void releasedAppHomeConstructor() {
        AppManifest.AppHome appHome = new AppManifest.AppHome(true, false, true);
        assertThat(appHome.getHomeTabEnabled(), is(true));
        assertThat(appHome.getMessagesTabEnabled(), is(false));
        assertThat(appHome.getMessagesTabReadOnlyEnabled(), is(true));
        assertThat(appHome.getAgentTasksEnabled(), is(nullValue()));
    }

    @Test
    public void releasedOAuthConfigConstructor() {
        AppManifest.Scopes scopes = new AppManifest.Scopes();
        List<String> redirectUrls = Arrays.asList("https://example.com/slack/oauth_redirect");
        AppManifest.OAuthConfig oauthConfig = new AppManifest.OAuthConfig(scopes, redirectUrls, true, false);
        assertThat(oauthConfig.getScopes(), sameInstance(scopes));
        assertThat(oauthConfig.getRedirectUrls(), sameInstance(redirectUrls));
        assertThat(oauthConfig.getTokenManagementEnabled(), is(true));
        assertThat(oauthConfig.getPkceEnabled(), is(false));
        assertThat(oauthConfig.getIsEnterpriseManagedAuthSupported(), is(nullValue()));
    }

    @Test
    public void releasedScopesConstructor() {
        AppManifest.Scopes scopes = new AppManifest.Scopes(Arrays.asList("chat:write"), Arrays.asList("search:read"));
        assertThat(scopes.getBot(), is(Arrays.asList("chat:write")));
        assertThat(scopes.getUser(), is(Arrays.asList("search:read")));
        assertThat(scopes.getBotOptional(), is(nullValue()));
        assertThat(scopes.getUserOptional(), is(nullValue()));
    }

    @Test
    public void releasedSettingsParamsConstructor() {
        AppManifestParams.EventSubscriptions eventSubscriptions = new AppManifestParams.EventSubscriptions();
        AppManifestParams.Interactivity interactivity = new AppManifestParams.Interactivity();
        List<String> allowedIpAddressRanges = Arrays.asList("192.0.2.0/24");
        AppManifestParams.Settings settings = new AppManifestParams.Settings("description", "long description",
                "#000000", eventSubscriptions, interactivity, allowedIpAddressRanges, true, false, true, "remote");
        assertThat(settings.getDescription(), is("description"));
        assertThat(settings.getLongDescription(), is("long description"));
        assertThat(settings.getBackgroundColor(), is("#000000"));
        assertThat(settings.getEventSubscriptions(), sameInstance(eventSubscriptions));
        assertThat(settings.getInteractivity(), sameInstance(interactivity));
        assertThat(settings.getAllowedIpAddressRanges(), sameInstance(allowedIpAddressRanges));
        assertThat(settings.getOrgDeployEnabled(), is(true));
        assertThat(settings.getSocketModeEnabled(), is(false));
        assertThat(settings.getTokenRotationEnabled(), is(true));
        assertThat(settings.getFunctionRuntime(), is("remote"));
        assertThat(settings.getAppLevelTokenRotationEnabled(), is(nullValue()));
        assertThat(settings.getIsMcpEnabled(), is(nullValue()));
        assertThat(settings.getIsHosted(), is(nullValue()));
        assertThat(settings.getSiwsLinks(), is(nullValue()));
        assertThat(settings.getIncomingWebhooks(), is(nullValue()));
    }

    @Test
    public void releasedEventSubscriptionsParamsConstructor() {
        AppManifestParams.EventSubscriptions eventSubscriptions = new AppManifestParams.EventSubscriptions(
                Arrays.asList("app_mention"), Arrays.asList("reaction_added"), "https://example.com/slack/events");
        assertThat(eventSubscriptions.getBotEvents(), is(Arrays.asList("app_mention")));
        assertThat(eventSubscriptions.getUserEvents(), is(Arrays.asList("reaction_added")));
        assertThat(eventSubscriptions.getRequestUrl(), is("https://example.com/slack/events"));
        assertThat(eventSubscriptions.getMetadataSubscriptions(), is(nullValue()));
    }

    @Test
    public void releasedFeaturesParamsConstructor() {
        AppManifestParams.AppHome appHome = new AppManifestParams.AppHome();
        AppManifestParams.BotUser botUser = new AppManifestParams.BotUser();
        List<AppManifestParams.Shortcut> shortcuts = Collections.singletonList(new AppManifestParams.Shortcut());
        List<AppManifestParams.SlashCommand> slashCommands =
                Collections.singletonList(new AppManifestParams.SlashCommand());
        List<String> unfurlDomains = Arrays.asList("example.com");
        AppManifestParams.UserConnections userConnections = new AppManifestParams.UserConnections();
        AppManifestParams.Features features = new AppManifestParams.Features(appHome, botUser, shortcuts,
                slashCommands, unfurlDomains, userConnections);
        assertThat(features.getAppHome(), sameInstance(appHome));
        assertThat(features.getBotUser(), sameInstance(botUser));
        assertThat(features.getShortcuts(), sameInstance(shortcuts));
        assertThat(features.getSlashCommands(), sameInstance(slashCommands));
        assertThat(features.getUnfurlDomains(), sameInstance(unfurlDomains));
        assertThat(features.getUserConnections(), sameInstance(userConnections));
        assertThat(features.getAgentView(), is(nullValue()));
        assertThat(features.getAssistantView(), is(nullValue()));
        assertThat(features.getCodeChannels(), is(nullValue()));
        assertThat(features.getRichPreviews(), is(nullValue()));
        assertThat(features.getSearch(), is(nullValue()));
    }

    @Test
    public void releasedAppHomeParamsConstructor() {
        AppManifestParams.AppHome appHome = new AppManifestParams.AppHome(true, false, true);
        assertThat(appHome.getHomeTabEnabled(), is(true));
        assertThat(appHome.getMessagesTabEnabled(), is(false));
        assertThat(appHome.getMessagesTabReadOnlyEnabled(), is(true));
        assertThat(appHome.getAgentTasksEnabled(), is(nullValue()));
    }

    @Test
    public void releasedOAuthConfigParamsConstructor() {
        AppManifestParams.Scopes scopes = new AppManifestParams.Scopes();
        List<String> redirectUrls = Arrays.asList("https://example.com/slack/oauth_redirect");
        AppManifestParams.OAuthConfig oauthConfig = new AppManifestParams.OAuthConfig(scopes, redirectUrls, true);
        assertThat(oauthConfig.getScopes(), sameInstance(scopes));
        assertThat(oauthConfig.getRedirectUrls(), sameInstance(redirectUrls));
        assertThat(oauthConfig.getTokenManagementEnabled(), is(true));
        assertThat(oauthConfig.getPkceEnabled(), is(nullValue()));
        assertThat(oauthConfig.getIsEnterpriseManagedAuthSupported(), is(nullValue()));
    }

    @Test
    public void releasedScopesParamsConstructor() {
        AppManifestParams.Scopes scopes = new AppManifestParams.Scopes(Arrays.asList("chat:write"),
                Arrays.asList("search:read"));
        assertThat(scopes.getBot(), is(Arrays.asList("chat:write")));
        assertThat(scopes.getUser(), is(Arrays.asList("search:read")));
        assertThat(scopes.getBotOptional(), is(nullValue()));
        assertThat(scopes.getUserOptional(), is(nullValue()));
    }

    @Test
    public void releasedParameterPropertyParamsConstructor() {
        AppManifestParams.ParameterProperty property = new AppManifestParams.ParameterProperty("string",
                "description", "title", "hint", 1, 2, 3, 4);
        assertThat(property.getType(), is("string"));
        assertThat(property.getDescription(), is("description"));
        assertThat(property.getTitle(), is("title"));
        assertThat(property.getHint(), is("hint"));
        assertThat(property.getMinLength(), is(1));
        assertThat(property.getMaxLength(), is(2));
        assertThat(property.getMinimum(), is(3));
        assertThat(property.getMaximum(), is(4));
        assertThat(property.getName(), is(nullValue()));
        assertThat(property.getRequired(), is(nullValue()));
    }

    @Test
    @SuppressWarnings("deprecation")
    public void legacyFunctionParameterConstructors() {
        AppManifest.ParameterProperty manifestProperty = new AppManifest.ParameterProperty("number", "value", true,
                "description", "title", "hint", 1, 2, 3, 4);
        assertThat(manifestProperty.getType(), is("number"));
        assertThat(manifestProperty.getName(), is("value"));
        assertThat(manifestProperty.isRequired(), is(true));
        assertThat(manifestProperty.getDescription(), is("description"));
        assertThat(manifestProperty.getTitle(), is("title"));
        assertThat(manifestProperty.getHint(), is("hint"));
        assertThat(manifestProperty.getMinLength(), is(1));
        assertThat(manifestProperty.getMaxLength(), is(2));
        assertThat(manifestProperty.getMinimum(), is(3));
        assertThat(manifestProperty.getMaximum(), is(4));
        assertThat(manifestProperty.getMinimumDecimal(), is(nullValue()));
        assertThat(manifestProperty.getMaximumDecimal(), is(nullValue()));

        AppManifestParams.ParameterProperty paramsProperty = new AppManifestParams.ParameterProperty("number",
                "description", "title", "hint", "value", true, 1, 2, 3, 4);
        assertThat(paramsProperty.getType(), is("number"));
        assertThat(paramsProperty.getDescription(), is("description"));
        assertThat(paramsProperty.getTitle(), is("title"));
        assertThat(paramsProperty.getHint(), is("hint"));
        assertThat(paramsProperty.getName(), is("value"));
        assertThat(paramsProperty.getRequired(), is(true));
        assertThat(paramsProperty.getMinLength(), is(1));
        assertThat(paramsProperty.getMaxLength(), is(2));
        assertThat(paramsProperty.getMinimum(), is(3));
        assertThat(paramsProperty.getMaximum(), is(4));
        assertThat(paramsProperty.getMinimumDecimal(), is(nullValue()));
        assertThat(paramsProperty.getMaximumDecimal(), is(nullValue()));
    }

    @Test
    @SuppressWarnings("deprecation")
    public void functionParameterBounds() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"temperature\"\n" +
                "    },\n" +
                "    \"functions\": {\n" +
                "        \"convert_temperature\": {\n" +
                "            \"title\": \"Convert temperature\",\n" +
                "            \"description\": \"Converts a temperature\",\n" +
                "            \"input_parameters\": {\n" +
                "                \"value\": {\n" +
                "                    \"type\": \"number\",\n" +
                "                    \"name\": \"value\",\n" +
                "                    \"is_required\": true,\n" +
                "                    \"minimum\": 0,\n" +
                "                    \"maximum\": 26.2\n" +
                "                },\n" +
                "                \"ratio\": {\n" +
                "                    \"type\": \"number\",\n" +
                "                    \"name\": \"ratio\",\n" +
                "                    \"minimum\": -1.5,\n" +
                "                    \"maximum\": 1.5\n" +
                "                },\n" +
                "                \"count\": {\n" +
                "                    \"type\": \"number\",\n" +
                "                    \"name\": \"count\",\n" +
                "                    \"minimum\": 1,\n" +
                "                    \"maximum\": 10\n" +
                "                }\n" +
                "            },\n" +
                "            \"output_parameters\": {}\n" +
                "        }\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest manifest = gson.fromJson(json, AppManifest.class);
        Map<String, AppManifest.ParameterProperty> manifestParameters = manifest.getFunctions()
                .get("convert_temperature").getInputParameters();

        AppManifest.ParameterProperty value = manifestParameters.get("value");
        assertThat(value.getType(), is("number"));
        assertThat(value.getName(), is("value"));
        assertThat(value.isRequired(), is(true));
        assertThat(value.getMinimum(), is(0));
        assertThat(value.getMaximum(), is(nullValue()));
        assertThat(value.getMinimumDecimal(), is(nullValue()));
        assertThat(value.getMaximumDecimal(), is(new BigDecimal("26.2")));

        AppManifest.ParameterProperty ratio = manifestParameters.get("ratio");
        assertThat(ratio.getMinimum(), is(nullValue()));
        assertThat(ratio.getMaximum(), is(nullValue()));
        assertThat(ratio.getMinimumDecimal(), is(new BigDecimal("-1.5")));
        assertThat(ratio.getMaximumDecimal(), is(new BigDecimal("1.5")));

        AppManifest.ParameterProperty count = manifestParameters.get("count");
        assertThat(count.getMinimum(), is(1));
        assertThat(count.getMaximum(), is(10));
        assertThat(count.getMinimumDecimal(), is(nullValue()));
        assertThat(count.getMaximumDecimal(), is(nullValue()));

        String manifestJson = gson.toJson(manifest);
        assertThat(manifestJson, containsString("\"value\":{\"type\":\"number\",\"name\":\"value\","
                + "\"is_required\":true,\"minimum\":0,\"maximum\":26.2}"));
        assertThat(manifestJson, containsString("\"ratio\":{\"type\":\"number\",\"name\":\"ratio\","
                + "\"is_required\":false,\"minimum\":-1.5,\"maximum\":1.5}"));
        assertThat(manifestJson, containsString("\"count\":{\"type\":\"number\",\"name\":\"count\","
                + "\"is_required\":false,\"minimum\":1,\"maximum\":10}"));
        assertThat(manifestJson.contains("decimal"), is(false));
        AppManifest reparsedManifest = gson.fromJson(manifestJson, AppManifest.class);
        assertThat(reparsedManifest.getFunctions().get("convert_temperature").getInputParameters()
                .get("value").getMaximumDecimal(), is(new BigDecimal("26.2")));

        String paramsInputJson = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"temperature\"\n" +
                "    },\n" +
                "    \"functions\": {\n" +
                "        \"convert_temperature\": {\n" +
                "            \"title\": \"Convert temperature\",\n" +
                "            \"description\": \"Converts a temperature\",\n" +
                "            \"input_parameters\": {\n" +
                "                \"properties\": {\n" +
                "                    \"value\": {\n" +
                "                        \"type\": \"number\",\n" +
                "                        \"name\": \"value\",\n" +
                "                        \"is_required\": true,\n" +
                "                        \"minimum\": 0,\n" +
                "                        \"maximum\": 26.2\n" +
                "                    },\n" +
                "                    \"ratio\": {\n" +
                "                        \"type\": \"number\",\n" +
                "                        \"name\": \"ratio\",\n" +
                "                        \"minimum\": -1.5,\n" +
                "                        \"maximum\": 1.5\n" +
                "                    },\n" +
                "                    \"count\": {\n" +
                "                        \"type\": \"number\",\n" +
                "                        \"name\": \"count\",\n" +
                "                        \"minimum\": 1,\n" +
                "                        \"maximum\": 10\n" +
                "                    }\n" +
                "                }\n" +
                "            },\n" +
                "            \"output_parameters\": {}\n" +
                "        }\n" +
                "    }\n" +
                "}";
        AppManifestParams params = gson.fromJson(paramsInputJson, AppManifestParams.class);
        Map<String, AppManifestParams.ParameterProperty> paramsParameters = params.getFunctions()
                .get("convert_temperature").getInputParameters().getProperties();

        AppManifestParams.ParameterProperty paramsValue = paramsParameters.get("value");
        assertThat(paramsValue.getType(), is("number"));
        assertThat(paramsValue.getName(), is("value"));
        assertThat(paramsValue.getRequired(), is(true));
        assertThat(paramsValue.getMinimum(), is(0));
        assertThat(paramsValue.getMaximum(), is(nullValue()));
        assertThat(paramsValue.getMinimumDecimal(), is(nullValue()));
        assertThat(paramsValue.getMaximumDecimal(), is(new BigDecimal("26.2")));

        AppManifestParams.ParameterProperty paramsRatio = paramsParameters.get("ratio");
        assertThat(paramsRatio.getMinimum(), is(nullValue()));
        assertThat(paramsRatio.getMaximum(), is(nullValue()));
        assertThat(paramsRatio.getMinimumDecimal(), is(new BigDecimal("-1.5")));
        assertThat(paramsRatio.getMaximumDecimal(), is(new BigDecimal("1.5")));

        AppManifestParams.ParameterProperty paramsCount = paramsParameters.get("count");
        assertThat(paramsCount.getMinimum(), is(1));
        assertThat(paramsCount.getMaximum(), is(10));
        assertThat(paramsCount.getMinimumDecimal(), is(nullValue()));
        assertThat(paramsCount.getMaximumDecimal(), is(nullValue()));

        String paramsJson = gson.toJson(params);
        assertThat(paramsJson, containsString("\"value\":{\"type\":\"number\",\"name\":\"value\","
                + "\"is_required\":true,\"minimum\":0,\"maximum\":26.2}"));
        assertThat(paramsJson, containsString("\"ratio\":{\"type\":\"number\",\"name\":\"ratio\","
                + "\"minimum\":-1.5,\"maximum\":1.5}"));
        assertThat(paramsJson, containsString("\"count\":{\"type\":\"number\",\"name\":\"count\","
                + "\"minimum\":1,\"maximum\":10}"));
        assertThat(paramsJson.contains("decimal"), is(false));
        AppManifestParams reparsedParams = gson.fromJson(paramsJson, AppManifestParams.class);
        assertThat(reparsedParams.getFunctions().get("convert_temperature").getInputParameters()
                .getProperties().get("value").getMaximumDecimal(), is(new BigDecimal("26.2")));
    }

    @Test
    @SuppressWarnings("deprecation")
    public void functionParameterBoundsSerialization() {
        Gson gson = GsonFactory.createSnakeCase(true, true);

        String manifestPropertyJson = gson.toJson(AppManifest.ParameterProperty.builder()
                .type("number")
                .name("value")
                .required(true)
                .minimum(0)
                .maximumDecimal(new BigDecimal("26.2"))
                .build());
        assertThat(manifestPropertyJson, is("{\"type\":\"number\",\"name\":\"value\","
                + "\"is_required\":true,\"minimum\":0,\"maximum\":26.2}"));

        String paramsPropertyJson = gson.toJson(AppManifestParams.ParameterProperty.builder()
                .type("number")
                .name("value")
                .required(true)
                .minimumDecimal(new BigDecimal("-1.5"))
                .maximumDecimal(new BigDecimal("26.2"))
                .build());
        assertThat(paramsPropertyJson, is("{\"type\":\"number\",\"name\":\"value\","
                + "\"is_required\":true,\"minimum\":-1.5,\"maximum\":26.2}"));
    }

    @Test
    public void userConnections() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"connector\"\n" +
                "    },\n" +
                "    \"features\": {\n" +
                "        \"user_connections\": {\n" +
                "            \"is_enabled\": true,\n" +
                "            \"auth_hosts\": [\n" +
                "                \"example.com\",\n" +
                "                \"auth.example.com\"\n" +
                "            ]\n" +
                "        }\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest appManifest = gson.fromJson(json, AppManifest.class);
        AppManifest.UserConnections userConnections = appManifest.getFeatures().getUserConnections();
        assertThat(userConnections.getIsEnabled(), is(true));
        assertThat(userConnections.getAuthHosts(), is(Arrays.asList("example.com", "auth.example.com")));

        String serialized = gson.toJson(appManifest);
        assertThat(serialized, containsString(
                "\"user_connections\":{\"is_enabled\":true,\"auth_hosts\":[\"example.com\",\"auth.example.com\"]}"));
    }

    @Test
    public void userConnectionsParams() {
        AppManifestParams params = AppManifestParams.builder()
                .features(AppManifestParams.Features.builder()
                        .userConnections(AppManifestParams.UserConnections.builder()
                                .isEnabled(false)
                                .authHosts(Arrays.asList("example.com"))
                                .build())
                        .build())
                .build();

        String serialized = GsonFactory.createSnakeCase(true, true).toJson(params);
        assertThat(serialized, containsString(
                "\"user_connections\":{\"is_enabled\":false,\"auth_hosts\":[\"example.com\"]}"));
    }

    @Test
    public void agentFeatures() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"agent\"\n" +
                "    },\n" +
                "    \"features\": {\n" +
                "        \"agent_view\": {\n" +
                "            \"agent_description\": \"Helps you get things done\",\n" +
                "            \"suggested_prompts\": [\n" +
                "                {\"title\": \"Summarize\", \"message\": \"Summarize this channel\"}\n" +
                "            ],\n" +
                "            \"actions\": [\n" +
                "                {\"name\": \"summarize\", \"description\": \"Summarize the current view\"}\n" +
                "            ]\n" +
                "        },\n" +
                "        \"app_home\": {\n" +
                "            \"agent_tasks_enabled\": false\n" +
                "        },\n" +
                "        \"assistant_view\": {\n" +
                "            \"assistant_description\": \"Answers questions\",\n" +
                "            \"suggested_prompts\": [\n" +
                "                {\"title\": \"Ask\", \"message\": \"What changed today?\"}\n" +
                "            ],\n" +
                "            \"actions\": [\n" +
                "                {\"name\": \"ask\", \"description\": \"Ask a question\"}\n" +
                "            ]\n" +
                "        },\n" +
                "        \"code_channels\": {\n" +
                "            \"enabled\": true,\n" +
                "            \"slash_command_url\": \"https://example.com/slack/code-channel-commands\",\n" +
                "            \"suppress_mention_ephemeral\": false\n" +
                "        }\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest.Features features = gson.fromJson(json, AppManifest.class).getFeatures();
        assertThat(features.getAgentView().getAgentDescription(), is("Helps you get things done"));
        assertThat(features.getAgentView().getSuggestedPrompts().get(0).getMessage(), is("Summarize this channel"));
        assertThat(features.getAgentView().getActions().get(0).getName(), is("summarize"));
        assertThat(features.getAppHome().getAgentTasksEnabled(), is(false));
        assertThat(features.getAssistantView().getAssistantDescription(), is("Answers questions"));
        assertThat(features.getAssistantView().getSuggestedPrompts().get(0).getTitle(), is("Ask"));
        assertThat(features.getAssistantView().getActions().get(0).getDescription(), is("Ask a question"));
        assertThat(features.getCodeChannels().getEnabled(), is(true));
        assertThat(features.getCodeChannels().getSlashCommandUrl(), is("https://example.com/slack/code-channel-commands"));
        assertThat(features.getCodeChannels().getSuppressMentionEphemeral(), is(false));
    }

    @Test
    public void agentFeaturesParams() {
        AppManifestParams params = AppManifestParams.builder()
                .features(AppManifestParams.Features.builder()
                        .agentView(AppManifestParams.AgentView.builder()
                                .agentDescription("Helps you get things done")
                                .actions(Arrays.asList(AppManifestParams.Action.builder()
                                        .name("summarize")
                                        .description("Summarize the current view")
                                        .build()))
                                .build())
                        .appHome(AppManifestParams.AppHome.builder()
                                .agentTasksEnabled(false)
                                .build())
                        .assistantView(AppManifestParams.AssistantView.builder()
                                .assistantDescription("Answers questions")
                                .suggestedPrompts(Arrays.asList(AppManifestParams.SuggestedPrompt.builder()
                                        .title("Ask")
                                        .message("What changed today?")
                                        .build()))
                                .build())
                        .codeChannels(AppManifestParams.CodeChannels.builder()
                                .enabled(true)
                                .slashCommandUrl("https://example.com/slack/code-channel-commands")
                                .suppressMentionEphemeral(false)
                                .build())
                        .build())
                .build();

        String serialized = GsonFactory.createSnakeCase(true, true).toJson(params);
        assertThat(serialized, containsString(
                "\"agent_view\":{\"agent_description\":\"Helps you get things done\",\"actions\":[{\"name\":\"summarize\",\"description\":\"Summarize the current view\"}]}"));
        assertThat(serialized, containsString("\"app_home\":{\"agent_tasks_enabled\":false}"));
        assertThat(serialized, containsString(
                "\"assistant_view\":{\"assistant_description\":\"Answers questions\",\"suggested_prompts\":[{\"title\":\"Ask\",\"message\":\"What changed today?\"}]}"));
        assertThat(serialized, containsString(
                "\"code_channels\":{\"enabled\":true,\"slash_command_url\":\"https://example.com/slack/code-channel-commands\",\"suppress_mention_ephemeral\":false}"));
    }

    @Test
    public void mcpServers() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"agent\"\n" +
                "    },\n" +
                "    \"settings\": {\n" +
                "        \"is_mcp_enabled\": true\n" +
                "    },\n" +
                "    \"mcp_servers\": {\n" +
                "        \"dashboards\": {\n" +
                "            \"auth_provider_key\": \"dashboards_oauth\",\n" +
                "            \"auth_type\": \"manual_auth\",\n" +
                "            \"description\": \"Query dashboards and metrics\",\n" +
                "            \"headers\": {\"X-Team\": \"example\"},\n" +
                "            \"icon_emoji\": \":bar_chart:\",\n" +
                "            \"url\": \"https://example.com/mcp\"\n" +
                "        }\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest appManifest = gson.fromJson(json, AppManifest.class);
        assertThat(appManifest.getSettings().getIsMcpEnabled(), is(true));
        AppManifest.McpServer server = appManifest.getMcpServers().get("dashboards");
        assertThat(server.getAuthProviderKey(), is("dashboards_oauth"));
        assertThat(server.getAuthType(), is("manual_auth"));
        assertThat(server.getDescription(), is("Query dashboards and metrics"));
        assertThat(server.getHeaders().get("X-Team"), is("example"));
        assertThat(server.getIconEmoji(), is(":bar_chart:"));
        assertThat(server.getUrl(), is("https://example.com/mcp"));
    }

    @Test
    public void mcpServersParams() {
        AppManifestParams params = AppManifestParams.builder()
                .settings(AppManifestParams.Settings.builder()
                        .isMcpEnabled(true)
                        .build())
                .mcpServers(Collections.singletonMap("dashboards", AppManifestParams.McpServer.builder()
                        .authProviderKey("dashboards_oauth")
                        .authType("no_auth")
                        .description("Query dashboards and metrics")
                        .headers(Collections.singletonMap("X-Team", "example"))
                        .iconEmoji(":bar_chart:")
                        .url("https://example.com/mcp")
                        .build()))
                .build();

        String serialized = GsonFactory.createSnakeCase(true, true).toJson(params);
        assertThat(serialized, containsString("\"settings\":{\"is_mcp_enabled\":true}"));
        assertThat(serialized, containsString(
                "\"mcp_servers\":{\"dashboards\":{\"auth_provider_key\":\"dashboards_oauth\",\"auth_type\":\"no_auth\",\"description\":\"Query dashboards and metrics\",\"headers\":{\"X-Team\":\"example\"},\"icon_emoji\":\":bar_chart:\",\"url\":\"https://example.com/mcp\"}}"));
    }

    @Test
    public void richPreviewsAndSearch() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"search\"\n" +
                "    },\n" +
                "    \"features\": {\n" +
                "        \"rich_previews\": {\n" +
                "            \"allow_same_origin\": false,\n" +
                "            \"domain_allowlist\": [\"example.com\"],\n" +
                "            \"entity_types\": [\"slack#/entities/task\"],\n" +
                "            \"is_active\": true,\n" +
                "            \"slug\": {\"hide_display_id\": true}\n" +
                "        },\n" +
                "        \"search\": {\n" +
                "            \"search_filters_function_callback_id\": \"search_filters\",\n" +
                "            \"search_function_callback_id\": \"search\",\n" +
                "            \"slackbot_metadata\": {\n" +
                "                \"description\": \"Searches the example knowledge base\",\n" +
                "                \"examples\": [\"Find the onboarding guide\"],\n" +
                "                \"example_query\": \"onboarding guide\"\n" +
                "            }\n" +
                "        }\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest.Features features = gson.fromJson(json, AppManifest.class).getFeatures();
        assertThat(features.getRichPreviews().getAllowSameOrigin(), is(false));
        assertThat(features.getRichPreviews().getDomainAllowlist(), is(Arrays.asList("example.com")));
        assertThat(features.getRichPreviews().getEntityTypes(), is(Arrays.asList("slack#/entities/task")));
        assertThat(features.getRichPreviews().getIsActive(), is(true));
        assertThat(features.getRichPreviews().getSlug().getHideDisplayId(), is(true));
        assertThat(features.getSearch().getSearchFiltersFunctionCallbackId(), is("search_filters"));
        assertThat(features.getSearch().getSearchFunctionCallbackId(), is("search"));
        assertThat(features.getSearch().getSlackbotMetadata().getDescription(), is("Searches the example knowledge base"));
        assertThat(features.getSearch().getSlackbotMetadata().getExamples(), is(Arrays.asList("Find the onboarding guide")));
        assertThat(features.getSearch().getSlackbotMetadata().getExampleQuery(), is("onboarding guide"));
    }

    @Test
    public void richPreviewsAndSearchParams() {
        AppManifestParams params = AppManifestParams.builder()
                .features(AppManifestParams.Features.builder()
                        .richPreviews(AppManifestParams.RichPreviews.builder()
                                .allowSameOrigin(false)
                                .domainAllowlist(Arrays.asList("example.com"))
                                .entityTypes(Arrays.asList("slack#/entities/task"))
                                .isActive(true)
                                .slug(AppManifestParams.RichPreviewsSlug.builder().hideDisplayId(true).build())
                                .build())
                        .search(AppManifestParams.Search.builder()
                                .searchFiltersFunctionCallbackId("search_filters")
                                .searchFunctionCallbackId("search")
                                .slackbotMetadata(AppManifestParams.SearchSlackbotMetadata.builder()
                                        .description("Searches the example knowledge base")
                                        .examples(Arrays.asList("Find the onboarding guide"))
                                        .exampleQuery("onboarding guide")
                                        .build())
                                .build())
                        .build())
                .build();

        String serialized = GsonFactory.createSnakeCase(true, true).toJson(params);
        assertThat(serialized, containsString(
                "\"rich_previews\":{\"allow_same_origin\":false,\"domain_allowlist\":[\"example.com\"],\"entity_types\":[\"slack#/entities/task\"],\"is_active\":true,\"slug\":{\"hide_display_id\":true}}"));
        assertThat(serialized, containsString(
                "\"search\":{\"search_filters_function_callback_id\":\"search_filters\",\"search_function_callback_id\":\"search\",\"slackbot_metadata\":{\"description\":\"Searches the example knowledge base\",\"examples\":[\"Find the onboarding guide\"],\"example_query\":\"onboarding guide\"}}"));
    }

    @Test
    public void oauthConfig() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"agent\"\n" +
                "    },\n" +
                "    \"oauth_config\": {\n" +
                "        \"scopes\": {\n" +
                "            \"bot\": [\"chat:write\", \"channels:history\"],\n" +
                "            \"bot_optional\": [\"channels:history\"],\n" +
                "            \"user\": [\"search:read\"],\n" +
                "            \"user_optional\": [\"search:read\"]\n" +
                "        },\n" +
                "        \"pkce_enabled\": true,\n" +
                "        \"is_enterprise_managed_auth_supported\": false\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest.OAuthConfig oauthConfig = gson.fromJson(json, AppManifest.class).getOauthConfig();
        assertThat(oauthConfig.getScopes().getBotOptional(), is(Arrays.asList("channels:history")));
        assertThat(oauthConfig.getScopes().getUserOptional(), is(Arrays.asList("search:read")));
        assertThat(oauthConfig.getPkceEnabled(), is(true));
        assertThat(oauthConfig.getIsEnterpriseManagedAuthSupported(), is(false));
    }

    @Test
    public void oauthConfigParams() {
        AppManifestParams params = AppManifestParams.builder()
                .oauthConfig(AppManifestParams.OAuthConfig.builder()
                        .scopes(AppManifestParams.Scopes.builder()
                                .bot(Arrays.asList("chat:write", "channels:history"))
                                .botOptional(Arrays.asList("channels:history"))
                                .userOptional(Arrays.asList("search:read"))
                                .build())
                        .pkceEnabled(true)
                        .isEnterpriseManagedAuthSupported(false)
                        .build())
                .settings(AppManifestParams.Settings.builder()
                        .appLevelTokenRotationEnabled(true)
                        .build())
                .build();

        String serialized = GsonFactory.createSnakeCase(true, true).toJson(params);
        assertThat(serialized, containsString(
                "\"oauth_config\":{\"scopes\":{\"bot\":[\"chat:write\",\"channels:history\"],\"bot_optional\":[\"channels:history\"],\"user_optional\":[\"search:read\"]},\"pkce_enabled\":true,\"is_enterprise_managed_auth_supported\":false}"));
        assertThat(serialized, containsString("\"settings\":{\"app_level_token_rotation_enabled\":true}"));
    }

    @Test
    public void metadataSubscriptions() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"listener\"\n" +
                "    },\n" +
                "    \"settings\": {\n" +
                "        \"event_subscriptions\": {\n" +
                "            \"bot_events\": [\"message_metadata_posted\"],\n" +
                "            \"metadata_subscriptions\": [\n" +
                "                {\"app_id\": \"A0123456789\", \"event_type\": \"task_created\"}\n" +
                "            ]\n" +
                "        }\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest.EventSubscriptions subscriptions = gson.fromJson(json, AppManifest.class).getSettings().getEventSubscriptions();
        assertThat(subscriptions.getMetadataSubscriptions().get(0).getAppId(), is("A0123456789"));
        assertThat(subscriptions.getMetadataSubscriptions().get(0).getEventType(), is("task_created"));

        AppManifestParams params = AppManifestParams.builder()
                .settings(AppManifestParams.Settings.builder()
                        .eventSubscriptions(AppManifestParams.EventSubscriptions.builder()
                                .metadataSubscriptions(Arrays.asList(AppManifestParams.MetadataSubscription.builder()
                                        .appId("A0123456789")
                                        .eventType("task_created")
                                        .build()))
                                .build())
                        .build())
                .build();
        assertThat(gson.toJson(params), containsString(
                "\"metadata_subscriptions\":[{\"app_id\":\"A0123456789\",\"event_type\":\"task_created\"}]"));
    }

    @Test
    public void hostedSettings() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"hosted\"\n" +
                "    },\n" +
                "    \"settings\": {\n" +
                "        \"is_hosted\": true,\n" +
                "        \"siws_links\": {\"initiate_uri\": \"https://example.com/siws\"}\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest.Settings settings = gson.fromJson(json, AppManifest.class).getSettings();
        assertThat(settings.getIsHosted(), is(true));
        assertThat(settings.getSiwsLinks().getInitiateUri(), is("https://example.com/siws"));

        AppManifestParams params = AppManifestParams.builder()
                .settings(AppManifestParams.Settings.builder()
                        .isHosted(true)
                        .siwsLinks(AppManifestParams.SiwsLinks.builder().initiateUri("https://example.com/siws").build())
                        .build())
                .build();
        assertThat(gson.toJson(params), containsString(
                "\"settings\":{\"is_hosted\":true,\"siws_links\":{\"initiate_uri\":\"https://example.com/siws\"}}"));
    }

    @Test
    public void managedAppSettings() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"managed\"\n" +
                "    },\n" +
                "    \"settings\": {\n" +
                "        \"managed_app_settings\": {\n" +
                "            \"external_app_management_url\": \"https://example.com/apps/A0123456789\",\n" +
                "            \"is_install_from_slack_disabled\": true\n" +
                "        }\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest.ManagedAppSettings managedAppSettings = gson.fromJson(json, AppManifest.class)
                .getSettings().getManagedAppSettings();
        assertThat(managedAppSettings.getExternalAppManagementUrl(), is("https://example.com/apps/A0123456789"));
        assertThat(managedAppSettings.getIsInstallFromSlackDisabled(), is(true));

        AppManifestParams params = AppManifestParams.builder()
                .settings(AppManifestParams.Settings.builder()
                        .managedAppSettings(AppManifestParams.ManagedAppSettings.builder()
                                .externalAppManagementUrl("https://example.com/apps/A0123456789")
                                .isInstallFromSlackDisabled(true)
                                .build())
                        .build())
                .build();
        assertThat(gson.toJson(params), containsString(
                "\"settings\":{\"managed_app_settings\":{\"external_app_management_url\":\"https://example.com/apps/A0123456789\",\"is_install_from_slack_disabled\":true}}"));
    }

    @Test
    public void incomingWebhooksSettings() {
        AppManifestParams params = AppManifestParams.builder()
                .settings(AppManifestParams.Settings.builder()
                        .incomingWebhooks(AppManifestParams.IncomingWebhooks.builder()
                                .incomingWebhooksEnabled(true)
                                .build())
                        .build())
                .build();
        Gson gson = GsonFactory.createSnakeCase(true, true);
        assertThat(gson.toJson(params), containsString(
                "\"settings\":{\"incoming_webhooks\":{\"incoming_webhooks_enabled\":true}}"));
    }

    @Test
    public void datastoresAndOutgoingDomains() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"drafts\"\n" +
                "    },\n" +
                "    \"datastores\": {\n" +
                "        \"drafts\": {\n" +
                "            \"primary_key\": \"id\",\n" +
                "            \"time_to_live_attribute\": \"expire_ts\",\n" +
                "            \"attributes\": {\n" +
                "                \"id\": {\"type\": \"string\"},\n" +
                "                \"tags\": {\"type\": \"array\", \"items\": {\"type\": \"string\"}}\n" +
                "            }\n" +
                "        }\n" +
                "    },\n" +
                "    \"outgoing_domains\": [\"api.example.com\"]\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest manifest = gson.fromJson(json, AppManifest.class);
        AppManifest.Datastore datastore = manifest.getDatastores().get("drafts");
        assertThat(datastore.getPrimaryKey(), is("id"));
        assertThat(datastore.getTimeToLiveAttribute(), is("expire_ts"));
        assertThat(datastore.getAttributes().get("tags").getItems().get("type"), is("string"));
        assertThat(manifest.getOutgoingDomains().get(0), is("api.example.com"));

        Map<String, Object> items = new HashMap<>();
        items.put("type", "string");
        Map<String, AppManifestParams.DatastoreAttribute> attributes = new LinkedHashMap<>();
        attributes.put("id", AppManifestParams.DatastoreAttribute.builder().type("string").build());
        attributes.put("tags", AppManifestParams.DatastoreAttribute.builder().type("array").items(items).build());
        AppManifestParams params = AppManifestParams.builder()
                .datastores(Collections.singletonMap("drafts", AppManifestParams.Datastore.builder()
                        .primaryKey("id")
                        .timeToLiveAttribute("expire_ts")
                        .attributes(attributes)
                        .build()))
                .outgoingDomains(Collections.singletonList("api.example.com"))
                .build();
        assertThat(gson.toJson(params), containsString(
                "\"datastores\":{\"drafts\":{\"primary_key\":\"id\",\"time_to_live_attribute\":\"expire_ts\",\"attributes\":{\"id\":{\"type\":\"string\"},\"tags\":{\"type\":\"array\",\"items\":{\"type\":\"string\"}}}}},\"outgoing_domains\":[\"api.example.com\"]"));
    }

    @Test
    public void externalAuthProviders() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"connections\"\n" +
                "    },\n" +
                "    \"external_auth_providers\": {\n" +
                "        \"oauth2\": {\n" +
                "            \"acme\": {\n" +
                "                \"provider_type\": \"CUSTOM\",\n" +
                "                \"options\": {\n" +
                "                    \"client_id\": \"1234567890\",\n" +
                "                    \"provider_name\": \"Acme\",\n" +
                "                    \"authorization_url\": \"https://acme.example.com/oauth/authorize\",\n" +
                "                    \"token_url\": \"https://acme.example.com/oauth/token\",\n" +
                "                    \"scope\": [\"profile\"],\n" +
                "                    \"authorization_url_extras\": {\"prompt\": \"consent\"},\n" +
                "                    \"identity_config\": {\n" +
                "                        \"url\": \"https://acme.example.com/userinfo\",\n" +
                "                        \"account_identifier\": \"$.user.id\",\n" +
                "                        \"headers\": {\"Accept\": \"application/json\"},\n" +
                "                        \"body\": {\"fields\": \"id\"},\n" +
                "                        \"http_method_type\": \"POST\"\n" +
                "                    },\n" +
                "                    \"use_pkce\": true,\n" +
                "                    \"token_url_config\": {\"use_basic_auth_scheme\": true}\n" +
                "                }\n" +
                "            },\n" +
                "            \"google\": {\n" +
                "                \"provider_type\": \"SLACK_PROVIDED\",\n" +
                "                \"options\": {\n" +
                "                    \"client_id\": \"1234567890.apps.googleusercontent.com\",\n" +
                "                    \"scope\": [\"https://www.googleapis.com/auth/userinfo.email\"],\n" +
                "                    \"authorization_url_extras\": [],\n" +
                "                    \"token_url_config\": []\n" +
                "                }\n" +
                "            }\n" +
                "        }\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest manifest = gson.fromJson(json, AppManifest.class);
        AppManifest.OAuth2Provider acme = manifest.getExternalAuthProviders().getOauth2().get("acme");
        assertThat(acme.getProviderType(), is("CUSTOM"));
        assertThat(acme.getOptions().getAuthorizationUrlExtras().get("prompt"), is("consent"));
        assertThat(acme.getOptions().getIdentityConfig().getAccountIdentifier(), is("$.user.id"));
        assertThat(acme.getOptions().getIdentityConfig().getBody().get("fields"), is("id"));
        assertThat(acme.getOptions().getIdentityConfig().getHttpMethodType(), is("POST"));
        assertThat(acme.getOptions().getUsePkce(), is(true));
        assertThat(acme.getOptions().getTokenUrlConfig().get("use_basic_auth_scheme"), is(true));
        AppManifest.OAuth2Provider google = manifest.getExternalAuthProviders().getOauth2().get("google");
        assertThat(google.getProviderType(), is("SLACK_PROVIDED"));
        assertThat(google.getOptions().getClientId(), is("1234567890.apps.googleusercontent.com"));
        assertThat(google.getOptions().getTokenUrlConfig().isEmpty(), is(true));

        AppManifestParams params = AppManifestParams.builder()
                .externalAuthProviders(AppManifestParams.ExternalAuthProviders.builder()
                        .oauth2(Collections.singletonMap("acme", AppManifestParams.OAuth2Provider.builder()
                                .providerType("CUSTOM")
                                .options(AppManifestParams.OAuth2ProviderOptions.builder()
                                        .clientId("1234567890")
                                        .scope(Collections.singletonList("profile"))
                                        .scopeGroups(Collections.singletonMap("admin", AppManifestParams.ScopeGroup.builder()
                                                .scope(Collections.singletonList("admin"))
                                                .build()))
                                        .identityConfig(AppManifestParams.IdentityConfig.builder()
                                                .url("https://acme.example.com/userinfo")
                                                .accountIdentifier("$.user.id")
                                                .httpMethodType("GET")
                                                .build())
                                        .usePkce(true)
                                        .useAppAwareRedirectCallback(true)
                                        .tokenUrlConfig(AppManifestParams.TokenUrlConfig.builder()
                                                .useBasicAuthScheme(false)
                                                .build())
                                        .build())
                                .build()))
                        .build())
                .build();
        assertThat(gson.toJson(params), containsString(
                "\"external_auth_providers\":{\"oauth2\":{\"acme\":{\"provider_type\":\"CUSTOM\",\"options\":{\"client_id\":\"1234567890\",\"scope\":[\"profile\"],\"scope_groups\":{\"admin\":{\"scope\":[\"admin\"]}},\"identity_config\":{\"url\":\"https://acme.example.com/userinfo\",\"account_identifier\":\"$.user.id\",\"http_method_type\":\"GET\"},\"use_pkce\":true,\"use_app_aware_redirect_callback\":true,\"token_url_config\":{\"use_basic_auth_scheme\":false}}}}}"));
    }

    @Test
    public void appDirectoryAndCompliance() {
        String json = "{\n" +
                "    \"app_directory\": {\n" +
                "        \"app_directory_categories\": [\"Productivity\", \"Project management\"],\n" +
                "        \"use_direct_install\": true,\n" +
                "        \"direct_install_url\": \"https://example.com/slack/install\",\n" +
                "        \"installation_landing_page\": \"https://example.com/slack\",\n" +
                "        \"privacy_policy_url\": \"https://example.com/privacy\",\n" +
                "        \"support_url\": \"https://example.com/support\",\n" +
                "        \"support_email\": \"support@example.com\",\n" +
                "        \"supported_languages\": [\"English\", \"Japanese\"],\n" +
                "        \"pricing\": \"Free\"\n" +
                "    },\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"listed\"\n" +
                "    },\n" +
                "    \"compliance\": {\n" +
                "        \"fedramp_authorization\": \"Moderate\",\n" +
                "        \"dod_srg_ilx\": \"IL4\",\n" +
                "        \"itar_compliant\": \"Yes\"\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest manifest = gson.fromJson(json, AppManifest.class);
        AppManifest.AppDirectory appDirectory = manifest.getAppDirectory();
        assertThat(appDirectory.getAppDirectoryCategories().get(1), is("Project management"));
        assertThat(appDirectory.getUseDirectInstall(), is(true));
        assertThat(appDirectory.getDirectInstallUrl(), is("https://example.com/slack/install"));
        assertThat(appDirectory.getInstallationLandingPage(), is("https://example.com/slack"));
        assertThat(appDirectory.getPrivacyPolicyUrl(), is("https://example.com/privacy"));
        assertThat(appDirectory.getSupportUrl(), is("https://example.com/support"));
        assertThat(appDirectory.getSupportEmail(), is("support@example.com"));
        assertThat(appDirectory.getSupportedLanguages().get(1), is("Japanese"));
        assertThat(appDirectory.getPricing(), is("Free"));
        assertThat(manifest.getCompliance().getFedrampAuthorization(), is("Moderate"));
        assertThat(manifest.getCompliance().getDodSrgIlx(), is("IL4"));
        assertThat(manifest.getCompliance().getItarCompliant(), is("Yes"));

        AppManifestParams params = AppManifestParams.builder()
                .appDirectory(AppManifestParams.AppDirectory.builder()
                        .appDirectoryCategories(Collections.singletonList("Productivity"))
                        .useDirectInstall(true)
                        .directInstallUrl("https://example.com/slack/install")
                        .installationLandingPage("https://example.com/slack")
                        .privacyPolicyUrl("https://example.com/privacy")
                        .supportUrl("https://example.com/support")
                        .supportEmail("support@example.com")
                        .supportedLanguages(Collections.singletonList("English"))
                        .pricing("Free")
                        .build())
                .compliance(AppManifestParams.Compliance.builder()
                        .fedrampAuthorization("Moderate")
                        .dodSrgIlx("IL4")
                        .itarCompliant("Yes")
                        .build())
                .build();
        String paramsJson = gson.toJson(params);
        assertThat(paramsJson, containsString(
                "\"app_directory\":{\"app_directory_categories\":[\"Productivity\"],\"use_direct_install\":true,\"direct_install_url\":\"https://example.com/slack/install\",\"installation_landing_page\":\"https://example.com/slack\",\"privacy_policy_url\":\"https://example.com/privacy\",\"support_url\":\"https://example.com/support\",\"support_email\":\"support@example.com\",\"supported_languages\":[\"English\"],\"pricing\":\"Free\"}"));
        assertThat(paramsJson, containsString("\"compliance\":{\"fedramp_authorization\":\"Moderate\",\"dod_srg_ilx\":\"IL4\",\"itar_compliant\":\"Yes\"}"));
    }

    @Test
    public void typesAndParameters() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"time-off\"\n" +
                "    },\n" +
                "    \"functions\": {\n" +
                "        \"review_request\": {\n" +
                "            \"title\": \"Review request\",\n" +
                "            \"description\": \"Asks the approver to review a request\",\n" +
                "            \"input_parameters\": {\n" +
                "                \"approver\": {\n" +
                "                    \"type\": \"#/types/approver\",\n" +
                "                    \"name\": \"approver\",\n" +
                "                    \"is_required\": true\n" +
                "                }\n" +
                "            },\n" +
                "            \"output_parameters\": {}\n" +
                "        }\n" +
                "    },\n" +
                "    \"types\": {\n" +
                "        \"approver\": {\n" +
                "            \"type\": \"slack#/types/user_id\",\n" +
                "            \"title\": \"Approver\",\n" +
                "            \"description\": \"Person who approves the request\",\n" +
                "            \"is_required\": true,\n" +
                "            \"is_hidden\": false,\n" +
                "            \"hint\": \"Select a manager\"\n" +
                "        }\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest manifest = gson.fromJson(json, AppManifest.class);
        AppManifest.ParameterProperty parameter = manifest.getFunctions().get("review_request")
                .getInputParameters().get("approver");
        assertThat(parameter.getType(), is("#/types/approver"));
        assertThat(parameter.isRequired(), is(true));
        AppManifest.Type approver = manifest.getTypes().get("approver");
        assertThat(approver.getType(), is("slack#/types/user_id"));
        assertThat(approver.getTitle(), is("Approver"));
        assertThat(approver.getDescription(), is("Person who approves the request"));
        assertThat(approver.getRequired(), is(true));
        assertThat(approver.getHidden(), is(false));
        assertThat(approver.getHint(), is("Select a manager"));

        Map<String, AppManifestParams.Type> types = new LinkedHashMap<>();
        types.put("approver", AppManifestParams.Type.builder()
                .type("slack#/types/user_id")
                .title("Approver")
                .required(true)
                .hidden(false)
                .build());
        AppManifestParams params = AppManifestParams.builder()
                .functions(Collections.singletonMap("review_request", AppManifestParams.Function.builder()
                        .inputParameters(AppManifestParams.InputParameters.builder()
                                .properties(Collections.singletonMap("approver", AppManifestParams.ParameterProperty.builder()
                                        .type("#/types/approver")
                                        .name("approver")
                                        .required(true)
                                        .build()))
                                .build())
                        .build()))
                .types(types)
                .build();
        String paramsJson = gson.toJson(params);
        assertThat(paramsJson, containsString(
                "\"properties\":{\"approver\":{\"type\":\"#/types/approver\",\"name\":\"approver\",\"is_required\":true}}"));
        assertThat(paramsJson, containsString(
                "\"types\":{\"approver\":{\"type\":\"slack#/types/user_id\",\"title\":\"Approver\",\"is_required\":true,\"is_hidden\":false}}"));
    }

    @Test
    public void events() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"tickets\"\n" +
                "    },\n" +
                "    \"events\": {\n" +
                "        \"ticket_created\": {\n" +
                "            \"title\": \"Ticket created\",\n" +
                "            \"type\": \"object\",\n" +
                "            \"properties\": {\n" +
                "                \"ticket_id\": { \"type\": \"string\" },\n" +
                "                \"priority\": { \"type\": \"string\" },\n" +
                "                \"assignee\": { \"type\": \"slack#/types/user_id\" }\n" +
                "            },\n" +
                "            \"required\": [\"ticket_id\"],\n" +
                "            \"additionalProperties\": false,\n" +
                "            \"choices\": [\n" +
                "                { \"value\": \"high\", \"title\": \"High\", \"is_hidden\": false }\n" +
                "            ],\n" +
                "            \"render_condition\": {\n" +
                "                \"operator\": \"AND\",\n" +
                "                \"is_required\": true,\n" +
                "                \"conditions\": [{ \"property\": \"priority\" }]\n" +
                "            }\n" +
                "        },\n" +
                "        \"incident_opened\": {\n" +
                "            \"type\": \"#/types/incident\",\n" +
                "            \"description\": \"An incident was opened\",\n" +
                "            \"default\": \"sev3\",\n" +
                "            \"examples\": [\"sev1\", \"sev2\"],\n" +
                "            \"nullable\": false,\n" +
                "            \"is_required\": true,\n" +
                "            \"is_hidden\": false,\n" +
                "            \"hint\": \"Pick a severity\"\n" +
                "        }\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest manifest = gson.fromJson(json, AppManifest.class);
        AppManifest.Event ticketCreated = manifest.getEvents().get("ticket_created");
        assertThat(ticketCreated.getTitle(), is("Ticket created"));
        assertThat(ticketCreated.getType(), is("object"));
        assertThat(ticketCreated.getProperties().size(), is(3));
        assertThat(ticketCreated.getRequiredProperties(), is(Collections.singletonList("ticket_id")));
        assertThat(ticketCreated.getAdditionalProperties(), is(false));
        AppManifest.Choice choice = ticketCreated.getChoices().get(0);
        assertThat(choice.getValue(), is((Object) "high"));
        assertThat(choice.getTitle(), is("High"));
        assertThat(choice.getHidden(), is(false));
        AppManifest.RenderCondition renderCondition = ticketCreated.getRenderCondition();
        assertThat(renderCondition.getOperator(), is("AND"));
        assertThat(renderCondition.getRequired(), is(true));
        assertThat(renderCondition.getConditions().get(0).get("property"), is((Object) "priority"));
        AppManifest.Event incidentOpened = manifest.getEvents().get("incident_opened");
        assertThat(incidentOpened.getType(), is("#/types/incident"));
        assertThat(incidentOpened.getDescription(), is("An incident was opened"));
        assertThat(incidentOpened.getDefaultValue(), is((Object) "sev3"));
        assertThat(incidentOpened.getExamples(), is(Arrays.<Object>asList("sev1", "sev2")));
        assertThat(incidentOpened.getNullable(), is(false));
        assertThat(incidentOpened.getRequired(), is(true));
        assertThat(incidentOpened.getHidden(), is(false));
        assertThat(incidentOpened.getHint(), is("Pick a severity"));

        AppManifestParams params = AppManifestParams.builder()
                .events(Collections.singletonMap("ticket_created", AppManifestParams.Event.builder()
                        .type("object")
                        .defaultValue(Collections.singletonMap("priority", "low"))
                        .required(true)
                        .hidden(false)
                        .requiredProperties(Collections.singletonList("ticket_id"))
                        .additionalProperties(false)
                        .choices(Collections.singletonList(AppManifestParams.Choice.builder()
                                .value("high")
                                .title("High")
                                .description("Most urgent")
                                .hidden(false)
                                .hint("Pages on-call")
                                .build()))
                        .renderCondition(AppManifestParams.RenderCondition.builder()
                                .operator("AND")
                                .required(true)
                                .conditions(Collections.singletonList(Collections.singletonMap("property", "priority")))
                                .build())
                        .build()))
                .build();
        String paramsJson = gson.toJson(params);
        assertThat(paramsJson, containsString("\"events\":{\"ticket_created\":{\"type\":\"object\","
                + "\"default\":{\"priority\":\"low\"},\"is_required\":true,\"is_hidden\":false,"
                + "\"required\":[\"ticket_id\"],\"additionalProperties\":false,"
                + "\"choices\":[{\"value\":\"high\",\"title\":\"High\",\"description\":\"Most urgent\",\"is_hidden\":false,\"hint\":\"Pages on-call\"}],"
                + "\"render_condition\":{\"operator\":\"AND\",\"is_required\":true,\"conditions\":[{\"property\":\"priority\"}]}}}"));
    }

    @Test
    public void workflows() {
        String json = "{\n" +
                "    \"display_information\": {\n" +
                "        \"name\": \"announcements\"\n" +
                "    },\n" +
                "    \"workflows\": {\n" +
                "        \"post_announcement\": {\n" +
                "            \"title\": \"Post an announcement\",\n" +
                "            \"description\": \"Sends an announcement to a channel\",\n" +
                "            \"input_parameters\": {\n" +
                "                \"channel_id\": {\n" +
                "                    \"type\": \"slack#/types/channel_id\",\n" +
                "                    \"name\": \"channel_id\"\n" +
                "                },\n" +
                "                \"distance\": {\n" +
                "                    \"type\": \"number\",\n" +
                "                    \"minimum\": 0,\n" +
                "                    \"maximum\": 26.2\n" +
                "                }\n" +
                "            },\n" +
                "            \"steps\": [\n" +
                "                {\n" +
                "                    \"id\": \"0\",\n" +
                "                    \"function_id\": \"slack#/functions/send_message\",\n" +
                "                    \"inputs\": {\n" +
                "                        \"channel_id\": \"{{inputs.channel_id}}\",\n" +
                "                        \"message\": \"Hello!\"\n" +
                "                    }\n" +
                "                }\n" +
                "            ],\n" +
                "            \"suggested_triggers\": [\n" +
                "                {\n" +
                "                    \"type\": \"shortcut\",\n" +
                "                    \"name\": \"Announce\",\n" +
                "                    \"description\": \"Starts the announcement workflow\",\n" +
                "                    \"inputs\": {\n" +
                "                        \"channel_id\": { \"value\": \"{{data.channel_id}}\" }\n" +
                "                    }\n" +
                "                }\n" +
                "            ]\n" +
                "        }\n" +
                "    }\n" +
                "}";

        Gson gson = GsonFactory.createSnakeCase(true, true);
        AppManifest manifest = gson.fromJson(json, AppManifest.class);
        AppManifest.Workflow workflow = manifest.getWorkflows().get("post_announcement");
        assertThat(workflow.getTitle(), is("Post an announcement"));
        assertThat(workflow.getDescription(), is("Sends an announcement to a channel"));
        assertThat(workflow.getInputParameters().get("channel_id").getType(), is("slack#/types/channel_id"));
        assertThat(workflow.getInputParameters().get("distance").getMinimum().toString(), is("0"));
        assertThat(workflow.getInputParameters().get("distance").getMaximum().toString(), is("26.2"));
        AppManifest.WorkflowStep step = workflow.getSteps().get(0);
        assertThat(step.getId(), is("0"));
        assertThat(step.getFunctionId(), is("slack#/functions/send_message"));
        assertThat(step.getInputs().get("message"), is((Object) "Hello!"));
        AppManifest.SuggestedTrigger trigger = workflow.getSuggestedTriggers().get(0);
        assertThat(trigger.getType(), is("shortcut"));
        assertThat(trigger.getName(), is("Announce"));
        assertThat(trigger.getDescription(), is("Starts the announcement workflow"));
        assertThat(trigger.getInputs().containsKey("channel_id"), is(true));

        AppManifestParams params = AppManifestParams.builder()
                .workflows(Collections.singletonMap("post_announcement", AppManifestParams.Workflow.builder()
                        .title("Post an announcement")
                        .description("Sends an announcement to a channel")
                        .inputParameters(AppManifestParams.WorkflowInputParameters.builder()
                                .properties(Collections.singletonMap("channel_id", AppManifestParams.WorkflowParameterProperty.builder()
                                        .type("slack#/types/channel_id")
                                        .build()))
                                .required(Collections.singletonList("channel_id"))
                                .build())
                        .steps(Collections.singletonList(AppManifestParams.WorkflowStep.builder()
                                .id("0")
                                .functionId("slack#/functions/send_message")
                                .inputs(Collections.singletonMap("message", "Hello!"))
                                .type("function")
                                .build()))
                        .suggestedTriggers(Collections.singletonList(AppManifestParams.SuggestedTrigger.builder()
                                .type("shortcut")
                                .inputs(Collections.singletonMap("channel_id", Collections.singletonMap("value", "{{data.channel_id}}")))
                                .name("Announce")
                                .description("Starts the announcement workflow")
                                .build()))
                        .build()))
                .build();
        String paramsJson = gson.toJson(params);
        assertThat(paramsJson, containsString("\"workflows\":{\"post_announcement\":{\"title\":\"Post an announcement\","
                + "\"description\":\"Sends an announcement to a channel\","
                + "\"input_parameters\":{\"properties\":{\"channel_id\":{\"type\":\"slack#/types/channel_id\"}},\"required\":[\"channel_id\"]},"
                + "\"steps\":[{\"id\":\"0\",\"function_id\":\"slack#/functions/send_message\",\"inputs\":{\"message\":\"Hello!\"},\"type\":\"function\"}],"
                + "\"suggested_triggers\":[{\"type\":\"shortcut\",\"inputs\":{\"channel_id\":{\"value\":\"{{data.channel_id}}\"}},"
                + "\"name\":\"Announce\",\"description\":\"Starts the announcement workflow\"}]}}"));
        String parameterJson = gson.toJson(AppManifestParams.WorkflowParameterProperty.builder()
                .type("number")
                .minimum(BigDecimal.ZERO)
                .maximum(new BigDecimal("26.2"))
                .build());
        assertThat(parameterJson, is("{\"type\":\"number\",\"minimum\":0,\"maximum\":26.2}"));
    }

    @Test
    public void positionalConstructors() {
        AppManifest manifest = new AppManifest(null,
                AppManifest.DisplayInformation.builder().name("positional").build(), null, null, null,
                Collections.singletonMap("sample", AppManifest.Function.builder().title("Sample").build()));
        assertThat(manifest.getDisplayInformation().getName(), is("positional"));
        assertThat(manifest.getFunctions().get("sample").getTitle(), is("Sample"));

        AppManifestParams params = new AppManifestParams(null,
                AppManifestParams.DisplayInformation.builder().name("positional").build(), null, null, null,
                Collections.singletonMap("sample", AppManifestParams.Function.builder().title("Sample").build()));
        assertThat(params.getDisplayInformation().getName(), is("positional"));
        assertThat(params.getFunctions().get("sample").getTitle(), is("Sample"));

        AppManifest.SiwsLinks siwsLinks = AppManifest.SiwsLinks.builder().initiateUri("https://example.com/siws").build();
        AppManifest.Settings settings = new AppManifest.Settings(null, null, null, null, null, null, null, null, null,
                null, null, null, null, true, siwsLinks);
        assertThat(settings.getIsHosted(), is(true));
        assertThat(settings.getSiwsLinks(), sameInstance(siwsLinks));
        assertThat(settings.getManagedAppSettings(), is(nullValue()));

        AppManifestParams.IncomingWebhooks incomingWebhooks = AppManifestParams.IncomingWebhooks.builder()
                .incomingWebhooksEnabled(true)
                .build();
        AppManifestParams.Settings paramsSettings = new AppManifestParams.Settings(null, null, null, null, null, null,
                null, null, null, null, null, null, true, null, incomingWebhooks);
        assertThat(paramsSettings.getIsHosted(), is(true));
        assertThat(paramsSettings.getIncomingWebhooks(), sameInstance(incomingWebhooks));
        assertThat(paramsSettings.getManagedAppSettings(), is(nullValue()));
    }
}
