package test_with_remote_apis.methods_admin_api;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.admin.analytics.channels.AdminAnalyticsChannelsActivityResponse;
import com.slack.api.methods.response.admin.analytics.channels.AdminAnalyticsChannelsMetadataResponse;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class AdminApi_analytics_channels_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("admin.analytics.channels.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    static String orgAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);

    @Test
    public void activity() throws Exception {
        if (orgAdminUserToken != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            AdminAnalyticsChannelsActivityResponse latest = client.adminAnalyticsChannelsActivity(r -> r.limit(100));
            assertThat(latest.getError(), is(nullValue()));
            assertThat(latest.getDate(), is(latest.getAvailableDateRange().getEndDate()));
            assertThat(latest.getAvailableDateRange().getStartDate(), is(notNullValue()));
            AdminAnalyticsChannelsActivityResponse page = latest;
            while (page.getChannels().isEmpty() && page.getResponseMetadata() != null) {
                String cursor = page.getResponseMetadata().getNextCursor();
                page = client.adminAnalyticsChannelsActivity(r -> r.limit(100).cursor(cursor));
                assertThat(page.getError(), is(nullValue()));
            }
            assertThat(page.getChannels().isEmpty(), is(false));
            AdminAnalyticsChannelsActivityResponse.Channel channel = page.getChannels().get(0);
            assertThat(channel.getChannelId(), is(notNullValue()));
            assertThat(channel.getTeamId(), is(notNullValue()));
            assertThat(channel.getMessageCount(), is(notNullValue()));
            assertThat(channel.getMembersWhoViewedCount(), is(notNullValue()));
            if (latest.getResponseMetadata() != null) {
                AdminAnalyticsChannelsActivityResponse next = client.adminAnalyticsChannelsActivity(r -> r
                        .limit(100)
                        .cursor(latest.getResponseMetadata().getNextCursor()));
                assertThat(next.getError(), is(nullValue()));
                assertThat(next.getDate(), is(latest.getDate()));
            }
            String day = latest.getAvailableDateRange().getEndDate();
            AdminAnalyticsChannelsActivityResponse selected = slack.methodsAsync(orgAdminUserToken).adminAnalyticsChannelsActivity(r -> r
                    .date(day)
                    .privacy("public")
                    .channelIds(Collections.singletonList(channel.getChannelId()))).get();
            assertThat(selected.getError(), is(nullValue()));
            assertThat(selected.getDate(), is(day));
            assertThat(selected.getTotalCount(), is(1));
            assertThat(selected.getChannels().size(), is(1));
            assertThat(selected.getChannels().get(0).getChannelId(), is(channel.getChannelId()));
        }
    }

    @Test
    public void metadata() throws Exception {
        if (orgAdminUserToken != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            AdminAnalyticsChannelsMetadataResponse latest = client.adminAnalyticsChannelsMetadata(r -> r.limit(100));
            assertThat(latest.getError(), is(nullValue()));
            assertThat(latest.getDate(), is(notNullValue()));
            AdminAnalyticsChannelsMetadataResponse page = latest;
            while (page.getChannels().isEmpty() && page.getResponseMetadata() != null) {
                String cursor = page.getResponseMetadata().getNextCursor();
                page = client.adminAnalyticsChannelsMetadata(r -> r.limit(100).cursor(cursor));
                assertThat(page.getError(), is(nullValue()));
            }
            assertThat(page.getChannels().isEmpty(), is(false));
            AdminAnalyticsChannelsMetadataResponse.Channel channel = page.getChannels().get(0);
            assertThat(channel.getChannelId(), is(notNullValue()));
            assertThat(channel.getTeamId(), is(notNullValue()));
            assertThat(channel.getName(), is(notNullValue()));
            assertThat(channel.getDateCreated(), is(notNullValue()));
            assertThat(channel.getIsPrivate(), is(false));
            if (latest.getResponseMetadata() != null) {
                AdminAnalyticsChannelsMetadataResponse next = client.adminAnalyticsChannelsMetadata(r -> r
                        .limit(100)
                        .cursor(latest.getResponseMetadata().getNextCursor()));
                assertThat(next.getError(), is(nullValue()));
                assertThat(next.getDate(), is(latest.getDate()));
            }
            List<String> channelIds = new ArrayList<>();
            String nextCursor = null;
            do {
                String cursor = nextCursor;
                AdminAnalyticsChannelsMetadataResponse search = slack.methodsAsync(orgAdminUserToken).adminAnalyticsChannelsMetadata(r -> r
                        .privacy("public")
                        .query(channel.getName())
                        .limit(500)
                        .cursor(cursor)).get();
                assertThat(search.getError(), is(nullValue()));
                for (AdminAnalyticsChannelsMetadataResponse.Channel found : search.getChannels()) {
                    channelIds.add(found.getChannelId());
                }
                nextCursor = search.getResponseMetadata() != null ? search.getResponseMetadata().getNextCursor() : null;
            } while (!channelIds.contains(channel.getChannelId()) && nextCursor != null);
            assertThat(channelIds.contains(channel.getChannelId()), is(true));
        }
    }
}
