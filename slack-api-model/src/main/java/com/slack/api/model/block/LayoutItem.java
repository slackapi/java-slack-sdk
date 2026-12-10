package com.slack.api.model.block;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * An item in a {@link LayoutRow} of a {@link LayoutGridBlock}.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/layout-block">Layout block</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LayoutItem {
    /**
     * The child block rendered in this layout item. Must be an allowed child block type. Therefore,
     * the number of child blocks per layout block allowed is 15 (5 layout rows × 3 layout items).
     */
    private LayoutBlock block;

    /**
     * One of {@code narrow}, {@code standard} (default), or {@code wide}. Refer to how items share space.
     */
    private String width;

    /**
     * One of {@code start}, {@code center}, or {@code end}. Omit for default fill behavior.
     */
    private String horizontalAlignment;
}
