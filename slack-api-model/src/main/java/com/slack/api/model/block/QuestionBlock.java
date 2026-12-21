package com.slack.api.model.block;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Asks the user one or more multiple-choice questions and sends their answers to your app.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/question-block">Question block</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionBlock implements LayoutBlock {
    public static final String TYPE = "question";
    private final String type = TYPE;

    /**
     * The questions, which the user answers one at a time. Minimum 1, maximum 10.
     */
    private List<QuestionBlockQuestion> questions;

    /**
     * {@code true} once a user submits. Send it back unchanged so the card stays answered.
     */
    private Boolean submitted;

    /**
     * One entry per question, set by Slack once a user submits. Send it back unchanged.
     */
    private List<QuestionBlockAnswer> answers;

    /**
     * The submitting user's ID. Ignored if an app sets it. Slack sets it when the user submits.
     */
    private String answeredBy;

    /**
     * Section blocks with each question and its options, or its answer once submitted. Ignored; Slack regenerates it
     * on every post or update.
     */
    private List<LayoutBlock> fallback;

    private String blockId;
}
