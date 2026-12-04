package test_locally;

import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.bolt.AppConfig;
import org.junit.Test;

import java.lang.reflect.Method;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class AppConfigTest {

    @Test
    public void constructor() {
        AppConfig config = new AppConfig();
        assertNotNull(config.getOauthInstallPath());
        assertNotNull(config.getOauthRedirectUriPath());
        assertNotNull(config.getOauthStartPath());
        assertNotNull(config.getOauthCallbackPath());
    }

    @Test
    public void builder() {
        AppConfig config = AppConfig.builder().build();
        assertNotNull(config.getOauthInstallPath());
        assertNotNull(config.getOauthRedirectUriPath());
        assertNotNull(config.getOauthStartPath());
        assertNotNull(config.getOauthCallbackPath());
    }

    @Test
    public void accessors() {
        AppConfig config = new AppConfig();
        config.setOauthInstallPath("/custom-start");
        config.setOauthRedirectUriPath("/custom-callback");
        assertEquals("/custom-start", config.getOauthInstallRequestURI());
        assertEquals("/custom-callback", config.getOauthRedirectUriRequestURI());
        assertEquals("/custom-start", config.getOauthStartRequestURI());
        assertEquals("/custom-callback", config.getOauthCallbackRequestURI());
    }

    @Test
    public void legacy_accessors() {
        AppConfig config = new AppConfig();
        config.setOauthStartPath("/custom-start");
        config.setOauthCallbackPath("/custom-callback");
        assertEquals("/custom-start", config.getOauthInstallRequestURI());
        assertEquals("/custom-callback", config.getOauthRedirectUriRequestURI());
        assertEquals("/custom-start", config.getOauthStartRequestURI());
        assertEquals("/custom-callback", config.getOauthCallbackRequestURI());
    }

    @Test
    public void accessors_appPath() {
        AppConfig config = new AppConfig();
        config.setAppPath("/app");
        config.setOauthInstallPath("/custom-start");
        config.setOauthRedirectUriPath("/custom-callback");
        assertEquals("/app/custom-start", config.getOauthInstallRequestURI());
        assertEquals("/app/custom-callback", config.getOauthRedirectUriRequestURI());
        assertEquals("/app/custom-start", config.getOauthStartRequestURI());
        assertEquals("/app/custom-callback", config.getOauthCallbackRequestURI());
    }

    @Test
    public void legacy_accessors_appPath() {
        AppConfig config = new AppConfig();
        config.setAppPath("/app");
        config.setOauthStartPath("/start");
        config.setOauthCallbackPath("/callback");
        assertEquals("/app/start", config.getOauthStartRequestURI());
        assertEquals("/app/callback", config.getOauthCallbackRequestURI());
    }

    @Test
    public void builders() {
        AppConfig config = AppConfig.builder()
                .oauthInstallPath("/slack/install")
                .oauthRedirectUriPath("/slack/oauth_redirect")
                .build();
        assertEquals("/slack/install", config.getOauthInstallPath());
        assertEquals("/slack/oauth_redirect", config.getOauthRedirectUriPath());

        assertEquals("/slack/install", config.getOauthStartPath());
        assertEquals("/slack/oauth_redirect", config.getOauthCallbackPath());
    }

    @Test
    public void legacy_builders() {
        AppConfig config = AppConfig.builder()
                .oauthStartPath("/slack/install")
                .oauthCallbackPath("/slack/oauth_redirect")
                .build();
        assertEquals("/slack/install", config.getOauthInstallPath());
        assertEquals("/slack/oauth_redirect", config.getOauthRedirectUriPath());

        assertEquals("/slack/install", config.getOauthStartPath());
        assertEquals("/slack/oauth_redirect", config.getOauthCallbackPath());
    }

    @Test
    public void slackApiUrl_set() throws Exception {
        Method buildSlackConfig = AppConfig.class.getDeclaredMethod("buildSlackConfig", String.class);
        buildSlackConfig.setAccessible(true);
        SlackConfig config = (SlackConfig) buildSlackConfig.invoke(null, "https://qa.slack.com/api/");
        assertEquals("https://qa.slack.com/api/", config.getMethodsEndpointUrlPrefix());
    }

    @Test
    public void slackApiUrl_withoutTrailingSlash() throws Exception {
        Method buildSlackConfig = AppConfig.class.getDeclaredMethod("buildSlackConfig", String.class);
        buildSlackConfig.setAccessible(true);
        SlackConfig config = (SlackConfig) buildSlackConfig.invoke(null, "https://qa.slack.com/api");
        assertEquals("https://qa.slack.com/api/", config.getMethodsEndpointUrlPrefix());
    }

    @Test
    public void slackApiUrl_unset() throws Exception {
        Method buildSlackConfig = AppConfig.class.getDeclaredMethod("buildSlackConfig", String.class);
        buildSlackConfig.setAccessible(true);
        SlackConfig unset = (SlackConfig) buildSlackConfig.invoke(null, (String) null);
        assertEquals("https://slack.com/api/", unset.getMethodsEndpointUrlPrefix());
        SlackConfig empty = (SlackConfig) buildSlackConfig.invoke(null, "");
        assertEquals("https://slack.com/api/", empty.getMethodsEndpointUrlPrefix());
    }

    @Test
    public void slackApiUrl_explicitSlackWins() {
        SlackConfig slackConfig = new SlackConfig();
        slackConfig.setMethodsEndpointUrlPrefix("https://custom.slack.com/api/");
        AppConfig config = AppConfig.builder()
                .slack(Slack.getInstance(slackConfig))
                .build();
        assertEquals("https://custom.slack.com/api/", config.getSlack().getConfig().getMethodsEndpointUrlPrefix());
    }

}
