package com.slack.api.model.block;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A single segment of a pie chart within a {@link DataVisualizationChart}.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/data-visualization-block">Data visualization block</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DataVisualizationSegment {
    /**
     * Display name for this slice, shown in the legend and on hover. Maximum of 20 characters.
     */
    private String label;

    /**
     * Numeric weight of this slice. Must be greater than 0. Rendered percentage is the value divided by the sum
     * of all segment values.
     */
    private Double value;
}
