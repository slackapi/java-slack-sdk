package test_locally.api.model.event;

import com.google.gson.Gson;
import com.slack.api.model.event.EntityCommentsRequestedEvent;
import org.junit.Test;
import test_locally.unit.GsonFactory;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

public class EntityCommentsRequestedEventTest {

    @Test
    public void typeName() {
        assertThat(EntityCommentsRequestedEvent.TYPE_NAME, is("entity_comments_requested"));
    }

    @Test
    public void deserialize() {
        String json = "{\n" +
                "    \"type\": \"entity_comments_requested\",\n" +
                "    \"user\": \"U0123456\",\n" +
                "    \"external_ref\": {\n" +
                "        \"id\": \"123\",\n" +
                "        \"type\": \"my-type\"\n" +
                "    },\n" +
                "    \"entity_url\": \"https://example.com/document/123\",\n" +
                "    \"link\": {\n" +
                "        \"url\": \"https://example.com/document/123\",\n" +
                "        \"domain\": \"example.com\"\n" +
                "    },\n" +
                "    \"cursor\": \"your_app_sourced_pagination_cursor\",\n" +
                "    \"limit\": 100,\n" +
                "    \"thread_root_id\": \"comment-unique-id-001\",\n" +
                "    \"event_ts\": \"123456789.1234566\",\n" +
                "    \"trigger_id\": \"1234567890123.1234567890123.abcdef01234567890abcdef012345689\"\n" +
                "}";
        EntityCommentsRequestedEvent event = GsonFactory.createSnakeCase().fromJson(json, EntityCommentsRequestedEvent.class);
        assertThat(event.getType(), is("entity_comments_requested"));
        assertThat(event.getUser(), is("U0123456"));
        assertThat(event.getExternalRef().getId(), is("123"));
        assertThat(event.getExternalRef().getType(), is("my-type"));
        assertThat(event.getEntityUrl(), is("https://example.com/document/123"));
        assertThat(event.getLink().getUrl(), is("https://example.com/document/123"));
        assertThat(event.getLink().getDomain(), is("example.com"));
        assertThat(event.getCursor(), is("your_app_sourced_pagination_cursor"));
        assertThat(event.getLimit(), is(100));
        assertThat(event.getThreadRootId(), is("comment-unique-id-001"));
        assertThat(event.getEventTs(), is("123456789.1234566"));
        assertThat(event.getTriggerId(), is("1234567890123.1234567890123.abcdef01234567890abcdef012345689"));
    }

    @Test
    public void deserialize_topLevelComments() {
        String json = "{\n" +
                "    \"type\": \"entity_comments_requested\",\n" +
                "    \"user\": \"U0123456\",\n" +
                "    \"external_ref\": {\n" +
                "        \"id\": \"123\"\n" +
                "    },\n" +
                "    \"entity_url\": \"https://example.com/document/123\",\n" +
                "    \"link\": {\n" +
                "        \"url\": \"https://example.com/document/123\",\n" +
                "        \"domain\": \"example.com\"\n" +
                "    },\n" +
                "    \"limit\": 100,\n" +
                "    \"event_ts\": \"123456789.1234566\",\n" +
                "    \"trigger_id\": \"1234567890123.1234567890123.abcdef01234567890abcdef012345689\"\n" +
                "}";
        EntityCommentsRequestedEvent event = GsonFactory.createSnakeCase().fromJson(json, EntityCommentsRequestedEvent.class);
        assertThat(event.getExternalRef().getType(), is(nullValue()));
        assertThat(event.getCursor(), is(nullValue()));
        assertThat(event.getThreadRootId(), is(nullValue()));
    }

    @Test
    public void serialize() {
        Gson gson = GsonFactory.createSnakeCase();
        EntityCommentsRequestedEvent event = new EntityCommentsRequestedEvent();
        String generatedJson = gson.toJson(event);
        String expectedJson = "{\"type\":\"entity_comments_requested\"}";
        assertThat(generatedJson, is(expectedJson));
    }
}
