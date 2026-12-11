package com.slack.api.model.kotlin_extension.block.element

import com.slack.api.model.block.element.RichTextPreformattedElement
import com.slack.api.model.kotlin_extension.block.BlockLayoutBuilder
import com.slack.api.model.kotlin_extension.block.Builder
import com.slack.api.model.kotlin_extension.block.composition.container.MultiRichTextObjectContainer
import com.slack.api.model.kotlin_extension.block.composition.dsl.RichTextObjectDsl

@BlockLayoutBuilder
class RichTextPreformattedElementBuilder private constructor(
    private val elementsContainer: MultiRichTextObjectContainer
) : Builder<RichTextPreformattedElement>, RichTextObjectDsl by elementsContainer {
    private var border: Int? = null
    private var language: String? = null

    constructor() : this(MultiRichTextObjectContainer())

    /**
     * An array of rich text elements.
     *
     * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/rich-text-block#rich_text_preformatted">Rich text preformatted element documentation</a>
     */
    fun elements(builder: RichTextObjectDsl.() -> Unit) {
        elementsContainer.apply(builder)
    }

    /**
     * Number of pixels of border thickness.
     *
     * @see <a href="https://docs.slack.dev/reference/block-kit/blocks/rich-text-block#rich_text_preformatted">Rich text preformatted element documentation</a>
     */
    fun border(border: Int) {
        this.border = border
    }

    /**
     * The language of the code block, used for syntax highlighting (e.g., `"python"`, `"javascript"`, `"json"`).
     *
     * @see <a href="https://docs.slack.dev/reference/block-kit/block-elements/rich-text-preformatted-element">Rich text preformatted element documentation</a>
     */
    fun language(language: String) {
        this.language = language
    }

    override fun build(): RichTextPreformattedElement {
        return RichTextPreformattedElement.builder()
            .elements(elementsContainer.underlying)
            .border(border)
            .language(language)
            .build()
    }
}
