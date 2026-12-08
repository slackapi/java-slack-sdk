package com.slack.api.util.json;

import com.google.gson.*;
import com.slack.api.model.AppContext;

import java.lang.reflect.Type;

public class GsonAppContextEntityValueFactory
        implements JsonDeserializer<AppContext.EntityValue>, JsonSerializer<AppContext.EntityValue> {

    static class NormalizedEntityValue extends AppContext.EntityValue {
    }

    private final boolean failOnUnknownProperties;

    public GsonAppContextEntityValueFactory() {
        this(false);
    }

    public GsonAppContextEntityValueFactory(boolean failOnUnknownProperties) {
        this.failOnUnknownProperties = failOnUnknownProperties;
    }

    @Override
    public AppContext.EntityValue deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
            throws JsonParseException {
        if (json.isJsonPrimitive()) {
            AppContext.EntityValue value = new AppContext.EntityValue();
            value.setStringValue(json.getAsString());
            return value;
        }
        if (json.isJsonObject()) {
            return context.deserialize(json, NormalizedEntityValue.class);
        }
        if (failOnUnknownProperties) {
            throw new JsonParseException("The app context entity value (" + json + ") is unsupported.");
        }
        return new AppContext.EntityValue();
    }

    @Override
    public JsonElement serialize(AppContext.EntityValue src, Type typeOfSrc, JsonSerializationContext context) {
        if (src.getStringValue() != null) {
            return new JsonPrimitive(src.getStringValue());
        }
        return context.serialize(src, NormalizedEntityValue.class);
    }
}
