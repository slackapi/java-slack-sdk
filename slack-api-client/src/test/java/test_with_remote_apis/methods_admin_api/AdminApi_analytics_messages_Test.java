package test_with_remote_apis.methods_admin_api;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.admin.analytics.messages.AdminAnalyticsMessagesActivityResponse;
import com.slack.api.methods.response.admin.analytics.messages.AdminAnalyticsMessagesMetadataResponse;
import com.slack.api.methods.response.chat.ChatDeleteResponse;
import com.slack.api.methods.response.chat.ChatPostMessageResponse;
import com.slack.api.methods.response.conversations.ConversationsListResponse;
import com.slack.api.methods.response.reactions.ReactionsAddResponse;
import com.slack.api.model.Conversation;
import com.slack.api.model.ConversationType;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.Collections;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class AdminApi_analytics_messages_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    static String orgAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);
    static String gridTeamId = System.getenv(Constants.SLACK_SDK_TEST_GRID_TEAM_ID);

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("admin.analytics.messages.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    static String findChannelId(MethodsClient client) throws Exception {
        ConversationsListResponse channels = client.conversationsList(r -> r
                .teamId(gridTeamId)
                .types(Collections.singletonList(ConversationType.PUBLIC_CHANNEL))
                .excludeArchived(true)
                .limit(100));
        assertThat(channels.getError(), is(nullValue()));
        return channels.getChannels().stream()
                .filter(c -> !c.isGeneral() && c.isMember())
                .map(Conversation::getId)
                .findFirst()
                .get();
    }

    static void deleteMessage(MethodsClient client, String channelId, String ts) throws Exception {
        ChatDeleteResponse deletion = client.chatDelete(r -> r.channel(channelId).ts(ts));
        if (deletion.getError() != null) {
            log.error("Failed to delete the test message {}: {}", ts, deletion.getError());
        }
    }

    @Test
    public void activity() throws Exception {
        if (orgAdminUserToken != null && gridTeamId != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            String channelId = findChannelId(client);
            ChatPostMessageResponse message = client.chatPostMessage(r -> r
                    .channel(channelId)
                    .text("admin.analytics.messages.activity test"));
            assertThat(message.getError(), is(nullValue()));
            try {
                AdminAnalyticsMessagesActivityResponse activity = client.adminAnalyticsMessagesActivity(r -> r
                        .channel(channelId)
                        .oldestTs(message.getTs())
                        .limit(100));
                assertThat(activity.getError(), is(nullValue()));
                assertThat(activity.isOk(), is(true));
                assertThat(activity.getMessageActivities().size(), is(1));
                AdminAnalyticsMessagesActivityResponse.MessageActivity posted = activity.getMessageActivities().get(0);
                assertThat(posted.getChannelId(), is(channelId));
                assertThat(posted.getTimestamp(), is(message.getTs()));
                assertThat(posted.getUniqueUserReactionsCount(), is(0));
                assertThat(posted.getUniqueViewsClient().getDesktopViewsCount(), is(0));
                AdminAnalyticsMessagesActivityResponse range = slack.methodsAsync(orgAdminUserToken).adminAnalyticsMessagesActivity(r -> r
                        .channel(channelId)
                        .oldestTs(message.getTs())
                        .latestTs(message.getTs())).get();
                assertThat(range.getError(), is(nullValue()));
                assertThat(range.getMessageActivities().size(), is(1));
                assertThat(range.getMessageActivities().get(0).getTimestamp(), is(message.getTs()));
            } finally {
                deleteMessage(client, channelId, message.getTs());
            }
        }
    }

    @Test
    public void metadata() throws Exception {
        if (orgAdminUserToken != null && gridTeamId != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            String channelId = findChannelId(client);
            ChatPostMessageResponse message = client.chatPostMessage(r -> r
                    .channel(channelId)
                    .text("admin.analytics.messages.metadata test"));
            assertThat(message.getError(), is(nullValue()));
            ChatPostMessageResponse reply = client.chatPostMessage(r -> r
                    .channel(channelId)
                    .threadTs(message.getTs())
                    .text("reply"));
            assertThat(reply.getError(), is(nullValue()));
            try {
                ReactionsAddResponse reaction = client.reactionsAdd(r -> r
                        .channel(channelId)
                        .timestamp(message.getTs())
                        .name("eyes"));
                assertThat(reaction.getError(), is(nullValue()));
                AdminAnalyticsMessagesMetadataResponse metadata = client.adminAnalyticsMessagesMetadata(r -> r
                        .channel(channelId)
                        .oldestTs(message.getTs()));
                assertThat(metadata.getError(), is(nullValue()));
                assertThat(metadata.isOk(), is(true));
                AdminAnalyticsMessagesMetadataResponse.Message posted = metadata.getMessages().stream()
                        .filter(m -> m.getTs().equals(message.getTs()))
                        .findFirst()
                        .get();
                assertThat(posted.getType(), is("message"));
                assertThat(posted.getUserId(), is(message.getMessage().getUser()));
                assertThat(posted.getTextCharacterCount(), is("admin.analytics.messages.metadata test".length()));
                assertThat(posted.getReactions().get(0).getName(), is("eyes"));
                assertThat(posted.getReactions().get(0).getCount(), is(1));
                AdminAnalyticsMessagesMetadataResponse threaded = slack.methodsAsync(orgAdminUserToken).adminAnalyticsMessagesMetadata(r -> r
                        .channel(channelId)
                        .oldestTs(reply.getTs())
                        .latestTs(reply.getTs())).get();
                assertThat(threaded.getError(), is(nullValue()));
                assertThat(threaded.getMessages().size(), is(1));
                assertThat(threaded.getMessages().get(0).getTs(), is(reply.getTs()));
                assertThat(threaded.getMessages().get(0).getThreadTs(), is(message.getTs()));
            } finally {
                deleteMessage(client, channelId, reply.getTs());
                deleteMessage(client, channelId, message.getTs());
            }
        }
    }
}
