package test_with_remote_apis.methods_admin_api;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.admin.analytics.slackbot.AdminAnalyticsSlackbotSkillsResponse;
import com.slack.api.methods.response.admin.analytics.slackbot.AdminAnalyticsSlackbotToolsResponse;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assume.assumeTrue;

@Slf4j
public class AdminApi_analytics_slackbot_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("admin.analytics.slackbot.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    static String orgAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);

    @Test
    public void skills() throws Exception {
        if (orgAdminUserToken != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            AdminAnalyticsSlackbotSkillsResponse latest = client.adminAnalyticsSlackbotSkills(r -> r.limit(500));
            assertThat(latest.getError(), is(nullValue()));
            assertThat(latest.isOk(), is(true));
            assumeTrue(latest.getAvailableDateRange() != null);
            assertThat(latest.getDate(), is(latest.getAvailableDateRange().getEndDate()));
            assertThat(latest.getAvailableDateRange().getStartDate(), is(notNullValue()));
            assertThat(latest.getSkillUsage(), is(notNullValue()));
            for (AdminAnalyticsSlackbotSkillsResponse.SkillUsage usage : latest.getSkillUsage()) {
                assertThat(usage.getDate(), is(latest.getDate()));
                assertThat(usage.getEnterpriseId(), is(notNullValue()));
                assertThat(usage.getUserId(), is(notNullValue()));
                assertThat(usage.getSkills().isEmpty(), is(false));
                assertThat(usage.getSkills().get(0).getId(), is(notNullValue()));
                assertThat(usage.getSkills().get(0).getUseCount(), is(notNullValue()));
            }
            String nextCursor = latest.getResponseMetadata() != null ? latest.getResponseMetadata().getNextCursor() : null;
            if (nextCursor != null && !nextCursor.isEmpty()) {
                AdminAnalyticsSlackbotSkillsResponse next = client.adminAnalyticsSlackbotSkills(r -> r
                        .limit(500)
                        .cursor(nextCursor));
                assertThat(next.getError(), is(nullValue()));
                assertThat(next.getDate(), is(latest.getDate()));
            }
            String day = latest.getAvailableDateRange().getStartDate();
            AdminAnalyticsSlackbotSkillsResponse earliest = slack.methodsAsync(orgAdminUserToken).adminAnalyticsSlackbotSkills(r -> r
                    .date(day)
                    .limit(1)).get();
            assertThat(earliest.getError(), is(nullValue()));
            assertThat(earliest.getDate(), is(day));
            assertThat(earliest.getSkillUsage(), is(notNullValue()));
        }
    }

    @Test
    public void tools() throws Exception {
        if (orgAdminUserToken != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            AdminAnalyticsSlackbotToolsResponse latest = client.adminAnalyticsSlackbotTools(r -> r.limit(500));
            assertThat(latest.getError(), is(nullValue()));
            assertThat(latest.isOk(), is(true));
            assumeTrue(latest.getAvailableDateRange() != null);
            assertThat(latest.getDate(), is(latest.getAvailableDateRange().getEndDate()));
            assertThat(latest.getAvailableDateRange().getStartDate(), is(notNullValue()));
            assertThat(latest.getToolUsage(), is(notNullValue()));
            for (AdminAnalyticsSlackbotToolsResponse.ToolUsage usage : latest.getToolUsage()) {
                assertThat(usage.getDate(), is(latest.getDate()));
                assertThat(usage.getEnterpriseId(), is(notNullValue()));
                assertThat(usage.getUserId(), is(notNullValue()));
                assertThat(usage.getTools().isEmpty(), is(false));
                assertThat(usage.getTools().get(0).getName(), is(notNullValue()));
                assertThat(usage.getTools().get(0).getUseCount(), is(notNullValue()));
            }
            String nextCursor = latest.getResponseMetadata() != null ? latest.getResponseMetadata().getNextCursor() : null;
            if (nextCursor != null && !nextCursor.isEmpty()) {
                AdminAnalyticsSlackbotToolsResponse next = client.adminAnalyticsSlackbotTools(r -> r
                        .limit(500)
                        .cursor(nextCursor));
                assertThat(next.getError(), is(nullValue()));
                assertThat(next.getDate(), is(latest.getDate()));
            }
            String day = latest.getAvailableDateRange().getStartDate();
            AdminAnalyticsSlackbotToolsResponse earliest = slack.methodsAsync(orgAdminUserToken).adminAnalyticsSlackbotTools(r -> r
                    .date(day)
                    .limit(1)).get();
            assertThat(earliest.getError(), is(nullValue()));
            assertThat(earliest.getDate(), is(day));
            assertThat(earliest.getToolUsage(), is(notNullValue()));
        }
    }
}
