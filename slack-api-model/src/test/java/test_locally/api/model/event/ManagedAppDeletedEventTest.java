package test_locally.api.model.event;

import com.google.gson.Gson;
import com.slack.api.model.event.ManagedAppDeletedEvent;
import org.junit.Test;
import test_locally.unit.GsonFactory;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class ManagedAppDeletedEventTest {

    @Test
    public void typeName() {
        assertThat(ManagedAppDeletedEvent.TYPE_NAME, is("managed_app_deleted"));
    }

    @Test
    public void deserialize() {
        String json = "{\n" +
                "    \"type\": \"managed_app_deleted\",\n" +
                "    \"app_id\": \"A12345678\",\n" +
                "    \"event_ts\": \"1757550000.000100\"\n" +
                "}";
        ManagedAppDeletedEvent event = GsonFactory.createSnakeCase().fromJson(json, ManagedAppDeletedEvent.class);
        assertThat(event.getType(), is("managed_app_deleted"));
        assertThat(event.getAppId(), is("A12345678"));
        assertThat(event.getEventTs(), is("1757550000.000100"));
    }

    @Test
    public void serialize() {
        Gson gson = GsonFactory.createSnakeCase();
        ManagedAppDeletedEvent event = new ManagedAppDeletedEvent();
        String generatedJson = gson.toJson(event);
        String expectedJson = "{\"type\":\"managed_app_deleted\"}";
        assertThat(generatedJson, is(expectedJson));
    }
}
