package com.slack.api.util.json;

import com.google.gson.*;
import com.slack.api.model.AppContext;

import java.lang.reflect.Type;

public class GsonAppContextEntityValueFactory
        implements JsonDeserializer<AppContext.EntityValue>, JsonSerializer<AppContext.EntityValue> {

    static class NormalizedEntityValue extends AppContext.EntityValue {
    }

    @Override
    public AppContext.EntityValue deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
            throws JsonParseException {
        if (json.isJsonPrimitive()) {
            AppContext.EntityValue value = new AppContext.EntityValue();
            value.setStringValue(json.getAsString());
            return value;
        }
        return context.deserialize(json, NormalizedEntityValue.class);
    }

    @Override
    public JsonElement serialize(AppContext.EntityValue src, Type typeOfSrc, JsonSerializationContext context) {
        if (src.getStringValue() != null) {
            return new JsonPrimitive(src.getStringValue());
        }
        return context.serialize(src, NormalizedEntityValue.class);
    }
}
