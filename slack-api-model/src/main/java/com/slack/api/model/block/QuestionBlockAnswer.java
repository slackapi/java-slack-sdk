package com.slack.api.model.block;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * The answer to a {@link QuestionBlockQuestion} that Slack records on a {@link QuestionBlock} once a user submits.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/question-block#after-submit">Question block</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionBlockAnswer {
    /**
     * The text of the question this answers.
     */
    private String question;

    /**
     * The user's answer: the chosen option's {@code label}, the chosen labels joined with a comma and a space, or
     * {@code Other:} followed by the user's text. A skipped question has an empty string.
     */
    private String answer;

    /**
     * The {@code header} of the question this answers.
     */
    private String header;

    /**
     * The {@code label} of each chosen option.
     */
    private List<String> selectedOptions;

    /**
     * The answer the user typed in the Other option.
     */
    private String otherText;
}
