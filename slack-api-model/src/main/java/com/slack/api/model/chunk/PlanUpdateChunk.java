package com.slack.api.model.chunk;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The `plan_update` chunk is used for updating the title of a plan.
 * <p>
 * https://docs.slack.dev/reference/methods/chat.startStream#plan_update-chunks
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlanUpdateChunk implements Chunk {
    public static final String TYPE = "plan_update";
    private final String type = TYPE;

    private String title;
}
