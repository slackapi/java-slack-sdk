package test_locally.api.util.json;

import com.google.gson.Gson;
import com.slack.api.SlackConfig;
import com.slack.api.audit.response.LogsResponse;
import com.slack.api.util.json.GsonFactory;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

public class GsonAuditLogsDetailsScopesFactoryTest {

    static Gson strictGson() {
        SlackConfig config = new SlackConfig();
        config.setFailOnUnknownProperties(true);
        return GsonFactory.createSnakeCase(config);
    }

    @Test
    public void deserialize_string() {
        LogsResponse.Details details = strictGson().fromJson(
                "{\"bot_scopes\":\"chat:write,commands\"}", LogsResponse.Details.class);
        assertThat(details.getBotScopes(), is(Arrays.asList("chat:write", "commands")));
    }

    @Test
    public void deserialize_empty_string() {
        LogsResponse.Details details = strictGson().fromJson(
                "{\"bot_scopes\":\"\"}", LogsResponse.Details.class);
        assertThat(details.getBotScopes(), is(Collections.<String>emptyList()));
    }

    @Test
    public void deserialize_array() {
        LogsResponse.Details details = strictGson().fromJson(
                "{\"bot_scopes\":[\"chat:write\",\"commands\"]}", LogsResponse.Details.class);
        assertThat(details.getBotScopes(), is(Arrays.asList("chat:write", "commands")));
    }

    @Test
    public void deserialize_null() {
        LogsResponse.Details details = strictGson().fromJson(
                "{\"bot_scopes\":null}", LogsResponse.Details.class);
        assertThat(details.getBotScopes(), is(nullValue()));
    }

    @Test
    public void serialize() {
        LogsResponse.Details details = new LogsResponse.Details();
        details.setBotScopes(Arrays.asList("chat:write", "commands"));
        assertThat(GsonFactory.createSnakeCase().toJson(details), is("{\"bot_scopes\":[\"chat:write\",\"commands\"]}"));
    }
}
