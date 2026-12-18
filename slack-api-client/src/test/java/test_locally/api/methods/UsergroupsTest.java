package test_locally.api.methods;

import com.slack.api.Slack;
import com.slack.api.SlackConfig;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import util.MockSlackApiServer;

import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static util.MockSlackApi.ValidToken;

public class UsergroupsTest {

    MockSlackApiServer server = new MockSlackApiServer();
    SlackConfig config = new SlackConfig();
    Slack slack = Slack.getInstance(config);

    @Before
    public void setup() throws Exception {
        server.start();
        config.setMethodsEndpointUrlPrefix(server.getMethodsEndpointPrefix());
        config.getMethodsConfig().setStatsEnabled(false);
    }

    @After
    public void tearDown() throws Exception {
        server.stop();
    }

    @Test
    public void test() throws Exception {
        assertThat(slack.methods(ValidToken).usergroupsCreate(r -> r.name("foo").description("desc"))
                .isOk(), is(true));
        assertThat(slack.methods(ValidToken).usergroupsDisable(r -> r.usergroup("xxx"))
                .isOk(), is(true));
        assertThat(slack.methods(ValidToken).usergroupsEnable(r -> r.usergroup("xxx"))
                .isOk(), is(true));
        assertThat(slack.methods(ValidToken).usergroupsList(r -> r.includeCount(true))
                .isOk(), is(true));
        assertThat(slack.methods(ValidToken).usergroupsUpdate(r -> r.includeCount(true))
                .isOk(), is(true));
        assertThat(slack.methods(ValidToken).usergroupsUsersList(r -> r.includeDisabled(true))
                .isOk(), is(true));
        assertThat(slack.methods(ValidToken).usergroupsUsersUpdate(r -> r.usergroup("xxx"))
                .isOk(), is(true));
        assertThat(slack.methods(ValidToken).usergroupsUsersUpdate(r -> r.usergroup("xxx").users(Stream.<String>of().collect(Collectors.toList())))
                .isOk(), is(true));
        assertThat(slack.methods(ValidToken).usergroupsUsersUpdate(r -> r.usergroup("xxx").users(Stream.of("user").collect(Collectors.toList())))
                .isOk(), is(true));
    }

    @Test
    public void test_async() throws Exception {
        assertThat(slack.methodsAsync(ValidToken).usergroupsCreate(r -> r.name("foo").description("desc"))
                .get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).usergroupsDisable(r -> r.usergroup("xxx"))
                .get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).usergroupsEnable(r -> r.usergroup("xxx"))
                .get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).usergroupsList(r -> r.includeCount(true))
                .get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).usergroupsUpdate(r -> r.includeCount(true))
                .get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).usergroupsUsersList(r -> r.includeDisabled(true))
                .get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).usergroupsUsersUpdate(r -> r.usergroup("xxx"))
                .get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).usergroupsUsersUpdate(r -> r.usergroup("xxx").users(Stream.<String>of().collect(Collectors.toList())))
                .get().isOk(), is(true));
        assertThat(slack.methodsAsync(ValidToken).usergroupsUsersUpdate(r -> r.usergroup("xxx").users(Stream.of("user").collect(Collectors.toList())))
                .get().isOk(), is(true));
    }

}
