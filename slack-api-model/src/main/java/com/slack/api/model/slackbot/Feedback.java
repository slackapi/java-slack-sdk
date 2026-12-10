package com.slack.api.model.slackbot;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * https://docs.slack.dev/reference/methods/slackbot.feedback.list
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Feedback {
    private String conversationId;
    private Long dateCreated;
    private List<String> feedbackSelections;
    private List<Message> messages;
    private String messagesStatus;
    private String rating;
    private String teamId;
    private String uniqueId;
    private String userComments;
    private String userId;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Message {
        private String role;
        private String text;
    }
}
