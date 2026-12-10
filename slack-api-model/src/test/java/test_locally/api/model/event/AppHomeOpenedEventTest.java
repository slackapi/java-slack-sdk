package test_locally.api.model.event;

import com.google.gson.Gson;
import com.slack.api.model.event.AppHomeOpenedEvent;
import org.junit.Test;
import test_locally.unit.GsonFactory;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class AppHomeOpenedEventTest {

    @Test
    public void typeName() {
        assertThat(AppHomeOpenedEvent.TYPE_NAME, is("app_home_opened"));
    }

    @Test
    public void deserialize() {
        String json = "{\n" +
                "    \"type\": \"app_home_opened\",\n" +
                "    \"user\": \"U061F7AUR\",\n" +
                "    \"channel\": \"D0LAN2Q65\",\n" +
                "    \"event_ts\": \"1515449522000016\"\n" +
                "}";
        AppHomeOpenedEvent event = GsonFactory.createSnakeCase().fromJson(json, AppHomeOpenedEvent.class);
        assertThat(event.getType(), is("app_home_opened"));
        assertThat(event.getUser(), is("U061F7AUR"));
        assertThat(event.getChannel(), is("D0LAN2Q65"));
        assertThat(event.getEventTs(), is("1515449522000016"));
    }

    @Test
    public void deserialize_context() {
        String json = "{\n" +
                "    \"type\": \"app_home_opened\",\n" +
                "    \"user\": \"U012345ABCDE\",\n" +
                "    \"channel\": \"D0123ABCDEF\",\n" +
                "    \"context\": {\n" +
                "        \"entities\": [\n" +
                "            {\n" +
                "                \"type\": \"slack#/types/message_context\",\n" +
                "                \"value\": {\n" +
                "                    \"message_ts\": \"1782919931.619439\",\n" +
                "                    \"channel_id\": \"C01AB234CDE\"\n" +
                "                },\n" +
                "                \"team_id\": \"T012345ABCDE\"\n" +
                "            },\n" +
                "            {\n" +
                "                \"type\": \"slack#/types/channel_id\",\n" +
                "                \"value\": \"C012345ABCDE\",\n" +
                "                \"team_id\": \"T01A2B3C4D\"\n" +
                "            }\n" +
                "        ]\n" +
                "    }\n" +
                "}";
        AppHomeOpenedEvent event = GsonFactory.createSnakeCase().fromJson(json, AppHomeOpenedEvent.class);
        assertThat(event.getContext().getEntities().size(), is(2));
        assertThat(event.getContext().getEntities().get(0).getType(), is("slack#/types/message_context"));
        assertThat(event.getContext().getEntities().get(0).getValue().getMessageTs(), is("1782919931.619439"));
        assertThat(event.getContext().getEntities().get(0).getValue().getChannelId(), is("C01AB234CDE"));
        assertThat(event.getContext().getEntities().get(0).getTeamId(), is("T012345ABCDE"));
        assertThat(event.getContext().getEntities().get(1).getType(), is("slack#/types/channel_id"));
        assertThat(event.getContext().getEntities().get(1).getValue().getStringValue(), is("C012345ABCDE"));
        assertThat(event.getContext().getEntities().get(1).getTeamId(), is("T01A2B3C4D"));
    }

    @Test
    public void serialize() {
        Gson gson = GsonFactory.createSnakeCase();
        AppHomeOpenedEvent event = new AppHomeOpenedEvent();
        String generatedJson = gson.toJson(event);
        String expectedJson = "{\"type\":\"app_home_opened\"}";
        assertThat(generatedJson, is(expectedJson));
    }

}
