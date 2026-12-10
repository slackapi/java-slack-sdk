package com.slack.api.model.block;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * The axis configuration of a bar, area, or line {@link DataVisualizationChart}.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/data-visualization-block">Data visualization block</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DataVisualizationAxisConfig {
    /**
     * Category labels for the x-axis. Defines valid labels and their left-to-right display order. Each category
     * label has a maximum of 20 characters.
     */
    private List<String> categories;

    /**
     * Descriptive title displayed below the x-axis (e.g., "Time of Day"). Maximum of 50 characters.
     */
    private String xLabel;

    /**
     * Descriptive title displayed beside the y-axis (e.g., "Latency (ms)"). Maximum of 50 characters.
     */
    private String yLabel;
}
