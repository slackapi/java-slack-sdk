package test_with_remote_apis.methods_admin_api;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsAddChannelsResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsAddTeamsResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsAddUsersResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsCreateResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsFetchResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsListChannelsResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsRemoveChannelsResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsRemoveTeamsResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsRemoveUsersResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsUpdateResponse;
import com.slack.api.methods.response.admin.usergroups.AdminUsergroupsUploadUsersResponse;
import com.slack.api.methods.response.usergroups.UsergroupsDisableResponse;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
public class AdminApi_usergroups_Test {

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    static String teamAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_WORKSPACE_ADMIN_USER_TOKEN);
    static String orgAdminUserToken = System.getenv(Constants.SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN);
    static String teamId = System.getenv(Constants.SLACK_SDK_TEST_GRID_TEAM_ID);
    static String idpUsergroupId = System.getenv(Constants.SLACK_SDK_TEST_GRID_IDP_USERGROUP_ID);
    static String memberUserId = System.getenv(Constants.SLACK_SDK_TEST_GRID_USER_ID_ADMIN_AUTH);

    @Test
    public void addUsers() throws Exception {
        if (orgAdminUserToken != null && memberUserId != null) {
            String name = "java-slack-sdk-" + System.currentTimeMillis();
            AdminUsergroupsCreateResponse created = slack.methods(orgAdminUserToken).adminUsergroupsCreate(r -> r
                    .name(name)
                    .handle(name));
            assertThat(created.getError(), is(nullValue()));
            String usergroupId = created.getSubteam().getId();

            AdminUsergroupsAddUsersResponse added = slack.methods(orgAdminUserToken).adminUsergroupsAddUsers(r -> r
                    .id(usergroupId)
                    .users(Collections.singletonList(memberUserId)));
            assertThat(added.getError(), is(nullValue()));
            assertThat(added.getInvalidUsers(), is(nullValue()));

            AdminUsergroupsAddUsersResponse unknown = slack.methodsAsync(orgAdminUserToken).adminUsergroupsAddUsers(r -> r
                    .id(usergroupId)
                    .users(Arrays.asList(memberUserId, "W00000000"))).get();
            assertThat(unknown.getError(), is("user_not_found"));

            UsergroupsDisableResponse disabled = slack.methods(orgAdminUserToken).usergroupsDisable(r -> r
                    .usergroup(usergroupId)
                    .teamId(teamId));
            assertThat(disabled.getError(), is(nullValue()));
        }
    }

    @Test
    public void channels() throws Exception {
        if (teamAdminUserToken != null && orgAdminUserToken != null && idpUsergroupId != null) {
            List<String> channelIds = slack.methods(teamAdminUserToken).conversationsList(r -> r
                    .excludeArchived(true)
                    .limit(100)
            ).getChannels().stream()
                    .filter(c -> c.getName().equals("general")).map(c -> c.getId())
                    .collect(Collectors.toList());

            MethodsClient orgAdminClient = slack.methods(orgAdminUserToken);
            AdminUsergroupsListChannelsResponse listChannels = orgAdminClient.adminUsergroupsListChannels(r -> r
                    .teamId(teamId).usergroupId(idpUsergroupId));
            assertThat(listChannels.getError(), is(nullValue()));

            AdminUsergroupsAddChannelsResponse addChannels = orgAdminClient.adminUsergroupsAddChannels(r -> r
                    .teamId(teamId).usergroupId(idpUsergroupId).channelIds(channelIds));
            assertThat(addChannels.getError(), is(nullValue()));

            AdminUsergroupsRemoveChannelsResponse removeChannels = orgAdminClient.adminUsergroupsRemoveChannels(r -> r
                    .usergroupId(idpUsergroupId).channelIds(channelIds));
            assertThat(removeChannels.getError(), is(nullValue()));
        }
    }

    @Test
    public void create() throws Exception {
        if (orgAdminUserToken != null) {
            String name = "java-slack-sdk-" + System.currentTimeMillis();
            AdminUsergroupsCreateResponse created = slack.methods(orgAdminUserToken).adminUsergroupsCreate(r -> r
                    .name(name)
                    .handle(name)
                    .purpose("Created by the java-slack-sdk tests")
                    .isVisible(true));
            assertThat(created.getError(), is(nullValue()));
            assertThat(created.getSubteam().getId(), is(notNullValue()));
            assertThat(created.getSubteam().getEnterpriseId(), is(notNullValue()));
            assertThat(created.getSubteam().getName(), is(name));
            assertThat(created.getSubteam().getHandle(), is(name));
            assertThat(created.getSubteam().getDescription(), is("Created by the java-slack-sdk tests"));
            assertThat(created.getSubteam().isVisible(), is(true));
            assertThat(created.getSubteam().isOrgLevel(), is(true));

            UsergroupsDisableResponse disabled = slack.methods(orgAdminUserToken).usergroupsDisable(r -> r
                    .usergroup(created.getSubteam().getId())
                    .teamId(teamId));
            assertThat(disabled.getError(), is(nullValue()));
        }
    }

    @Test
    public void fetch() throws Exception {
        if (orgAdminUserToken != null) {
            String name = "java-slack-sdk-" + System.currentTimeMillis();
            AdminUsergroupsCreateResponse created = slack.methods(orgAdminUserToken).adminUsergroupsCreate(r -> r
                    .name(name)
                    .handle(name));
            assertThat(created.getError(), is(nullValue()));
            String usergroupId = created.getSubteam().getId();

            AdminUsergroupsFetchResponse fetched = slack.methods(orgAdminUserToken).adminUsergroupsFetch(r -> r.id(usergroupId));
            assertThat(fetched.getError(), is(nullValue()));
            assertThat(fetched.getSubteam().getId(), is(usergroupId));
            assertThat(fetched.getSubteam().getName(), is(name));
            assertThat(fetched.getSubteam().getTeams(), is(notNullValue()));

            fetched = slack.methodsAsync(orgAdminUserToken).adminUsergroupsFetch(r -> r.id(usergroupId)).get();
            assertThat(fetched.getError(), is(nullValue()));
            assertThat(fetched.getSubteam().getHandle(), is(name));

            AdminUsergroupsFetchResponse missing = slack.methods(orgAdminUserToken).adminUsergroupsFetch(r -> r.id("S00000000"));
            assertThat(missing.getError(), is("invalid_usergroup"));

            UsergroupsDisableResponse disabled = slack.methods(orgAdminUserToken).usergroupsDisable(r -> r
                    .usergroup(usergroupId)
                    .teamId(teamId));
            assertThat(disabled.getError(), is(nullValue()));
        }
    }

    @Test
    public void removeTeams() throws Exception {
        if (orgAdminUserToken != null && teamId != null) {
            String name = "java-slack-sdk-" + System.currentTimeMillis();
            AdminUsergroupsCreateResponse created = slack.methods(orgAdminUserToken).adminUsergroupsCreate(r -> r
                    .name(name)
                    .handle(name));
            assertThat(created.getError(), is(nullValue()));
            String usergroupId = created.getSubteam().getId();

            AdminUsergroupsAddTeamsResponse addTeams = slack.methods(orgAdminUserToken).adminUsergroupsAddTeams(r -> r
                    .usergroupId(usergroupId)
                    .teamIds(Collections.singletonList(teamId)));
            assertThat(addTeams.getError(), is(nullValue()));

            AdminUsergroupsRemoveTeamsResponse removeTeams = slack.methods(orgAdminUserToken).adminUsergroupsRemoveTeams(r -> r
                    .usergroupId(usergroupId)
                    .teamIds(Collections.singletonList(teamId)));
            assertThat(removeTeams.getError(), is(nullValue()));

            AdminUsergroupsRemoveTeamsResponse unknown = slack.methodsAsync(orgAdminUserToken).adminUsergroupsRemoveTeams(r -> r
                    .usergroupId("S00000000")
                    .teamIds(Collections.singletonList(teamId))).get();
            assertThat(unknown.getError(), is("usergroup_not_found"));

            UsergroupsDisableResponse disabled = slack.methods(orgAdminUserToken).usergroupsDisable(r -> r
                    .usergroup(usergroupId)
                    .teamId(teamId));
            assertThat(disabled.getError(), is(nullValue()));
        }
    }

    @Test
    public void removeUsers() throws Exception {
        if (orgAdminUserToken != null && memberUserId != null) {
            String name = "java-slack-sdk-" + System.currentTimeMillis();
            AdminUsergroupsCreateResponse created = slack.methods(orgAdminUserToken).adminUsergroupsCreate(r -> r
                    .name(name)
                    .handle(name));
            assertThat(created.getError(), is(nullValue()));
            String usergroupId = created.getSubteam().getId();

            AdminUsergroupsAddUsersResponse added = slack.methods(orgAdminUserToken).adminUsergroupsAddUsers(r -> r
                    .id(usergroupId)
                    .users(Collections.singletonList(memberUserId)));
            assertThat(added.getError(), is(nullValue()));

            AdminUsergroupsRemoveUsersResponse removed = slack.methods(orgAdminUserToken).adminUsergroupsRemoveUsers(r -> r
                    .id(usergroupId)
                    .users(Collections.singletonList(memberUserId)));
            assertThat(removed.getError(), is(nullValue()));

            AdminUsergroupsRemoveUsersResponse unknown = slack.methodsAsync(orgAdminUserToken).adminUsergroupsRemoveUsers(r -> r
                    .id("S00000000")
                    .users(Collections.singletonList(memberUserId))).get();
            assertThat(unknown.getError(), is("invalid_usergroup"));

            UsergroupsDisableResponse disabled = slack.methods(orgAdminUserToken).usergroupsDisable(r -> r
                    .usergroup(usergroupId)
                    .teamId(teamId));
            assertThat(disabled.getError(), is(nullValue()));
            assertThat(disabled.getUsergroup().getUsers(), is(Collections.emptyList()));
        }
    }

    @Test
    public void teams() throws Exception {
        if (teamAdminUserToken != null && orgAdminUserToken != null && idpUsergroupId != null) {
            List<String> teamIds = slack.methods(orgAdminUserToken).adminTeamsList(r -> r.limit(1))
                    .getTeams()
                    .stream().map(t -> t.getId()).collect(Collectors.toList());
            AdminUsergroupsAddTeamsResponse addTeams = slack.methods(orgAdminUserToken)
                    .adminUsergroupsAddTeams(r -> r.teamIds(teamIds).usergroupId(idpUsergroupId));
            assertThat(addTeams.getError(), is(nullValue()));

            addTeams = slack.methodsAsync(orgAdminUserToken)
                    .adminUsergroupsAddTeams(r -> r.teamIds(teamIds).usergroupId(idpUsergroupId))
                    .get();
            assertThat(addTeams.getError(), is(nullValue()));
        }
    }

    @Test
    public void update() throws Exception {
        if (orgAdminUserToken != null) {
            String name = "java-slack-sdk-" + System.currentTimeMillis();
            AdminUsergroupsCreateResponse created = slack.methods(orgAdminUserToken).adminUsergroupsCreate(r -> r
                    .name(name)
                    .handle(name));
            assertThat(created.getError(), is(nullValue()));
            String usergroupId = created.getSubteam().getId();

            AdminUsergroupsUpdateResponse updated = slack.methods(orgAdminUserToken).adminUsergroupsUpdate(r -> r
                    .id(usergroupId)
                    .name(name + "-updated")
                    .handle(name + "-updated")
                    .description("Updated by the java-slack-sdk tests")
                    .isVisible(true));
            assertThat(updated.getError(), is(nullValue()));
            assertThat(updated.getSubteam().getId(), is(usergroupId));
            assertThat(updated.getSubteam().getName(), is(name + "-updated"));
            assertThat(updated.getSubteam().getHandle(), is(name + "-updated"));
            assertThat(updated.getSubteam().getDescription(), is("Updated by the java-slack-sdk tests"));
            assertThat(updated.getSubteam().isVisible(), is(true));

            updated = slack.methodsAsync(orgAdminUserToken).adminUsergroupsUpdate(r -> r
                    .id(usergroupId)
                    .description("Updated again by the java-slack-sdk tests")).get();
            assertThat(updated.getError(), is(nullValue()));
            assertThat(updated.getSubteam().getName(), is(name + "-updated"));
            assertThat(updated.getSubteam().getDescription(), is("Updated again by the java-slack-sdk tests"));

            UsergroupsDisableResponse disabled = slack.methods(orgAdminUserToken).usergroupsDisable(r -> r
                    .usergroup(usergroupId)
                    .teamId(teamId));
            assertThat(disabled.getError(), is(nullValue()));
        }
    }

    @Test
    public void uploadUsers() throws Exception {
        if (orgAdminUserToken != null && memberUserId != null) {
            String name = "java-slack-sdk-" + System.currentTimeMillis();
            AdminUsergroupsCreateResponse created = slack.methods(orgAdminUserToken).adminUsergroupsCreate(r -> r
                    .name(name)
                    .handle(name));
            assertThat(created.getError(), is(nullValue()));
            String usergroupId = created.getSubteam().getId();

            AdminUsergroupsUploadUsersResponse uploaded = slack.methods(orgAdminUserToken).adminUsergroupsUploadUsers(r -> r
                    .id(usergroupId)
                    .fileData((memberUserId + ",\n").getBytes(StandardCharsets.UTF_8)));
            assertThat(uploaded.getError(), is(nullValue()));
            assertThat(uploaded.getSuccessfulUserCount(), is(1));
            assertThat(uploaded.getInvalidUsers(), is(Collections.emptyList()));

            AdminUsergroupsUploadUsersResponse unknown = slack.methodsAsync(orgAdminUserToken).adminUsergroupsUploadUsers(r -> r
                    .id("S00000000")
                    .fileData((memberUserId + ",\n").getBytes(StandardCharsets.UTF_8))).get();
            assertThat(unknown.getError(), is("invalid_usergroup"));

            UsergroupsDisableResponse disabled = slack.methods(orgAdminUserToken).usergroupsDisable(r -> r
                    .usergroup(usergroupId)
                    .teamId(teamId));
            assertThat(disabled.getError(), is(nullValue()));
            assertThat(disabled.getUsergroup().getUsers(), is(Collections.singletonList(memberUserId)));
        }
    }
}
