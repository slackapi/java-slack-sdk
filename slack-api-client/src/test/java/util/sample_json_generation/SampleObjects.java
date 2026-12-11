package util.sample_json_generation;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.slack.api.model.*;
import com.slack.api.model.admin.AppIcons;
import com.slack.api.model.block.*;
import com.slack.api.model.block.composition.*;
import com.slack.api.model.block.element.*;
import com.slack.api.model.list.*;
import com.slack.api.model.manifest.AppManifest;
import com.slack.api.util.json.GsonFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.*;

import static com.slack.api.model.block.Blocks.*;
import static com.slack.api.model.block.composition.BlockCompositions.*;
import static com.slack.api.model.block.element.BlockElements.*;
import static util.ObjectInitializer.initProperties;

public class SampleObjects {

    private static final Logger LOGGER = LoggerFactory.getLogger(SampleObjects.class);

    private SampleObjects() {
    }

    public static class Json {
        private Json() {
        }

        public static List<JsonElement> Attachments = new ArrayList<>();

        static {
            try {
                for (Attachment attachment : SampleObjects.Attachments) {
                    Attachments.add(GsonFactory.createSnakeCase().toJsonTree(attachment));
                }
            } catch (Exception e) {
                LOGGER.error("Failed to set up sample objects", e);
            }
        }

        private static List<OptionObject> Options = Arrays.asList(initProperties(
                OptionObject.builder().text(plainText("")).description(plainText("")).build()
        ));
        private static List<OptionGroupObject> OptionGroups = Arrays.asList(initProperties(
                OptionGroupObject.builder().options(Options).label(plainText("")).build()
        ));

        public static List<JsonElement> SectionBlocksWithAccessory = new ArrayList<>();

        static {
            for (BlockElement element : BlockElements) {
                SectionBlocksWithAccessory.add(GsonFactory.createSnakeCase().toJsonTree(initProperties(
                        SectionBlock.builder()
                                .accessory(element)
                                .text(TextObject)
                                .fields(SectionBlockFieldElements)
                                .build())));
            }
        }

        public static List<JsonElement> InputBlocks = new ArrayList<>();

        static {
            for (BlockElement element : BlockElements) {
                InputBlocks.add(GsonFactory.createSnakeCase().toJsonTree(initProperties(
                        InputBlock.builder()
                                .element(element)
                                .hint(TextObject)
                                .label(TextObject)
                                .build())));
            }
        }

        // This list object is used for generating comprehensive blocks for generating JSON data.
        public static List<JsonElement> Blocks = initBlocks();

        private static List<JsonElement> initBlocks() {
            List<JsonElement> blocks = new ArrayList<>();
            Gson gson = GsonFactory.createSnakeCase();

            CallBlock.CallData callData = initProperties(new CallBlock.CallData());
            CallBlock.Call call = initProperties(new CallBlock.Call());
            call.setAllParticipants(Arrays.asList(initProperties(new CallParticipant())));
            call.setActiveParticipants(Arrays.asList(initProperties(new CallParticipant())));
            call.setAppIconUrls(initProperties(new AppIcons()));
            call.setChannels(Arrays.asList(""));
            callData.setV1(call);
            CallBlock callBlock = CallBlock.builder().call(initProperties(callData)).build();

            PlainTextObject textObject = initProperties(new PlainTextObject());

            HeaderBlock headerBlock = initProperties(new HeaderBlock());
            headerBlock.setText(textObject);

            ImageBlock imageBlock = initProperties(ImageBlock.builder().build());
            imageBlock.setTitle(textObject);
            imageBlock.setSlackFile(initProperties(SlackFileObject.builder().build()));

            blocks.addAll(
                    Arrays.asList(
                            gson.toJsonTree(initProperties(ActionsBlock.builder().elements(BlockElements).build())),
                            gson.toJsonTree(initProperties(ContextBlock.builder().elements(ContextBlockElements).build())),
                            gson.toJsonTree(initProperties(callBlock)),
                            gson.toJsonTree(initProperties(DividerBlock.builder().build())),
                            gson.toJsonTree(initProperties(FileBlock.builder().file(FileObject).build())),
                            gson.toJsonTree(headerBlock),
                            gson.toJsonTree(imageBlock),
                            gson.toJsonTree(initProperties(video(v -> v.description(TextObject).title(TextObject)))),
                            gson.toJsonTree(RichTextBlock),
                            gson.toJsonTree(initProperties(ShareShortcutBlock.builder().appCollaborators(Arrays.asList("")).build()))
                    )
            );

            blocks.addAll(SectionBlocksWithAccessory);
            blocks.addAll(InputBlocks);
            return blocks;
        }
    }

    public static PlainTextObject TextObject = initProperties(PlainTextObject.builder().build());

    public static OptionObject Option = initProperties(OptionObject.builder()
            .text(TextObject)
            .description(PlainTextObject.builder().build())
            .build());

    public static ConfirmationDialogObject Confirm = ConfirmationDialogObject.builder().text(TextObject).build();
    public static WorkflowObject Workflow = WorkflowObject.builder()
            .trigger(WorkflowObject.Trigger.builder()
                    .url("")
                    .customizableInputParameters(Arrays.asList(WorkflowObject.Trigger.InputParameter.builder().name("").value("").build()))
                    .build())
            .build();

    public static List<BlockElement> BlockElements = asElements(
            initProperties(button(b -> b.confirm(Confirm))),
            initProperties(workflowButton(b -> b.workflow(Workflow))),
            initProperties(checkboxes(b -> b.initialOptions(Arrays.asList(Option)).confirm(Confirm))),
            initProperties(radioButtons(b -> b.initialOption(Option).confirm(Confirm))),
            initProperties(channelsSelect(c -> c.confirm(Confirm))),
            initProperties(multiChannelsSelect(c -> c.initialChannels(Arrays.asList("")).confirm(Confirm))),
            initProperties(conversationsSelect(c -> c.confirm(Confirm))),
            initProperties(multiConversationsSelect(c -> c.initialConversations(Arrays.asList("")).confirm(Confirm))),
            initProperties(datePicker(d -> d.confirm(Confirm))),
            initProperties(timePicker(d -> d.confirm(Confirm))),
            initProperties(datetimePicker(d -> d.confirm(Confirm))),
            initProperties(externalSelect(e -> e.initialOption(Option).confirm(Confirm))),
            initProperties(multiExternalSelect(e -> e.initialOptions(Arrays.asList(Option)).confirm(Confirm))),
            initProperties(com.slack.api.model.block.element.BlockElements.image(i -> i)),
            initProperties(overflowMenu(o -> o.confirm(Confirm))),
            initProperties(staticSelect(s -> s.initialOption(Option).confirm(Confirm))),
            initProperties(multiStaticSelect(s -> s.initialOptions(Arrays.asList(Option)).confirm(Confirm))),
            initProperties(usersSelect(u -> u.confirm(Confirm))),
            initProperties(multiUsersSelect(u -> u.initialUsers(Arrays.asList("")).confirm(Confirm)))
    );
    public static List<ContextBlockElement> ContextBlockElements = asContextElements(
            initProperties(ImageElement.builder()
                    .slackFile(initProperties(SlackFileObject.builder().build()))
                    .build())
    );
    public static List<TextObject> SectionBlockFieldElements = asSectionFields(
            initProperties(plainText(pt -> pt)),
            initProperties(markdownText(m -> m))
    );

    public static List<SectionBlock> SectionBlocksWithAccessory = new ArrayList<>();

    private static final List<RichTextElement> nestedRichTextElements = Arrays.asList(
            initProperties(RichTextSectionElement.Broadcast.builder()
                    .style(initProperties(RichTextSectionElement.LimitedTextStyle.builder().build()))
                    .build()),
            initProperties(RichTextSectionElement.Text.builder()
                    .style(initProperties(RichTextSectionElement.TextStyle.builder().build()))
                    .build()),
            initProperties(RichTextSectionElement.Channel.builder()
                    .style(initProperties(RichTextSectionElement.LimitedTextStyle.builder().build()))
                    .build()),
            initProperties(RichTextSectionElement.Color.builder()
                    .style(initProperties(RichTextSectionElement.LimitedTextStyle.builder().build()))
                    .build()),
            initProperties(RichTextSectionElement.Date.builder()
                    .style(initProperties(RichTextSectionElement.TextStyle.builder().build()))
                    .build()),
            initProperties(RichTextSectionElement.Link.builder()
                    .style(initProperties(RichTextSectionElement.TextStyle.builder().build()))
                    .build()),
            initProperties(RichTextSectionElement.Team.builder()
                    .style(initProperties(RichTextSectionElement.LimitedTextStyle.builder().build()))
                    .build()),
            initProperties(RichTextSectionElement.User.builder()
                    .style(initProperties(RichTextSectionElement.LimitedTextStyle.builder().build()))
                    .build()),
            initProperties(RichTextSectionElement.UserGroup.builder()
                    .style(initProperties(RichTextSectionElement.LimitedTextStyle.builder().build()))
                    .build()),
            initProperties(RichTextSectionElement.Emoji.builder()
                    .style(initProperties(RichTextSectionElement.LimitedTextStyle.builder().build()))
                    .build())
    );
    private static List<RichTextElement> RichTextElements = asRichTextElements(
            richTextList(r -> r.elements(nestedRichTextElements).indent(123).style("")),
            richTextPreformatted(r -> r.elements(nestedRichTextElements)),
            richTextQuote(r -> r.elements(nestedRichTextElements)),
            richTextSection(r -> r.elements(nestedRichTextElements))
    );

    private static RichTextBlock RichTextBlock = richText(rt -> rt.elements(asElements(
            richTextList(r -> r.indent(123).style("").elements(RichTextElements)),
            richTextPreformatted(r -> r.elements(RichTextElements)),
            richTextQuote(r -> r.elements(RichTextElements)),
            richTextSection(r -> r.elements(RichTextElements))
    )).blockId(""));

    static {
        for (BlockElement element : BlockElements) {
            SectionBlocksWithAccessory.add(initProperties(
                    SectionBlock.builder()
                            .accessory(element)
                            .text(TextObject).fields(SectionBlockFieldElements).build()));
        }
    }

    public static List<LayoutBlock> Blocks = new ArrayList<>();

    static {
        Blocks.addAll(asBlocks(
                initProperties(actions(a -> a.elements(BlockElements))),
                initProperties(context(c -> c.elements(ContextBlockElements))),
                initProperties(divider()),
                initProperties(com.slack.api.model.block.Blocks.image(i -> i)),
                initProperties(section(s -> s
                        .accessory(initProperties(ImageElement.builder().build()))
                        .text(TextObject)
                        .fields(SectionBlockFieldElements))),
                initProperties(video(v -> v.description(TextObject).title(TextObject))),
                RichTextBlock,
                initProperties(ShareShortcutBlock.builder().appCollaborators(Arrays.asList("")).build())
        ));
        Blocks.addAll(SectionBlocksWithAccessory);
    }

    public static PlainTextInputElement plainTextInputElement = initProperties(PlainTextInputElement.builder()
            .placeholder(initProperties(PlainTextObject.builder().build()))
            .dispatchActionConfig(initProperties(DispatchActionConfig.builder().triggerActionsOn(Arrays.asList("")).build()))
            .build());

    public static RichTextInputElement richTextInputElement = initProperties(RichTextInputElement.builder()
            .placeholder(initProperties(PlainTextObject.builder().build()))
            .initialValue(RichTextBlock)
            .dispatchActionConfig(initProperties(DispatchActionConfig.builder().triggerActionsOn(Arrays.asList("")).build()))
            .minLines(3)
            .maxLines(20)
            .build());

    public static RadioButtonsElement radioButtonsElement = initProperties(RadioButtonsElement.builder()
            .confirm(initProperties(ConfirmationDialogObject.builder()
                    .text(initProperties(PlainTextObject.builder().build()))
                    .build()))
            .options(Arrays.asList(
                    initProperties(OptionObject.builder().text(initProperties(PlainTextObject.builder().build())).description(initProperties(PlainTextObject.builder().build())).build()),
                    initProperties(OptionObject.builder().text(initProperties(MarkdownTextObject.builder().build())).description(initProperties(MarkdownTextObject.builder().build())).build())
            ))
            .initialOption(initProperties(OptionObject.builder().text(initProperties(PlainTextObject.builder().build())).description(initProperties(PlainTextObject.builder().build())).build()))
            .build());

    public static List<LayoutBlock> ModalBlocks = asBlocks(
            initProperties(input(i -> i.element(richTextInputElement))),
            initProperties(input(i -> i.element(plainTextInputElement))),
            initProperties(input(i -> i.element(radioButtonsElement))),
            initProperties(input(i -> i.element(initProperties(button(b -> b.confirm(Confirm)))))),
            initProperties(input(i -> i.element(initProperties(channelsSelect(c -> c.confirm(Confirm)))))),
            initProperties(input(i -> i.element(initProperties(conversationsSelect(c -> c.confirm(Confirm)))))),
            initProperties(input(i -> i.element(initProperties(datePicker(d -> d.confirm(Confirm)))))),
            initProperties(input(i -> i.element(initProperties(timePicker(d -> d.confirm(Confirm)))))),
            initProperties(input(i -> i.element(initProperties(datetimePicker(d -> d.confirm(Confirm)))))),
            initProperties(input(i -> i.element(initProperties(externalSelect(e -> e.initialOption(Option).confirm(Confirm)))))),
            initProperties(input(ip -> ip.element(initProperties(com.slack.api.model.block.element.BlockElements.image(i -> i))))),
            initProperties(input(i -> i.element(initProperties(overflowMenu(o -> o.confirm(Confirm)))))),
            initProperties(input(i -> i.element(initProperties(staticSelect(s -> s.initialOption(Option).confirm(Confirm)))))),
            initProperties(input(i -> i.element(initProperties(usersSelect(u -> u.confirm(Confirm)))))),
            initProperties(actions(a -> a.elements(BlockElements))),
            initProperties(context(c -> c.elements(ContextBlockElements))),
            initProperties(divider()),
            initProperties(com.slack.api.model.block.Blocks.image(i -> i)),
            initProperties(video(v -> v.description(TextObject).title(TextObject))),
            initProperties(section(s -> s
                    .accessory(initProperties(ImageElement.builder().build()))
                    .text(TextObject)
                    .fields(SectionBlockFieldElements)))
    );

    public static File FileObject;

    static {
        try {
            FileObject = initFileObject();
        } catch (Exception e) {
            LOGGER.error("Failed to set up sample objects", e);
        }
    }

    private static Message MessageBlockData = initProperties(new Message());

    static {
        MessageBlockData.setBlocks(Blocks);
    }

    public static List<Attachment.MessageBlock> MessageBlocks = new ArrayList<>();

    static {
        MessageBlocks.add(initProperties(Attachment.MessageBlock.builder()
                .message(MessageBlockData)
                .build()));
    }

    public static ListView initListViewObject() {
        return initProperties(initProperties(ListView.builder()
                .columns(Arrays.asList(initProperties(ListViewColumn.builder().build())))
                .filters(Arrays.asList(initProperties(ListView.Filter.builder().values(Arrays.asList("")).build())))
                .grouping(initProperties(new ListView.Grouping()))
                .build()));
    }

    public static List<ListColumn> initListSchemaObject() {
        return Arrays.asList(initProperties(ListColumn.builder()
                .options(initProperties(ListColumnOptions.builder()
                        .choices(Arrays.asList(initProperties(ListColumnOptions.Choice.builder().build())))
                        .defaultValueTyped(initProperties(ListColumnOptions.DefaultValue.builder().select(Arrays.asList("")).build()))
                        .linkedTo(Arrays.asList(""))
                        .canvasPlaceholderMapping(Arrays.asList(initProperties(ListColumnOptions.CanvasPlaceholderMapping.builder().build())))
                        .build()))
                .build()));
    }

    public static ListAttachment initListObject() {
        return initProperties(ListAttachment.builder()
                .channels(Arrays.asList(""))
                .groups(Arrays.asList(""))
                .ims(Arrays.asList(""))
                .dmMpdmUsersWithFileAccess(Arrays.asList(initProperties(File.UserWithFileAccess.builder().build())))
                .listLimits(initProperties(ListLimits.builder().build()))
                .listMetadata(initProperties(ListMetadata.builder()
                        .creationSource(initProperties(new ListCreationSource()))
                        .schema(initListSchemaObject())
                        .views(Arrays.asList(initListViewObject()))
                        .integrations(Arrays.asList(""))
                        .build()))
                .build());
    }

    public static List<Attachment> Attachments = Arrays.asList(initProperties(Attachment.builder()
            .fields(Arrays.asList(initProperties(Field.builder().build())))
            .actions(Arrays.asList(initProperties(
                    Action.builder()
                            .optionGroups(Arrays.asList(initProperties(Action.OptionGroup.builder()
                                    .options(Arrays.asList(initProperties(Action.Option.builder().build())))
                                    .build(), true)))
                            .options(Arrays.asList(initProperties(Action.Option.builder().build(), true)))
                            .selectedOptions(Arrays.asList(initProperties(Action.Option.builder().build(), true)))
                            .build(),
                    true
            )))
            .preview(initProperties(Attachment.Preview.builder()
                    .title(initProperties(PlainTextObject.builder().build()))
                    .subtitle(initProperties(PlainTextObject.builder().build()))
                    .build())
            )
            .metadata(initProperties(new Attachment.AttachmentMetadata()))
            .mrkdwnIn(Arrays.asList(""))
            .blocks(Blocks)
            .files(Arrays.asList(FileObject))
            .messageBlocks(MessageBlocks)
            .list(initListObject())
            .listRecord(initProperties(Attachment.SingleListRecord.builder()
                    .record(initProperties(Attachment.SingleListRecord.Record.builder()
                            .fields(Arrays.asList(initProperties(ListRecord.Field.builder().build())))
                            .build()))
                    .schema(initListSchemaObject())
                    .build()))
            .listRecords(Arrays.asList(initProperties(ListRecord.builder()
                    .platformRefs(initProperties(ListRecord.PlatformRefs.builder().build()))
                    .fields(Arrays.asList(initProperties(ListRecord.Field.builder().build())))
                    .saved(initProperties(new File.Saved()))
                    .build())))
            .listSchema(initListSchemaObject())
            .listView(initListViewObject())
            .build()
    ));

    public static File initFileObject() {
        File.Shares shares = new File.Shares();
        Map<String, List<File.ShareDetail>> channels = new HashMap<>();
        File.ShareDetail shareDetail = initProperties(new File.ShareDetail());
        shareDetail.setReplyUsers(Arrays.asList(""));
        channels.put("C03E94MKU", Arrays.asList(shareDetail));
        channels.put("C03E94MKU_", Arrays.asList(shareDetail));
        shares.setPrivateChannels(channels);
        shares.setPublicChannels(channels);
        List<String> stringList = Arrays.asList("");
        List<File.Address> addressList = Arrays.asList(initProperties(new File.Address()));
        List<Reaction> reactionList = Arrays.asList(initProperties(Reaction.builder().users(stringList).build()));
        File file = initProperties(File.builder()
                .headers(initProperties(new File.Headers()))
                .mediaProgress(initProperties(new File.MediaProgress()))
                .transcription(initProperties(File.Transcription.builder()
                        .preview(initProperties(File.TranscriptionPreview.builder().build()))
                        .build()))
                .shares(shares)
                .channels(stringList)
                .groups(stringList)
                .ims(stringList)
                .to(addressList)
                .from(addressList)
                .cc(addressList)
                .pinnedTo(stringList)
                .reactions(reactionList)
                .attachments(Attachments)
                .blocks(Blocks)
                .titleBlocks(Blocks)
                .dmMpdmUsersWithFileAccess(Arrays.asList(File.UserWithFileAccess.builder().access("").userId("").build()))
                .editors(Arrays.asList(""))
                .favorites(Arrays.asList(initProperties(new File.Favorite())))
                .listMetadata(initProperties(ListMetadata.builder()
                        .creationSource(initProperties(new ListCreationSource()))
                        .schema(initListSchemaObject())
                        .views(Arrays.asList(initListViewObject()))
                        .integrations(Arrays.asList(""))
                        .descriptionBlocks(Blocks)
                        .build()))
                .listLimits(initProperties(ListLimits.builder().build()))
                .build());
        initProperties(file);
        return file;
    }

    public static Message Message = new Message();

    public static Map<String, Object> EmptyHashMapObject = new HashMap<>();

    public static Map<String, AppManifest.Function> Functions = new HashMap<>();

    static {
        AppManifest.ParameterProperty p = initProperties(AppManifest.ParameterProperty.builder().build());
        Map<String, AppManifest.ParameterProperty> properties = new HashMap<>();
        properties.put("Fn0000000000", p);
        properties.put("Fn0000000000_", p);
        AppManifest.Function f = initProperties(AppManifest.Function.builder()
                .inputParameters(properties)
                .outputParameters(properties)
                .build());
        Functions.put("Fn0000000000", f);
        Functions.put("Fn0000000000_", f);
    }

    public static Map<String, AppManifest.Workflow> Workflows = new HashMap<>();

    static {
        AppManifest.WorkflowParameterProperty p = initProperties(AppManifest.WorkflowParameterProperty.builder().build());
        p.setMinimum(new BigDecimal("123"));
        p.setMaximum(new BigDecimal("12.3"));
        Map<String, AppManifest.WorkflowParameterProperty> properties = new HashMap<>();
        properties.put("parameter", p);
        properties.put("parameter_", p);
        Map<String, Object> inputs = new HashMap<>();
        inputs.put("key", "");
        inputs.put("key_", Collections.singletonMap("value", ""));
        AppManifest.Workflow workflow = initProperties(AppManifest.Workflow.builder()
                .inputParameters(properties)
                .steps(Arrays.asList(initProperties(AppManifest.WorkflowStep.builder().inputs(inputs).build())))
                .suggestedTriggers(Arrays.asList(initProperties(AppManifest.SuggestedTrigger.builder().inputs(inputs).build())))
                .build());
        Workflows.put("workflow", workflow);
        Workflows.put("workflow_", workflow);
    }

    public static Map<String, AppManifest.Datastore> Datastores = new HashMap<>();

    static {
        Map<String, Object> typed = new HashMap<>();
        typed.put("type", "");
        Map<String, Object> properties = new HashMap<>();
        properties.put("key", typed);
        properties.put("key_", typed);
        AppManifest.DatastoreAttribute attribute = initProperties(AppManifest.DatastoreAttribute.builder()
                .items(typed)
                .properties(properties)
                .build());
        Map<String, AppManifest.DatastoreAttribute> attributes = new HashMap<>();
        attributes.put("attribute", attribute);
        attributes.put("attribute_", attribute);
        AppManifest.Datastore datastore = initProperties(AppManifest.Datastore.builder()
                .attributes(attributes)
                .build());
        Datastores.put("datastore", datastore);
        Datastores.put("datastore_", datastore);
    }

    public static Map<String, AppManifest.Type> Types = new HashMap<>();

    static {
        AppManifest.Type type = initProperties(AppManifest.Type.builder().build());
        Types.put("type", type);
        Types.put("type_", type);
    }

    public static Map<String, AppManifest.Event> Events = new HashMap<>();

    static {
        Map<String, Object> loose = new HashMap<>();
        loose.put("key", "");
        loose.put("key_", "");
        Map<String, Object> properties = new HashMap<>();
        properties.put("key", Collections.singletonMap("type", ""));
        properties.put("key_", Collections.singletonMap("type", ""));
        Events.put("event", initProperties(AppManifest.Event.builder()
                .defaultValue(loose)
                .examples(Arrays.asList(loose))
                .requiredProperties(Arrays.asList(""))
                .properties(properties)
                .choices(Arrays.asList(initProperties(AppManifest.Choice.builder().value(loose).build())))
                .renderCondition(initProperties(AppManifest.RenderCondition.builder()
                        .conditions(Arrays.asList(loose))
                        .build()))
                .build()));
        Events.put("event_", initProperties(AppManifest.Event.builder()
                .defaultValue("")
                .examples(Arrays.asList(""))
                .requiredProperties(Arrays.asList(""))
                .properties(properties)
                .choices(Arrays.asList(initProperties(AppManifest.Choice.builder().value("").build())))
                .renderCondition(initProperties(AppManifest.RenderCondition.builder()
                        .conditions(Arrays.asList(loose))
                        .build()))
                .build()));
        Events.put("event__", initProperties(AppManifest.Event.builder()
                .defaultValue(false)
                .examples(Arrays.asList(""))
                .requiredProperties(Arrays.asList(""))
                .properties(properties)
                .choices(Arrays.asList(initProperties(AppManifest.Choice.builder().value(123).build())))
                .renderCondition(initProperties(AppManifest.RenderCondition.builder()
                        .conditions(Arrays.asList(loose))
                        .build()))
                .build()));
    }

    public static AppManifest.ExternalAuthProviders ExternalAuthProviders;

    static {
        Map<String, Object> loose = new HashMap<>();
        loose.put("key", "");
        loose.put("key_", "");
        Map<String, Object> tokenUrlConfig = new HashMap<>();
        tokenUrlConfig.put("use_basic_auth_scheme", false);
        AppManifest.OAuth2ProviderOptions options = initProperties(AppManifest.OAuth2ProviderOptions.builder()
                .scope(Arrays.asList(""))
                .authorizationUrlExtras(loose)
                .identityConfig(initProperties(AppManifest.IdentityConfig.builder()
                        .headers(loose)
                        .body(loose)
                        .build()))
                .tokenUrlConfig(tokenUrlConfig)
                .build());
        AppManifest.OAuth2Provider provider = initProperties(AppManifest.OAuth2Provider.builder()
                .options(options)
                .build());
        Map<String, AppManifest.OAuth2Provider> oauth2 = new HashMap<>();
        oauth2.put("provider", provider);
        oauth2.put("provider_", provider);
        ExternalAuthProviders = AppManifest.ExternalAuthProviders.builder()
                .oauth2(oauth2)
                .build();
    }

    public static Map<String, AppManifest.McpServer> McpServers = new HashMap<>();

    static {
        Map<String, String> headers = new HashMap<>();
        headers.put("X-Header", "");
        headers.put("X-Header_", "");
        AppManifest.McpServer server = initProperties(AppManifest.McpServer.builder()
                .headers(headers)
                .build());
        McpServers.put("mcp_server", server);
        McpServers.put("mcp_server_", server);
    }

    public static AppManifest AppManifestObject = initProperties(AppManifest.builder()
            .metadata(initProperties(AppManifest.Metadata.builder().build()))
            .appDirectory(initProperties(AppManifest.AppDirectory.builder()
                    .appDirectoryCategories(Arrays.asList(""))
                    .supportedLanguages(Arrays.asList(""))
                    .build()))
            .displayInformation(initProperties(AppManifest.DisplayInformation.builder().build()))
            .features(initProperties(AppManifest.Features.builder()
                    .agentView(initProperties(AppManifest.AgentView.builder()
                            .suggestedPrompts(Arrays.asList(initProperties(AppManifest.SuggestedPrompt.builder().build())))
                            .actions(Arrays.asList(initProperties(AppManifest.Action.builder().build())))
                            .build()))
                    .appHome(initProperties(AppManifest.AppHome.builder().build()))
                    .assistantView(initProperties(AppManifest.AssistantView.builder()
                            .suggestedPrompts(Arrays.asList(initProperties(AppManifest.SuggestedPrompt.builder().build())))
                            .actions(Arrays.asList(initProperties(AppManifest.Action.builder().build())))
                            .build()))
                    .botUser(initProperties(AppManifest.BotUser.builder().build()))
                    .codeChannels(initProperties(AppManifest.CodeChannels.builder().build()))
                    .richPreviews(initProperties(AppManifest.RichPreviews.builder()
                            .domainAllowlist(Arrays.asList(""))
                            .entityTypes(Arrays.asList(""))
                            .slug(initProperties(AppManifest.RichPreviewsSlug.builder().build()))
                            .build()))
                    .search(initProperties(AppManifest.Search.builder()
                            .slackbotMetadata(initProperties(AppManifest.SearchSlackbotMetadata.builder()
                                    .examples(Arrays.asList(""))
                                    .build()))
                            .build()))
                    .shortcuts(Arrays.asList(initProperties(AppManifest.Shortcut.builder().build())))
                    .slashCommands(Arrays.asList(initProperties(AppManifest.SlashCommand.builder().build())))
                    .unfurlDomains(Arrays.asList(""))
                    .userConnections(initProperties(AppManifest.UserConnections.builder()
                            .authHosts(Arrays.asList(""))
                            .build()))
                    .build()))
            .settings(initProperties(AppManifest.Settings.builder()
                    .allowedIpAddressRanges(Arrays.asList(""))
                    .siwsLinks(initProperties(AppManifest.SiwsLinks.builder().build()))
                    .managedAppSettings(initProperties(AppManifest.ManagedAppSettings.builder().build()))
                    .interactivity(initProperties(AppManifest.Interactivity.builder().build()))
                    .eventSubscriptions(initProperties(AppManifest.EventSubscriptions.builder()
                            .botEvents(Arrays.asList(""))
                            .userEvents(Arrays.asList(""))
                            .metadataSubscriptions(Arrays.asList(initProperties(AppManifest.MetadataSubscription.builder().build())))
                            .build()))
                    .build()))
            .oauthConfig(initProperties(AppManifest.OAuthConfig.builder()
                    .scopes(initProperties(AppManifest.Scopes.builder()
                            .bot(Arrays.asList(""))
                            .user(Arrays.asList(""))
                            .botOptional(Arrays.asList(""))
                            .userOptional(Arrays.asList(""))
                            .build()))
                    .redirectUrls(Arrays.asList(""))
                    .build()))
            .functions(Functions)
            .workflows(Workflows)
            .datastores(Datastores)
            .outgoingDomains(Arrays.asList(""))
            .types(Types)
            .events(Events)
            .externalAuthProviders(ExternalAuthProviders)
            .compliance(initProperties(AppManifest.Compliance.builder().build()))
            .mcpServers(McpServers)
            .build());

    public static Room Room = initProperties(com.slack.api.model.Room.builder()
            .attachedFileIds(Arrays.asList(""))
            .channels(Arrays.asList(""))
            .participantHistory(Arrays.asList(""))
            .participants(Arrays.asList(""))
            .participantsCameraOn(Arrays.asList(""))
            .participantsCameraOff(Arrays.asList(""))
            .participantsScreenshareOn(Arrays.asList(""))
            .participantsScreenshareOff(Arrays.asList(""))
            .pendingInvitees(EmptyHashMapObject)
            .lastInviteStatusByUser(EmptyHashMapObject)
            .knocks(EmptyHashMapObject)
            .attachedFileIds(Arrays.asList(""))
            .recording(initProperties(new Room.Recording()))
            .build());

    static {
        Message.setAttachments(Attachments);
        Message.setMetadata(initProperties(new Message.Metadata()));
        Message.setBlocks(Blocks);
        Message.setFile(FileObject);
        Message.setFiles(Arrays.asList(FileObject));
        Message.setPinnedTo(Arrays.asList(""));
        Message.setReactions(Arrays.asList(initProperties(new Reaction())));
        Message.setReplyUsers(Arrays.asList(""));
        Message.setRoom(Room);
    }

}
