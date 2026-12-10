package com.slack.api.model.block.composition;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * https://docs.slack.dev/messaging/migrating-outmoded-message-compositions-to-blocks
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(doNotUseGetters = true)
@ToString(doNotUseGetters = true)
public class OptionObject {

    /**
     * A text object that defines the text shown in the option on the menu.
     * Overflow, select, and multi-select menus can only use plain_text objects,
     * while radio buttons and checkboxes can use mrkdwn text objects.
     * Maximum length for the text in this field is 75 characters.
     */
    private TextObject text;

    /**
     * The string value that will be passed to your app when this option is chosen.
     * Maximum length for this field is 75 characters.
     */
    private String value;

    /**
     * A plain_text text object that defines a line of descriptive text shown below
     * the text field beside a single selectable item in a select menu, multi-select
     * menu, checkbox group, radio button group, or overflow menu. Checkbox group and
     * radio button group items can also use mrkdwn formatting.
     * Maximum length for the text within this field is 75 characters.
     */
    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private TextObject description;

    /**
     * A URL to load in the user's browser when the option is clicked.
     * The url attribute is only available in overflow menus.
     * https://docs.slack.dev/reference/block-kit/block-elements/overflow-menu-element
     * <p>
     * Maximum length for this field is 3000 characters.
     * If you're using url, you'll still receive an interaction payload and will need to send an acknowledgement response.
     * A URL to load in the user's browser when the option is clicked.
     */
    private String url;

    public OptionObject(TextObject text, String value, PlainTextObject description, String url) {
        this(text, value, (TextObject) description, url);
    }

    /**
     * Returns the description as a plain_text object. A mrkdwn description keeps its text but loses its formatting.
     *
     * @deprecated Use {@link #getDescriptionTextObject()}, which returns a mrkdwn description as a
     * {@link MarkdownTextObject}.
     */
    @Deprecated
    public PlainTextObject getDescription() {
        if (description == null || description instanceof PlainTextObject) {
            return (PlainTextObject) description;
        }
        return PlainTextObject.builder().text(description.getText()).build();
    }

    /**
     * Returns the description as a plain_text or mrkdwn text object.
     */
    public TextObject getDescriptionTextObject() {
        return description;
    }

    public void setDescription(PlainTextObject description) {
        this.description = description;
    }

    public void setDescription(TextObject description) {
        this.description = description;
    }

    public static class OptionObjectBuilder {
        public OptionObjectBuilder description(PlainTextObject description) {
            this.description = description;
            return this;
        }

        public OptionObjectBuilder description(TextObject description) {
            this.description = description;
            return this;
        }
    }
}
