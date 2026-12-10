package test_locally.api.methods;

import com.google.gson.Gson;
import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import com.slack.api.methods.response.oauth.OAuthV2AccessResponse;
import com.slack.api.methods.response.oauth.OAuthV2ExchangeResponse;
import com.slack.api.methods.response.oauth.OAuthV2UserAccessResponse;
import com.slack.api.util.http.SlackHttpClient;
import com.slack.api.util.json.GsonFactory;
import config.SlackTestConfig;
import okhttp3.Credentials;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import util.MockSlackApiServer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.hamcrest.CoreMatchers.hasItem;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static util.MockSlackApi.ValidToken;

public class OAuthTest {

    MockSlackApiServer server = new MockSlackApiServer();
    SlackConfig config = new SlackConfig();
    Slack slack = Slack.getInstance(config);

    @Before
    public void setup() throws Exception {
        server.start();
        config.setMethodsEndpointUrlPrefix(server.getMethodsEndpointPrefix());
    }

    @After
    public void tearDown() throws Exception {
        server.stop();
    }

    @Test
    public void test() throws Exception {
        assertThat(slack.methods(ValidToken).oauthAccess(r ->
                r.clientId("abc").clientSecret("xyz").code("xxx").redirectUri("https://www.example.com"))
                .isOk(), is(true));
        assertThat(slack.methods(ValidToken).oauthToken(r ->
                r.clientId("abc").clientSecret("xyz").code("xxx").redirectUri("https://www.example.com"))
                .isOk(), is(true));
        assertThat(slack.methods(ValidToken).oauthV2Access(r ->
                r.clientId("abc").clientSecret("xyz").code("xxx").redirectUri("https://www.example.com"))
                .isOk(), is(true));
    }

    @Test
    public void issue_474() throws Exception {
        assertThat(slack.methods(ValidToken).oauthAccess(r -> r.clientId("abc").clientSecret("xyz").code("xxx")).isOk(), is(true));
        assertThat(slack.methods(ValidToken).oauthToken(r -> r.clientId("abc").clientSecret("xyz").code("xxx")).isOk(), is(true));
        assertThat(slack.methods(ValidToken).oauthV2Access(r -> r.clientId("abc").clientSecret("xyz").code("xxx")).isOk(), is(true));
    }

    @Test
    public void test_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).oauthAccess(r ->
                r.clientId("abc").clientSecret("xyz").code("xxx").redirectUri("https://www.example.com"))
                .get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).oauthToken(r ->
                r.clientId("abc").clientSecret("xyz").code("xxx").redirectUri("https://www.example.com"))
                .get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).oauthV2Access(r ->
                r.clientId("abc").clientSecret("xyz").code("xxx").redirectUri("https://www.example.com"))
                .get().isOk(), is(true));
    }

    static String oauth_v2_access_token_rotation_json = "{\n" +
            "  \"ok\": true,\n" +
            "  \"app_id\": \"A111\",\n" +
            "  \"authed_user\": {\n" +
            "    \"id\": \"W111\",\n" +
            "    \"scope\": \"search:read\",\n" +
            "    \"access_token\": \"xoxe.xoxp-1-xxx\",\n" +
            "    \"token_type\": \"user\",\n" +
            "    \"refresh_token\": \"xoxe-1-xxx\",\n" +
            "    \"expires_in\": 43200\n" +
            "  },\n" +
            "  \"scope\": \"app_mentions:read,chat:write,commands\",\n" +
            "  \"token_type\": \"bot\",\n" +
            "  \"access_token\": \"xoxe.xoxb-1-yyy\",\n" +
            "  \"bot_user_id\": \"UB111\",\n" +
            "  \"refresh_token\": \"xoxe-1-yyy\",\n" +
            "  \"expires_in\": 43201,\n" +
            "  \"team\": {\n" +
            "    \"id\": \"T111\",\n" +
            "    \"name\": \"Testing Workspace\"\n" +
            "  },\n" +
            "  \"enterprise\": {\n" +
            "    \"id\": \"E111\",\n" +
            "    \"name\": \"Sandbox Org\"\n" +
            "  },\n" +
            "  \"is_enterprise_install\": false\n" +
            "}";

    @Test
    public void token_rotation() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());
        OAuthV2AccessResponse response = gson.fromJson(oauth_v2_access_token_rotation_json, OAuthV2AccessResponse.class);
        assertThat(response.getError(), is(nullValue()));
        assertThat(response.getRefreshToken(), is("xoxe-1-yyy"));
        assertThat(response.getExpiresIn(), is(43201));
        assertThat(response.getAuthedUser().getRefreshToken(), is("xoxe-1-xxx"));
        assertThat(response.getAuthedUser().getExpiresIn(), is(43200));
    }

    static String exchange_json = "{\n" +
            "    \"ok\": true,\n" +
            "    \"app_id\": \"A111\",\n" +
            "    \"token_type\": \"bot\",\n" +
            "    \"scope\": \"commands\",\n" +
            "    \"access_token\": \"xoxe.xoxb-1-xxx\",\n" +
            "    \"expires_in\": 43200,\n" +
            "    \"refresh_token\": \"xoxe-1-xxx\",\n" +
            "    \"bot_user_id\": \"U111\",\n" +
            "    \"team\": {\n" +
            "        \"id\": \"T111\",\n" +
            "        \"name\": \"Testing Workspace\"\n" +
            "    },\n" +
            "    \"enterprise\": {\n" +
            "        \"id\": \"E111\",\n" +
            "        \"name\": \"Sandbox Org\"\n" +
            "    }\n" +
            "}";

    @Test
    public void exchange() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());
        OAuthV2ExchangeResponse response = gson.fromJson(exchange_json, OAuthV2ExchangeResponse.class);
        assertThat(response.getError(), is(nullValue()));
        assertThat(response.getAccessToken(), is("xoxe.xoxb-1-xxx"));
        assertThat(response.getRefreshToken(), is("xoxe-1-xxx"));
        assertThat(response.getExpiresIn(), is(43200));
    }

    @Test
    public void accessV2_withClientSecret() throws Exception {
        List<Request> requests = new ArrayList<>();
        Slack slack = Slack.getInstance(config, new SlackHttpClient(new OkHttpClient.Builder()
                .addInterceptor(chain -> {
                    requests.add(chain.request());
                    return chain.proceed(chain.request());
                })
                .build()));
        assertThat(slack.methods().oauthV2Access(r -> r
                .clientId("2141029472.691202649728")
                .clientSecret("e1b9e11dfcd19c1982d5de12921e17e8c")
                .code("4724469134.4644010092847.232b4e6d82c333b475fc30f5f5a341d294feb1a94392c2fd791f7ab7731a443d1a")
                .redirectUri("http://example.com")).isOk(), is(true));
        assertThat(requests.get(0).header("Authorization"), is(Credentials.basic("2141029472.691202649728", "e1b9e11dfcd19c1982d5de12921e17e8c")));
        FormBody form = (FormBody) requests.get(0).body();
        List<String> names = new ArrayList<>();
        for (int i = 0; i < form.size(); i++) {
            names.add(form.name(i));
        }
        assertThat(names, not(hasItem("client_id")));
        assertThat(names, not(hasItem("client_secret")));
    }

    @Test
    public void accessV2_withCodeVerifier() throws Exception {
        List<Request> requests = new ArrayList<>();
        Slack slack = Slack.getInstance(config, new SlackHttpClient(new OkHttpClient.Builder()
                .addInterceptor(chain -> {
                    requests.add(chain.request());
                    return chain.proceed(chain.request());
                })
                .build()));
        assertThat(slack.methods().oauthV2Access(r -> r
                .clientId("2141029472.691202649728")
                .code("4724469134.4644010092847.232b4e6d82c333b475fc30f5f5a341d294feb1a94392c2fd791f7ab7731a443d1a")
                .codeVerifier("secret12345")).isOk(), is(true));
        assertThat(requests.get(0).header("Authorization"), is(nullValue()));
        FormBody form = (FormBody) requests.get(0).body();
        Map<String, String> params = new HashMap<>();
        for (int i = 0; i < form.size(); i++) {
            params.put(form.name(i), form.value(i));
        }
        assertThat(params.get("client_id"), is("2141029472.691202649728"));
        assertThat(params.get("code_verifier"), is("secret12345"));
        assertThat(params.get("code"), is("4724469134.4644010092847.232b4e6d82c333b475fc30f5f5a341d294feb1a94392c2fd791f7ab7731a443d1a"));
    }

    @Test
    public void beginShortTokenRotation() throws Exception {
        assertThat(slack.methods().oauthV2BeginShortTokenRotation(r -> r
                .clientId("4123121235.9872358710")
                .clientSecret("e1b9e11dfcd19c1982d5de12921e17e8c")
                .token("xoxp-12345-67890-1928471-abcdefg")).isOk(), is(true));
    }

    @Test
    public void beginShortTokenRotation_async() throws Exception {
        assertThat(slack.methodsAsync().oauthV2BeginShortTokenRotation(r -> r
                .clientId("4123121235.9872358710")
                .clientSecret("e1b9e11dfcd19c1982d5de12921e17e8c")
                .token("xoxp-12345-67890-1928471-abcdefg")).get().isOk(), is(true));
    }

    @Test
    public void completeShortTokenRotation() throws Exception {
        assertThat(slack.methods().oauthV2CompleteShortTokenRotation(r -> r
                .clientId("4123121235.9872358710")
                .clientSecret("e1b9e11dfcd19c1982d5de12921e17e8c")
                .token("xoxp-12345-67890-1928471-abcdefg")
                .newToken("xoxp-12345-67890-1928471-qemwiiwglagjacakvqbvbfkmvbsvsuzn")).isOk(), is(true));
    }

    @Test
    public void completeShortTokenRotation_async() throws Exception {
        assertThat(slack.methodsAsync().oauthV2CompleteShortTokenRotation(r -> r
                .clientId("4123121235.9872358710")
                .clientSecret("e1b9e11dfcd19c1982d5de12921e17e8c")
                .token("xoxp-12345-67890-1928471-abcdefg")
                .newToken("xoxp-12345-67890-1928471-qemwiiwglagjacakvqbvbfkmvbsvsuzn")).get().isOk(), is(true));
    }

    @Test
    public void userAccess() throws Exception {
        List<Request> requests = new ArrayList<>();
        Slack slack = Slack.getInstance(config, new SlackHttpClient(new OkHttpClient.Builder()
                .addInterceptor(chain -> {
                    requests.add(chain.request());
                    return chain.proceed(chain.request());
                })
                .build()));
        assertThat(slack.methods().oauthV2UserAccess(r -> r
                .clientId("2141029472.691202649728")
                .clientSecret("e1b9e11dfcd19c1982d5de12921e17e8c")
                .code("4724469134.4644010092847.232b4e6d82c333b475fc30f5f5a341d294feb1a94392c2fd791f7ab7731a443d1a")
                .redirectUri("http://example.com")).isOk(), is(true));
        assertThat(requests.get(0).header("Authorization"), is(Credentials.basic("2141029472.691202649728", "e1b9e11dfcd19c1982d5de12921e17e8c")));
        FormBody form = (FormBody) requests.get(0).body();
        List<String> names = new ArrayList<>();
        for (int i = 0; i < form.size(); i++) {
            names.add(form.name(i));
        }
        assertThat(names, not(hasItem("client_id")));
        assertThat(names, not(hasItem("client_secret")));
    }

    @Test
    public void userAccess_async() throws Exception {
        List<Request> requests = new ArrayList<>();
        Slack slack = Slack.getInstance(config, new SlackHttpClient(new OkHttpClient.Builder()
                .addInterceptor(chain -> {
                    requests.add(chain.request());
                    return chain.proceed(chain.request());
                })
                .build()));
        assertThat(slack.methodsAsync().oauthV2UserAccess(r -> r
                .clientId("2141029472.691202649728")
                .code("4724469134.4644010092847.232b4e6d82c333b475fc30f5f5a341d294feb1a94392c2fd791f7ab7731a443d1a")
                .codeVerifier("secret12345")).get().isOk(), is(true));
        assertThat(requests.get(0).header("Authorization"), is(nullValue()));
        FormBody form = (FormBody) requests.get(0).body();
        Map<String, String> params = new HashMap<>();
        for (int i = 0; i < form.size(); i++) {
            params.put(form.name(i), form.value(i));
        }
        assertThat(params.get("client_id"), is("2141029472.691202649728"));
        assertThat(params.get("code_verifier"), is("secret12345"));
        assertThat(params.get("code"), is("4724469134.4644010092847.232b4e6d82c333b475fc30f5f5a341d294feb1a94392c2fd791f7ab7731a443d1a"));
    }

    static String user_access_json = "{\n" +
            "  \"ok\": true,\n" +
            "  \"access_token\": \"xoxp-123456789...\",\n" +
            "  \"token_type\": \"Bearer\",\n" +
            "  \"scope\": \"users:read\",\n" +
            "  \"expires_in\": 43200,\n" +
            "  \"refresh_token\": \"xoxe-1-abcdefg\",\n" +
            "  \"user_id\": \"U12345\",\n" +
            "  \"app_id\": \"A12345\",\n" +
            "  \"team\": {\n" +
            "    \"id\": \"T012345\",\n" +
            "    \"name\": \"Example Workspace\"\n" +
            "  },\n" +
            "  \"enterprise\": null,\n" +
            "  \"is_enterprise_install\": false\n" +
            "}";

    @Test
    public void userAccessResponse() {
        SlackTestConfig testConfig = SlackTestConfig.getInstance();
        Gson gson = GsonFactory.createSnakeCase(testConfig.getConfig());
        OAuthV2UserAccessResponse response = gson.fromJson(user_access_json, OAuthV2UserAccessResponse.class);
        assertThat(response.getError(), is(nullValue()));
        assertThat(response.getAccessToken(), is("xoxp-123456789..."));
        assertThat(response.getTokenType(), is("Bearer"));
        assertThat(response.getScope(), is("users:read"));
        assertThat(response.getExpiresIn(), is(43200));
        assertThat(response.getRefreshToken(), is("xoxe-1-abcdefg"));
        assertThat(response.getUserId(), is("U12345"));
        assertThat(response.getAppId(), is("A12345"));
        assertThat(response.getTeam().getId(), is("T012345"));
        assertThat(response.getTeam().getName(), is("Example Workspace"));
        assertThat(response.getEnterprise(), is(nullValue()));
        assertThat(response.isEnterpriseInstall(), is(false));
    }

}
