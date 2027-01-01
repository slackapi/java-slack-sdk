package com.slack.api.bolt.util;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Query string parser.
 */
public class QueryStringParser {
    private QueryStringParser() {
    }

    public static Map<String, List<String>> toMap(String query) {
        if (query == null) {
            return null;
        }
        Map<String, List<String>> queryParams = new LinkedHashMap<>();
        String[] pairs = query.split("&");
        for (String pair : pairs) {
            if (pair.trim().isEmpty()) {
                continue;
            }
            int idx = pair.indexOf("=");
            // A parameter can have no "=" (e.g., "?foo"). Its value is an empty string
            String rawKey = idx >= 0 ? pair.substring(0, idx) : pair;
            String rawValue = idx >= 0 ? pair.substring(idx + 1) : "";
            try {
                String key = URLDecoder.decode(rawKey, "UTF-8");
                String value = URLDecoder.decode(rawValue, "UTF-8");
                List<String> values = queryParams.get(key);
                if (values == null) {
                    values = new ArrayList<>();
                }
                values.add(value);
                queryParams.put(key, values);
            } catch (UnsupportedEncodingException e) {
                List<String> values = queryParams.get(rawKey);
                if (values == null) {
                    values = new ArrayList<>();
                }
                values.add(rawValue);
                queryParams.put(rawKey, values);
            }
        }
        return queryParams;
    }

}
