package com.slack.api.model.block.element;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * https://docs.slack.dev/changelog/2019/09/01/what-they-see-is-what-you-get-and-more-and-less
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class RichTextSectionElement extends BlockElement implements RichTextElement {
    public static final String TYPE = "rich_text_section";
    private final String type = TYPE;
    @Builder.Default
    private List<RichTextElement> elements = new ArrayList<>();

    // -------------------------------
    // Elements
    // -------------------------------

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Text implements RichTextElement {
        public static final String TYPE = "text";
        private final String type = TYPE;
        private String text;
        private TextStyle style;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Link implements RichTextElement {
        public static final String TYPE = "link";
        private final String type = TYPE;
        private String url;
        private String text;
        private Boolean unsafe;
        private TextStyle style;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Date implements RichTextElement {
        public static final String TYPE = "date";
        private final String type = TYPE;
        private Integer timestamp;
        private String format;
        private TextStyle style;
        private String url;
        private String fallback;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Channel implements RichTextElement {
        public static final String TYPE = "channel";
        private final String type = TYPE;
        private String channelId; // C12345678
        private LimitedTextStyle style;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class User implements RichTextElement {
        public static final String TYPE = "user";
        private final String type = TYPE;
        private String userId; // W12345678
        private LimitedTextStyle style;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Emoji implements RichTextElement {
        public static final String TYPE = "emoji";
        private final String type = TYPE;
        private String name;
        private Integer skinTone;
        private LimitedTextStyle style;
        private String unicode;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Team implements RichTextElement {
        public static final String TYPE = "team";
        private final String type = TYPE;
        private String teamId;
        private LimitedTextStyle style;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserGroup implements RichTextElement {
        public static final String TYPE = "usergroup";
        private final String type = TYPE;
        private String usergroupId;
        private LimitedTextStyle style;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Broadcast implements RichTextElement {
        public static final String TYPE = "broadcast";
        private final String type = TYPE;
        private String range; // channel, here, everyone
        private LimitedTextStyle style;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Color implements RichTextElement {
        public static final String TYPE = "color";
        private final String type = TYPE;
        private String value;
        private LimitedTextStyle style;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Canvas implements RichTextElement {
        public static final String TYPE = "canvas";
        private final String type = TYPE;
        private String fileId;

        /**
         * Whether the title should be hidden.
         */
        private Boolean hideTitle;

        /**
         * True when this canvas element was inserted as a skill invocation.
         */
        private Boolean isSkillInvocation;

        /**
         * What the canvas is labeled.
         */
        private String label;

        /**
         * The section ID.
         */
        private String sectionId;

        /**
         * An object of optional boolean properties that dictate style: {@code bold}, {@code italic},
         * {@code strike}, {@code highlight}, {@code client_highlight}, {@code underline}, and {@code unlink}.
         */
        private LimitedTextStyle style;

        /**
         * Title of the canvas.
         */
        private String text;

        /**
         * URL of the canvas.
         */
        private String url;

        public Canvas(String fileId) {
            this(fileId, null, null, null, null, null, null, null);
        }
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MessageMention implements RichTextElement {
        public static final String TYPE = "message_mention";
        private final String type = TYPE;

        /**
         * ID of the author of the message.
         */
        private String authorId;

        /**
         * The ID of the channel containing the message.
         */
        private String channelId;

        /**
         * The timestamp of the message to link to.
         */
        private String messageTs;

        /**
         * An object of optional boolean properties that dictate style: {@code bold}, {@code italic},
         * {@code strike}, {@code highlight}, {@code client_highlight}, {@code underline}, and {@code unlink}.
         */
        private LimitedTextStyle style;

        /**
         * Text representing the message.
         */
        private String text;

        /**
         * Timestamp of when the message mention occurred.
         */
        private String threadTs;

        /**
         * URL of the message.
         */
        private String url;
    }

    // -------------------------------

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TextStyle {
        private boolean bold;
        private boolean italic;
        private boolean strike;
        private boolean highlight;
        private boolean clientHighlight;
        private boolean underline;
        private boolean unlink;
        private boolean code;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LimitedTextStyle {
        private boolean bold;
        private boolean italic;
        private boolean strike;
        private boolean highlight;
        private boolean clientHighlight;
        private boolean underline;
        private boolean unlink;
    }

}
