package com.slack.api.methods.request.slackbot.skills;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/slackbot.skills.list
 */
@Data
@Builder
public class SlackbotSkillsListRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * `library`: skills enabled for the caller, including auto-enabled skills and skills from skill sets. `owned`: skills the caller created. `catalog`: the organization's official skills.
     * Acceptable values: `library`, `owned`, `catalog`
     */
    private String filter;

    /**
     * Only return skills in this category.
     */
    private String category;

    /**
     * Paginate through collections of data by setting the `cursor` parameter to a `next_cursor` attribute returned by a previous request's `response_metadata`. Must be used with the same `filter` and `category`.
     */
    private String cursor;

    /**
     * The maximum number of skills to return. Fewer may be returned even when more remain.
     */
    private Integer limit;

    /**
     * Only return skills in this custom category from the caller's organization. Requires custom categories to be enabled for the caller. Cannot be combined with `category`.
     */
    private String customCategoryId;

    /**
     * Encoded ID of an agent app. Returns only the skills the caller turned on for that agent, instead of the caller's own library. `filter` must be `library` (the default). A token issued to an app can only pass that app's own ID. Seamless user tokens can't pass `app_id`.
     */
    private String appId;

}
