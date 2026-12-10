---
"java-slack-sdk": minor
---

`OptionObject.description` accepts a `mrkdwn` text object for [checkboxes](https://docs.slack.dev/reference/block-kit/block-elements/checkboxes-element) and [radio buttons](https://docs.slack.dev/reference/block-kit/block-elements/radio-button-group-element) options, as the [option object](https://docs.slack.dev/reference/block-kit/composition-objects/option-object) allows. `getDescription()` now returns `TextObject`, so code that assigns it to a `PlainTextObject` needs a cast or an `instanceof` check. Apps compiled against an earlier version need to be recompiled, including code that only builds options with a description.
