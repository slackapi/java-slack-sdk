package com.slack.api.model.manifest;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.regex.Pattern;

/**
 * Gson codecs for {@link AppManifest.ParameterProperty} and {@link AppManifestParams.ParameterProperty}.
 *
 * <p>Both classes keep the released {@code Integer} minimum/maximum fields for source compatibility and
 * add {@code BigDecimal} decimal fields. These adapters parse the {@code minimum} and {@code maximum}
 * manifest keys into the integer fields for integral numbers and into the decimal fields otherwise, and
 * serialize a bound from whichever field is populated.</p>
 */
final class ParameterPropertyAdapters {

    private static final Pattern INTEGRAL_NUMBER = Pattern.compile("-?\\d+");

    private ParameterPropertyAdapters() {
    }

    static final class AppManifestAdapter implements JsonSerializer<AppManifest.ParameterProperty>,
            JsonDeserializer<AppManifest.ParameterProperty> {

        @Override
        @SuppressWarnings("deprecation")
        public JsonElement serialize(AppManifest.ParameterProperty src, Type typeOfSrc,
                JsonSerializationContext context) {
            JsonObject json = new JsonObject();
            addString(json, "type", src.getType());
            addString(json, "name", src.getName());
            json.addProperty("is_required", src.isRequired());
            addString(json, "description", src.getDescription());
            addString(json, "title", src.getTitle());
            addString(json, "hint", src.getHint());
            addInteger(json, "minLength", src.getMinLength());
            addInteger(json, "maxLength", src.getMaxLength());
            addBound(json, "minimum", src.getMinimum(), src.getMinimumDecimal());
            addBound(json, "maximum", src.getMaximum(), src.getMaximumDecimal());
            return json;
        }

        @Override
        @SuppressWarnings("deprecation")
        public AppManifest.ParameterProperty deserialize(JsonElement json, Type typeOfT,
                JsonDeserializationContext context) throws JsonParseException {
            JsonObject object = asObject(json);
            AppManifest.ParameterProperty property = new AppManifest.ParameterProperty();
            property.setType(readString(object, "type"));
            property.setName(readString(object, "name"));
            Boolean required = readBoolean(object, "is_required");
            if (required != null) {
                property.setRequired(required);
            }
            property.setDescription(readString(object, "description"));
            property.setTitle(readString(object, "title"));
            property.setHint(readString(object, "hint"));
            property.setMinLength(readInteger(object, "minLength"));
            property.setMaxLength(readInteger(object, "maxLength"));
            Bound minimum = readBound(object, "minimum");
            property.setMinimum(minimum.integer);
            property.setMinimumDecimal(minimum.decimal);
            Bound maximum = readBound(object, "maximum");
            property.setMaximum(maximum.integer);
            property.setMaximumDecimal(maximum.decimal);
            return property;
        }
    }

    static final class AppManifestParamsAdapter implements JsonSerializer<AppManifestParams.ParameterProperty>,
            JsonDeserializer<AppManifestParams.ParameterProperty> {

        @Override
        @SuppressWarnings("deprecation")
        public JsonElement serialize(AppManifestParams.ParameterProperty src, Type typeOfSrc,
                JsonSerializationContext context) {
            JsonObject json = new JsonObject();
            addString(json, "type", src.getType());
            addString(json, "description", src.getDescription());
            addString(json, "title", src.getTitle());
            addString(json, "hint", src.getHint());
            addString(json, "name", src.getName());
            if (src.getRequired() != null) {
                json.addProperty("is_required", src.getRequired());
            }
            addInteger(json, "minLength", src.getMinLength());
            addInteger(json, "maxLength", src.getMaxLength());
            addBound(json, "minimum", src.getMinimum(), src.getMinimumDecimal());
            addBound(json, "maximum", src.getMaximum(), src.getMaximumDecimal());
            return json;
        }

        @Override
        @SuppressWarnings("deprecation")
        public AppManifestParams.ParameterProperty deserialize(JsonElement json, Type typeOfT,
                JsonDeserializationContext context) throws JsonParseException {
            JsonObject object = asObject(json);
            AppManifestParams.ParameterProperty property = new AppManifestParams.ParameterProperty();
            property.setType(readString(object, "type"));
            property.setDescription(readString(object, "description"));
            property.setTitle(readString(object, "title"));
            property.setHint(readString(object, "hint"));
            property.setName(readString(object, "name"));
            property.setRequired(readBoolean(object, "is_required"));
            property.setMinLength(readInteger(object, "minLength"));
            property.setMaxLength(readInteger(object, "maxLength"));
            Bound minimum = readBound(object, "minimum");
            property.setMinimum(minimum.integer);
            property.setMinimumDecimal(minimum.decimal);
            Bound maximum = readBound(object, "maximum");
            property.setMaximum(maximum.integer);
            property.setMaximumDecimal(maximum.decimal);
            return property;
        }
    }

    private static JsonObject asObject(JsonElement json) {
        if (json == null || !json.isJsonObject()) {
            throw new JsonParseException("Expected an object for a parameter property");
        }
        return json.getAsJsonObject();
    }

    private static void addString(JsonObject json, String key, String value) {
        if (value != null) {
            json.addProperty(key, value);
        }
    }

    private static void addInteger(JsonObject json, String key, Integer value) {
        if (value != null) {
            json.addProperty(key, value);
        }
    }

    private static void addBound(JsonObject json, String key, Integer integer, BigDecimal decimal) {
        if (decimal != null) {
            json.addProperty(key, decimal);
        } else if (integer != null) {
            json.addProperty(key, integer);
        }
    }

    private static String readString(JsonObject object, String key) {
        JsonElement element = object.get(key);
        if (element == null || element.isJsonNull()) {
            return null;
        }
        if (!element.isJsonPrimitive()) {
            throw new JsonParseException("Expected a string for " + key);
        }
        return element.getAsString();
    }

    private static Integer readInteger(JsonObject object, String key) {
        JsonElement element = object.get(key);
        if (element == null || element.isJsonNull()) {
            return null;
        }
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isNumber()) {
            throw new JsonParseException("Expected a number for " + key);
        }
        String raw = element.getAsString();
        try {
            return Integer.valueOf(raw);
        } catch (NumberFormatException e) {
            throw new JsonParseException("Expected an int for " + key + " but was " + raw, e);
        }
    }

    private static Boolean readBoolean(JsonObject object, String key) {
        JsonElement element = object.get(key);
        if (element == null || element.isJsonNull()) {
            return null;
        }
        if (!element.isJsonPrimitive()) {
            throw new JsonParseException("Expected a boolean for " + key);
        }
        return element.getAsBoolean();
    }

    private static Bound readBound(JsonObject object, String key) {
        JsonElement element = object.get(key);
        if (element == null || element.isJsonNull()) {
            return new Bound(null, null);
        }
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isNumber()) {
            throw new JsonParseException("Expected a number for " + key);
        }
        String raw = element.getAsString();
        if (INTEGRAL_NUMBER.matcher(raw).matches()) {
            try {
                return new Bound(Integer.valueOf(raw), null);
            } catch (NumberFormatException e) {
                // The value is integral but doesn't fit in an Integer; keep its precision as a BigDecimal.
                return new Bound(null, new BigDecimal(raw));
            }
        }
        try {
            return new Bound(null, new BigDecimal(raw));
        } catch (NumberFormatException e) {
            throw new JsonParseException("Expected a number for " + key + " but was " + raw, e);
        }
    }

    private static final class Bound {
        private final Integer integer;
        private final BigDecimal decimal;

        private Bound(Integer integer, BigDecimal decimal) {
            this.integer = integer;
            this.decimal = decimal;
        }
    }
}
