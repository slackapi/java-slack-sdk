package test_with_remote_apis.methods_admin_api;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.admin.audit.anomaly.allow.AdminAuditAnomalyAllowGetItemResponse;
import com.slack.api.methods.response.admin.audit.anomaly.allow.AdminAuditAnomalyAllowUpdateItemResponse;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class AdminApi_audit_anomaly_allow_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("admin.audit.anomaly.allow.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    static String orgAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);

    @Test
    public void getItem() throws Exception {
        if (orgAdminUserToken != null) {
            AdminAuditAnomalyAllowGetItemResponse response = slack.methods(orgAdminUserToken).adminAuditAnomalyAllowGetItem(r -> r);
            assertThat(response.getError(), is(nullValue()));
            AdminAuditAnomalyAllowGetItemResponse asyncResponse = slack.methodsAsync(orgAdminUserToken).adminAuditAnomalyAllowGetItem(r -> r).get();
            assertThat(asyncResponse.getError(), is(nullValue()));
            assertThat(asyncResponse.getTrustedCidr(), is(response.getTrustedCidr()));
            assertThat(asyncResponse.getTrustedAsns(), is(response.getTrustedAsns()));
        }
    }

    @Test
    public void updateItem() throws Exception {
        if (orgAdminUserToken != null) {
            MethodsClient client = slack.methods(orgAdminUserToken);
            AdminAuditAnomalyAllowGetItemResponse original = client.adminAuditAnomalyAllowGetItem(r -> r);
            assertThat(original.getError(), is(nullValue()));
            List<String> originalCidr = original.getTrustedCidr() != null ? original.getTrustedCidr() : Collections.emptyList();
            List<Long> originalAsns = original.getTrustedAsns() != null ? original.getTrustedAsns() : Collections.emptyList();
            try {
                AdminAuditAnomalyAllowUpdateItemResponse update = slack.methodsAsync(orgAdminUserToken).adminAuditAnomalyAllowUpdateItem(r -> r
                        .trustedCidr(Arrays.asList("8.8.8.8/24", "8.8.4.4/22"))
                        .trustedAsns(Arrays.asList(12345L, 12344L))).get();
                assertThat(update.getError(), is(nullValue()));
                AdminAuditAnomalyAllowGetItemResponse updated = client.adminAuditAnomalyAllowGetItem(r -> r);
                assertThat(updated.getError(), is(nullValue()));
                assertThat(updated.getTrustedCidr(), is(Arrays.asList("8.8.8.8/24", "8.8.4.4/22")));
                assertThat(updated.getTrustedAsns(), is(Arrays.asList(12345L, 12344L)));
            } finally {
                AdminAuditAnomalyAllowUpdateItemResponse restore = client.adminAuditAnomalyAllowUpdateItem(r -> r
                        .trustedCidr(originalCidr)
                        .trustedAsns(originalAsns));
                if (restore.getError() != null) {
                    log.error("Failed to restore the anomaly allow list: {}", restore.getError());
                }
            }
            AdminAuditAnomalyAllowGetItemResponse restored = client.adminAuditAnomalyAllowGetItem(r -> r);
            assertThat(restored.getTrustedCidr(), is(originalCidr));
            assertThat(restored.getTrustedAsns(), is(originalAsns));
        }
    }
}

package test_with_remote_apis.methods_admin_api;

import com.slack.api.Slack;
import com.slack.api.methods.response.admin.audit.anomaly.allow.AdminAuditAnomalyAllowGetItemResponse;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class AdminApi_audit_anomaly_allow_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("admin.audit.anomaly.allow.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    static String orgAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);

    @Test
    public void getItem() throws Exception {
        if (orgAdminUserToken != null) {
            AdminAuditAnomalyAllowGetItemResponse response = slack.methods(orgAdminUserToken).adminAuditAnomalyAllowGetItem(r -> r);
            assertThat(response.getError(), is(nullValue()));
            AdminAuditAnomalyAllowGetItemResponse asyncResponse = slack.methodsAsync(orgAdminUserToken).adminAuditAnomalyAllowGetItem(r -> r).get();
            assertThat(asyncResponse.getError(), is(nullValue()));
            assertThat(asyncResponse.getTrustedCidr(), is(response.getTrustedCidr()));
            assertThat(asyncResponse.getTrustedAsns(), is(response.getTrustedAsns()));
        }
    }
}
