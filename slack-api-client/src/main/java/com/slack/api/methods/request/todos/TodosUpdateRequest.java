package com.slack.api.methods.request.todos;

import com.slack.api.methods.SlackApiRequest;
import lombok.Builder;
import lombok.Data;

/**
 * https://docs.slack.dev/reference/methods/todos.update
 */
@Data
@Builder
public class TodosUpdateRequest implements SlackApiRequest {

    /**
     * Authentication token bearing required scopes. Tokens should be passed as an HTTP Authorization header or alternatively, as a POST parameter.
     */
    private String token;

    /**
     * The to-do to update, as returned in the `id` field of an `todos.list` entry.
     */
    private String todoId;

    /**
     * New status for the to-do. `snoozed` also requires `date_snoozed_until`. `pending` un-completes a completed to-do and wakes a snoozed one. Omit to leave the status unchanged.
     * Acceptable values: `pending`, `completed`, `snoozed`
     */
    private String status;

    /**
     * New plain-text title, up to 500 characters. Only a manual to-do (`source_type` of `manual`) carries a title of its own; a message- or file-sourced to-do takes its title from the source message or file, so passing `title` for one returns `title_not_editable`. Omit to leave the title unchanged.
     */
    private String title;

    /**
     * New due date as a Unix timestamp in seconds. Pass `0` to clear the due date: the to-do stays a to-do and keeps appearing in `todos.list`, just without a `date_due` (stored as `date_due` equal to `date_created`). Omit to leave the due date unchanged.
     */
    private Long dateDue;

    /**
     * Unix timestamp in seconds for when a snoozed to-do resurfaces. Required when `status` is `snoozed`. On its own, without a `status`, it re-snoozes an already snoozed to-do to a new time. Ignored when `status` is `pending` (which wakes the to-do) or `completed`.
     */
    private Long dateSnoozedUntil;

}
