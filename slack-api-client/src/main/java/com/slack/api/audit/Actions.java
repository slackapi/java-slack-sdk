package com.slack.api.audit;

public class Actions {
    private Actions() {
    }

    public static class WorkspaceOrOrg {
        private WorkspaceOrOrg() {
        }

        public static final String workspace_created = "workspace_created";
        public static final String workspace_deleted = "workspace_deleted";
        public static final String organization_created = "organization_created";
        public static final String organization_deleted = "organization_deleted";
        public static final String organization_renamed = "organization_renamed";
        public static final String organization_domain_changed = "organization_domain_changed";
        public static final String organization_accepted_migration = "organization_accepted_migration";
        public static final String organization_declined_migration = "organization_declined_migration";
        public static final String emoji_added = "emoji_added";
        public static final String emoji_removed = "emoji_removed";
        public static final String emoji_aliased = "emoji_aliased";
        public static final String emoji_renamed = "emoji_renamed";
        public static final String billing_address_added = "billing_address_added";
        public static final String migration_scheduled = "migration_scheduled";
        public static final String workspace_accepted_migration = "workspace_accepted_migration";
        public static final String workspace_declined_migration = "workspace_declined_migration";
        public static final String migration_completed = "migration_completed";
        public static final String migration_dms_mpdms_completed = "migration_dms_mpdms_completed";
        public static final String corporate_exports_approved = "corporate_exports_approved";
        public static final String corporate_exports_enabled = "corporate_exports_enabled";
        public static final String manual_export_started = "manual_export_started";
        public static final String manual_export_completed = "manual_export_completed";
        public static final String manual_user_export_started = "manual_user_export_started";
        public static final String manual_user_export_completed = "manual_user_export_completed";
        public static final String scheduled_export_started = "scheduled_export_started";
        public static final String scheduled_export_completed = "scheduled_export_completed";
        public static final String channels_export_started = "channels_export_started";
        public static final String channels_export_completed = "channels_export_completed";
        public static final String ekm_enrolled = "ekm_enrolled";
        public static final String ekm_unenrolled = "ekm_unenrolled";
        public static final String ekm_key_added = "ekm_key_added";
        public static final String ekm_key_removed = "ekm_key_removed";
        public static final String ekm_clear_cache_set = "ekm_clear_cache_set";
        public static final String ekm_logging_config_set = "ekm_logging_config_set";
        public static final String ekm_slackbot_enroll_notification_sent = "ekm_slackbot_enroll_notification_sent";
        public static final String ekm_slackbot_unenroll_notification_sent = "ekm_slackbot_unenroll_notification_sent";
        public static final String ekm_slackbot_rekey_notification_sent = "ekm_slackbot_rekey_notification_sent";
        public static final String ekm_slackbot_logging_notification_sent = "ekm_slackbot_logging_notification_sent";
        public static final String external_shared_channel_connected = "external_shared_channel_connected";
        public static final String external_shared_channel_disconnected = "external_shared_channel_disconnected";
        public static final String pref_sso_setting_changed = "pref.sso_setting_changed";
        public static final String pref_two_factor_auth_changed = "pref.two_factor_auth_changed";
        public static final String pref_public_channel_retention_changed = "pref.public_channel_retention_changed";
        public static final String pref_private_channel_retention_changed = "pref.private_channel_retention_changed";
        public static final String pref_dm_retention_changed = "pref.dm_retention_changed";
        public static final String pref_file_retention_changed = "pref.file_retention_changed";
        public static final String pref_retention_override_changed = "pref.retention_override_changed";
        public static final String pref_block_download_and_copy_on_untrusted_mobile = "pref.block_download_and_copy_on_untrusted_mobile";
        public static final String pref_block_file_download_for_unapproved_ip = "pref.block_file_download_for_unapproved_ip";
        public static final String pref_mobile_secondary_auth_timeout_changed = "pref.mobile_secondary_auth_timeout_changed";
        public static final String pref_dlp_access_changed = "pref.dlp_access_changed";
        public static final String pref_ent_browser_control = "pref.ent_browser_control";
        public static final String pref_ent_required_browser_name = "pref.ent_required_browser_name";
        public static final String pref_ent_required_browser = "pref.ent_required_browser";
        public static final String pref_allow_calls = "pref.allow_calls";
        public static final String pref_custom_tos = "pref.custom_tos";
        public static final String pref_who_can_manage_guests = "pref.who_can_manage_guests";
        public static final String pref_allow_message_deletion = "pref.allow_message_deletion";
        public static final String pref_msg_edit_window_mins = "pref.msg_edit_window_mins";
        public static final String pref_disallow_public_file_urls = "pref.disallow_public_file_urls";
        public static final String pref_who_can_create_public_channels = "pref.who_can_create_public_channels";
        public static final String pref_who_can_archive_channels = "pref.who_can_archive_channels";
        public static final String pref_who_can_create_private_channels = "pref.who_can_create_private_channels";
        public static final String pref_who_can_remove_from_public_channels = "pref.who_can_remove_from_public_channels";
        public static final String pref_who_can_remove_from_private_channels = "pref.who_can_remove_from_private_channels";
        public static final String pref_who_can_manage_channel_posting_prefs = "pref.who_can_manage_channel_posting_prefs";
        public static final String pref_app_whitelist_enabled = "pref.app_whitelist_enabled";
        public static final String pref_app_dir_only = "pref.app_dir_only";
        public static final String pref_sign_in_with_slack_disabled = "pref.sign_in_with_slack_disabled";
        public static final String pref_commands_only_regular = "pref.commands_only_regular";
        public static final String pref_hide_referers = "pref.hide_referers";
        public static final String pref_can_receive_shared_channels_invites = "pref.can_receive_shared_channels_invites";
        public static final String pref_who_can_manage_ext_shared_channels = "pref.who_can_manage_ext_shared_channels";
        public static final String pref_who_can_manage_shared_channels = "pref.who_can_manage_shared_channels";
        public static final String pref_enterprise_default_channels = "pref.enterprise_default_channels";
        public static final String pref_who_can_create_delete_user_groups = "pref.who_can_create_delete_user_groups";
        public static final String pref_who_can_edit_user_groups = "pref.who_can_edit_user_groups";
        public static final String pref_who_can_dm_anyone = "pref.who_can_dm_anyone";
        public static final String pref_stats_only_admins = "pref.stats_only_admins";
        public static final String pref_emoji_only_admins = "pref.emoji_only_admins";
        public static final String pref_slackbot_responses_disabled = "pref.slackbot_responses_disabled";
        public static final String pref_slackbot_responses_only_admins = "pref.slackbot_responses_only_admins";
        public static final String pref_dnd_enabled = "pref.dnd_enabled";
        public static final String pref_dnd_start_hour = "pref.dnd_start_hour";
        public static final String pref_dnd_end_hour = "pref.dnd_end_hour";
        public static final String pref_username_policy = "pref.username_policy";
        public static final String pref_enterprise_team_creation_request = "pref.enterprise_team_creation_request";
        public static final String pref_loading_only_admins = "pref.loading_only_admins";
        public static final String pref_display_real_names = "pref.display_real_names";
        public static final String pref_enterprise_mobile_device_check = "pref.enterprise_mobile_device_check";
        public static final String pref_required_minimum_mobile_version_changed = "pref.required_minimum_mobile_version_changed";
        public static final String pref_admin_retention_override_changed = "pref.admin_retention_override_changed";
        public static final String pref_notification_redaction_type = "pref.notification_redaction_type";
        public static final String pref_session_duration_changed = "pref.session_duration_changed";
        public static final String pref_session_duration_type_changed = "pref.session_duration_type_changed";
        public static final String pref_slack_connect_allowed_workspaces = "pref.slack_connect_allowed_workspaces";
        public static final String pref_slack_connect_dm_only_verified_orgs = "pref.slack_connect_dm_only_verified_orgs";
        public static final String pref_content_review_enabled = "pref.content_review_enabled";
        public static final String pref_flagged_content_review_channel = "pref.flagged_content_review_channel";
        public static final String pref_slack_connect_approval_type = "pref.slack_connect_approval_type";
        public static final String pref_hermes_has_accepted_tos = "pref.hermes_has_accepted_tos";
        public static final String pref_allow_sponsored_slack_connections = "pref.allow_sponsored_slack_connections";
        public static final String pref_hermes_triggers_trippable_by_slack_connected_teams = "pref.hermes_triggers_trippable_by_slack_connected_teams";
        public static final String pref_dm_retention_redaction_duration = "pref.dm_retention_redaction_duration";
        public static final String pref_private_retention_redaction_duration = "pref.private_retention_redaction_duration";
        public static final String pref_public_retention_redaction_duration = "pref.public_retention_redaction_duration";
        public static final String pref_allow_huddles = "pref.allow_huddles";
        public static final String pref_workspace_access_changed = "pref.workspace_access_changed";
        public static final String pref_uneditable_user_profile_fields = "pref.uneditable_user_profile_fields";
        public static final String pref_ext_audit_log_retention_type_changed = "pref.ext_audit_log_retention_type_changed";
        public static final String pref_ext_audit_log_retention_duration_changed = "pref.ext_audit_log_retention_duration_changed";
        public static final String pref_required_minimum_desktop_version_changed = "pref.required_minimum_desktop_version_changed";
        public static final String pref_canvas_changed = "pref.canvas_changed";
        public static final String pref_platform_beta_enabled = "pref.platform_beta_enabled";
        public static final String pref_who_can_use_platform_beta = "pref.who_can_use_platform_beta";
        public static final String pref_platform_beta_interactions_with_external_triggers_and_workflows_enabled = "pref.platform_beta_interactions_with_external_triggers_and_workflows_enabled";
        public static final String pref_platform_beta_external_triggers_enabled = "pref.platform_beta_external_triggers_enabled";
        public static final String pref_two_factor_prevent_sms_changed = "pref.two_factor_prevent_sms_changed";
        public static final String pref_canvas_retention_changed = "pref.canvas_retention_changed";
        public static final String pref_atlas_profiles_access_changed = "pref.atlas_profiles_access_changed";
        public static final String pref_atlas_org_charts_access_changed = "pref.atlas_org_charts_access_changed";
        public static final String pref_mobile_session_duration_changed = "pref.mobile_session_duration_changed";
        public static final String pref_allow_native_gif_picker = "pref.allow_native_gif_picker";
        public static final String pref_invites_only_admins_changed = "pref.invites_only_admins_changed";
        public static final String pref_invite_requests_approval_channel_changed = "pref.invite_requests_approval_channel_changed";
        public static final String pref_members_only = "pref.members_only";
        public static final String pref_member_analytics_disabled = "pref.member_analytics_disabled";
        public static final String pref_private_channel_analytics_disabled = "pref.private_channel_analytics_disabled";
        public static final String pref_allow_canvas_version_history_changed = "pref.allow_canvas_version_history_changed";
        public static final String pref_flag_content_custom_link = "pref.flag_content_custom_link";
        public static final String pref_flag_content_users_to_notify = "pref.flag_content_users_to_notify";
        public static final String pref_flag_content_review_note_required = "pref.flag_content_review_note_required";
        public static final String pref_invited_user_preset = "pref.invited_user_preset";
        public static final String pref_max_guest_duration = "pref.max_guest_duration";
        public static final String pref_sso_sync_with_provider = "pref.sso_sync_with_provider";
        public static final String pref_flag_message_flagger_outcome_notif = "pref.flag_message_flagger_outcome_notif";
        public static final String pref_flag_message_author_outcome_notif = "pref.flag_message_author_outcome_notif";
        public static final String pref_allow_lists = "pref.allow_lists";
        public static final String pref_anomaly_event_response_changed = "pref.anomaly_event_response_changed";
        public static final String pref_ml_opt_out = "pref.ml_opt_out";
        public static final String pref_agentforce_workspaces_settings_changed = "pref.agentforce_workspaces_settings_changed";
        public static final String pref_enterprise_search_connectors = "pref.enterprise_search_connectors";
        public static final String pref_enterprise_search_enabled = "pref.enterprise_search_enabled";
        public static final String pref_allow_huddles_transcriptions_changed = "pref.allow_huddles_transcriptions_changed";
        public static final String pref_slack_ai_allowed_workspaces_changed = "pref.slack_ai_allowed_workspaces_changed";
        public static final String pref_slack_ai_allow_recap_changed = "pref.slack_ai_allow_recap_changed";
        public static final String pref_slack_ai_allow_detailed_feedback_changed = "pref.slack_ai_allow_detailed_feedback_changed";
        public static final String pref_slack_ai_allow_feedback_changed = "pref.slack_ai_allow_feedback_changed";
        public static final String pref_slack_ai_allow_file_summaries_changed = "pref.slack_ai_allow_file_summaries_changed";
        public static final String pref_slack_ai_allowed_search_files_changed = "pref.slack_ai_allowed_search_files_changed";
        public static final String pref_slack_ai_allow_huddle_notes_changed = "pref.slack_ai_allow_huddle_notes_changed";
        public static final String pref_allow_slack_ai_changed = "pref.allow_slack_ai_changed";
        public static final String pref_slack_ai_allow_workflow_builder_changed = "pref.slack_ai_allow_workflow_builder_changed";
        public static final String pref_enterprise_search_connectors_changed = "pref.enterprise_search_connectors_changed";
        public static final String pref_enterprise_search_enabled_changed = "pref.enterprise_search_enabled_changed";
        public static final String pref_slack_ai_allow_translations_changed = "pref.slack_ai_allow_translations_changed";
        public static final String pref_slack_ai_allow_automatic_image_alt_text_changed = "pref.slack_ai_allow_automatic_image_alt_text_changed";
        public static final String pref_private_record_channel_retention_duration_changed = "pref.private_record_channel_retention_duration_changed";
        public static final String pref_private_record_channel_retention_changed = "pref.private_record_channel_retention_changed";
        public static final String pref_private_record_channel_redaction_duration_changed = "pref.private_record_channel_redaction_duration_changed";
        public static final String pref_public_record_channel_retention_duration_changed = "pref.public_record_channel_retention_duration_changed";
        public static final String pref_public_record_channel_retention_changed = "pref.public_record_channel_retention_changed";
        public static final String pref_public_record_channel_redaction_duration_changed = "pref.public_record_channel_redaction_duration_changed";
        public static final String pref_enterprise_search_connectors_config_changed = "pref.enterprise_search_connectors_config_changed";
        public static final String manual_export_downloaded = "manual_export_downloaded";
        public static final String manual_export_deleted = "manual_export_deleted";
        public static final String scheduled_export_downloaded = "scheduled_export_downloaded";
        public static final String scheduled_export_deleted = "scheduled_export_deleted";
        public static final String channels_export_downloaded = "channels_export_downloaded";
        public static final String channels_export_deleted = "channels_export_deleted";
        public static final String manual_user_export_downloaded = "manual_user_export_downloaded";
        public static final String manual_user_export_deleted = "manual_user_export_deleted";
        public static final String approved_orgs_added = "approved_orgs_added";
        public static final String approved_orgs_removed = "approved_orgs_removed";
        public static final String org_verified = "org_verified";
        public static final String org_unverified = "org_unverified";
        public static final String org_public_url_updated = "org_public_url_updated";
        public static final String organization_verified = "organization_verified";
        public static final String organization_unverified = "organization_unverified";
        public static final String organization_public_url_updated = "organization_public_url_updated";
        public static final String idp_configuration_added = "idp_configuration_added";
        public static final String idp_configuration_deleted = "idp_configuration_deleted";
        public static final String idp_prod_configuration_updated = "idp_prod_configuration_updated";
        public static final String idp_test_configuration_updated = "idp_test_configuration_updated";
        public static final String team_unsupportedVersions_start_success = "team.unsupportedVersions.start.success";
        public static final String team_unsupportedVersions_start_failure = "team.unsupportedVersions.start.failure";
        public static final String team_unsupportedVersions_job_start = "team.unsupportedVersions.job.start";
        public static final String team_unsupportedVersions_job_end = "team.unsupportedVersions.job.end";
        public static final String intune_enabled = "intune_enabled";
        public static final String intune_disabled = "intune_disabled";
        public static final String workspace_copy_approval_source = "workspace_copy_approval_source";
        public static final String workspace_copy_approval_target = "workspace_copy_approval_target";
        public static final String workspace_copy_scheduled = "workspace_copy_scheduled";
        public static final String workspace_copy_started = "workspace_copy_started";
        public static final String workspace_copy_completed = "workspace_copy_completed";
        public static final String workspace_copy_approved = "workspace_copy_approved";
        public static final String domain_created = "domain_created";
        public static final String domain_verified = "domain_verified";
        public static final String domain_unverified = "domain_unverified";
        public static final String domain_deleted = "domain_deleted";
        public static final String slack_connect_invite_routing_enabled = "slack_connect_invite_routing_enabled";
        public static final String slack_connect_invite_routing_disabled = "slack_connect_invite_routing_disabled";
        public static final String flexible_access_control_set = "flexible_access_control_set";
        public static final String team_unsupported_versions_start_success = "team_unsupported_versions_start_success";
        public static final String team_unsupported_versions_start_failure = "team_unsupported_versions_start_failure";
        public static final String team_unsupported_versions_job_start = "team_unsupported_versions_job_start";
        public static final String team_unsupported_versions_job_end = "team_unsupported_versions_job_end";
        public static final String team_authorized_ip_range_set = "team_authorized_ip_range_set";
        public static final String bulk_session_reset_by_admin = "bulk_session_reset_by_admin";
        public static final String export_private_channel_analytics_created = "export_private_channel_analytics_created";
        public static final String audit_logs_export_csv_started = "audit_logs_export_csv_started";
        public static final String audit_logs_export_json_started = "audit_logs_export_json_started";
        public static final String audit_logs_records_searched = "audit_logs_records_searched";
        public static final String apps_analytics_export_started = "apps_analytics_export_started";
        public static final String apps_analytics_export_prepared = "apps_analytics_export_prepared";
        public static final String channel_audit_export_started = "channel_audit_export_started";
        public static final String channel_audit_export_completed = "channel_audit_export_completed";
        public static final String channel_audit_export_downloaded = "channel_audit_export_downloaded";
        public static final String domain_email_restricted = "domain_email_restricted";
        public static final String domain_email_unrestricted = "domain_email_unrestricted";
        public static final String slack_ai_summary_requested = "slack_ai_summary_requested";
        public static final String channel_audit_export_deleted = "channel_audit_export_deleted";
        public static final String quip_migration_org_mapping_removed = "quip_migration_org_mapping_removed";
        public static final String quip_migration_org_mapping_added = "quip_migration_org_mapping_added";
        public static final String organization_channel_audit_export_enabled = "organization_channel_audit_export_enabled";
        public static final String workspace_channel_audit_export_enabled = "workspace_channel_audit_export_enabled";
        public static final String organization_created_migration_intent = "organization_created_migration_intent";
        public static final String organization_accepted_migration_intent = "organization_accepted_migration_intent";
        public static final String organization_declined_migration_intent = "organization_declined_migration_intent";
        public static final String team_accepted_migration_intent = "team_accepted_migration_intent";
        public static final String team_declined_migration_intent = "team_declined_migration_intent";
        public static final String workflow_analytics_export_started = "workflow_analytics_export_started";
        public static final String seamless_auth_org_update = "seamless_auth_org_update";
        public static final String seamless_auth_org_disconnected = "seamless_auth_org_disconnected";
        public static final String seamless_auth_team_token_created = "seamless_auth_team_token_created";
        public static final String seamless_auth_team_token_revoked = "seamless_auth_team_token_revoked";
        public static final String seamless_auth_user_token_created = "seamless_auth_user_token_created";
        public static final String seamless_auth_user_token_revoked = "seamless_auth_user_token_revoked";
        public static final String seamless_auth_org_created = "seamless_auth_org_created";
        public static final String seamless_auth_org_updated = "seamless_auth_org_updated";
        public static final String migration_checklist_item_completed = "migration_checklist_item_completed";
        public static final String salesforce_access_granted = "salesforce_access_granted";
        public static final String salesforce_access_removed = "salesforce_access_removed";
        public static final String salesforce_permissions_synced = "salesforce_permissions_synced";
        public static final String mc_user_created_slackbot_pref_request = "mc_user_created_slackbot_pref_request";
        public static final String mc_user_canceled_slackbot_pref_request = "mc_user_canceled_slackbot_pref_request";
        public static final String team_approved_slackbot_pref_request = "team_approved_slackbot_pref_request";
        public static final String team_declined_slackbot_pref_request = "team_declined_slackbot_pref_request";
        public static final String slack_support_created_slackbot_pref_request = "slack_support_created_slackbot_pref_request";
        public static final String slack_support_canceled_slackbot_pref_request = "slack_support_canceled_slackbot_pref_request";
        public static final String slack_ai_file_summary_generated = "slack_ai_file_summary_generated";
        public static final String slack_ai_file_summary_deleted = "slack_ai_file_summary_deleted";
        public static final String slack_ai_suggested_todo_generated = "slack_ai_suggested_todo_generated";
        public static final String slack_ai_suggested_todo_regenerated = "slack_ai_suggested_todo_regenerated";
        public static final String slack_ai_suggested_todo_dismissed = "slack_ai_suggested_todo_dismissed";
        public static final String slack_ai_todo_title_generated = "slack_ai_todo_title_generated";
        public static final String slack_ai_message_rewriter = "slack_ai_message_rewriter";
        public static final String slack_ai_message_translation_generated = "slack_ai_message_translation_generated";
        public static final String security_settings_export_started = "security_settings_export_started";
        public static final String security_settings_export_completed = "security_settings_export_completed";
        public static final String audit_logs_records_searched_anomaly = "audit_logs_records_searched_anomaly";
        public static final String export_app_configuration_upserted = "export_app_configuration_upserted";
        public static final String export_app_configuration_deleted = "export_app_configuration_deleted";
        public static final String slack_ai_permissions_reset = "slack_ai_permissions_reset";
        public static final String search_query_audit_logs_export_started = "search_query_audit_logs_export_started";
        public static final String search_query_audit_logs_export_completed = "search_query_audit_logs_export_completed";
        public static final String search_query_audit_logs_export_downloaded = "search_query_audit_logs_export_downloaded";
        public static final String search_query_audit_logs_export_deleted = "search_query_audit_logs_export_deleted";
        public static final String audit_logs_ai_summary_generated = "audit_logs_ai_summary_generated";
        public static final String search_query_audit_logs_max_rows_failure = "search_query_audit_logs_max_rows_failure";
        public static final String migration_bulk_email_process_completed = "migration_bulk_email_process_completed";
        public static final String migration_bulk_user_resolutions_uploaded = "migration_bulk_user_resolutions_uploaded";
        public static final String migration_bulk_user_resolutions_undone = "migration_bulk_user_resolutions_undone";
        public static final String migration_bulk_user_resolutions_upload_failed = "migration_bulk_user_resolutions_upload_failed";
        public static final String data_deletion_date_changed = "data_deletion_date_changed";
        public static final String slack_ai_message_explanation_generated = "slack_ai_message_explanation_generated";
        public static final String quip_migration_org_mapping_deleted = "quip_migration_org_mapping_deleted";
        public static final String quip_migration_org_mapping_updated = "quip_migration_org_mapping_updated";
        public static final String salesforce_channels_retention_settings_synced = "salesforce_channels_retention_settings_synced";
        public static final String mcp_slack_read_canvas_tool_called = "mcp_slack_read_canvas_tool_called";
        public static final String mcp_slack_create_canvas_tool_called = "mcp_slack_create_canvas_tool_called";
        public static final String mcp_slack_update_canvas_tool_called = "mcp_slack_update_canvas_tool_called";
        public static final String mcp_slack_read_channel_tool_called = "mcp_slack_read_channel_tool_called";
        public static final String mcp_slack_read_thread_tool_called = "mcp_slack_read_thread_tool_called";
        public static final String mcp_slack_search_public_tool_called = "mcp_slack_search_public_tool_called";
        public static final String mcp_slack_search_channels_tool_called = "mcp_slack_search_channels_tool_called";
        public static final String mcp_slack_search_public_and_private_tool_called = "mcp_slack_search_public_and_private_tool_called";
        public static final String mcp_slack_search_users_tool_called = "mcp_slack_search_users_tool_called";
        public static final String mcp_slack_send_message_tool_called = "mcp_slack_send_message_tool_called";
        public static final String mcp_slack_read_user_profile_tool_called = "mcp_slack_read_user_profile_tool_called";
        public static final String mcp_slack_create_draft_tool_called = "mcp_slack_create_draft_tool_called";
        public static final String mcp_slack_create_draft_message_tool_called = "mcp_slack_create_draft_message_tool_called";
        public static final String mcp_slack_send_message_draft_tool_called = "mcp_slack_send_message_draft_tool_called";
        public static final String mcp_slack_schedule_message_tool_called = "mcp_slack_schedule_message_tool_called";
        public static final String mcp_slack_list_channel_members_tool_called = "mcp_slack_list_channel_members_tool_called";
        public static final String mcp_slack_mark_read_tool_called = "mcp_slack_mark_read_tool_called";
        public static final String mcp_slack_search_emojis_tool_called = "mcp_slack_search_emojis_tool_called";
        public static final String mcp_slack_add_reaction_tool_called = "mcp_slack_add_reaction_tool_called";
        public static final String mcp_slack_get_reactions_tool_called = "mcp_slack_get_reactions_tool_called";
        public static final String mcp_slack_create_conversation_tool_called = "mcp_slack_create_conversation_tool_called";
        public static final String mcp_slack_read_file_tool_called = "mcp_slack_read_file_tool_called";
        public static final String mcp_slack_get_workflow_details_tool_called = "mcp_slack_get_workflow_details_tool_called";
        public static final String mcp_slack_get_workflow_execution_status_tool_called = "mcp_slack_get_workflow_execution_status_tool_called";
        public static final String mcp_slack_canvas_find_replace_tool_called = "mcp_slack_canvas_find_replace_tool_called";
        public static final String mcp_slack_list_workflows_tool_called = "mcp_slack_list_workflows_tool_called";
        public static final String mcp_slack_activity_list_tool_called = "mcp_slack_activity_list_tool_called";
        public static final String mcp_slack_run_workflow_tool_called = "mcp_slack_run_workflow_tool_called";
        public static final String mcp_slack_unreads_list_tool_called = "mcp_slack_unreads_list_tool_called";
        public static final String mcp_slack_list_unreads_tool_called = "mcp_slack_list_unreads_tool_called";
        public static final String mcp_slack_create_conversations_tool_called = "mcp_slack_create_conversations_tool_called";
        public static final String mcp_slack_list_activity_tool_called = "mcp_slack_list_activity_tool_called";
        public static final String mcp_slack_list_todos_tool_called = "mcp_slack_list_todos_tool_called";
        public static final String mcp_slack_create_todos_tool_called = "mcp_slack_create_todos_tool_called";
        public static final String mcp_slack_send_message_as_agent_tool_called = "mcp_slack_send_message_as_agent_tool_called";
        public static final String mcp_slack_read_list_comments_tool_called = "mcp_slack_read_list_comments_tool_called";
        public static final String mcp_slack_add_list_comment_tool_called = "mcp_slack_add_list_comment_tool_called";
        public static final String mcp_slack_create_code_channel_tool_called = "mcp_slack_create_code_channel_tool_called";
        public static final String slack_ai_mcp_tool_called = "slack_ai_mcp_tool_called";
        public static final String slack_ai_mcp_tool_permission_changed = "slack_ai_mcp_tool_permission_changed";
        public static final String slack_ai_mcp_connector_changed = "slack_ai_mcp_connector_changed";
        public static final String slack_ai_mcp_resource_read = "slack_ai_mcp_resource_read";
        public static final String slack_ai_mcp_message_sent = "slack_ai_mcp_message_sent";
        public static final String slack_ai_mcp_link_opened = "slack_ai_mcp_link_opened";
        public static final String slack_ai_mcp_model_context_updated = "slack_ai_mcp_model_context_updated";
        public static final String slack_ai_api_tool_called = "slack_ai_api_tool_called";
        public static final String slack_ai_content_safety_hard_block = "slack_ai_content_safety_hard_block";
        public static final String custom_tos_link_clicked = "custom_tos_link_clicked";
        public static final String prefs_setting_changed = "prefs_setting_changed";
        public static final String auth_policy_created = "auth_policy_created";
        public static final String auth_policy_entity_assigned = "auth_policy_entity_assigned";
        public static final String auth_policy_entity_removed = "auth_policy_entity_removed";
        public static final String slack_connect_guidelines_changed = "slack_connect_guidelines_changed";
        public static final String slack_connect_pref_set = "slack_connect_pref_set";
        public static final String slack_connect_pref_removed = "slack_connect_pref_removed";
        public static final String slack_connect_pref_migrated = "slack_connect_pref_migrated";
        public static final String pref_allow_cea_for_hippa_team_changed = "pref.allow_cea_for_hippa_team_changed";
        public static final String pref_slackbot_ai_canvas_write_enabled_changed = "pref.slackbot_ai_canvas_write_enabled_changed";
        public static final String pref_show_join_leave_changed = "pref.show_join_leave_changed";
        public static final String pref_show_join_leave_welcome_party_changed = "pref.show_join_leave_welcome_party_changed";
        public static final String pref_allow_native_giphy_gif_picker = "pref.allow_native_giphy_gif_picker";
        public static final String pref_ai_feature_default_access_changed = "pref.ai_feature_default_access_changed";
        public static final String pref_ai_guardrail_sensitivity = "pref.ai_guardrail_sensitivity";
        public static final String pref_allow_workflow_export = "pref.allow_workflow_export";
        public static final String pref_alt_text_reminders = "pref.alt_text_reminders";
        public static final String pref_canvas_printing_enabled = "pref.canvas_printing_enabled";
        public static final String pref_canvas_restricted_sharing_enabled = "pref.canvas_restricted_sharing_enabled";
        public static final String pref_disable_email_ingestion = "pref.disable_email_ingestion";
        public static final String pref_display_email_addresses = "pref.display_email_addresses";
        public static final String pref_display_pronouns = "pref.display_pronouns";
        public static final String pref_list_restricted_sharing_enabled = "pref.list_restricted_sharing_enabled";
        public static final String pref_mobile_block_message_copy = "pref.mobile_block_message_copy";
        public static final String pref_sso_change_email = "pref.sso_change_email";
        public static final String pref_sso_choose_username = "pref.sso_choose_username";
        public static final String pref_use_workspace_icon_for_single_workspace_users = "pref.use_workspace_icon_for_single_workspace_users";
        public static final String pref_warn_before_at_channel = "pref.warn_before_at_channel";
        public static final String pref_wfb_default_connector_visibility = "pref.wfb_default_connector_visibility";
        public static final String pref_workflow_message_edit_delete_enabled = "pref.workflow_message_edit_delete_enabled";
        public static final String pref_workflows_export_csv_enabled = "pref.workflows_export_csv_enabled";
        public static final String pref_slackbot_ai_in_channels_enabled_changed = "pref.slackbot_ai_in_channels_enabled_changed";
        public static final String pref_wfb_allow_third_party_ai_writes = "pref.wfb_allow_third_party_ai_writes";
        public static final String pref_grace_period_early_opt_in_changed = "pref.grace_period_early_opt_in_changed";
        public static final String pref_slackbot_ai_channel_default_instructions_changed = "pref.slackbot_ai_channel_default_instructions_changed";
        public static final String slackbot_analytics_export_started = "slackbot_analytics_export_started";
        public static final String enterprise_managed_auth_enabled = "enterprise_managed_auth_enabled";
        public static final String enterprise_managed_auth_disabled = "enterprise_managed_auth_disabled";
        public static final String enterprise_managed_auth_rebound = "enterprise_managed_auth_rebound";
        public static final String mcp_slack_create_list_tool_called = "mcp_slack_create_list_tool_called";
        public static final String mcp_slack_read_list_tool_called = "mcp_slack_read_list_tool_called";
        public static final String mcp_slack_update_list_tool_called = "mcp_slack_update_list_tool_called";
        public static final String mcp_slack_add_list_record_tool_called = "mcp_slack_add_list_record_tool_called";
        public static final String mcp_slack_update_list_record_tool_called = "mcp_slack_update_list_record_tool_called";
        public static final String mcp_slack_delete_list_record_tool_called = "mcp_slack_delete_list_record_tool_called";
        public static final String mcp_slack_get_file_upload_url_tool_called = "mcp_slack_get_file_upload_url_tool_called";
        public static final String mcp_slack_complete_file_upload_tool_called = "mcp_slack_complete_file_upload_tool_called";
        public static final String mcp_slack_list_user_channels_tool_called = "mcp_slack_list_user_channels_tool_called";
        public static final String mcp_slack_todos_list_tool_called = "mcp_slack_todos_list_tool_called";
        public static final String mcp_slack_update_todos_tool_called = "mcp_slack_update_todos_tool_called";
        public static final String ip_allowlist_enabled = "ip_allowlist_enabled";
        public static final String ip_allowlist_disabled = "ip_allowlist_disabled";
        public static final String team_ip_allowlist_range_added = "team_ip_allowlist_range_added";
        public static final String team_ip_allowlist_range_removed = "team_ip_allowlist_range_removed";
        public static final String team_ip_allowlist_enabled = "team_ip_allowlist_enabled";
        public static final String team_ip_allowlist_disabled = "team_ip_allowlist_disabled";
        public static final String team_ip_allowlist_sessions_invalidated = "team_ip_allowlist_sessions_invalidated";
        public static final String team_authorized_ip_range_added = "team_authorized_ip_range_added";
        public static final String team_authorized_ip_range_removed = "team_authorized_ip_range_removed";
        public static final String pref_frontline_access_pause_lockout_message_changed = "pref.frontline_access_pause_lockout_message_changed";
        public static final String pref_skill_retention_duration_changed = "pref.skill_retention_duration_changed";
        public static final String pref_skill_retention_changed = "pref.skill_retention_changed";
        public static final String pref_enforce_oauth_token_rotation = "pref.enforce_oauth_token_rotation";
        public static final String pref_expire_unused_refresh_tokens = "pref.expire_unused_refresh_tokens";
        public static final String pref_salesforce_mcp_admin_notifications_changed = "pref.salesforce_mcp_admin_notifications_changed";
        public static final String pref_salesforce_mcp_server_defaults_changed = "pref.salesforce_mcp_server_defaults_changed";
        public static final String pref_mpdm_add_people_default_exclude_history = "pref.mpdm_add_people_default_exclude_history";
        public static final String pref_slackbot_ai_fedramp_web_search_enabled_changed = "pref.slackbot_ai_fedramp_web_search_enabled_changed";
        public static final String pref_slackbot_ai_channel_settings_access = "pref.slackbot_ai_channel_settings_access";
        public static final String mcp_slack_agentic_search_tool_called = "mcp_slack_agentic_search_tool_called";
        public static final String mcp_servers_analytics_export_started = "mcp_servers_analytics_export_started";
        public static final String pref_slackbot_ai_image_generation_enabled_changed = "pref.slackbot_ai_image_generation_enabled_changed";
        public static final String pref_allow_channel_visitors = "pref.allow_channel_visitors";
        public static final String pref_skill_categories = "pref.skill_categories";
        public static final String pref_slackbot_ai_calendar_tools_enabled_changed = "pref.slackbot_ai_calendar_tools_enabled_changed";
        public static final String pref_slackbot_ai_compose_email_enabled_changed = "pref.slackbot_ai_compose_email_enabled_changed";
        public static final String pref_app_update_notifications_enabled = "pref.app_update_notifications_enabled";
        public static final String pref_slackbot_ai_task_tool_auto_approval_enabled_changed = "pref.slackbot_ai_task_tool_auto_approval_enabled_changed";
        public static final String mcp_slack_search_workflow_steps_tool_called = "mcp_slack_search_workflow_steps_tool_called";
        public static final String app_governance_export_started = "app_governance_export_started";
        public static final String app_governance_export_completed = "app_governance_export_completed";
        public static final String mcp_slack_search_conversations_tool_called = "mcp_slack_search_conversations_tool_called";
        public static final String mcp_slack_update_code_channel_tool_called = "mcp_slack_update_code_channel_tool_called";
        public static final String pref_ai_inference_region = "pref.ai_inference_region";
        public static final String mcp_slack_add_canvas_comment_tool_called = "mcp_slack_add_canvas_comment_tool_called";
        public static final String mcp_slack_list_developer_sandboxes_tool_called = "mcp_slack_list_developer_sandboxes_tool_called";
        public static final String pref_channel_ids_to_exclude_from_archive_leave_suggestions = "pref.channel_ids_to_exclude_from_archive_leave_suggestions";
        public static final String pref_display_real_names_in_mentions = "pref.display_real_names_in_mentions";
        public static final String mcp_slack_create_developer_sandbox_tool_called = "mcp_slack_create_developer_sandbox_tool_called";
        public static final String pref_enable_dbsc_enforcement = "pref.enable_dbsc_enforcement";
        public static final String pref_slackbot_ai_fedramp_web_search_consented_changed = "pref.slackbot_ai_fedramp_web_search_consented_changed";
        public static final String mcp_slack_update_list_comment_tool_called = "mcp_slack_update_list_comment_tool_called";
        public static final String archive_logs_export_started = "archive_logs_export_started";
        public static final String archive_logs_export_completed = "archive_logs_export_completed";
        public static final String archive_logs_export_downloaded = "archive_logs_export_downloaded";
        public static final String archive_logs_export_expired = "archive_logs_export_expired";
        public static final String mcp_slack_create_workflow_tool_called = "mcp_slack_create_workflow_tool_called";
        public static final String mcp_slack_update_workflow_tool_called = "mcp_slack_update_workflow_tool_called";
        public static final String mcp_slack_set_workflow_trigger_tool_called = "mcp_slack_set_workflow_trigger_tool_called";
        public static final String mcp_slack_add_workflow_step_tool_called = "mcp_slack_add_workflow_step_tool_called";
        public static final String mcp_slack_update_workflow_step_tool_called = "mcp_slack_update_workflow_step_tool_called";
        public static final String mcp_slack_move_workflow_step_tool_called = "mcp_slack_move_workflow_step_tool_called";
        public static final String mcp_slack_delete_workflow_step_tool_called = "mcp_slack_delete_workflow_step_tool_called";
        public static final String mcp_slack_publish_workflow_tool_called = "mcp_slack_publish_workflow_tool_called";
        public static final String pref_override_enforce_sha256_signature = "pref.override_enforce_sha256_signature";
        public static final String pref_slackbot_ai_voice_mode_enabled_changed = "pref.slackbot_ai_voice_mode_enabled_changed";
        public static final String mcp_slack_add_workflow_branches_tool_called = "mcp_slack_add_workflow_branches_tool_called";
        public static final String mcp_slack_add_workflow_loop_tool_called = "mcp_slack_add_workflow_loop_tool_called";
        public static final String pref_sensitivity_labels = "pref.sensitivity_labels";
        public static final String mcp_slack_read_developer_doc_tool_called = "mcp_slack_read_developer_doc_tool_called";
        public static final String pref_slackbot_ai_dm_instructions_changed = "pref.slackbot_ai_dm_instructions_changed";
        public static final String mcp_slack_search_developer_docs_tool_called = "mcp_slack_search_developer_docs_tool_called";
        public static final String pref_slackbot_ai_tool_instructions_changed = "pref.slackbot_ai_tool_instructions_changed";
        public static final String mcp_slack_delete_workflow_tool_called = "mcp_slack_delete_workflow_tool_called";
        public static final String mcp_slack_extend_developer_sandbox_tool_called = "mcp_slack_extend_developer_sandbox_tool_called";
        public static final String mcp_slack_list_developer_skills_tool_called = "mcp_slack_list_developer_skills_tool_called";
        public static final String mcp_slack_get_developer_skill_tool_called = "mcp_slack_get_developer_skill_tool_called";
        public static final String mcp_slack_unarchive_developer_sandbox_tool_called = "mcp_slack_unarchive_developer_sandbox_tool_called";
        public static final String pref_native_dlp_admin_notification_frequency = "pref.native_dlp_admin_notification_frequency";
        public static final String pref_slackbot_ai_mcp_server_instructions_changed = "pref.slackbot_ai_mcp_server_instructions_changed";
        public static final String mcp_slack_pin_message_tool_called = "mcp_slack_pin_message_tool_called";
        public static final String mcp_slack_unpin_message_tool_called = "mcp_slack_unpin_message_tool_called";
        public static final String mcp_slack_list_pins_tool_called = "mcp_slack_list_pins_tool_called";
        public static final String mcp_slack_delete_developer_sandbox_tool_called = "mcp_slack_delete_developer_sandbox_tool_called";
        public static final String mcp_slack_search_developer_samples_tool_called = "mcp_slack_search_developer_samples_tool_called";
        public static final String mcp_slack_validate_developer_app_manifest_tool_called = "mcp_slack_validate_developer_app_manifest_tool_called";
        public static final String mcp_slack_create_developer_app_tool_called = "mcp_slack_create_developer_app_tool_called";
        public static final String mcp_slack_get_developer_app_tool_called = "mcp_slack_get_developer_app_tool_called";
        public static final String mcp_slack_create_todo_tool_called = "mcp_slack_create_todo_tool_called";
        public static final String mcp_slack_update_todo_tool_called = "mcp_slack_update_todo_tool_called";
        public static final String mcp_slack_delete_developer_app_tool_called = "mcp_slack_delete_developer_app_tool_called";
        public static final String mcp_slack_find_salesforce_record_tool_called = "mcp_slack_find_salesforce_record_tool_called";
        public static final String mcp_slack_find_salesforce_channel_tool_called = "mcp_slack_find_salesforce_channel_tool_called";
        public static final String mcp_slack_list_workspaces_tool_called = "mcp_slack_list_workspaces_tool_called";
        public static final String slackbot_feedback_listed = "slackbot_feedback_listed";
        public static final String slackbot_traces_listed = "slackbot_traces_listed";
        public static final String pref_slackbot_ai_memory_enabled_changed = "pref.slackbot_ai_memory_enabled_changed";
        public static final String app_governance_alert_resolved = "app_governance_alert_resolved";
        public static final String app_governance_alert_snoozed = "app_governance_alert_snoozed";
        public static final String app_governance_alert_reopened = "app_governance_alert_reopened";
        public static final String code_channels_github_installation_approved = "code_channels_github_installation_approved";
        public static final String code_channels_github_installation_denied = "code_channels_github_installation_denied";
        public static final String pref_slackbot_ai_observability_api_enabled_changed = "pref.slackbot_ai_observability_api_enabled_changed";
        public static final String pref_salesforce_connect_requests_off = "pref.salesforce_connect_requests_off";
        public static final String mcp_slack_follow_thread_tool_called = "mcp_slack_follow_thread_tool_called";
        public static final String pref_slackbot_ai_all_conversations_instructions_changed = "pref.slackbot_ai_all_conversations_instructions_changed";
        public static final String pref_canvas_export_google_docs_enabled = "pref.canvas_export_google_docs_enabled";
        public static final String pref_canvas_export_microsoft_word_enabled = "pref.canvas_export_microsoft_word_enabled";
        public static final String pref_default_group_channel_mode = "pref.default_group_channel_mode";
        public static final String mcp_slack_update_developer_app_tool_called = "mcp_slack_update_developer_app_tool_called";
        public static final String mcp_slack_create_salesforce_channel_tool_called = "mcp_slack_create_salesforce_channel_tool_called";
        public static final String mcp_slack_search_salesforce_records_tool_called = "mcp_slack_search_salesforce_records_tool_called";
        public static final String pref_mcp_link_user_trusted_hosts_enabled = "pref.mcp_link_user_trusted_hosts_enabled";
        public static final String premium_api_usage_export_started = "premium_api_usage_export_started";
        public static final String pref_slackbot_channel_connector_app_ids = "pref.slackbot_channel_connector_app_ids";
        public static final String mcp_slack_list_workflow_runs_tool_called = "mcp_slack_list_workflow_runs_tool_called";
        public static final String api_usage_analytics_export_started = "api_usage_analytics_export_started";
        public static final String pref_canvas_retention_duration_changed = "pref.canvas_retention_duration_changed";
        public static final String pref_dm_retention_duration_changed = "pref.dm_retention_duration_changed";
        public static final String pref_file_retention_duration_changed = "pref.file_retention_duration_changed";
        public static final String pref_private_channel_retention_duration_changed = "pref.private_channel_retention_duration_changed";
        public static final String pref_public_channel_retention_duration_changed = "pref.public_channel_retention_duration_changed";
        public static final String mcp_slack_create_surface_tool_called = "mcp_slack_create_surface_tool_called";
        public static final String pref_default_group_channel_membership_mode = "pref.default_group_channel_membership_mode";
        public static final String pref_slackbot_ai_previews_enabled_changed = "pref.slackbot_ai_previews_enabled_changed";
        public static final String mcp_slack_share_canvas_tool_called = "mcp_slack_share_canvas_tool_called";
        public static final String mcp_slack_read_draft_and_scheduled_messages_tool_called = "mcp_slack_read_draft_and_scheduled_messages_tool_called";
        public static final String mcp_slack_connect_workflow_account_tool_called = "mcp_slack_connect_workflow_account_tool_called";
        public static final String mcp_slack_search_marketplace_apps_tool_called = "mcp_slack_search_marketplace_apps_tool_called";
        public static final String mcp_slack_get_current_user_tool_called = "mcp_slack_get_current_user_tool_called";
        public static final String mcp_slack_submit_workflow_step_tool_called = "mcp_slack_submit_workflow_step_tool_called";
        public static final String agent_action_audit_log_export_started = "agent_action_audit_log_export_started";
        public static final String agent_action_audit_log_export_completed = "agent_action_audit_log_export_completed";
        public static final String pref_extended_log_retention_changed = "pref.extended_log_retention_changed";
        public static final String mcp_slack_edit_draft_message_tool_called = "mcp_slack_edit_draft_message_tool_called";
        public static final String mcp_slack_search_user_groups_tool_called = "mcp_slack_search_user_groups_tool_called";
        public static final String pref_slackbot_ai_in_channels_slack_connect_enabled_changed = "pref.slackbot_ai_in_channels_slack_connect_enabled_changed";
        public static final String pref_slack_connect_allowed_partner_orgs = "pref.slack_connect_allowed_partner_orgs";
        public static final String mcp_slack_invite_to_channel_tool_called = "mcp_slack_invite_to_channel_tool_called";
        public static final String enterprise_managed_auth_client_enrolled = "enterprise_managed_auth_client_enrolled";
        public static final String enterprise_managed_auth_client_removed = "enterprise_managed_auth_client_removed";
        public static final String enterprise_managed_auth_server_mode_changed = "enterprise_managed_auth_server_mode_changed";
        public static final String enterprise_managed_auth_user_connected = "enterprise_managed_auth_user_connected";
        public static final String enterprise_managed_auth_seed_deleted = "enterprise_managed_auth_seed_deleted";
        public static final String enterprise_managed_auth_connection_test_run = "enterprise_managed_auth_connection_test_run";
        public static final String pref_block_agent_submits_to_external_workflows_changed = "pref.block_agent_submits_to_external_workflows_changed";
        public static final String mcp_slack_delete_agent_task_tool_called = "mcp_slack_delete_agent_task_tool_called";
        public static final String mcp_slack_create_agent_task_tool_called = "mcp_slack_create_agent_task_tool_called";
        public static final String mcp_slack_list_agent_tasks_tool_called = "mcp_slack_list_agent_tasks_tool_called";
    }

    public static class User {
        private User() {
        }

        public static final String custom_tos_accepted = "custom_tos_accepted";
        public static final String guest_created = "guest_created";
        public static final String guest_deactivated = "guest_deactivated";
        public static final String guest_reactivated = "guest_reactivated";
        public static final String owner_transferred = "owner_transferred";
        public static final String role_change_to_admin = "role_change_to_admin";
        public static final String role_change_to_guest = "role_change_to_guest";
        public static final String role_change_to_owner = "role_change_to_owner";
        public static final String role_change_to_user = "role_change_to_user";
        public static final String user_created = "user_created";
        public static final String user_deactivated = "user_deactivated";
        public static final String user_login = "user_login";
        public static final String user_login_failed = "user_login_failed";
        public static final String user_logout = "user_logout";
        public static final String user_reactivated = "user_reactivated";
        public static final String user_session_invalidated = "user_session_invalidated";
        public static final String user_session_settings_changed = "user_session_settings_changed";
        public static final String guest_expiration_set = "guest_expiration_set";
        public static final String guest_expiration_cleared = "guest_expiration_cleared";
        public static final String guest_expired = "guest_expired";
        public static final String user_logout_compromised = "user_logout_compromised";
        public static final String user_session_reset_by_admin = "user_session_reset_by_admin";
        public static final String user_logout_non_compliant_mobile_app_version = "user_logout_non_compliant_mobile_app_version";
        public static final String user_logout_invalid_dbsc_cookie = "user_logout_invalid_dbsc_cookie";
        public static final String user_force_upgrade_non_compliant_mobile_app_version = "user_force_upgrade_non_compliant_mobile_app_version";
        public static final String connect_dm_invite_generated = "connect_dm_invite_generated";
        public static final String connect_dm_invite_revoked = "connect_dm_invite_revoked";
        public static final String connect_dm_invite_accepted = "connect_dm_invite_accepted";
        public static final String connect_dm_invite_ignored = "connect_dm_invite_ignored";
        public static final String user_email_updated = "user_email_updated";
        public static final String user_username_updated = "user_username_updated";
        public static final String user_joined_workspace = "user_joined_workspace";
        public static final String guest_joined_workspace = "guest_joined_workspace";
        public static final String guest_transferred_to_external_user = "guest_transferred_to_external_user";
        public static final String user_password_reset_requested = "user_password_reset_requested";
        public static final String user_profile_updated = "user_profile_updated";
        public static final String user_profile_deleted = "user_profile_deleted";
        public static final String user_password_reset_slack_security = "user_password_reset_slack_security";
        public static final String user_password_reset_by_admin = "user_password_reset_by_admin";
        public static final String user_passkey_created = "user_passkey_created";
        public static final String user_passkey_removed = "user_passkey_removed";
        public static final String user_passkey_name_edited = "user_passkey_name_edited";
        public static final String quip_migration_user_mapping_removed = "quip_migration_user_mapping_removed";
        public static final String quip_migration_user_mapping_added = "quip_migration_user_mapping_added";
        public static final String user_sessions_reset_by_circuit_breaker = "user_sessions_reset_by_circuit_breaker";
        public static final String migration_user_conflict_resolved = "migration_user_conflict_resolved";
        public static final String migration_user_conflict_resolution_deleted = "migration_user_conflict_resolution_deleted";
        public static final String external_user_disconnected = "external_user_disconnected";
        public static final String user_sessions_reset_by_anomaly_event_response = "user_sessions_reset_by_anomaly_event_response";
        public static final String user_profile_flagged = "user_profile_flagged";
        public static final String user_profile_flag_dismissed = "user_profile_flag_dismissed";
        public static final String user_profile_flag_moderated = "user_profile_flag_moderated";
        public static final String user_profile_flag_assignment = "user_profile_flag_assignment";
        public static final String user_profile_flag_unassignment = "user_profile_flag_unassignment";
        public static final String user_added_reminder = "user_added_reminder";
        public static final String app_agentforce_shareable_prompt_created = "app_agentforce_shareable_prompt_created";
        public static final String app_agentforce_session_created_from_prompt_link = "app_agentforce_session_created_from_prompt_link";
        public static final String app_agentforce_execute_slack_action = "app_agentforce_execute_slack_action";
        public static final String user_anomaly_event_reponse_allowlist_changed = "user_anomaly_event_reponse_allowlist_changed";
        public static final String user_anomaly_event_response_allowlist_changed = "user_anomaly_event_response_allowlist_changed";
        public static final String org_owner_created = "org_owner_created";
        public static final String slackbot_ai_shareable_prompt_created = "slackbot_ai_shareable_prompt_created";
        public static final String user_merged = "user_merged";
        public static final String slack_ai_calendar_read = "slack_ai_calendar_read";
        public static final String slack_ai_calendar_create = "slack_ai_calendar_create";
        public static final String slack_ai_calendar_update = "slack_ai_calendar_update";
        public static final String slack_ai_calendar_delete = "slack_ai_calendar_delete";
        public static final String slackbot_ai_canvas_approval_bypassed = "slackbot_ai_canvas_approval_bypassed";
        public static final String slack_ai_skill_invoked = "slack_ai_skill_invoked";
        public static final String slack_ai_skill_metadata_updated = "slack_ai_skill_metadata_updated";
        public static final String slack_ai_skill_auto_enabled = "slack_ai_skill_auto_enabled";
        public static final String slack_ai_skill_auto_disabled = "slack_ai_skill_auto_disabled";
        public static final String slack_ai_skill_share_link_created = "slack_ai_skill_share_link_created";
        public static final String slack_ai_skill_share_link_revoked = "slack_ai_skill_share_link_revoked";
        public static final String slack_ai_skill_external_copy_added = "slack_ai_skill_external_copy_added";
        public static final String ip_allowlist_access_denied = "ip_allowlist_access_denied";
        public static final String team_ip_allowlist_access_denied = "team_ip_allowlist_access_denied";
        public static final String slackbot_ai_agent_prompt_submitted = "slackbot_ai_agent_prompt_submitted";
        public static final String frontline_access_pause_blocked = "frontline_access_pause_blocked";
        public static final String frontline_access_paused = "frontline_access_paused";
        public static final String frontline_access_resumed = "frontline_access_resumed";
        public static final String user_passkey_removed_by_admin = "user_passkey_removed_by_admin";
        public static final String user_logout_invalid_dpop_proof = "user_logout_invalid_dpop_proof";
        public static final String frontline_fallback_email_updated = "frontline_fallback_email_updated";
        public static final String frontline_created = "frontline_created";
        public static final String frontline_deactivated = "frontline_deactivated";
        public static final String frontline_reactivated = "frontline_reactivated";
        public static final String role_change_to_frontline = "role_change_to_frontline";
        public static final String role_change_from_frontline = "role_change_from_frontline";
        public static final String slack_ai_skill_deactivated = "slack_ai_skill_deactivated";
        public static final String slack_ai_skill_reactivated = "slack_ai_skill_reactivated";
        public static final String user_logout_dbsc_keyless_session = "user_logout_dbsc_keyless_session";
        public static final String user_passkeys_bulk_removed_by_admin = "user_passkeys_bulk_removed_by_admin";
        public static final String slack_ai_skill_set_created = "slack_ai_skill_set_created";
        public static final String slack_ai_skill_set_updated = "slack_ai_skill_set_updated";
        public static final String slack_ai_skill_set_deleted = "slack_ai_skill_set_deleted";
        public static final String slack_ai_skill_set_skills_added = "slack_ai_skill_set_skills_added";
        public static final String slack_ai_skill_set_skills_removed = "slack_ai_skill_set_skills_removed";
        public static final String slack_ai_skill_set_added_to_library = "slack_ai_skill_set_added_to_library";
        public static final String slack_ai_skill_set_removed_from_library = "slack_ai_skill_set_removed_from_library";
        public static final String user_passkeys_removed_sso_required = "user_passkeys_removed_sso_required";
        public static final String user_passkeys_removed_grid_migration = "user_passkeys_removed_grid_migration";
        public static final String calendar_account_connected = "calendar_account_connected";
        public static final String calendar_account_disconnected = "calendar_account_disconnected";
        public static final String calendar_subscription_added = "calendar_subscription_added";
        public static final String calendar_subscription_removed = "calendar_subscription_removed";
        public static final String calendar_event_created = "calendar_event_created";
        public static final String calendar_event_updated = "calendar_event_updated";
        public static final String calendar_event_deleted = "calendar_event_deleted";
        public static final String calendar_event_rsvp_updated = "calendar_event_rsvp_updated";
        public static final String calendar_delegated_calendar_accessed = "calendar_delegated_calendar_accessed";
        public static final String slack_ai_skill_set_auto_enabled = "slack_ai_skill_set_auto_enabled";
        public static final String slack_ai_skill_set_auto_disabled = "slack_ai_skill_set_auto_disabled";
        public static final String slack_ai_skill_set_verified = "slack_ai_skill_set_verified";
        public static final String slack_ai_skill_set_unverified = "slack_ai_skill_set_unverified";
    }

    public static class File {
        private File() {
        }

        public static final String file_downloaded = "file_downloaded";
        public static final String file_uploaded = "file_uploaded";
        public static final String file_public_link_created = "file_public_link_created";
        public static final String file_public_link_revoked = "file_public_link_revoked";
        public static final String file_shared = "file_shared";
        public static final String file_download_blocked = "file_download_blocked";
        public static final String file_downloaded_blocked = "file_downloaded_blocked";
        public static final String file_malicious_content_detected = "file_malicious_content_detected";
        public static final String file_deleted = "file_deleted";
        public static final String file_upload_blocked_by_type = "file_upload_blocked_by_type";
        public static final String file_share_blocked_by_type = "file_share_blocked_by_type";
        public static final String file_owner_reassigned_for_quip_migration = "file_owner_reassigned_for_quip_migration";
        public static final String slack_ai_file_summary_generated = "slack_ai_file_summary_generated";
        public static final String slack_ai_file_summary_deleted = "slack_ai_file_summary_deleted";
        public static final String slack_ai_file_summary_translation_generated = "slack_ai_file_summary_translation_generated";
        public static final String slack_ai_file_context_read = "slack_ai_file_context_read";
        public static final String slack_ai_file_image_description_generated = "slack_ai_file_image_description_generated";
    }

    public static class Channel {
        private Channel() {
        }

        public static final String user_channel_join = "user_channel_join";
        public static final String user_channel_leave = "user_channel_leave";
        public static final String guest_channel_join = "guest_channel_join";
        public static final String guest_channel_leave = "guest_channel_leave";
        public static final String public_channel_created = "public_channel_created";
        public static final String private_channel_created = "private_channel_created";
        public static final String public_channel_deleted = "public_channel_deleted";
        public static final String private_channel_deleted = "private_channel_deleted";
        public static final String public_channel_archive = "public_channel_archive";
        public static final String private_channel_archive = "private_channel_archive";
        public static final String public_channel_unarchive = "public_channel_unarchive";
        public static final String private_channel_unarchive = "private_channel_unarchive";
        public static final String public_channel_converted_to_private = "public_channel_converted_to_private";
        public static final String channel_workspaces_updated = "channel_workspaces_updated";
        public static final String external_shared_channel_invite_sent = "external_shared_channel_invite_sent";
        public static final String external_shared_channel_invite_accepted = "external_shared_channel_invite_accepted";
        public static final String external_shared_channel_invite_declined = "external_shared_channel_invite_declined";
        public static final String external_shared_channel_invite_expired = "external_shared_channel_invite_expired";
        public static final String external_shared_channel_invite_revoked = "external_shared_channel_invite_revoked";
        public static final String external_shared_channel_connected = "external_shared_channel_connected";
        public static final String external_shared_channel_disconnected = "external_shared_channel_disconnected";
        public static final String external_shared_channel_reconnected = "external_shared_channel_reconnected";
        public static final String external_shared_channel_invite_approved = "external_shared_channel_invite_approved";
        public static final String external_shared_channel_invite_created = "external_shared_channel_invite_created";
        public static final String external_shared_channel_access_upgraded = "external_shared_channel_access_upgraded";
        public static final String external_shared_channel_access_downgraded = "external_shared_channel_access_downgraded";
        public static final String external_shared_channel_disconnect_and_archived = "external_shared_channel_disconnect_and_archived";
        public static final String mpim_converted_to_private = "mpim_converted_to_private";
        public static final String channel_moved = "channel_moved";
        public static final String group_converted_to_channel = "group_converted_to_channel";
        public static final String channel_renamed = "channel_renamed";
        public static final String channel_posting_pref_changed_from_org_level = "channel_posting_pref_changed_from_org_level";
        public static final String channel_posting_permissions_updated = "channel_posting_permissions_updated";
        public static final String channel_enable_at_channel_pref_changed_from_org_level = "channel_enable_at_channel_pref_changed_from_org_level";
        public static final String channel_enable_at_here_pref_changed_from_org_level = "channel_enable_at_here_pref_changed_from_org_level";
        public static final String external_shared_channel_invite_auto_revoked = "external_shared_channel_invite_auto_revoked";
        public static final String channel_email_address_created = "channel_email_address_created";
        public static final String channel_email_address_deleted = "channel_email_address_deleted";
        public static final String channel_retention_changed = "channel_retention_changed";
        public static final String channel_membership_limit_changed_from_org_level = "channel_membership_limit_changed_from_org_level";
        public static final String channel_can_huddle_pref_changed_from_org_level = "channel_can_huddle_pref_changed_from_org_level";
        public static final String connect_dm_invite_generated = "connect_dm_invite_generated";
        public static final String connect_dm_invite_revoked = "connect_dm_invite_revoked";
        public static final String connect_dm_invite_accepted = "connect_dm_invite_accepted";
        public static final String connect_dm_invite_ignored = "connect_dm_invite_ignored";
        public static final String dm_user_added = "dm_user_added";
        public static final String public_channel_preview = "public_channel_preview";
        public static final String private_channel_converted_to_public = "private_channel_converted_to_public";
        public static final String record_channel_archive = "record_channel_archive";
        public static final String record_channel_unarchive = "record_channel_unarchive";
        public static final String channel_converted_to_record_channel = "channel_converted_to_record_channel";
        public static final String record_channel_converted_to_channel = "record_channel_converted_to_channel";
        public static final String external_shared_channel_invite_requested = "external_shared_channel_invite_requested";
        public static final String external_shared_channel_invite_request_approved = "external_shared_channel_invite_request_approved";
        public static final String external_shared_channel_invite_request_denied = "external_shared_channel_invite_request_denied";
        public static final String channel_tab_added = "channel_tab_added";
        public static final String channel_tab_removed = "channel_tab_removed";
        public static final String external_shared_channel_host_transferred = "external_shared_channel_host_transferred";
        public static final String channel_template_provisioned = "channel_template_provisioned";
        public static final String record_channel_channel_type_conversion = "record_channel_channel_type_conversion";
        public static final String featured_workflow_added = "featured_workflow_added";
        public static final String featured_workflow_removed = "featured_workflow_removed";
        public static final String channel_huddle_properties_updated = "channel_huddle_properties_updated";
        public static final String channel_detail_flagged = "channel_detail_flagged";
        public static final String channel_detail_flag_assignment = "channel_detail_flag_assignment";
        public static final String channel_detail_flag_unassignment = "channel_detail_flag_unassignment";
        public static final String channel_detail_flag_moderated = "channel_detail_flag_moderated";
        public static final String channel_detail_flag_dismissed = "channel_detail_flag_dismissed";
        public static final String channel_exclude_from_slack_ai_updated = "channel_exclude_from_slack_ai_updated";
        public static final String service_owner_transferred = "service_owner_transferred";
        public static final String channel_restrict_guests_updated = "channel_restrict_guests_updated";
        public static final String channel_restrict_message_and_file_sharing_updated = "channel_restrict_message_and_file_sharing_updated";
        public static final String channel_properties_updated = "channel_properties_updated";
        public static final String slack_ai_channel_knowledge_enabled = "slack_ai_channel_knowledge_enabled";
        public static final String slack_ai_channel_knowledge_disabled = "slack_ai_channel_knowledge_disabled";
        public static final String slack_ai_channel_knowledge_refreshed = "slack_ai_channel_knowledge_refreshed";
        public static final String channel_exclude_from_slackbot_in_channels_updated = "channel_exclude_from_slackbot_in_channels_updated";
        public static final String channel_discoverability_updated = "channel_discoverability_updated";
        public static final String slack_ai_channel_conversations_summarized = "slack_ai_channel_conversations_summarized";
        public static final String channel_join_request_created = "channel_join_request_created";
        public static final String channel_join_request_approved = "channel_join_request_approved";
        public static final String channel_join_request_denied = "channel_join_request_denied";
        public static final String channel_join_request_cancelled = "channel_join_request_cancelled";
        public static final String channel_join_request_closed = "channel_join_request_closed";
    }

    public static class App {
        private App() {
        }

        public static final String app_installed = "app_installed";
        public static final String app_uninstalled = "app_uninstalled";
        public static final String app_scopes_expanded = "app_scopes_expanded";
        public static final String app_approved = "app_approved";
        public static final String app_resources_granted = "app_resources_granted";
        public static final String app_token_preserved = "app_token_preserved";
        public static final String app_datastore_created = "app_datastore_created";
        public static final String app_datastore_updated = "app_datastore_updated";
        public static final String app_datastore_deleted = "app_datastore_deleted";
        public static final String workflow_app_token_preserved = "workflow_app_token_preserved";
        public static final String bot_token_upgraded = "bot_token_upgraded";
        public static final String bot_token_downgraded = "bot_token_downgraded";
        public static final String app_restricted = "app_restricted";
        public static final String app_removed_from_whitelist = "app_removed_from_whitelist";
        public static final String org_app_workspace_added = "org_app_workspace_added";
        public static final String org_app_workspace_removed = "org_app_workspace_removed";
        public static final String org_app_installed = "org_app_installed";
        public static final String org_app_uninstalled = "org_app_uninstalled";
        public static final String org_app_future_workspace_install_enabled = "org_app_future_workspace_install_enabled";
        public static final String org_app_future_workspace_install_disabled = "org_app_future_workspace_install_disabled";
        public static final String org_app_upgraded_to_org_install = "org_app_upgraded_to_org_install";
        public static final String app_allowlist_rule_matched = "app_allowlist_rule_matched";
        public static final String app_collaborator_added = "app_collaborator_added";
        public static final String app_collaborator_removed = "app_collaborator_removed";
        public static final String app_deleted = "app_deleted";
        public static final String app_variable_added = "app_variable_added";
        public static final String app_variable_removed = "app_variable_removed";
        public static final String app_deployed = "app_deployed";
        public static final String app_manifest_created = "app_manifest_created";
        public static final String app_manifest_updated = "app_manifest_updated";
        public static final String admin_app_config_updated = "admin_app_config_updated";
        public static final String app_flows_execute_slack_action = "app_flows_execute_slack_action";
        public static final String agentforce_agent_activated = "agentforce_agent_activated";
        public static final String agentforce_agent_deactivated = "agentforce_agent_deactivated";
        public static final String agentforce_agent_slack_connection_removed = "agentforce_agent_slack_connection_removed";
        public static final String agentforce_agent_slack_connection_added = "agentforce_agent_slack_connection_added";
        public static final String agentforce_agent_actions_updated = "agentforce_agent_actions_updated";
        public static final String agentforce_agent_metadata_updated = "agentforce_agent_metadata_updated";
        public static final String agentforce_agent_slack_deleted = "agentforce_agent_slack_deleted";
        public static final String child_app_auto_installed = "child_app_auto_installed";
        public static final String child_app_auto_install_denied = "child_app_auto_install_denied";
        public static final String child_app_auto_install_rule_created = "child_app_auto_install_rule_created";
        public static final String child_app_manifest_created = "child_app_manifest_created";
        public static final String child_app_manifest_updated = "child_app_manifest_updated";
        public static final String child_app_manifest_deleted = "child_app_manifest_deleted";
        public static final String child_app_manifest_exported = "child_app_manifest_exported";
        public static final String child_app_manager_disconnected = "child_app_manager_disconnected";
        public static final String child_app_manager_connected = "child_app_manager_connected";
        public static final String app_user_connection_added = "app_user_connection_added";
        public static final String app_user_connection_removed = "app_user_connection_removed";
        public static final String app_mcp_server_added = "app_mcp_server_added";
        public static final String app_mcp_server_updated = "app_mcp_server_updated";
        public static final String app_mcp_server_removed = "app_mcp_server_removed";
        public static final String app_mcp_server_acl_changed = "app_mcp_server_acl_changed";
        public static final String app_mcp_server_auth_strategy_set = "app_mcp_server_auth_strategy_set";
        public static final String app_mcp_tool_acl_changed = "app_mcp_tool_acl_changed";
        public static final String app_mcp_tool_default_acl_changed = "app_mcp_tool_default_acl_changed";
        public static final String app_dwa_domain_added = "app_dwa_domain_added";
        public static final String app_dwa_domain_removed = "app_dwa_domain_removed";
        public static final String a2a_agent_invoked = "a2a_agent_invoked";
        public static final String a2a_agent_oauth_client_updated = "a2a_agent_oauth_client_updated";
        public static final String a2a_agent_binding_updated = "a2a_agent_binding_updated";
        public static final String a2a_agent_credential_replaced = "a2a_agent_credential_replaced";
        public static final String a2a_agent_enabled = "a2a_agent_enabled";
        public static final String a2a_agent_disabled = "a2a_agent_disabled";
        public static final String child_app_credentials_rotated = "child_app_credentials_rotated";
        public static final String child_app_previous_credentials_revoked = "child_app_previous_credentials_revoked";
        public static final String agent_dm_access_added = "agent_dm_access_added";
        public static final String agent_dm_access_extended = "agent_dm_access_extended";
        public static final String agent_dm_access_removed = "agent_dm_access_removed";
        public static final String agent_dm_access_expired = "agent_dm_access_expired";
        public static final String child_app_pending_credentials_promoted = "child_app_pending_credentials_promoted";
    }

    public static class Message {
        private Message() {
        }

        public static final String message_tombstoned = "message_tombstoned";
        public static final String message_restored = "message_restored";
        public static final String message_flagged = "message_flagged";
        public static final String message_moderated = "message_moderated";
        public static final String thread_replies_disabled = "thread_replies_disabled";
        public static final String thread_replies_enabled = "thread_replies_enabled";
        public static final String permissions_assigned = "permissions_assigned";
        public static final String permissions_removed = "permissions_removed";
        public static final String private_message_forwarded = "private_message_forwarded";
        public static final String message_activity_viewed = "message_activity_viewed";
        public static final String message_flag_dismissed = "message_flag_dismissed";
        public static final String sales_home_notification_forwarded = "sales_home_notification_forwarded";
        public static final String record_shared = "record_shared";
        public static final String message_flag_assignment = "message_flag_assignment";
        public static final String message_flag_unassignment = "message_flag_unassignment";
        public static final String thread_hidden = "thread_hidden";
        public static final String message_flag_restored = "message_flag_restored";
        public static final String ai_message_redacted = "ai_message_redacted";
        public static final String ai_message_redaction_restored = "ai_message_redaction_restored";
    }

    public static class WorkflowBuilder {
        private WorkflowBuilder() {
        }

        public static final String workflow_created = "workflow_created";
        public static final String workflow_deleted = "workflow_deleted";
        public static final String workflow_published = "workflow_published";
        public static final String workflow_unpublished = "workflow_unpublished";
        public static final String workflow_modified = "workflow_modified";
        public static final String workflow_responses_csv_download = "workflow_responses_csv_download";
        public static final String workflow_unknown_action = "workflow_unknown_action";
    }

    public static class Barrier {
        private Barrier() {
        }

        public static final String barrier_created = "barrier_created";
        public static final String barrier_updated = "barrier_updated";
        public static final String barrier_deleted = "barrier_deleted";
    }

    public static class SlackCLI {
        private SlackCLI() {
        }

        public static final String cli_login = "cli_login";
        public static final String cli_logout = "cli_logout";
        public static final String cli_app_deploy = "cli_app_deploy";
        public static final String cli_app_install = "cli_app_install";
        public static final String cli_app_delete = "cli_app_delete";
    }

    public static class Huddle {
        private Huddle() {
        }

        public static final String huddle_ended = "huddle_ended";
        public static final String huddle_started = "huddle_started";
        public static final String huddle_participant_joined = "huddle_participant_joined";
        public static final String huddle_participant_left = "huddle_participant_left";
        public static final String huddle_participant_dropped = "huddle_participant_dropped";
        public static final String huddle_screenshare_on = "huddle_screenshare_on";
        public static final String huddle_screenshare_off = "huddle_screenshare_off";
        public static final String huddle_knock_accepted = "huddle_knock_accepted";
        public static final String huddle_participant_transcript_consent = "huddle_participant_transcript_consent";
        public static final String huddle_transcription_start_notification = "huddle_transcription_start_notification";
        public static final String huddle_transcription_started = "huddle_transcription_started";
        public static final String huddle_transcription_resumed = "huddle_transcription_resumed";
        public static final String huddle_transcription_cancelled = "huddle_transcription_cancelled";
        public static final String huddle_transcription_paused = "huddle_transcription_paused";
        public static final String slack_ai_huddle_notes_generated = "slack_ai_huddle_notes_generated";
    }

    public static class Anomaly {
        private Anomaly() {
        }

        public static final String anomaly = "anomaly";
    }

    public static class Role {
        private Role() {
        }

        public static final String role_assigned = "role_assigned";
        public static final String role_removed = "role_removed";
        public static final String role_created = "role_created";
        public static final String role_updated = "role_updated";
        public static final String role_deleted = "role_deleted";
    }

    public static class Subteam {
        private Subteam() {
        }

        public static final String user_added_to_usergroup = "user_added_to_usergroup";
        public static final String user_removed_from_usergroup = "user_removed_from_usergroup";
        public static final String default_channel_added_to_usergroup = "default_channel_added_to_usergroup";
        public static final String default_channel_removed_from_usergroup = "default_channel_removed_from_usergroup";
        public static final String role_added_to_usergroup = "role_added_to_usergroup";
        public static final String role_removed_from_usergroup = "role_removed_from_usergroup";
        public static final String role_modified_on_usergroup = "role_modified_on_usergroup";
        public static final String usergroup_added_to_team = "usergroup_added_to_team";
        public static final String usergroup_removed_from_team = "usergroup_removed_from_team";
        public static final String usergroup_add_to_team_enqueued = "usergroup_add_to_team_enqueued";
        public static final String usergroup_remove_from_team_enqueued = "usergroup_remove_from_team_enqueued";
        public static final String usergroup_updated = "usergroup_updated";
        public static final String usergroup_update_enqueued = "usergroup_update_enqueued";
        public static final String usergroup_section_updated = "usergroup_section_updated";
        public static final String user_add_to_usergroup_failed = "user_add_to_usergroup_failed";
        public static final String usergroup_anomaly_event_response_allowlist_changed = "usergroup_anomaly_event_response_allowlist_changed";
        public static final String user_bulk_upload_to_usergroup_started = "user_bulk_upload_to_usergroup_started";
    }

    public static class AccountTypeRole {
        private AccountTypeRole() {
        }

        public static final String permissions_assigned = "permissions_assigned";
        public static final String permissions_removed = "permissions_removed";
    }

    public static class AppApprovalAutomationRule {
        private AppApprovalAutomationRule() {
        }

        public static final String app_allowlist_rule_created = "app_allowlist_rule_created";
        public static final String app_allowlist_rule_updated = "app_allowlist_rule_updated";
        public static final String app_allowlist_rule_activated = "app_allowlist_rule_activated";
        public static final String app_allowlist_rule_deactivated = "app_allowlist_rule_deactivated";
        public static final String app_allowlist_rule_deleted = "app_allowlist_rule_deleted";
        public static final String app_allowlist_rule_reordered = "app_allowlist_rule_reordered";
        public static final String app_allowlist_scopes_rating_updated = "app_allowlist_scopes_rating_updated";
    }

    public static class WorkflowV2 {
        private WorkflowV2() {
        }

        public static final String workflow_v2_published = "workflow_v2_published";
        public static final String workflow_v2_unpublished = "workflow_v2_unpublished";
        public static final String workflow_v2_deleted = "workflow_v2_deleted";
        public static final String workflow_trigger_permission_set = "workflow_trigger_permission_set";
        public static final String workflow_trigger_permission_added = "workflow_trigger_permission_added";
        public static final String workflow_trigger_permission_removed = "workflow_trigger_permission_removed";
        public static final String workflow_trigger_suspicious_keyword = "workflow_trigger_suspicious_keyword";
        public static final String workflow_ai_answer_suspicious_prompt = "workflow_ai_answer_suspicious_prompt";
        public static final String external_auth_oauth2_token_fetched = "external_auth_oauth2_token_fetched";
        public static final String external_auth_oauth2_token_refreshed = "external_auth_oauth2_token_refreshed";
        public static final String external_auth_oauth2_token_deleted = "external_auth_oauth2_token_deleted";
        public static final String workflow_v2_owner_transferred = "workflow_v2_owner_transferred";
    }

    public static class SalesforceMcpServer {
        private SalesforceMcpServer() {
        }

        public static final String salesforce_mcp_server_enabled = "salesforce_mcp_server_enabled";
        public static final String salesforce_mcp_server_disabled = "salesforce_mcp_server_disabled";
        public static final String salesforce_mcp_server_deleted = "salesforce_mcp_server_deleted";
        public static final String salesforce_mcp_server_config_updated = "salesforce_mcp_server_config_updated";
        public static final String salesforce_mcp_server_org_disconnected = "salesforce_mcp_server_org_disconnected";
        public static final String salesforce_mcp_server_org_reconnected = "salesforce_mcp_server_org_reconnected";
        public static final String salesforce_mcp_server_workspace_granted = "salesforce_mcp_server_workspace_granted";
        public static final String salesforce_mcp_server_workspace_revoked = "salesforce_mcp_server_workspace_revoked";
        public static final String salesforce_mcp_server_acl_updated = "salesforce_mcp_server_acl_updated";
        public static final String salesforce_mcp_server_tool_acl_updated = "salesforce_mcp_server_tool_acl_updated";
        public static final String salesforce_mcp_server_tool_default_updated = "salesforce_mcp_server_tool_default_updated";
        public static final String salesforce_mcp_server_tool_permissions_deleted = "salesforce_mcp_server_tool_permissions_deleted";
        public static final String salesforce_mcp_server_install_requested = "salesforce_mcp_server_install_requested";
    }

    public static class Canvas {
        private Canvas() {
        }

        public static final String canvas_access_added = "canvas_access_added";
        public static final String canvas_access_downgraded = "canvas_access_downgraded";
        public static final String canvas_access_revoked = "canvas_access_revoked";
        public static final String canvas_access_upgraded = "canvas_access_upgraded";
        public static final String canvas_created = "canvas_created";
        public static final String canvas_deleted = "canvas_deleted";
        public static final String canvas_downloaded = "canvas_downloaded";
        public static final String canvas_edited = "canvas_edited";
        public static final String canvas_linksharing_disabled = "canvas_linksharing_disabled";
        public static final String canvas_linksharing_enabled = "canvas_linksharing_enabled";
        public static final String canvas_merged = "canvas_merged";
        public static final String canvas_opened = "canvas_opened";
        public static final String canvas_ownership_transferred = "canvas_ownership_transferred";
        public static final String canvas_restored = "canvas_restored";
        public static final String canvas_shared = "canvas_shared";
        public static final String canvas_tombstoned = "canvas_tombstoned";
        public static final String canvas_unshared = "canvas_unshared";
        public static final String canvas_converted_to_template = "canvas_converted_to_template";
        public static final String canvas_template_used = "canvas_template_used";
        public static final String canvas_template_reverted = "canvas_template_reverted";
        public static final String canvas_quip_document_cloned = "canvas_quip_document_cloned";
        public static final String canvas_undeleted = "canvas_undeleted";
        public static final String canvas_restricted_sharing_enabled = "canvas_restricted_sharing_enabled";
        public static final String canvas_restricted_sharing_disabled = "canvas_restricted_sharing_disabled";
        public static final String canvas_converted_to_standalone = "canvas_converted_to_standalone";
        public static final String canvas_quip_migration_undone = "canvas_quip_migration_undone";
        public static final String slack_ai_canvas_content_generated = "slack_ai_canvas_content_generated";
        public static final String canvas_slack_ai_exclusion_enabled = "canvas_slack_ai_exclusion_enabled";
        public static final String canvas_slack_ai_exclusion_disabled = "canvas_slack_ai_exclusion_disabled";
        public static final String canvas_share_limit_reached = "canvas_share_limit_reached";
        public static final String canvas_converted_to_skill = "canvas_converted_to_skill";
        public static final String canvas_skill_reverted = "canvas_skill_reverted";
    }

    public static class Function {
        private Function() {
        }

        public static final String function_distribution_permission_added = "function_distribution_permission_added";
        public static final String function_distribution_permission_removed = "function_distribution_permission_removed";
        public static final String function_distribution_permission_set = "function_distribution_permission_set";
    }

    public static class SalesElevate {
        private SalesElevate() {
        }

        public static final String sales_elevate_workflow_updated = "sales_elevate_workflow_updated";
        public static final String sales_elevate_members_added = "sales_elevate_members_added";
        public static final String sales_elevate_members_removed = "sales_elevate_members_removed";
        public static final String sales_elevate_object_mappings_set = "sales_elevate_object_mappings_set";
        public static final String sales_elevate_object_mappings_updated = "sales_elevate_object_mappings_updated";
        public static final String sales_elevate_notifications_settings_updated = "sales_elevate_notifications_settings_updated";
        public static final String sales_elevate_opportunity_list_settings_updated = "sales_elevate_opportunity_list_settings_updated";
        public static final String sales_elevate_org_connection_added = "sales_elevate_org_connection_added";
        public static final String sales_elevate_org_connection_removed = "sales_elevate_org_connection_removed";
        public static final String sales_elevate_sales_admin_activity_config_changed = "sales_elevate_sales_admin_activity_config_changed";
    }

    public static class NativeDlp {
        private NativeDlp() {
        }

        public static final String native_dlp_rule_created = "native_dlp_rule_created";
        public static final String native_dlp_rule_deactivated = "native_dlp_rule_deactivated";
        public static final String native_dlp_rule_reactivated = "native_dlp_rule_reactivated";
        public static final String native_dlp_rule_edited = "native_dlp_rule_edited";
        public static final String native_dlp_rule_action_applied = "native_dlp_rule_action_applied";
        public static final String native_dlp_violation_deleted = "native_dlp_violation_deleted";
    }

    public static class Template {
        private Template() {
        }

        public static final String template_created = "template_created";
        public static final String template_deleted = "template_deleted";
        public static final String template_provisioned = "template_provisioned";
        public static final String template_collaborator_added = "template_collaborator_added";
        public static final String template_collaborator_removed = "template_collaborator_removed";
        public static final String template_updated = "template_updated";
    }

    public static class List {
        private List() {
        }

        public static final String list_cell_updated = "list_cell_updated";
        public static final String list_column_created = "list_column_created";
        public static final String list_column_updated = "list_column_updated";
        public static final String list_column_deleted = "list_column_deleted";
        public static final String list_column_reverted = "list_column_reverted";
        public static final String list_converted_to_template = "list_converted_to_template";
        public static final String list_created = "list_created";
        public static final String list_deleted = "list_deleted";
        public static final String list_undeleted = "list_undeleted";
        public static final String list_downloaded = "list_downloaded";
        public static final String list_description_updated = "list_description_updated";
        public static final String list_icon_updated = "list_icon_updated";
        public static final String list_opened = "list_opened";
        public static final String list_row_created = "list_row_created";
        public static final String list_row_updated = "list_row_updated";
        public static final String list_row_deleted = "list_row_deleted";
        public static final String list_rows_archived = "list_rows_archived";
        public static final String list_rows_deleted = "list_rows_deleted";
        public static final String list_template_reverted = "list_template_reverted";
        public static final String list_template_status_updated = "list_template_status_updated";
        public static final String list_template_type_updated = "list_template_type_updated";
        public static final String list_title_updated = "list_title_updated";
        public static final String list_todo_mode_updated = "list_todo_mode_updated";
        public static final String list_tombstoned = "list_tombstoned";
        public static final String list_restored = "list_restored";
        public static final String list_view_created = "list_view_created";
        public static final String list_view_updated = "list_view_updated";
        public static final String list_view_deleted = "list_view_deleted";
        public static final String list_access_revoked = "list_access_revoked";
        public static final String list_access_downgraded = "list_access_downgraded";
        public static final String list_access_upgraded = "list_access_upgraded";
        public static final String list_access_added = "list_access_added";
        public static final String list_linksharing_disabled = "list_linksharing_disabled";
        public static final String list_linksharing_enabled = "list_linksharing_enabled";
        public static final String list_ownership_transferred = "list_ownership_transferred";
        public static final String list_shared = "list_shared";
        public static final String list_restricted_sharing_enabled = "list_restricted_sharing_enabled";
        public static final String list_restricted_sharing_disabled = "list_restricted_sharing_disabled";
        public static final String list_rows_undeleted = "list_rows_undeleted";
        public static final String list_default_view_updated = "list_default_view_updated";
        public static final String list_slack_ai_exclusion_enabled = "list_slack_ai_exclusion_enabled";
        public static final String list_slack_ai_exclusion_disabled = "list_slack_ai_exclusion_disabled";
        public static final String list_share_limit_reached = "list_share_limit_reached";
        public static final String list_full_restored = "list_full_restored";
    }

    public static class LegalHold {
        private LegalHold() {
        }

        public static final String legal_hold_policy_created = "legal_hold_policy_created";
        public static final String legal_hold_policy_updated = "legal_hold_policy_updated";
        public static final String legal_hold_policy_released = "legal_hold_policy_released";
        public static final String legal_hold_policy_reactivated = "legal_hold_policy_reactivated";
        public static final String legal_hold_policy_entities_added = "legal_hold_policy_entities_added";
        public static final String legal_hold_policy_entities_deleted = "legal_hold_policy_entities_deleted";
        public static final String legal_hold_policy_exclusion_added = "legal_hold_policy_exclusion_added";
        public static final String legal_hold_policy_exclusion_deleted = "legal_hold_policy_exclusion_deleted";
    }

    public static class SlackFirstCrm {
        private SlackFirstCrm() {
        }

        public static final String contacts_import_initiated = "contacts_import_initiated";
        public static final String contacts_import_completed = "contacts_import_completed";
        public static final String contacts_import_failed = "contacts_import_failed";
        public static final String object_import_initiated = "object_import_initiated";
        public static final String object_import_completed = "object_import_completed";
        public static final String object_import_failed = "object_import_failed";
        public static final String field_created = "field_created";
        public static final String field_updated = "field_updated";
        public static final String field_visibility_updated = "field_visibility_updated";
        public static final String field_deleted = "field_deleted";
        public static final String license_assigned = "license_assigned";
        public static final String license_removed = "license_removed";
        public static final String salesforce_app_uninstalled = "salesforce_app_uninstalled";
    }

    public static class WorkObjectRecord {
        private WorkObjectRecord() {
        }

        public static final String enterprise_search_email_attachment_downloaded = "enterprise_search_email_attachment_downloaded";
    }

    public static class Surface {
        private Surface() {
        }

        public static final String surface_created = "surface_created";
        public static final String surface_shared = "surface_shared";
        public static final String surface_downloaded = "surface_downloaded";
        public static final String surface_opened = "surface_opened";
        public static final String surface_deleted = "surface_deleted";
        public static final String surface_refreshed = "surface_refreshed";
        public static final String surface_edited = "surface_edited";
        public static final String surface_sources_shared = "surface_sources_shared";
        public static final String surface_sources_unshared = "surface_sources_unshared";
    }

    public static class SlackbotTaskToolApproval {
        private SlackbotTaskToolApproval() {
        }

        public static final String slackbot_task_tool_approval_granted = "slackbot_task_tool_approval_granted";
        public static final String slackbot_task_tool_approval_revoked = "slackbot_task_tool_approval_revoked";
    }
}
