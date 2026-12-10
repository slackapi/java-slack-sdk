package com.slack.api.model.block;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A single data point of a {@link DataVisualizationSeries}.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/data-visualization-block">Data visualization block</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DataVisualizationDataPoint {
    /**
     * The x-axis category this point belongs to. Must match one of the values in {@code axis_config.categories}.
     * Maximum of 20 characters.
     */
    private String label;

    /**
     * Numeric y-axis value. Negative values are permitted.
     */
    private Double value;
}
