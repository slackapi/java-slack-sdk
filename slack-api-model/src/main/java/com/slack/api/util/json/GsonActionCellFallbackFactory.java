package com.slack.api.util.json;

import com.google.gson.*;
import com.slack.api.model.block.composition.ActionCellFallback;
import com.slack.api.model.block.composition.RawNumberObject;
import com.slack.api.model.block.composition.RawTextObject;
import com.slack.api.model.block.composition.UnknownActionCellFallback;

import java.lang.reflect.Type;

/**
 * Factory for deserializing {@link ActionCellFallback action cell fallbacks}.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/data-table-block">Data table block</a>
 */
public class GsonActionCellFallbackFactory implements JsonDeserializer<ActionCellFallback>, JsonSerializer<ActionCellFallback> {

    private final boolean failOnUnknownProperties;

    public GsonActionCellFallbackFactory() {
        this(false);
    }

    public GsonActionCellFallbackFactory(boolean failOnUnknownProperties) {
        this.failOnUnknownProperties = failOnUnknownProperties;
    }

    @Override
    public ActionCellFallback deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
            throws JsonParseException {
        final JsonObject jsonObject = json.getAsJsonObject();
        final JsonPrimitive prim = (JsonPrimitive) jsonObject.get("type");
        final String typeName = prim.getAsString();
        final Class<? extends ActionCellFallback> clazz = getActionCellFallbackClassInstance(typeName);
        return context.deserialize(jsonObject, clazz);
    }

    @Override
    public JsonElement serialize(ActionCellFallback src, Type typeOfSrc, JsonSerializationContext context) {
        return context.serialize(src);
    }

    private Class<? extends ActionCellFallback> getActionCellFallbackClassInstance(String typeName) {
        switch (typeName) {
            case RawTextObject.TYPE:
                return RawTextObject.class;
            case RawNumberObject.TYPE:
                return RawNumberObject.class;
            default:
                if (failOnUnknownProperties) {
                    throw new JsonParseException("Unknown action cell fallback type: " + typeName);
                } else {
                    return UnknownActionCellFallback.class;
                }
        }
    }
}
