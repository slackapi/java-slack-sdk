---
"java-slack-sdk": minor
---

`OptionObject.description` accepts a `mrkdwn` text object for [checkboxes](https://docs.slack.dev/reference/block-kit/block-elements/checkboxes-element) and [radio buttons](https://docs.slack.dev/reference/block-kit/block-elements/radio-button-group-element) options, as the [option object](https://docs.slack.dev/reference/block-kit/composition-objects/option-object) allows. The new `getDescriptionTextObject()` returns a `TextObject` (a `MarkdownTextObject` for `mrkdwn`), and `getDescription()` is deprecated: it still returns a `PlainTextObject`, with a `mrkdwn` description's text but not its formatting.
