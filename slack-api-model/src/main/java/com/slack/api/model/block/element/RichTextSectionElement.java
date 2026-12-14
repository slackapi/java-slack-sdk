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
    public static class AttachmentMention implements RichTextElement {
        public static final String TYPE = "attachment_mention";
        private final String type = TYPE;

        /**
         * The app ID that produced the unfurl. Used to fetch the app's profile for use in rendering.
         */
        private String appId;

        /**
         * The encoded channel ID where this attachment lives.
         */
        private String channelId;

        /**
         * The Work Object entity ID when the attachment is a Work Object.
         */
        private String entityId;

        /**
         * Whether the work object supports full size preview.
         */
        private Boolean fullSizePreviewEnabled;

        /**
         * An optional icon name identifier for the attachment (e.g., sf-account, sf-record, sf-list for Salesforce attachments).
         */
        private String iconName;

        /**
         * An optional override of the icon URL. This will typically be used for adding the Work Object product icon,
         * which can be different from the app's icon.
         */
        private String iconUrl;

        /**
         * The product name for the Work Object (e.g., Google Docs, Google Sheets). Used to determine per-product click
         * behavior preferences when the attachment is not available.
         */
        private String productName;

        /**
         * An optional type identifier for the referenced object (e.g., list_view, record for Salesforce attachments).
         */
        private String referenceObjectType;

        /**
         * An object of optional boolean properties that dictate style: {@code bold}, {@code italic},
         * {@code strike}, {@code highlight}, {@code client_highlight}, {@code underline}, and {@code unlink}.
         */
        private LimitedTextStyle style;

        /**
         * Fallback text if attachment not found.
         */
        private String text;

        /**
         * The encoded message timestamp where this attachment lives.
         */
        private String ts;

        /**
         * The URL of the app attachment or entity to reference.
         */
        private String url;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Citation implements RichTextElement {
        public static final String TYPE = "citation";
        private final String type = TYPE;

        /**
         * Details about the cited source. This can be a {@code file}, {@code external}, {@code web},
         * {@code message}, or {@code memory} object.
         */
        private Details details;

        /**
         * Indicates whether the citation was generated by the LLM itself.
         */
        private Boolean fromLlm;

        /**
         * The index of the citation.
         */
        private Integer index;

        /**
         * Indicates whether the citation is a Slack URL.
         */
        private Boolean isSlackUrl;

        /**
         * The display text for the citation.
         */
        private String text;

        /**
         * The URL of the cited source.
         */
        private String url;

        @Data
        @Builder
        @NoArgsConstructor
        @AllArgsConstructor
        public static class Details {
            /**
             * Used with the {@code external} citation type.
             */
            private String appIconUrl;

            /**
             * Used with the {@code external} citation type.
             */
            private String appName;

            /**
             * Used with the {@code message} citation type.
             */
            private String channel;

            /**
             * One of {@code file}, {@code external}, {@code web}, {@code message}, or {@code memory}.
             */
            private String citationType;

            /**
             * Used with the {@code file} citation type.
             */
            private String descriptor;

            /**
             * Used with the {@code web} citation type.
             */
            private String displayName;

            /**
             * Used with the {@code file} citation type.
             */
            private String fileId;

            /**
             * Used with the {@code memory} citation type.
             */
            private String memoryId;

            /**
             * Used with the {@code message} citation type.
             */
            private String messageTs;

            /**
             * Used with the {@code web} citation type.
             */
            private String snippet;

            /**
             * Used with the {@code web} citation type.
             */
            private String title;
        }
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
    public static class CanvasMessageUnfurl implements RichTextElement {
        public static final String TYPE = "canvas_message_unfurl";
        private final String type = TYPE;

        /**
         * The channel the root message was posted in.
         */
        private String rootMessageChannel;

        /**
         * The timestamp of the root message.
         */
        private String rootMessageTs;

        /**
         * An object of optional boolean properties that dictate style: {@code bold}, {@code italic},
         * {@code strike}, {@code highlight}, {@code client_highlight}, and {@code underline}.
         */
        private LimitedTextStyle style;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CanvasUserMention implements RichTextElement {
        public static final String TYPE = "canvas_user_mention";
        private final String type = TYPE;

        /**
         * An object of optional boolean properties that dictate style: {@code bold}, {@code italic},
         * {@code strike}, {@code highlight}, {@code client_highlight}, {@code underline}, and {@code unlink}.
         */
        private LimitedTextStyle style;

        /**
         * The ID of the thread.
         */
        private String threadId;

        /**
         * The ID of the user to mention within canvas content.
         */
        private String userId;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class File implements RichTextElement {
        public static final String TYPE = "file";
        private final String type = TYPE;

        /**
         * The ID of the file to link to.
         */
        private String fileId;

        /**
         * Indicates whether this file element was inserted as a skill invocation.
         */
        private Boolean isSkillInvocation;

        /**
         * An object of optional boolean properties that dictate style: {@code bold}, {@code italic},
         * {@code strike}, {@code highlight}, {@code client_highlight}, {@code underline}, and {@code unlink}.
         */
        private LimitedTextStyle style;

        /**
         * Title of the file.
         */
        private String text;

        /**
         * URL of the file.
         */
        private String url;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ListRecord implements RichTextElement {
        public static final String TYPE = "list_record";
        private final String type = TYPE;

        /**
         * The ID of the Slack list record to link to.
         */
        private String fileId;

        /**
         * The record ID.
         */
        private String recordId;

        /**
         * An object of optional boolean properties that dictate style: {@code bold}, {@code italic},
         * {@code strike}, {@code highlight}, {@code client_highlight}, {@code underline}, and {@code unlink}.
         */
        private LimitedTextStyle style;

        /**
         * Title of the list record.
         */
        private String text;

        /**
         * URL of the list record.
         */
        private String url;

        /**
         * View ID of the list record.
         */
        private String viewId;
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

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SalesforceDataField implements RichTextElement {
        public static final String TYPE = "salesforce_data_field";
        private final String type = TYPE;

        /**
         * The Salesforce field API name.
         */
        private String salesforceFieldApiName;

        /**
         * The Salesforce field label.
         */
        private String salesforceFieldLabel;

        /**
         * When true, display the field label before the field value.
         */
        private Boolean salesforceIncludeFieldLabel;

        /**
         * The ID of the Salesforce record to reference.
         */
        private String salesforceRecordId;

        /**
         * An object of optional boolean properties that dictate style: {@code bold}, {@code italic},
         * {@code strike}, {@code highlight}, {@code client_highlight}, {@code underline}, and {@code unlink}.
         */
        private LimitedTextStyle style;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Tag implements RichTextElement {
        public static final String TYPE = "tag";
        private final String type = TYPE;

        /**
         * The color of the tag. The options for this value are: "gray", "brown", "purple", "indigo", "blue",
         * "green", "yellow", "orange", "red".
         */
        private String color;

        /**
         * An object of optional boolean properties that dictate style: {@code bold}, {@code italic},
         * {@code strike}, {@code highlight}, {@code client_highlight}, {@code underline}, and {@code unlink}.
         */
        private LimitedTextStyle style;

        /**
         * The text displayed in the tag.
         */
        private String text;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WorkObjectMention implements RichTextElement {
        public static final String TYPE = "work_object_mention";
        private final String type = TYPE;

        /**
         * The ID of the app associated with the Work Object.
         */
        private String appId;

        /**
         * The ID of the Work Object entity.
         */
        private String entityId;

        /**
         * Whether the Work Object supports full size preview.
         */
        private Boolean fullSizePreviewEnabled;

        /**
         * Optional product icon URL for the Work Object.
         */
        private String iconUrl;

        /**
         * The product name for the Work Object. Used to determine per-product click behavior preferences.
         */
        private String productName;

        /**
         * An object of optional boolean properties that dictate style: {@code bold}, {@code italic},
         * {@code strike}, {@code highlight}, {@code client_highlight}, {@code unlink}, and {@code underline}.
         */
        private LimitedTextStyle style;

        /**
         * The display text for the Work Object reference.
         */
        private String text;

        /**
         * The URL of the Work Object.
         */
        private String url;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WorkflowMention implements RichTextElement {
        public static final String TYPE = "workflow_mention";
        private final String type = TYPE;

        /**
         * The encoded channel ID where this workflow mention lives.
         */
        private String channelId;

        /**
         * The ID of the function trigger for the workflow.
         */
        private String functionTriggerId;

        /**
         * An object of optional boolean properties that dictate style: {@code bold}, {@code italic},
         * {@code strike}, {@code highlight}, {@code client_highlight}, {@code unlink}, and {@code underline}.
         */
        private LimitedTextStyle style;

        /**
         * The display text for the workflow link.
         */
        private String text;

        /**
         * The encoded message timestamp where this workflow mention lives.
         */
        private String ts;

        /**
         * URL of the workflow.
         */
        private String url;

        /**
         * The ID of the workflow to link to.
         */
        private String workflowId;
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
