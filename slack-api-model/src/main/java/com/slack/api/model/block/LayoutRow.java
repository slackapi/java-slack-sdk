package com.slack.api.model.block;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * A row of a {@link LayoutGridBlock}. A row has no other properties. Row-level alignment is not
 * supported; alignment is set per item.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/layout-block">Layout block</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LayoutRow {
    /**
     * Can be from 1–3 layout item objects, rendered horizontally in order.
     */
    @Builder.Default
    private List<LayoutItem> items = new ArrayList<>();
}
