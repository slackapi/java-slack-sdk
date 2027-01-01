package com.slack.api.model.block;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A choice for a {@link QuestionBlockQuestion}.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/question-block#option-fields">Question block</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionBlockOption {
    /**
     * The text of the option, up to 75 characters.
     */
    private String label;

    /**
     * A second line of text under the label that explains the option, up to 200 characters.
     */
    private String description;

    /**
     * Text shown in a code-style panel under the option while selected, such as a snippet of the change, up to 2000
     * characters.
     */
    private String preview;
}
