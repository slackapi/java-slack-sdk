package com.slack.api.model.block;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * A single data series of a bar, area, or line chart within a {@link DataVisualizationChart}.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/data-visualization-block">Data visualization block</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DataVisualizationSeries {
    /**
     * Human-readable identifier displayed in the chart legend. Must be unique across all series in the same chart.
     * Maximum 20 characters.
     */
    private String name;

    /**
     * Ordered data points. Min 1, max 20. Must contain exactly one entry for every label in
     * {@code axis_config.categories}.
     */
    private List<DataVisualizationDataPoint> data;
}
