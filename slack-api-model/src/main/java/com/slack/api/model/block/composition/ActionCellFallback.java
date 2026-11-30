package com.slack.api.model.block.composition;

/**
 * Specific interface to make an {@link ActionCellObject}'s fallback type-safe,
 * because the fallback can only be a {@link RawTextObject} or a {@link RawNumberObject}.
 *
 * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/data-table-block">Data table block</a>
 */
public interface ActionCellFallback {

    String getType();

}
