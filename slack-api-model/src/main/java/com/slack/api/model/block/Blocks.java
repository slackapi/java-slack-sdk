package com.slack.api.model.block;

import com.slack.api.model.ModelConfigurator;
import com.slack.api.model.block.element.BlockElement;

import java.util.Arrays;
import java.util.List;

public class Blocks {

    private Blocks() {
    }

    public static List<LayoutBlock> asBlocks(LayoutBlock... blocks) {
        return Arrays.asList(blocks);
    }

    // ActionsBlock

    public static ActionsBlock actions(ModelConfigurator<ActionsBlock.ActionsBlockBuilder> configurator) {
        return configurator.configure(ActionsBlock.builder()).build();
    }

    public static ActionsBlock actions(List<BlockElement> elements) {
        return ActionsBlock.builder().elements(elements).build();
    }

    public static ActionsBlock actions(String blockId, List<BlockElement> elements) {
        return ActionsBlock.builder().blockId(blockId).elements(elements).build();
    }

    // ContextBlock

    public static ContextBlock context(ModelConfigurator<ContextBlock.ContextBlockBuilder> configurator) {
        return configurator.configure(ContextBlock.builder()).build();
    }

    public static ContextBlock context(List<ContextBlockElement> elements) {
        return ContextBlock.builder().elements(elements).build();
    }

    public static ContextBlock context(String blockId, List<ContextBlockElement> elements) {
        return ContextBlock.builder().blockId(blockId).elements(elements).build();
    }

    // ContextActionsBlock

    public static ContextActionsBlock contextActions(ModelConfigurator<ContextActionsBlock.ContextActionsBlockBuilder> configurator) {
        return configurator.configure(ContextActionsBlock.builder()).build();
    }

    public static ContextActionsBlock contextActions(List<ContextActionsBlockElement> elements) {
        return ContextActionsBlock.builder().elements(elements).build();
    }

    public static ContextActionsBlock contextActions(String blockId, List<ContextActionsBlockElement> elements) {
        return ContextActionsBlock.builder().blockId(blockId).elements(elements).build();
    }

    // DividerBlock

    public static DividerBlock divider(ModelConfigurator<DividerBlock.DividerBlockBuilder> configurator) {
        return configurator.configure(DividerBlock.builder()).build();
    }

    public static DividerBlock divider(String blockId) {
        return DividerBlock.builder().blockId(blockId).build();
    }

    public static DividerBlock divider() {
        return DividerBlock.builder().build();
    }

    // HeaderBlock

    public static HeaderBlock header(ModelConfigurator<HeaderBlock.HeaderBlockBuilder> configurator) {
        return configurator.configure(HeaderBlock.builder()).build();
    }

    // CallBlock

    public static CallBlock call(ModelConfigurator<CallBlock.CallBlockBuilder> configurator) {
        return configurator.configure(CallBlock.builder()).build();
    }

    // FileBlock

    public static FileBlock file(ModelConfigurator<FileBlock.FileBlockBuilder> configurator) {
        return configurator.configure(FileBlock.builder()).build();
    }

    // ImageBlock

    public static ImageBlock image(ModelConfigurator<ImageBlock.ImageBlockBuilder> configurator) {
        return configurator.configure(ImageBlock.builder()).build();
    }

    // InputBlock

    public static InputBlock input(ModelConfigurator<InputBlock.InputBlockBuilder> configurator) {
        return configurator.configure(InputBlock.builder()).build();
    }

    // MarkdownBlock

    public static MarkdownBlock markdown(ModelConfigurator<MarkdownBlock.MarkdownBlockBuilder> configurator) {
        return configurator.configure(MarkdownBlock.builder()).build();
    }

    // RichTextBlock

    public static RichTextBlock richText(ModelConfigurator<RichTextBlock.RichTextBlockBuilder> configurator) {
        return configurator.configure(RichTextBlock.builder()).build();
    }

    // SectionBlock

    public static SectionBlock section(ModelConfigurator<SectionBlock.SectionBlockBuilder> configurator) {
        return configurator.configure(SectionBlock.builder()).build();
    }

    // VideoBlock
    public static VideoBlock video(ModelConfigurator<VideoBlock.VideoBlockBuilder> configurator) {
        return configurator.configure(VideoBlock.builder()).build();
    }

    // ShareShortcutBlock
    public static ShareShortcutBlock shareShortcut() {
        return ShareShortcutBlock.builder().build();
    }

    // AlertBlock

    public static AlertBlock alert(ModelConfigurator<AlertBlock.AlertBlockBuilder> configurator) {
        return configurator.configure(AlertBlock.builder()).build();
    }

    // AuthProviderBlock

    public static AuthProviderBlock authProvider(ModelConfigurator<AuthProviderBlock.AuthProviderBlockBuilder> configurator) {
        return configurator.configure(AuthProviderBlock.builder()).build();
    }

    // CardBlock

    public static CardBlock card(ModelConfigurator<CardBlock.CardBlockBuilder> configurator) {
        return configurator.configure(CardBlock.builder()).build();
    }

    // CarouselBlock

    public static CarouselBlock carousel(ModelConfigurator<CarouselBlock.CarouselBlockBuilder> configurator) {
        return configurator.configure(CarouselBlock.builder()).build();
    }

    // ContainerBlock

    public static ContainerBlock container(ModelConfigurator<ContainerBlock.ContainerBlockBuilder> configurator) {
        return configurator.configure(ContainerBlock.builder()).build();
    }

    // DataTableBlock

    public static DataTableBlock dataTable(ModelConfigurator<DataTableBlock.DataTableBlockBuilder> configurator) {
        return configurator.configure(DataTableBlock.builder()).build();
    }

    // DataVisualizationBlock

    public static DataVisualizationBlock dataVisualization(ModelConfigurator<DataVisualizationBlock.DataVisualizationBlockBuilder> configurator) {
        return configurator.configure(DataVisualizationBlock.builder()).build();
    }

    // LayoutGridBlock

    public static LayoutGridBlock layout(ModelConfigurator<LayoutGridBlock.LayoutGridBlockBuilder> configurator) {
        return configurator.configure(LayoutGridBlock.builder()).build();
    }

    // PlanBlock

    public static PlanBlock plan(ModelConfigurator<PlanBlock.PlanBlockBuilder> configurator) {
        return configurator.configure(PlanBlock.builder()).build();
    }

    // QuestionBlock

    public static QuestionBlock question(ModelConfigurator<QuestionBlock.QuestionBlockBuilder> configurator) {
        return configurator.configure(QuestionBlock.builder()).build();
    }

    // TableBlock

    public static TableBlock table(ModelConfigurator<TableBlock.TableBlockBuilder> configurator) {
        return configurator.configure(TableBlock.builder()).build();
    }

    // TaskCardBlock

    public static TaskCardBlock taskCard(ModelConfigurator<TaskCardBlock.TaskCardBlockBuilder> configurator) {
        return configurator.configure(TaskCardBlock.builder()).build();
    }

}
