package test_locally.api.util.json;

import com.google.gson.Gson;
import com.slack.api.model.event.AppContextChangedEvent;
import com.slack.api.util.json.GsonFactory;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class GsonAppContextEntityValueFactoryTest {

    private final Gson gson = GsonFactory.createSnakeCase();

    @Test
    public void appContextChangedEventWithStringAndObjectValues() {
        String json = "{\"type\":\"app_context_changed\",\"context\":{\"entities\":[" +
                "{\"type\":\"slack#/types/message_context\",\"value\":{\"message_ts\":\"1782919931.619439\",\"channel_id\":\"C01AB234CDE\"},\"team_id\":\"T012345ABCDE\"}," +
                "{\"type\":\"slack#/types/channel_id\",\"value\":\"C01234ABDCE\",\"team_id\":\"T0ABCDE6543\"}" +
                "]}}";

        AppContextChangedEvent event = gson.fromJson(json, AppContextChangedEvent.class);

        assertThat(event.getContext().getEntities().get(0).getValue().getMessageTs(), is("1782919931.619439"));
        assertThat(event.getContext().getEntities().get(1).getValue().getStringValue(), is("C01234ABDCE"));
        assertThat(gson.toJson(event), is(json));
    }
}
