package com.slack.api.methods.response.admin.analytics.slackbot;

import com.slack.api.methods.SlackApiTextResponse;
import com.slack.api.model.ResponseMetadata;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AdminAnalyticsSlackbotSkillsResponse implements SlackApiTextResponse {

    private boolean ok;
    private String warning;
    private String error;
    private String needed;
    private String provided;
    private transient Map<String, List<String>> httpResponseHeaders;

    private String date;
    private AvailableDateRange availableDateRange;
    private List<SkillUsage> skillUsage;
    private ResponseMetadata responseMetadata;

    @Data
    public static class AvailableDateRange {
        private String startDate;
        private String endDate;
    }

    @Data
    public static class SkillUsage {
        private String date;
        private String enterpriseId;
        private String userId;
        private String emailAddress;
        private List<Skill> skills;
    }

    @Data
    public static class Skill {
        private String id;
        private String name;
        private Integer useCount;
        private Integer addedCount;
        private Integer sharedCount;
    }
}
