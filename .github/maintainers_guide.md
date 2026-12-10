# Maintainers Guide

This document describes tools, tasks and workflow that one needs to be familiar with in order to effectively maintain this project. If you use this package within your own software but don't plan on modifying it, this guide is **not** for you.

## Tools

Maintaining this project requires installing [OpenJDK](https://openjdk.java.net/) in your development environment (for best results on macOS, use OpenJDK v11 via `brew install openjdk@11`). Also, [Apache Maven](https://maven.apache.org/) needs to be installed to build this project. All of the remaining tools are downloaded as `dependencies`, which means you'll have them available once you run `mvn test-compile` in a working copy of this repository.

## Tasks

### Testing

This project has tests for individual packages inside each's respective `src/test/java` directory. All the tests under `test_locally` package are executed in every single GitHub Actions CI build as below.

```bash
./scripts/run_no_prep_tests.sh
./mvnw install -Dmaven.test.skip=true -Dmaven.javadoc.skip=true
./mvnw duplicate-finder:check
```

Apart from those, you need to run the rest on your local machine. `mvn test` command runs all the tests including the ones that requires access tokens to call Slack APIs in the **slack-api-client** project.

The tests under the `test_with_remote_apis` package requires some preparation.

* App(1): A Slack app for a workspace (Most tests work with free plan, some works only with any paid plan)
  * Add a bot user
  * Grant all the bot/user permissions
  * Enable Incoming Webhooks
  * Install the app to the development workspace
  * Create a shared channel with another workspace
* App(2): A Slack app for a workspace in a Grid (Enterprise Grid plan required)
  * Add a bot user
  * Grant all the user permissions
  * An admin of the workspace installs the app to the development workspace
* App(3): A Slack app installable to an Org (Enterprise Grid plan required)
  * Grant all the admin permissions
  * Implement the OAuth Flow and run it

#### Testing with any workspaces

By installing App(1), you get the followings. Set them as env variables.

* User token
* Bot token
* Incoming Webhooks

|Env Variable|Description|
|-|-|
|SLACK_SDK_TEST_USER_TOKEN|A user token with all the possible scopes for it. You can use a free workspace as a development workspace for the tests that require this token.|
|SLACK_SDK_TEST_BOT_TOKEN|A bot token with all the possible scopes for it. You can use a free workspace as a development workspace for the tests that require this token.|
|SLACK_SDK_TEST_INCOMING_WEBHOOK_URL|An incoming webhook issued by a Slack app.|
|SLACK_SDK_TEST_INCOMING_WEBHOOK_CHANNEL_NAME|The Slack channel name starting with # (say, #random) that the above webhook posts a message.|

#### Testing with any paid workspaces

By creating a shared channel in the workspace the App(1) has been installed, you get the channel ID of it.

|Env Variable|Description|
|-|-|
|SLACK_SDK_TEST_SHARED_CHANNEL_ID|An ID of a shared channel in the development workspace for App(1).|

#### Testing with Enterprise Grid

By installing App(2) and App(3), you get the followings. Set them as env variables.

* User token as an admin of the Org in Grid
* User token as an admin of a workspace in Grid

|Env Variable|Description|
|-|-|
|SLACK_SDK_TEST_GRID_ORG_ADMIN_USER_TOKEN|User token (`xoxp-` token) with a Grid admin permissions. To get this, the app needs to be installed to not a workspace but the Org in the Grid.|
|SLACK_SDK_TEST_GRID_WORKSPACE_ADMIN_USER_TOKEN|User token (`xoxp-` token) with a workspace admin permissions. The workspace must be one of the workspaces in an Enterprise Grid you run unit tests.|
|SLACK_SDK_TEST_GRID_WORKSPACE_BOT_TOKEN|User token (`xoxb-` token) with a workspace bot permissions. The workspace must be one of the workspaces in an Enterprise Grid you run unit tests.|
|SLACK_SDK_TEST_GRID_WORKSPACE_USER_TOKEN|User token (`xoxp-` token) with a workspace bot permissions. The workspace must be one of the workspaces in an Enterprise Grid you run unit tests.|
|SLACK_SDK_TEST_GRID_TEAM_ID|The `team_id` of the workspace `SLACK_SDK_TEST_GRID_WORKSPACE_ADMIN_USER_TOKEN` can manage.|
|SLACK_SDK_TEST_GRID_SHARED_CHANNEL_ID|A shared channel's ID `SLACK_SDK_TEST_GRID_WORKSPACE_ADMIN_USER_TOKEN` can manage.|
|SLACK_SDK_TEST_EMAIL_ADDRESS|An email address to invite.|

### Installing JAR files locally for development

To use the JAR files from each subproject in your local development environment, you can install them to your local Maven repository:

1. Build and install all modules locally:
    * Run `scripts/install_local.sh`
    * Note: This command skips running unit tests for faster installation
2. Use in your project:
   Once installed locally, you can reference these artifacts in your project's `pom.xml`:

   ```xml
   <dependency>
       <groupId>com.slack.api</groupId>
       <artifactId>bolt</artifactId>
       <version>1.0.1-SNAPSHOT</version>
   </dependency>
   
   <dependency>
       <groupId>com.slack.api</groupId>
       <artifactId>slack-api-client</artifactId>
       <version>1.0.1-SNAPSHOT</version>
   </dependency>
   ```

### Generating Documentation

Refer to the [README](https://github.com/slackapi/java-slack-sdk/blob/main/docs/README.md) for details on editing documentation.

### Updating changesets

This project uses [Changesets](https://github.com/changesets/changesets) to track changes and automate the release pull request.

Each changeset describes a change to the SDK and its [semver](http://semver.org/) impact, and a new changeset should be added when updating the SDK with some change that affects developers:

```bash
npm ci
npx changeset add
```

Alternatively, hand-write a file named `.changeset/<anything>.md`, with this format:

```md
---
"java-slack-sdk": minor
---

The [`example.method`](https://docs.slack.dev/reference/methods/example.method) method now does something new
```

The frontmatter key is always `"java-slack-sdk"`; the value is the semver bump level, like `patch`, `minor`, or `major`. The body becomes the changelog entry, so write it for a reader of the release notes, and link each Web API method to its [reference page](https://docs.slack.dev/reference/methods).

Updates to documentation, tests, or CI might not require new entries.

### Releasing

#### Snapshot Release

Snapshot releases are published by starting and approving the [release workflow](https://github.com/slackapi/java-slack-sdk/actions/workflows/release.yml) with `workflow_dispatch` for any branch with a `-SNAPSHOT` version, including the `main` branch.

These `-SNAPSHOT` versions are intended to be overwritten. This enables developers to work with the latest version of a library without needing to update their dependencies repeatedly. To learn more about snapshot releases in maven central repository check out [publish-portal-snapshots](https://central.sonatype.org/publish/publish-portal-snapshots/).

#### Stable Release

* Preparation
  * Make sure there are no build failures at https://github.com/slackapi/java-slack-sdk/actions?query=branch%3Amain
* Review the release pull request
  * Each push to `main` with changesets opens or updates a draft pull request titled `chore: release java-slack-sdk v(the version)`, which runs `scripts/set_version.sh (the version)` and adds the changesets to `CHANGELOG.md`
  * If the signing key changed, update the fingerprint in [`SECURITY.md`](../SECURITY.md#verifying-releases) on `main` before merging, so the tagged commit has the new fingerprint. This is rare: the release workflow signs with the key saved as the `GPG_KEY` and `GPG_PASSPHRASE` secrets in the `central` environment, so it only changes when someone rotates those secrets
  * Check that the `CHANGELOG.md` entry is understandable by non-contributors, with each change on its own line. Fix wording in the `.changeset` files on `main`, since each push to `main` rewrites the release pull request
  * Mark it ready for review, and merge it once approved
* Merging the release pull request starts the [release workflow](https://github.com/slackapi/java-slack-sdk/actions/workflows/release.yml) on `main`
  * Approve the `central` deployment to publish to Maven Central. Follow the workflow logs and [publishing](https://central.sonatype.com/publishing/deployments) step with patience to start debugging if errors appear
  * Once published, the workflow tags `v(the version)` and creates the GitHub Release with its `CHANGELOG.md` section
  * If the workflow tags `v(the version)` but fails to create the GitHub Release, [create it by hand](https://github.com/slackapi/java-slack-sdk/releases/new) from that tag with the version's `CHANGELOG.md` section, since rerunning the workflow won't. Then rerun the failed Tag job, which skips the existing tag and pushes the `chore: start next version (next patch version)-SNAPSHOT` commit to `main`
  * If the signing key changed, announce the new fingerprint in the release notes
* (Slack Internal) Publishing the GitHub Release runs the notify job in the [release workflow](./workflows/release.yml), which posts the release internally. Check that the announcement appears.
* (Slack Internal) Tweet? Not necessary for patch updates, might be needed for minor updates, definitely needed for
   major updates. Include a link to the GitHub Release(s).
* Anticipate the next version as a SNAPSHOT
  * After the GitHub Release, the workflow runs `scripts/start_next_version.sh` and pushes a `chore: start next version (next patch version)-SNAPSHOT` commit to `main`
  * Close the [current GitHub milestone](https://github.com/slackapi/java-slack-sdk/milestones) and open a new one for the next version

## Workflow

### Versioning and Tags

This project is versioned using [Semantic Versioning](http://semver.org/). Each release is tagged using git. The naming
convention for tags is `v{version}`.

### Branches

`master` is where active development occurs. Long running named feature branches are occasionally created for
collaboration on a feature that has a large scope (because everyone cannot push commits to another person's open Pull
Request). After a major version increment, a maintenance branch for the older major version is left open (e.g. `v3`,
`v4`, etc)

### Issue Management

Labels are used to run issues through an organized workflow. Here are the basic definitions:

* `bug`: A confirmed bug report. A bug is considered confirmed when reproduction steps have been documented and the
  issue has been reproduced by a maintainer.
* `enhancement`: A feature request for something this package might not already do.
* `docs`: An issue that is purely about documentation work.
* `tests`: An issue that is purely about testing work.
* `needs feedback`: An issue that may have claimed to be a bug but was not reproducible, or was otherwise missing some
  information.
* `discussion`: An issue that is purely meant to hold a discussion. Typically the maintainers are looking for feedback
  in these issues.
* `question`: An issue that is like a support request where the user needed more information or their usage was not
  correct.
* `security`: An issue that has special consideration for security reasons.
* `good first contribution`: An issue that has a well-defined relatively-small scope, with clear expectations. It helps
  when the testing approach is also known.
* `duplicate`: An issue that is functionally the same as another issue. Apply this only if you've linked the other issue
  by number.
* `semver:major|minor|patch`: Metadata about how resolving this issue would affect the version number.

**Triage** is the process of taking new issues that aren't yet "seen" and marking them with a basic level of information
with labels. An issue should have **one** of the following labels applied: `bug`, `enhancement`, `question`,
`needs feedback`, `docs`, `tests`, or `discussion`.

Issues are closed when a resolution has been reached. If for any reason a closed issue seems relevant once again,
reopening is great and better than creating a duplicate issue.

## Everything else

When in doubt, find the other maintainers and ask.
