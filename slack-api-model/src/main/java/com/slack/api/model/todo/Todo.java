package com.slack.api.model.todo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * https://docs.slack.dev/reference/methods/todos.list
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Todo {
    private String channelId;
    private Long dateCompleted;
    private Long dateCreated;
    private Long dateDue;
    private Long dateSnoozedUntil;
    private String id;
    private String messageTs;
    private String permalink;
    private String sourceType;
    private String status;
    private String title;
}
