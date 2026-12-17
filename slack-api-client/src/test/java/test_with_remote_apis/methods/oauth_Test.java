package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.response.oauth.OAuthAccessResponse;
import com.slack.api.methods.response.oauth.OAuthTokenResponse;
import com.slack.api.methods.response.oauth.OAuthV2AccessResponse;
import com.slack.api.methods.response.oauth.OAuthV2BeginShortTokenRotationResponse;
import com.slack.api.methods.response.oauth.OAuthV2CompleteShortTokenRotationResponse;
import com.slack.api.methods.response.oauth.OAuthV2ExchangeResponse;
import com.slack.api.methods.response.oauth.OAuthV2UserAccessResponse;
import com.slack.api.model.ErrorResponseMetadata;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import util.ObjectInitializer;
import util.sample_json_generation.ObjectToJsonDumper;

import java.io.IOException;
import java.util.Arrays;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class oauth_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    static String userToken = System.getenv(Constants.SLACK_SDK_TEST_USER_TOKEN);

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("oauth.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    // TODO: valid test; currently just checking the API access
    @Test
    public void access() throws IOException, SlackApiException {
        {
            OAuthAccessResponse response = slack.methods().oauthAccess(r -> r
                    .clientId("3485157640.XXXX")
                    .clientSecret("XXXXX")
                    .code("")
                    .redirectUri("http://seratch.net/foo"));
            assertThat(response.getError(), is("invalid_code"));
            assertThat(response.isOk(), is(false));
        }
    }

    @Test
    public void accessV2() throws IOException, SlackApiException {
        {
            OAuthV2AccessResponse response = slack.methods().oauthV2Access(r -> r
                    .clientId("3485157640.XXXX")
                    .clientSecret("XXXXX")
                    .code("")
                    .redirectUri("http://seratch.net/foo"));
            assertThat(response.getError(), is("invalid_code"));
            assertThat(response.isOk(), is(false));
        }
    }

    @Test
    public void accessV2_withCodeVerifier() throws IOException, SlackApiException {
        OAuthV2AccessResponse response = slack.methods().oauthV2Access(r -> r
                .clientId("2141029472.691202649728")
                .code("")
                .codeVerifier("secret12345"));
        assertThat(response.getError(), is("invalid_code"));
        assertThat(response.isOk(), is(false));
    }

    @Test
    public void beginShortTokenRotation() throws IOException, SlackApiException {
        OAuthV2BeginShortTokenRotationResponse response = slack.methods().oauthV2BeginShortTokenRotation(r -> r
                .clientId("4123121235.9872358710")
                .clientSecret("e1b9e11dfcd19c1982d5de12921e17e8c")
                .token(userToken));
        assertThat(response.getError(), is("invalid_client_id"));
        assertThat(response.isOk(), is(false));
    }

    @Test
    public void completeShortTokenRotation() throws IOException, SlackApiException {
        OAuthV2CompleteShortTokenRotationResponse response = slack.methods().oauthV2CompleteShortTokenRotation(r -> r
                .clientId("4123121235.9872358710")
                .clientSecret("e1b9e11dfcd19c1982d5de12921e17e8c")
                .token(userToken)
                .newToken("xoxp-12345-67890-1928471-qemwiiwglagjacakvqbvbfkmvbsvsuzn"));
        assertThat(response.getError(), is("invalid_client_id"));
        assertThat(response.isOk(), is(false));
    }

    @Test
    public void accessV2Exchange() throws IOException, SlackApiException {
        OAuthV2ExchangeResponse response = slack.methods().oauthV2Exchange(r -> r
                .token("xoxb-111")
                .clientId("3485157640.XXXX")
                .clientSecret("XXXXX")
        );
        assertThat(response.getError(), is(not("invalid_arguments")));
        assertThat(response.isOk(), is(false));
    }

    @Test
    public void userAccess_withClientSecret() throws IOException, SlackApiException {
        OAuthV2UserAccessResponse response = slack.methods().oauthV2UserAccess(r -> r
                .clientId("2141029472.691202649728")
                .clientSecret("e1b9e11dfcd19c1982d5de12921e17e8c")
                .code("")
                .redirectUri("http://example.com"));
        assertThat(response.getError(), is("invalid_code"));
        assertThat(response.isOk(), is(false));
    }

    @Test
    public void userAccess_withCodeVerifier() throws IOException, SlackApiException {
        OAuthV2UserAccessResponse response = slack.methods().oauthV2UserAccess(r -> r
                .clientId("2141029472.691202649728")
                .code("")
                .codeVerifier("secret12345"));
        assertThat(response.getError(), is("invalid_code"));
        assertThat(response.isOk(), is(false));
    }

    // TODO: valid test; currently just checking the API access
    @Test
    @Ignore
    public void token() throws IOException, SlackApiException {
        {
            OAuthTokenResponse response = slack.methods().oauthToken(r -> r
                    .clientId("3485157640.XXXX")
                    .clientSecret("XXXXX")
                    .code("")
                    .redirectUri("http://seratch.net/foo"));
            assertThat(response.getError(), is("unknown_method"));
        }
    }

    @Test
    public void dumpFullJson() throws IOException {
        ObjectToJsonDumper dumper = new ObjectToJsonDumper("../json-logs/samples/api");
        OAuthAccessResponse response = new OAuthAccessResponse();
        response.setBot(new OAuthAccessResponse.Bot());
        OAuthAccessResponse.Scopes scopes = new OAuthAccessResponse.Scopes();
        scopes.setAppHome(Arrays.asList(""));
        scopes.setTeam(Arrays.asList(""));
        scopes.setChannel(Arrays.asList(""));
        scopes.setGroup(Arrays.asList(""));
        scopes.setIm(Arrays.asList(""));
        scopes.setMpim(Arrays.asList(""));
        scopes.setUser(Arrays.asList(""));
        response.setScopes(scopes);
        response.setAuthorizingUser(new OAuthAccessResponse.AuthorizingUser());
        response.setIncomingWebhook(new OAuthAccessResponse.IncomingWebhook());
        response.setInstallerUser(new OAuthAccessResponse.InstallerUser());
        ObjectInitializer.initProperties(response);
        dumper.dump("oauth.access", response);
    }

    @Test
    public void dumpFullJsonV2() throws IOException {
        ObjectToJsonDumper dumper = new ObjectToJsonDumper("../json-logs/samples/api");
        OAuthV2AccessResponse response = new OAuthV2AccessResponse();
        response.setAuthedUser(new OAuthV2AccessResponse.AuthedUser());
        response.setIncomingWebhook(new OAuthV2AccessResponse.IncomingWebhook());
        response.setEnterprise(new OAuthV2AccessResponse.Enterprise());
        response.setTeam(new OAuthV2AccessResponse.Team());
        ObjectInitializer.initProperties(response);
        dumper.dump("oauth.v2.access", response);
    }

    @Test
    public void dumpFullJsonV2Exchange() throws IOException {
        ObjectToJsonDumper dumper = new ObjectToJsonDumper("../json-logs/samples/api");
        OAuthV2ExchangeResponse response = new OAuthV2ExchangeResponse();
        response.setAuthedUser(new OAuthV2ExchangeResponse.AuthedUser());
        response.setIncomingWebhook(new OAuthV2ExchangeResponse.IncomingWebhook());
        response.setEnterprise(new OAuthV2ExchangeResponse.Enterprise());
        response.setTeam(new OAuthV2ExchangeResponse.Team());
        ErrorResponseMetadata responseMetadata = new ErrorResponseMetadata();
        // e.g., [ERROR] missing required field: token
        responseMetadata.setMessages(Arrays.asList(""));
        response.setResponseMetadata(responseMetadata);
        ObjectInitializer.initProperties(response);
        dumper.dump("oauth.v2.exchange", response);
    }

    @Test
    public void dumpFullJsonV2UserAccess() throws IOException {
        ObjectToJsonDumper dumper = new ObjectToJsonDumper("../json-logs/samples/api");
        OAuthV2UserAccessResponse response = new OAuthV2UserAccessResponse();
        response.setEnterprise(new OAuthV2UserAccessResponse.Enterprise());
        response.setTeam(new OAuthV2UserAccessResponse.Team());
        ObjectInitializer.initProperties(response);
        dumper.dump("oauth.v2.user.access", response);
    }

}
