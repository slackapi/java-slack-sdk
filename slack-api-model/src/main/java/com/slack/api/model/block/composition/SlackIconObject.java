package com.slack.api.model.block.composition;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Defines an object containing Slack icon information to be used in a card block or task card block.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/composition-objects/slack-icon-object">document</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SlackIconObject {
    public static final String TYPE = "icon";
    private final String type = TYPE;

    /**
     * The name of the built-in Slack icon.
     */
    private String name;
}
