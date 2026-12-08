package com.slack.api.model.chunk;

import com.slack.api.model.block.composition.SlackIconObject;
import com.slack.api.model.block.element.UrlSourceElement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * The `task_update` chunk is used for displaying task progress in a timeline-style UI.
 * <p>
 * https://docs.slack.dev/reference/methods/chat.startStream#task_update-chunks
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskUpdateChunk implements Chunk {
    public static final String TYPE = "task_update";
    private final String type = TYPE;

    private String id;
    private String title;
    private Boolean hideTitle;
    private SlackIconObject icon;
    private String status;
    private String details;
    private String output;
    private List<UrlSourceElement> sources;
}
