package com.slack.api.model.chunk;

import com.slack.api.model.block.LayoutBlock;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * The `blocks` chunk is used for passing an array of blocks within a message.
 * <p>
 * https://docs.slack.dev/reference/methods/chat.startStream#blocks-chunks
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BlocksChunk implements Chunk {
    public static final String TYPE = "blocks";
    private final String type = TYPE;

    private List<LayoutBlock> blocks;
}
