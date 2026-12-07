package com.slack.api.util.http.listener;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.slack.api.SlackConfig;
import com.slack.api.util.json.GsonFactory;
import okhttp3.Request;
import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * An HTTP response listener that prints the response body in a prettified JSON format.
 * Values of secret-bearing fields (e.g., access_token, client_secret) are redacted.
 */
public class ResponsePrettyPrintingListener extends HttpResponseListener {

    private static final Logger JSON_RESPONSE_LOGGER = LoggerFactory.getLogger(ResponsePrettyPrintingListener.class);

    private static final String REDACTED = "[REDACTED]";

    private static final Set<String> SECRET_FIELD_NAMES = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(
            "token",
            "access_token",
            "refresh_token",
            "id_token",
            "bot_access_token",
            "client_secret",
            "signing_secret",
            "verification_token"
    )));

    // Field names that are secrets only when nested directly under a specific parent object.
    private static final Map<String, Set<String>> SECRET_FIELD_NAMES_BY_PARENT = Collections.singletonMap(
            "incoming_webhook", Collections.singleton("url")
    );

    // The top-level "url" of apps.connections.open is a Socket Mode ticket,
    // while it is a non-secret workspace URL in other responses such as auth.test.
    private static final String APPS_CONNECTIONS_OPEN = "apps.connections.open";

    @Override
    public void accept(State state) {
        SlackConfig config = state.getConfig();
        String body = state.getParsedResponseBody();
        if (config.isPrettyResponseLoggingEnabled() && body != null && body.trim().startsWith("{")) {
            JsonElement jsonObj = JsonParser.parseString(body);
            redactSecrets(jsonObj, null);
            if (jsonObj.isJsonObject() && isAppsConnectionsOpen(state.getResponse())) {
                JsonObject topLevel = jsonObj.getAsJsonObject();
                if (topLevel.has("url")) {
                    topLevel.add("url", new JsonPrimitive(REDACTED));
                }
            }
            String prettifiedJson = GsonFactory.createSnakeCase(config).toJson(jsonObj);

            JSON_RESPONSE_LOGGER.debug("--- Pretty printing the response ---\n" +
                    prettifiedJson + "\n" +
                    "-----------------------------------------");
        }
    }

    private static void redactSecrets(JsonElement element, String parentKey) {
        if (element == null) {
            return;
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
                JsonElement value = entry.getValue();
                if (isSecretField(parentKey, entry.getKey()) && value != null && !value.isJsonNull()) {
                    entry.setValue(new JsonPrimitive(REDACTED));
                } else {
                    redactSecrets(value, entry.getKey());
                }
            }
        } else if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            for (JsonElement child : array) {
                redactSecrets(child, parentKey);
            }
        }
    }

    private static boolean isAppsConnectionsOpen(Response response) {
        if (response == null) {
            return false;
        }
        Request request = response.request();
        return request != null && request.url().encodedPath().endsWith(APPS_CONNECTIONS_OPEN);
    }

    private static boolean isSecretField(String parentKey, String key) {
        if (SECRET_FIELD_NAMES.contains(key)) {
            return true;
        }
        Set<String> scoped = parentKey == null ? null : SECRET_FIELD_NAMES_BY_PARENT.get(parentKey);
        return scoped != null && scoped.contains(key);
    }
}
