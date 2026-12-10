package test_locally.api.model.event;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.slack.api.model.AppContext;
import com.slack.api.model.event.AppContextChangedEvent;
import org.junit.Test;
import test_locally.unit.GsonFactory;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.assertThrows;

public class AppContextChangedEventTest {

    @Test
    public void typeName() {
        assertThat(AppContextChangedEvent.TYPE_NAME, is("app_context_changed"));
    }

    @Test
    public void deserialize() {
        String json = "{\n" +
                "    \"type\": \"app_context_changed\",\n" +
                "    \"channel\": \"D123ABC456\",\n" +
                "    \"user\": \"U123ABC456\",\n" +
                "    \"context\": {\n" +
                "        \"entities\": [\n" +
                "            {\n" +
                "                \"type\": \"slack#/types/message_context\",\n" +
                "                \"value\": {\n" +
                "                    \"message_ts\": \"1782919931.619439\",\n" +
                "                    \"channel_id\": \"C01AB234CDE\"\n" +
                "                },\n" +
                "                \"team_id\": \"T012345ABCDE\",\n" +
                "                \"enterprise_id\": \"E012345ABCDE\"\n" +
                "            },\n" +
                "            {\n" +
                "                \"type\": \"slack#/types/channel_id\",\n" +
                "                \"value\": \"C01234ABDCE\",\n" +
                "                \"team_id\": \"T0ABCDE6543\"\n" +
                "            }\n" +
                "        ]\n" +
                "    },\n" +
                "    \"event_ts\": \"1782919940.000100\"\n" +
                "}";
        AppContextChangedEvent event = GsonFactory.createSnakeCase().fromJson(json, AppContextChangedEvent.class);
        assertThat(event.getType(), is("app_context_changed"));
        assertThat(event.getChannel(), is("D123ABC456"));
        assertThat(event.getUser(), is("U123ABC456"));
        assertThat(event.getEventTs(), is("1782919940.000100"));
        assertThat(event.getContext().getEntities().size(), is(2));
        AppContext.Entity messageContext = event.getContext().getEntities().get(0);
        assertThat(messageContext.getType(), is("slack#/types/message_context"));
        assertThat(messageContext.getValue().getStringValue(), is(nullValue()));
        assertThat(messageContext.getValue().getMessageTs(), is("1782919931.619439"));
        assertThat(messageContext.getValue().getChannelId(), is("C01AB234CDE"));
        assertThat(messageContext.getTeamId(), is("T012345ABCDE"));
        assertThat(messageContext.getEnterpriseId(), is("E012345ABCDE"));
        AppContext.Entity channel = event.getContext().getEntities().get(1);
        assertThat(channel.getType(), is("slack#/types/channel_id"));
        assertThat(channel.getValue().getStringValue(), is("C01234ABDCE"));
        assertThat(channel.getValue().getMessageTs(), is(nullValue()));
        assertThat(channel.getTeamId(), is("T0ABCDE6543"));
        assertThat(channel.getEnterpriseId(), is(nullValue()));
    }

    @Test
    public void deserialize_empty_context() {
        String json = "{\n" +
                "    \"type\": \"app_context_changed\",\n" +
                "    \"context\": {}\n" +
                "}";
        AppContextChangedEvent event = GsonFactory.createSnakeCase().fromJson(json, AppContextChangedEvent.class);
        assertThat(event.getType(), is("app_context_changed"));
        assertThat(event.getContext().getEntities(), is(nullValue()));
    }

    @Test
    public void deserialize_unsupported_value() {
        String json = "{\n" +
                "    \"type\": \"app_context_changed\",\n" +
                "    \"context\": {\n" +
                "        \"entities\": [\n" +
                "            {\n" +
                "                \"type\": \"slack#/types/channel_id\",\n" +
                "                \"value\": [\"C01234ABDCE\"]\n" +
                "            }\n" +
                "        ]\n" +
                "    }\n" +
                "}";
        AppContextChangedEvent event = GsonFactory.createSnakeCaseWithoutUnknownPropertyDetection(false)
                .fromJson(json, AppContextChangedEvent.class);
        assertThat(event.getContext().getEntities().get(0).getType(), is("slack#/types/channel_id"));
        assertThat(event.getContext().getEntities().get(0).getValue(), is(nullValue()));
        assertThat(GsonFactory.createSnakeCase().toJson(event.getContext().getEntities().get(0)), is("{\"type\":\"slack#/types/channel_id\"}"));
        assertThrows(JsonParseException.class, () -> GsonFactory.createSnakeCaseWithoutUnknownPropertyDetection(true)
                .fromJson(json, AppContextChangedEvent.class));
    }

    @Test
    public void serialize() {
        Gson gson = GsonFactory.createSnakeCase();
        AppContextChangedEvent event = new AppContextChangedEvent();
        String generatedJson = gson.toJson(event);
        String expectedJson = "{\"type\":\"app_context_changed\"}";
        assertThat(generatedJson, is(expectedJson));
    }

    @Test
    public void serialize_context() {
        String json = "{\"type\":\"app_context_changed\",\"context\":{\"entities\":[" +
                "{\"type\":\"slack#/types/message_context\",\"value\":{\"message_ts\":\"1782919931.619439\",\"channel_id\":\"C01AB234CDE\"},\"team_id\":\"T012345ABCDE\"}," +
                "{\"type\":\"slack#/types/channel_id\",\"value\":\"C01234ABDCE\",\"team_id\":\"T0ABCDE6543\"}" +
                "]}}";
        Gson gson = GsonFactory.createSnakeCase();
        AppContextChangedEvent event = gson.fromJson(json, AppContextChangedEvent.class);
        assertThat(gson.toJson(event), is(json));
    }
}
