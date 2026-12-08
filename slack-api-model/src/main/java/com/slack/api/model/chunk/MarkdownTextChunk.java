package com.slack.api.model.chunk;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The `markdown_text` chunk is used for streaming text content with markdown formatting support.
 * <p>
 * https://docs.slack.dev/reference/methods/chat.startStream#markdown_text-chunks
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MarkdownTextChunk implements Chunk {
    public static final String TYPE = "markdown_text";
    private final String type = TYPE;

    private String text;
}
