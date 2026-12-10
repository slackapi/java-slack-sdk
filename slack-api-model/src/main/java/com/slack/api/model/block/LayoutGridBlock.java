package com.slack.api.model.block;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * The layout block arranges other blocks into a grid of rows and side-by-side items so that a single
 * message or view can present structured, multi-column content rather than one vertical stack.
 *
 * <p>Its JSON {@code type} is {@code layout}. The class is named {@code LayoutGridBlock} because
 * {@link LayoutBlock} is the interface every block implements.</p>
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/layout-block">Layout block</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LayoutGridBlock implements LayoutBlock {
    public static final String TYPE = "layout";
    private final String type = TYPE;

    /**
     * Describes the layout block. Maximum 150 characters. Shown above the grid only when
     * {@code is_label_visible} is {@code true}, and carries no heading semantics. A layout block's
     * contribution to the enclosing surface's block and character limits includes its {@code label}
     * plus every nested child block, so a dense layout consumes proportionally more of the surface
     * budget. Refer to accessibility considerations.
     */
    private String label;

    /**
     * Array of layout row objects. Minimum 1, maximum 5.
     */
    private List<LayoutRow> rows;

    /**
     * When set to {@code true}, renders the {@code label} as bold text above the grid. Defaults to {@code false}.
     */
    private Boolean isLabelVisible;

    /**
     * One of {@code none} (default), {@code rows}, or {@code outer}. Refer to how items share space.
     */
    private String gridLines;

    /**
     * Stable top-level blocks rendered by clients that don't support layout blocks. Optional on input;
     * always present on output, as an empty array when you supply none.
     */
    private List<LayoutBlock> fallback;

    /**
     * A unique identifier for a block. If not specified, a {@code block_id} will be generated.
     */
    private String blockId;
}
