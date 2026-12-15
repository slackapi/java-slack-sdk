package com.slack.api.util.json;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Reads the scopes in an audit log entry's details, which some actions send as an array
 * and others as one comma-separated string.
 */
public class GsonAuditLogsDetailsScopesFactory implements JsonDeserializer<List<String>> {

    private static final Type TYPE = new TypeToken<List<String>>(){}.getType();

    @Override
    public List<String> deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
            throws JsonParseException {
        if (json.isJsonPrimitive()) {
            String scopes = json.getAsString();
            return scopes.isEmpty() ? new ArrayList<>() : new ArrayList<>(Arrays.asList(scopes.split(",")));
        }
        return context.deserialize(json, TYPE);
    }
}
