package test_locally.api.model.event;

import com.google.gson.Gson;
import com.slack.api.model.event.UserGuestStatusChangedEvent;
import org.junit.Test;
import test_locally.unit.GsonFactory;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class UserGuestStatusChangedEventTest {

    @Test
    public void typeName() {
        assertThat(UserGuestStatusChangedEvent.TYPE_NAME, is("user_guest_status_changed"));
    }

    @Test
    public void deserialize() {
        String json = "{\n" +
                "    \"type\": \"user_guest_status_changed\",\n" +
                "    \"user\": {\n" +
                "        \"id\": \"U1234567\",\n" +
                "        \"team_id\": \"T1234567\",\n" +
                "        \"name\": \"sandraslacksalot\",\n" +
                "        \"deleted\": false,\n" +
                "        \"color\": \"4bbe2e\",\n" +
                "        \"real_name\": \"Sandra Slacksalot\",\n" +
                "        \"tz\": \"America/Los_Angeles\",\n" +
                "        \"tz_label\": \"Pacific Daylight Time\",\n" +
                "        \"tz_offset\": -25200,\n" +
                "        \"profile\": {\n" +
                "            \"title\": \"\",\n" +
                "            \"phone\": \"\",\n" +
                "            \"skype\": \"\",\n" +
                "            \"real_name\": \"Sandra Slacksalot\",\n" +
                "            \"real_name_normalized\": \"Sandra Slacksalot\",\n" +
                "            \"display_name\": \"sandraslacksalot\",\n" +
                "            \"display_name_normalized\": \"sandraslacksalot\",\n" +
                "            \"fields\": {},\n" +
                "            \"status_text\": \"\",\n" +
                "            \"status_emoji\": \"\",\n" +
                "            \"status_emoji_display_info\": [],\n" +
                "            \"status_expiration\": 0,\n" +
                "            \"avatar_hash\": \"g12345678910\",\n" +
                "            \"first_name\": \"Sandra\",\n" +
                "            \"last_name\": \"Slacksalot\",\n" +
                "            \"image_24\": \"https://a.slack-edge.com/.../img_24.jpg\",\n" +
                "            \"image_32\": \"https://a.slack-edge.com/.../img_32.jpg\",\n" +
                "            \"image_48\": \"https://a.slack-edge.com/.../img_48.jpg\",\n" +
                "            \"image_72\": \"https://a.slack-edge.com/.../img_72.jpg\",\n" +
                "            \"image_192\": \"https://a.slack-edge.com/.../img_192.jpg\",\n" +
                "            \"image_512\": \"https://a.slack-edge.com/.../img_512.jpg\",\n" +
                "            \"status_text_canonical\": \"\",\n" +
                "            \"team\": \"T1234567\"\n" +
                "        },\n" +
                "        \"is_admin\": false,\n" +
                "        \"is_owner\": false,\n" +
                "        \"is_primary_owner\": false,\n" +
                "        \"is_restricted\": true,\n" +
                "        \"is_ultra_restricted\": false,\n" +
                "        \"is_bot\": false,\n" +
                "        \"is_app_user\": false,\n" +
                "        \"updated\": 1758000000,\n" +
                "        \"is_email_confirmed\": true,\n" +
                "        \"who_can_share_contact_card\": \"EVERYONE\",\n" +
                "        \"locale\": \"en-US\"\n" +
                "    },\n" +
                "    \"cache_ts\": 1758000000,\n" +
                "    \"event_ts\": \"1758000000.000100\"\n" +
                "}\n";
        UserGuestStatusChangedEvent event = GsonFactory.createSnakeCase().fromJson(json, UserGuestStatusChangedEvent.class);
        assertThat(event.getType(), is("user_guest_status_changed"));
        assertThat(event.getUser().getId(), is("U1234567"));
        assertThat(event.getUser().getTeamId(), is("T1234567"));
        assertThat(event.getUser().isRestricted(), is(true));
        assertThat(event.getUser().isUltraRestricted(), is(false));
        assertThat(event.getUser().getProfile().getRealName(), is("Sandra Slacksalot"));
        assertThat(event.getCacheTs(), is(1758000000));
        assertThat(event.getEventTs(), is("1758000000.000100"));
    }

    @Test
    public void serialize() {
        Gson gson = GsonFactory.createSnakeCase();
        UserGuestStatusChangedEvent event = new UserGuestStatusChangedEvent();
        String generatedJson = gson.toJson(event);
        String expectedJson = "{\"type\":\"user_guest_status_changed\"}";
        assertThat(generatedJson, is(expectedJson));
    }
}
