package com.slack.api.util.http.listener;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.slack.api.SlackConfig;
import com.slack.api.util.json.GsonFactory;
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

    static final String REDACTED = "[REDACTED]";

    // Field names whose values are credentials in Slack API responses
    // (e.g., oauth.v2.access, oauth.access, openid.connect.token, tooling.tokens.rotate, apps.manifest.create)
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

    @Override
    public void accept(State state) {
        SlackConfig config = state.getConfig();
        String body = state.getParsedResponseBody();
        if (config.isPrettyResponseLoggingEnabled() && body != null && body.trim().startsWith("{")) {
            JsonElement jsonObj = JsonParser.parseString(body);
            redactSecrets(jsonObj);
            String prettifiedJson = GsonFactory.createSnakeCase(config).toJson(jsonObj);

            JSON_RESPONSE_LOGGER.debug("--- Pretty printing the response ---\n" +
                    prettifiedJson + "\n" +
                    "-----------------------------------------");
        }
    }

    private static void redactSecrets(JsonElement element) {
        if (element == null) {
            return;
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
                JsonElement value = entry.getValue();
                if (SECRET_FIELD_NAMES.contains(entry.getKey()) && value != null && value.isJsonPrimitive()) {
                    entry.setValue(new JsonPrimitive(REDACTED));
                } else {
                    redactSecrets(value);
                }
            }
        } else if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            for (JsonElement child : array) {
                redactSecrets(child);
            }
        }
    }
}
