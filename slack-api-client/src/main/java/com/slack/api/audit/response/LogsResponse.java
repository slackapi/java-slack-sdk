package com.slack.api.audit.response;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.slack.api.audit.AuditApiResponse;
import com.slack.api.model.ResponseMetadata;
import com.slack.api.util.json.GsonAuditLogsDetailsScopesFactory;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;
import java.util.Map;

@Data
@EqualsAndHashCode(callSuper = false)
public class LogsResponse implements AuditApiResponse {
    private transient String rawBody;

    @Deprecated // when an error is returned, it will be an exception instead
    private boolean ok = true;
    @Deprecated // when an error is returned, it will be an exception instead
    private String warning;
    @Deprecated // when an error is returned, it will be an exception instead
    private String error;
    @Deprecated // when an error is returned, it will be an exception instead
    private String needed;
    @Deprecated // when an error is returned, it will be an exception instead
    private String provided;

    private ResponseMetadata responseMetadata;

    private List<Entry> entries;

    @Data
    public static class Entry {
        private String id;
        private Integer dateCreate;
        private String action;
        private Actor actor;
        private Entity entity;
        private Context context;
        private Details details;
    }

    @Data
    public static class Actor {
        private String type;
        private User user;
    }

    @Data
    public static class User {
        private String id;
        private String name;
        private String email;
        private String team;
        private String accountType;
    }

    @Data
    public static class Entity {
        private String type;
        private App app;
        private User user;
        private Usergroup usergroup;
        private Workspace workspace;
        private Enterprise enterprise;
        private File file;
        private Channel channel;
        private Message message;
        private Huddle huddle;
        private Role role;
        private AccountTypeRole accountTypeRole;
        private Workflow workflow;
        private InformationBarrier barrier;
        private WorkflowV2 workflowV2;
        private SlackList list;
        // Polymorphic per provider/app context (e.g. provider.app.scopes is sometimes a
        // String, sometimes an array; provider.id overflows int). Needs its own PR with
        // captured JSON before typing. See deferred conversion notes.
        private Object externalAuthOauth2Token;
        private Function function;
        private Canvas canvas;
    }

    @Data
    public static class Function {
        private String id;
        private String appId;
        private String callbackId;
    }

    @Data
    public static class App {
        private String id;
        private String name;
        @SerializedName("is_distributed")
        private Boolean distributed;
        @SerializedName("is_directory_approved")
        private Boolean directoryApproved;
        @SerializedName("is_workflow_app")
        private Boolean workflowApp;
        private List<String> scopes;
        private List<String> scopesBot;
        private List<String> botScopes;
        private String creator; // user ID
        private String team; // team ID
    }

    @Data
    public static class Usergroup {
        private String id;
        private String name;
    }

    @Data
    public static class Workspace {
        private String id;
        private String name;
        private String domain;
    }

    @Data
    public static class Enterprise {
        private String id;
        private String name;
        private String domain;
    }

    @Data
    public static class File {
        private String id;
        private String name;
        private String filetype;
        private String title;
    }

    @Data
    public static class Canvas {
        private String id;
        private String title;
        private String filetype;
    }

    @Data
    public static class Channel {
        private String id;
        private String name;
        private String privacy;
        @SerializedName("is_shared")
        private Boolean shared;
        @SerializedName("is_org_shared")
        private Boolean orgShared;
        private List<String> teamsSharedWith;
        private String originalConnectedChannelId;
        @SerializedName("is_salesforce_channel")
        private Boolean salesforceChannel;
    }

    @Data
    public static class Message { // action: message_flagged
        private String channel;
        private String team;
        private String timestamp;
    }

    @Data
    public static class Workflow {
        private String id;
        private String name;
    }

    @Data
    public static class Context {
        private String sessionId;
        private Location location;
        private String ua;
        private String ipAddress;
        private App app;
        private String actingAgent;
        private AgentMessage agentMessage;
    }

    @Data
    public static class AgentMessage {
        private String team;
        private String channelId;
        private String messageTs;
        private String threadTs;
    }

    @Data
    public static class Huddle {
        private String id;
        private Integer dateStart;
        private Integer dateEnd;
        private List<String> participants;
    }

    @Data
    public static class Role {
        private String id;
        private String name;
        private String type;
    }

    @Data
    public static class AccountTypeRole {
        private String id;
        private String name;
    }

    @Data
    public static class Location {
        private String type;
        private String id;
        private String name;
        private String domain;
    }

    @Data
    public static class InformationBarrier {
        private String id;
        private String primaryUsergroup;
        private List<String> barrieredFromUsergroups;
        private List<String> restrictedSubjects;
    }

    /**
     * The data structure for new_value, previous_value is greatly flexible.
     * This class supports multiple patterns for those.
     */
    @Data
    public static class DetailsChangedValue {
        // e.g., RETAIN_ONLY_MSGS
        private String stringValue;
        // e.g., ["C111", "C222"]
        private List<String> stringValues;
        // e.g., {"type": ["TOPLEVEL_ADMINS_AND_OWNERS_AND_SELECTED"]}
        private Map<String, List<String>> namedStringValues;
    }

    @Data
    public static class WorkflowV2 {
        private String id;
        private String appId;
        private Integer dateUpdated;
        private String callbackId;
        private String name;
        private String updatedBy;
        private List<WorkflowV2StepConfiguration> stepConfiguration;
    }

    @Data
    public static class WorkflowV2StepConfiguration {
        private String name; // "Collect info in a form"
        private String stepFunctionType; // "Custom", "Builtin"
        private String stepFunctionAppId; // "A05QFAJ8LBA"
        private java.util.List<Object> externalAuthConfiguration;
    }

    @Data
    public static class SlackList {
        private String id;
    }

    @Data
    public static class Details {
        private String type;
        private String appOwnerId; // app_collaborator_added etc.
        private List<String> scopes; // app_scopes_expanded
        @JsonAdapter(GsonAuditLogsDetailsScopesFactory.class)
        private List<String> botScopes;
        private List<String> newScopes;
        private List<String> previousScopes;
        private Inviter inviter;
        private DetailsChangedValue newValue; // pref.who_can_manage_shared_channels etc
        private DetailsChangedValue previousValue; // pref.who_can_manage_shared_channels etc
        private Kicker kicker;
        private String installerUserId;
        private String approverId;
        private String approvalType;
        private Boolean appPreviouslyApproved;
        private List<String> oldScopes;
        private String name;
        private String botId;
        private List<String> channels;
        private Object permissions;
        private String sharedTo; // channel_workspaces_updated
        private Object reason;
        @SerializedName("is_internal_integration")
        private Boolean internalIntegration; // app_collaborator_added etc.
        private String clearedResolution; // app_removed_from_whitelist
        @SerializedName("is_workflow")
        private Boolean workflow; // user_channel_join
        private Boolean mobileOnly; // user_session_reset_by_admin
        private Boolean webOnly; // user_session_reset_by_admin
        private Boolean nonSsoOnly; // user_session_reset_by_admin
        private Integer expiresOn; // guest_expiration_set
        private String newVersionId; // workflow_published
        private String trigger; // workflow_published
        private Boolean granularBotToken; // app_scopes_expanded
        private String originTeam; // external_shared_channel_invite_approved
        private String targetTeam; // external_shared_channel_invite_approved
        private String resolution; // app_approved
        private Boolean appPreviouslyResolved; // app_approved
        private String adminAppId; // app_approved
        private String exportType; // manual_export_completed
        private String exportStartTs; // manual_export_completed
        private String exportEndTs; // manual_export_completed
        private String barrierId; // information barrier
        private String primaryUsergroupId; // information barrier
        private List<String> barrieredFromUsergroupIds; // information barrier
        private List<String> restrictedSubjects; // information barrier
        private Integer duration; // user_session_settings_changed
        private Boolean desktopAppBrowserQuit; // user_session_settings_changed
        private String inviteId; // connect_dm_invite_generated
        private String externalOrganizationId; // connect_dm_invite_accepted
        private String externalOrganizationName; // connect_dm_invite_accepted
        private String externalUserId; // connect_dm_invite_accepted
        private String externalUserEmail; // connect_dm_invite_accepted
        private String channelId; // connect_dm_invite_accepted
        private String addedTeamId; // approved_orgs_added
        @SerializedName("is_token_rotation_enabled_app")
        private Boolean tokenRotationEnabledApp; // app_scopes_expanded
        private MessageRetentionPolicy oldRetentionPolicy; // channel_retention_changed
        private MessageRetentionPolicy newRetentionPolicy; // channel_retention_changed
        private ConversationPref whoCanPost; // channel_posting_permissions_updated
        private ConversationPref canThread; // channel_posting_permissions_updated
        @SerializedName("is_external_limited")
        private Boolean externalLimited; // external_shared_channel_invite_accepted
        private Long exportingTeamId; // team.unsupportedVersions.start.success
        private Integer sessionSearchStart; // team.unsupportedVersions.start.success
        private Integer deprecationSearchEnd; // team.unsupportedVersions.start.success
        private Boolean isError; // team.unsupportedVersions.job.end
        private String appId; // cli_app_deploy
        private FeatureEnablement enableAtHere; // channel_posting_permissions_updated
        private FeatureEnablement enableAtChannel; // channel_posting_permissions_updated
        private FeatureEnablement canHuddle; // channel_posting_permissions_updated
        private String urlPrivate; // file_shared
        private SharedWith sharedWith; // file_shared
        private String initiatedBy; // "admin.conversations.bulkDelete" for public_channel_deleted etc.
        private String sourceTeam; // channel_moved (by an admin.conversations.bulkMove API call)
        private String destinationTeam; // channel_moved (by an admin.conversations.bulkMove API call)

        // Note that the actual data for this property can be either an array of string
        // or a single string representing an encoded JSON array.
        // GsonAuditLogsDetailsUSerIDsFactory deals with the patterns under the hood
        private UserIDs succeededUsers; // user IDs for bulk_session_reset_by_admin

        // Note that the actual data for this property can be either an array of string
        // or a single string representing an encoded JSON array.
        // GsonAuditLogsDetailsUSerIDsFactory deals with the patterns under the hood
        private UserIDs failedUsers; // user IDs for bulk_session_reset_by_admin

        private String enterprise; // usergroup_updated
        private String team; // usergroup_updated
        private String subteam; // usergroup_updated
        private DetailsAction action;
        private Integer idpGroupMemberCount; // usergroup_updated
        private Integer workspaceMemberCount; // usergroup_updated
        private Integer addedUserCount; // usergroup_updated
        private Integer addedUserErrorCount; // usergroup_updated
        private Integer reactivatedUserCount; // usergroup_updated
        private Integer removedUserCount; // usergroup_updated
        private Integer removedUserErrorCount; // usergroup_updated
        private Integer totalRemovalCount; // usergroup_updated
        private String isFlagged; // usergroup_updated
        private String targetUser; // role_assigned
        private String targetEntity; // role_assigned
        private String idpConfigId; // user_login
        private String configType; // user_login
        private String idpEntityId; // user_login
        private String idpEntityIdHash; // user_login
        private String label; // user_login
        private Profile previousProfile; // user_profile_updated
        private Profile newProfile; // user_profile_updated
        private String targetUserId; // app_collaborator_added
        private SpaceFileId spaceFileId; // channel_posting_permissions_updated
        private String targetEntityId; // permissions_assigned
        private List<String> changedPermissions; // permissions_assigned
        private String datastoreName; // app_datastore_created
        private List<Attribute> attributes; // app_datastore_created
        private String channel; // canvas_access_added
        private String entityType; // canvas_access_added, list_access_added
        private String actor; // canvas_access_added, list_access_added
        private String accessLevel; // canvas_access_added, list_access_added
        private List<String> functions; // app_manifest_created
        private List<String> workflows; // app_manifest_created
        private List<String> datastores; // app_manifest_created
        private Boolean permissionsUpdated; // app_manifest_updated
        private AAARule matchedRule; // app_allowlist_rule_matched
        private AAARequest request; // app_allowlist_rule_matched
        private List<AAARule> rulesChecked; // app_allowlist_rule_matched
        private AAARuleCondition condition; // app_allowlist_rule_created etc.
        private String disconnectingTeam; // external_shared_channel_disconnected
        private Boolean isChannelCanvas; // canvas_opened
        private String linkedChannelId; // canvas_opened
        private String columnId; // list_cell_updated
        private String rowId; // list_cell_updated
        private Integer cellDateUpdated; // list_cell_updated
        private String viewId; // list_view_updated
        private String user; // list_access_added
        private String fileId;
        private String triggerId; // workflow_trigger_permission_set, workflow_trigger_permission_added
        private Object triggerConfig;
        private String permissionType;
        private java.util.List<String> channelIds;
        private java.util.List<String> userIds;
        @SerializedName("is_slack_provided_template")
        private Boolean slackProvidedTemplate;
        private String templateTitle;
        private String clonedFileId;
        private String threadTs;
        private String status;
        private String entityTeam;
        @SerializedName("is_external_user")
        private Boolean externalUser;
        private String salesforceOrgId;
        private String salesforceEdition;
        private Object salesforceOrgConfig;
        private String salesforceTenantGuid;
        private Object affectedUsers;
        private String providerKey;
        private String policyName;
        private String authenticationMode;
        private String authenticationMethod;
        private String secondaryAuthenticationMethod;
        private String actionTimestamp;
        private String clientJa3Fingerprint;
        private String previousIpAddress;
        private String previousUa;
        private Object userAgentChangeDetails;
        private String location;
        private Object entityIds;
        private String prefName;
        private String email;
        private Object md;
        private String md5Hash;
        @SerializedName("is_ext_shared")
        private Boolean extShared;
        private List<String> teamsSharedWith;
        private String folderBookmarkId;
        @SerializedName("is_allowed")
        private Boolean allowed;
        private List<String> variableNames;
        private List<String> functionsAdded;
        private List<String> workflowsAdded;
        private List<String> datastoresAdded;
        private ConversationPref whoCanDmAnyone;
        private String tool;
        private String toolName;
        private Object arguments;
        private String serviceType;
        private String serverName;
        private String serverUrl;
        private Boolean success;
        private List<String> argumentKeys;
        private Boolean readOnly;
        private String mcpClientInferredBehavior;
        private Boolean destructive;
        private String source;
        private String decision;
        private String permissionKey;
        private List<String> addedToAllow;
        private List<String> connectorsEnabled;
        private List<String> connectorsDisabled;
        private String uri;
        private String executorId;
        private String skillId;
        private List<String> mcpServerAllowlistDomains;
        private String ruleId; // app_allowlist_rule_created
        @SerializedName("is_enabled")
        private Boolean enabled; // app_allowlist_rule_created
        private String title; // list_title_updated etc.
        private List<String> changedFields; // app_allowlist_rule_activated
        private Boolean isSkill; // canvas_converted_to_skill etc.
        private String organizationId; // canvas_linksharing_enabled
        private List<String> usergroupIds; // slack_ai_skill_auto_enabled etc.
        private Boolean categoryChanged; // slack_ai_skill_metadata_updated
        private Boolean descriptionChanged; // slack_ai_skill_metadata_updated
        private Boolean examplePromptChanged; // slack_ai_skill_metadata_updated
        private Boolean mcpServersChanged; // slack_ai_skill_metadata_updated
        private Boolean excludeFromSlackAi; // channel_exclude_from_slack_ai_updated
        private InstallerEmailVerification installerEmailVerification; // app_scopes_expanded
        private List<String> newBotScopes; // app_approved
        private List<String> oldBotScopes; // app_approved
        private String previousPermissionType; // app_mcp_server_acl_changed
        private String serverId; // app_mcp_server_acl_changed
        private String managerAppId; // child_app_manifest_created etc.
        private String recordId;
        private Boolean credentialsReturned; // child_app_manifest_created
        private Integer since; // slackbot_feedback_listed etc.
        private Integer until; // slackbot_feedback_listed etc.
        private Integer itemCount; // slackbot_feedback_listed
        private Integer spanCount; // slackbot_traces_listed
        private Boolean isFirstPage; // slackbot_feedback_listed etc.
        private List<String> botScopesAdded; // app_manifest_updated
        private List<String> userScopesAdded; // app_manifest_updated
        private String childAppId;
        private String previousManagerAppId;
        private String denialReason; // child_app_auto_install_denied
        private String installMethod; // child_app_auto_installed
        private Boolean isReinstall; // child_app_auto_installed
        private String tokenType; // child_app_auto_installed
        private List<String> orgIds; // workflow_trigger_permission_added etc.
        private List<String> teamIds; // workflow_trigger_permission_added etc.
    }

    @Data
    public static class InstallerEmailVerification {
        private String method;
        private String email;
    }

    @Data
    public static class Inviter {
        private String type;

        private User user;

        private String id;
        private String name;
        private String email;
        private String team;
    }

    @Data
    public static class Kicker {
        private String type;

        private User user;

        private String id;
        private String name;
        private String email;
        private String team;
    }

    @Data
    public static class Permission {
        private Resource resource;
        private List<String> scopes;
    }

    @Data
    public static class Resource {
        private String type;
        private Grant grant;
    }

    @Data
    public static class Grant {
        private String type;
        private String resourceId;
        private WildCard wildcard;
    }

    @Data
    public static class WildCard {
        private String type;
    }

    @Data
    public static class MessageRetentionPolicy {
        private String type;
        private Integer durationDays;
    }

    @Data
    public static class ConversationPref {
        private List<String> type;
        private List<String> user;
    }

    @Data
    public static class FeatureEnablement {
        private Boolean enabled;
    }

    @Data
    public static class SharedWith {
        private String channelId;
        private String accessLevel;
    }

    @Data
    public static class UserIDs {
        private List<String> users;
    }

    @Data
    public static class Profile {
        private String realName;
        private String firstName;
        private String lastName;
        private String displayName;
        private String imageOriginal;
        @SerializedName("image_24")
        private String image24;
        @SerializedName("image_32")
        private String image32;
        @SerializedName("image_48")
        private String image48;
        @SerializedName("image_72")
        private String image72;
        @SerializedName("image_192")
        private String image192;
        @SerializedName("image_512")
        private String image512;
        @SerializedName("image_1024")
        private String image1024;
    }

    @Data
    public static class SpaceFileId {
        private String payload;
    }

    @Data
    public static class Attribute {
        private String name;
        private String type;
        private AttributeItems items;
    }
    @Data
    public static class AttributeItems {
        private String type;
    }

    @Data
    public static class AAARule {
        private String id;
        private String teamId;
        private String title;
        private AAARuleAction action;
        private AAARuleCondition condition;
    }
    @Data
    public static class AAARuleAction {
        private AAARuleActionResolution resolution;
        private List<AAARuleActionNotify> notify;
    }
    @Data
    public static class AAARuleActionResolution {
        private String value;
    }
    @Data
    public static class AAARuleActionNotify {
        private String entityType;
        private List<String> values;
    }

    /**
     * The data structure for details.action is polymorphic. For some actions it is a
     * plain string (e.g. usergroup_updated returns "update"); for others it is a
     * structured object (e.g. app_allowlist_rule_created returns a resolution/notify
     * object). This class supports both patterns; GsonAuditLogsDetailsActionFactory
     * populates the relevant field under the hood.
     */
    @Data
    public static class DetailsAction {
        // e.g., "update" (usergroup_updated)
        private String stringValue;
        // object form (e.g., app_allowlist_rule_created)
        private AAARuleActionResolution resolution;
        private List<AAARuleActionNotify> notify;
    }
    @Data
    public static class AAARuleCondition {
        private String datatype;
        private String operator;
        private List<AAARuleConditionValue> values;
        private String entityType;
    }
    @Data
    public static class AAARuleConditionValue {
        private String field;
        private List<String> values;
        private String datatype;
        private String operator;
    }
    @Data
    public static class AAARequest {
        private String id;
        private String teamId;
    }
}
