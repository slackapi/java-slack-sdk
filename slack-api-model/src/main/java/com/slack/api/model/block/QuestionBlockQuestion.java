package com.slack.api.model.block;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * A multiple-choice question in a {@link QuestionBlock}.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/question-block#question-fields">Question block</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionBlockQuestion {
    /**
     * The question to ask, up to 500 characters. Each question must be unique within the block, since your app
     * receives the answers keyed by question text.
     */
    private String question;

    /**
     * A short label shown above the question, up to 30 characters, e.g., {@code Environment}. Each header must be
     * unique within the block.
     */
    private String header;

    /**
     * An array of 2-10 options. Each option's {@code label} must be unique within the question. The user can also type
     * their own answer in an Other option that's added to every question.
     */
    private List<QuestionBlockOption> options;

    /**
     * Whether the user can choose more than one option. Defaults to {@code false}.
     */
    private Boolean multiSelect;
}
