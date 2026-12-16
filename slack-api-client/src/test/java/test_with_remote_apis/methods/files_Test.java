package test_with_remote_apis.methods;

import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.chat.ChatDeleteRequest;
import com.slack.api.methods.request.chat.ChatPostMessageRequest;
import com.slack.api.methods.request.chat.ChatUpdateRequest;
import com.slack.api.methods.request.files.*;
import com.slack.api.methods.response.chat.ChatDeleteResponse;
import com.slack.api.methods.response.chat.ChatPostMessageResponse;
import com.slack.api.methods.response.chat.ChatUpdateResponse;
import com.slack.api.methods.response.conversations.ConversationsHistoryResponse;
import com.slack.api.methods.response.conversations.ConversationsListResponse;
import com.slack.api.methods.response.conversations.ConversationsRepliesResponse;
import com.slack.api.methods.response.files.*;
import com.slack.api.methods.response.users.UsersConversationsResponse;
import com.slack.api.model.Conversation;
import com.slack.api.model.ConversationType;
import com.slack.api.util.http.SlackHttpClient;
import config.Constants;
import config.SlackTestConfig;
import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import util.TestChannelGenerator;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.greaterThan;

@Slf4j
public class files_Test {

    private String generalChannelId = null;
    private String randomChannelId = null;

    void loadRandomChannelId() throws IOException, SlackApiException {
        if (randomChannelId == null) {
            ConversationsListResponse channelsListResponse =
                    slack.methods().conversationsList(r -> r.token(botToken).excludeArchived(true).limit(100));
            assertThat(channelsListResponse.getError(), is(nullValue()));
            for (Conversation channel : channelsListResponse.getChannels()) {
                if (channel.getName().equals("random")) {
                    randomChannelId = channel.getId();
                    break;
                }
            }
        }
    }

    void loadGeneralChannelId() throws IOException, SlackApiException {
        if (generalChannelId == null) {
            ConversationsListResponse channelsListResponse =
                    slack.methods().conversationsList(r -> r.token(botToken).excludeArchived(true).limit(200));
            assertThat(channelsListResponse.getError(), is(nullValue()));
            for (Conversation channel : channelsListResponse.getChannels()) {
                if (channel.getName().equals("general")) {
                    generalChannelId = channel.getId();
                    break;
                }
            }
        }
    }

    static SlackTestConfig testConfig = SlackTestConfig.getInstance();
    static Slack slack = Slack.getInstance(testConfig.getConfig());

    @BeforeClass
    public static void setUp() throws Exception {
        SlackTestConfig.initializeRawJSONDataFiles("files.*");
    }

    @AfterClass
    public static void tearDown() throws InterruptedException {
        SlackTestConfig.awaitCompletion(testConfig);
    }

    static String userToken = System.getenv(Constants.SLACK_SDK_TEST_USER_TOKEN);
    static String botToken = System.getenv(Constants.SLACK_SDK_TEST_BOT_TOKEN);

    static String channelId = null;

    @BeforeClass
    public static void loadRandomChannel() throws IOException, SlackApiException {
        ChatPostMessageResponse message = slack.methods(botToken).chatPostMessage(r -> r
                .channel("#random")
                .asUser(true)
                .text("test prep"));
        assertThat(message.getError(), is(nullValue()));

        channelId = message.getChannel();

        ChatDeleteResponse deletion = slack.methods(botToken).chatDelete(r -> r.channel(message.getChannel()).ts(message.getTs()));
        assertThat(deletion.getError(), is(nullValue()));
    }

    @Test
    public void describe() throws IOException, SlackApiException {
        {
            FilesListResponse response = slack.methods().filesList(r -> r.token(userToken));
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
            assertThat(response.getFiles(), is(notNullValue()));

            MethodsClient client = slack.methods(userToken);
            for (com.slack.api.model.File f : response.getFiles()) {
                // To check if there is no missing field
                FilesInfoResponse infoResponse = client.filesInfo(r -> r.file(f.getId()));
                assertThat(infoResponse.getError(), is(nullValue()));
            }
        }
    }

    @Test
    public void describe_ShowFilesHiddenByLimit() throws IOException, SlackApiException {
        {
            FilesListResponse response = slack.methods(userToken).filesList(r -> r.showFilesHiddenByLimit(true));
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
            assertThat(response.getFiles(), is(notNullValue()));
        }
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void createTextFileAndComments() throws IOException, SlackApiException {
        File file = new File("src/test/resources/sample.txt");
        final com.slack.api.model.File fileObj;
        {
            FilesUploadResponse response = slack.methods(botToken).filesUpload(r -> r
                    .channels(Arrays.asList(channelId))
                    .file(file)
                    .filename("sample.txt")
                    .initialComment("initial comment")
                    .title("file title"));
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
            fileObj = response.getFile();
            assertThat(fileObj.getTitle(), is("file title"));
            assertThat(fileObj.getName(), is("sample.txt"));
            assertThat(fileObj.getMimetype(), is("text/plain"));
            assertThat(fileObj.getFiletype(), is("text"));
            assertThat(fileObj.getPrettyType(), is("Plain Text"));
            assertThat(fileObj.getSize(), is(57));
            assertThat(fileObj.isEditable(), is(true));

            assertThat(fileObj.getPreview(), is(notNullValue()));
            assertThat(fileObj.getLines(), is(5));
            assertThat(fileObj.isPreviewTruncated(), is(false));

            // image related attributes should be null
            assertThat(fileObj.getImageExifRotation(), is(nullValue()));
            assertThat(fileObj.getPjpeg(), is(nullValue()));
            assertThat(fileObj.getOriginalWidth(), is(nullValue()));
            assertThat(fileObj.getThumb360Width(), is(nullValue()));
            assertThat(fileObj.getThumb480Width(), is(nullValue()));
            assertThat(fileObj.getOriginalHeight(), is(nullValue()));
            assertThat(fileObj.getThumb360Height(), is(nullValue()));
            assertThat(fileObj.getThumb480Height(), is(nullValue()));

            assertThat(fileObj.getMode(), is("snippet"));
            assertThat(fileObj.isHasRichPreview(), is(false));
            assertThat(fileObj.isStarred(), is(false));
            assertThat(fileObj.isPublic(), is(true));
            assertThat(fileObj.isPublicUrlShared(), is(false));

            assertThat(fileObj.getCommentsCount(), is(0));

            assertThat(fileObj.getChannels().size(), is(1));
            assertThat(fileObj.getGroups().size(), is(0));
            assertThat(fileObj.getIms().size(), is(0));

            assertThat(fileObj.getShares(), is(notNullValue()));
            assertThat(fileObj.getShares().getPublicChannels(), is(notNullValue()));
            assertThat(fileObj.getShares().getPublicChannels().get(channelId), is(notNullValue()));

            assertThat(fileObj.getShares().getPrivateChannels(), is(nullValue()));
        }

        {
            FilesInfoResponse response = slack.methods(botToken).filesInfo(r -> r.file(fileObj.getId()));
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }

        {
            FilesSharedPublicURLResponse response = slack.methods(userToken).filesSharedPublicURL(r -> r.file(fileObj.getId()));
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }

        {
            FilesRevokePublicURLResponse response = slack.methods(userToken).filesRevokePublicURL(
                    FilesRevokePublicURLRequest.builder().file(fileObj.getId()).build());
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }
        {
            ChatDeleteResponse response = slack.methods(botToken).chatDelete(r -> r
                    .channel(channelId)
                    .ts(fileObj
                            .getShares()
                            .getPublicChannels().get(channelId).get(0)
                            .getTs())
            );
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }
        {
            FilesDeleteResponse response = slack.methods(botToken).filesDelete(r -> r.file(fileObj.getId()));
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void createLongTextFile() throws IOException, SlackApiException {
        File file = new File("src/test/resources/sample_long.txt");
        com.slack.api.model.File fileObj;
        {
            FilesUploadResponse response = slack.methods(botToken).filesUpload(r -> r
                    .channels(Arrays.asList(channelId))
                    .file(file)
                    .filename("sample.txt")
                    .initialComment("initial comment")
                    .title("file title"));
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
            fileObj = response.getFile();

            assertThat(fileObj.getTitle(), is("file title"));
            assertThat(fileObj.getName(), is("sample.txt"));
            assertThat(fileObj.getMimetype(), is("text/plain"));
            assertThat(fileObj.getFiletype(), is("text"));
            assertThat(fileObj.getPrettyType(), is("Plain Text"));
            assertThat(fileObj.getSize(), is(19648));
            assertThat(fileObj.isEditable(), is(true));

            assertThat(fileObj.isPreviewTruncated(), is(true));
            assertThat(fileObj.getLines(), is(182));
            assertThat(fileObj.getLinesMore(), is(177));

            // image related attributes should be null
            assertThat(fileObj.getImageExifRotation(), is(nullValue()));
            assertThat(fileObj.getPjpeg(), is(nullValue()));
            assertThat(fileObj.getOriginalWidth(), is(nullValue()));
            assertThat(fileObj.getThumb360Width(), is(nullValue()));
            assertThat(fileObj.getThumb480Width(), is(nullValue()));
            assertThat(fileObj.getOriginalHeight(), is(nullValue()));
            assertThat(fileObj.getThumb360Height(), is(nullValue()));
            assertThat(fileObj.getThumb480Height(), is(nullValue()));

            assertThat(fileObj.getMode(), is("snippet"));
            assertThat(fileObj.isHasRichPreview(), is(false));
            assertThat(fileObj.isStarred(), is(false));
            assertThat(fileObj.isPublic(), is(true));
            assertThat(fileObj.isPublicUrlShared(), is(false));

            assertThat(fileObj.getChannels().size(), is(1));
            assertThat(fileObj.getGroups().size(), is(0));
            assertThat(fileObj.getIms().size(), is(0));

            assertThat(fileObj.getShares(), is(notNullValue()));
            assertThat(fileObj.getShares().getPublicChannels(), is(notNullValue()));
            assertThat(fileObj.getShares().getPublicChannels().get(channelId), is(notNullValue()));

            assertThat(fileObj.getShares().getPrivateChannels(), is(nullValue()));
        }

        {
            ChatDeleteResponse response = slack.methods(botToken).chatDelete(r -> r
                    .channel(channelId)
                    .ts(fileObj
                            .getShares()
                            .getPublicChannels().get(channelId).get(0)
                            .getTs())
            );
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }

        {
            FilesDeleteResponse response = slack.methods(botToken).filesDelete(r -> r.file(fileObj.getId()));
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }
    }

    @Test
    @Ignore
    public void createLongTextFile_v2() throws Exception {
        File file = new File("src/test/resources/sample_long.txt");
        com.slack.api.model.File fileObj = null;
        String ts = null;
        {
            FilesUploadV2Response response = slack.methods(botToken).filesUploadV2(r -> r
                            .file(file)
                            .channel(channelId)
                            .initialComment("initial comment")
                    // Enable the internal helper to use the file's name for both filename and title
                    //.filename("sample.txt")
                    // .title("file title")
            );
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));

            fileObj = response.getFiles().get(0);
            // I know this is a bit long but this can be necessary for test stability
            ts = fileObj != null && fileObj.getShares().getPublicChannels() != null
                    ? fileObj.getShares().getPublicChannels().get(channelId).get(0).getTs() : null;
            while (ts == null) {
                String fileId = fileObj.getId();
                fileObj = slack.methods(botToken).filesInfo(r -> r.file(fileId)).getFile();
                if (fileObj.getShares().getPublicChannels() != null) {
                    ts = fileObj.getShares().getPublicChannels().get(channelId).get(0).getTs();
                }
                Thread.sleep(2000L);
            }

            fileObj = slack.methods(botToken).filesInfo(r -> r.file(response.getFile().getId())).getFile();

            assertThat(fileObj.getTitle(), is("sample_long.txt"));
            assertThat(fileObj.getName(), is("sample_long.txt"));
            assertThat(fileObj.getMimetype(), is(anyOf(is(""), is("text/plain")))); // only "text/plain" for legacy
            assertThat(fileObj.getFiletype(), is(anyOf(is(""), is("text")))); // only "text" for legacy
            assertThat(fileObj.getPrettyType(), is(anyOf(is(""), is("Plain Text")))); // only "Plain Text" for legacy
            assertThat(fileObj.getSize(), is(19648));
            assertThat(fileObj.isEditable(), is(true));

            assertThat(fileObj.isPreviewTruncated(), is(true));
            assertThat(fileObj.getLines(), is(182));
            assertThat(fileObj.getLinesMore(), is(177));

            // image related attributes should be null
            assertThat(fileObj.getImageExifRotation(), is(nullValue()));
            assertThat(fileObj.getPjpeg(), is(nullValue()));
            assertThat(fileObj.getOriginalWidth(), is(nullValue()));
            assertThat(fileObj.getThumb360Width(), is(nullValue()));
            assertThat(fileObj.getThumb480Width(), is(nullValue()));
            assertThat(fileObj.getOriginalHeight(), is(nullValue()));
            assertThat(fileObj.getThumb360Height(), is(nullValue()));
            assertThat(fileObj.getThumb480Height(), is(nullValue()));

            assertThat(fileObj.getMode(), is("snippet"));
            assertThat(fileObj.isHasRichPreview(), is(false));
            assertThat(fileObj.isStarred(), is(false));
            // this can be delayed
            // assertThat(fileObj.isPublic(), is(true));
            assertThat(fileObj.isPublicUrlShared(), is(false));

            // this can be delayed
            // assertThat(fileObj.getChannels().size(), is(1));
            assertThat(fileObj.getGroups().size(), is(0));
            assertThat(fileObj.getIms().size(), is(0));

            assertThat(fileObj.getShares(), is(notNullValue()));
            // this can be delayed
            // assertThat(fileObj.getShares().getPublicChannels(), is(notNullValue()));
            // assertThat(fileObj.getShares().getPublicChannels().get(channelId), is(notNullValue()));

            assertThat(fileObj.getShares().getPrivateChannels(), is(nullValue()));
        }

        {
            final String _ts = ts;
            ChatDeleteResponse response = slack.methods(botToken).chatDelete(r -> r
                    .channel(channelId)
                    .ts(_ts)
            );
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }

        {
            String fileId = fileObj.getId();
            FilesDeleteResponse response = slack.methods(botToken).filesDelete(r -> r.file(fileId));
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }
    }

    @Test
    public void createLongTextFile_v2_full_args() throws Exception {
        File file = new File("src/test/resources/sample_long.txt");
        com.slack.api.model.File fileObj;
        {
            FilesUploadV2Response response = slack.methods(botToken).filesUploadV2(r -> r
                    .file(file)
                    .channel(channelId)
                    .initialComment("initial comment")
                    .filename("sample.txt")
                    .title("file title")
            );
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
            assertThat(response.getFile().getTitle(), is("file title"));
            assertThat(response.getFile().getName(), is("sample.txt"));

            // I know this is a bit long but this can be necessary for test stability
            Thread.sleep(10000L);
            fileObj = slack.methods(botToken).filesInfo(r -> r.file(response.getFile().getId())).getFile();

            assertThat(fileObj.getTitle(), is("file title"));
            assertThat(fileObj.getName(), is("sample.txt"));
        }
        {
            ChatDeleteResponse response = slack.methods(botToken).chatDelete(r -> r
                    .channel(channelId)
                    .ts(fileObj
                            .getShares()
                            .getPublicChannels().get(channelId).get(0)
                            .getTs())
            );
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }
    }

    @Test
    public void createTextFile_v2_customized_share_message() throws Exception {
        com.slack.api.model.File fileObj;
        String ts = null;
        {
            FilesUploadV2Response response = slack.methods(botToken).filesUploadV2(r -> r
                    .content("howdy")
                    .channel(channelId)
                    .filename("sample.txt")
                    .iconEmoji(":chart_with_upwards_trend:")
                    .username("My Bot")
            );
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));

            fileObj = response.getFile();
            while (ts == null) {
                if (fileObj.getShares() != null && fileObj.getShares().getPublicChannels() != null) {
                    ts = fileObj.getShares().getPublicChannels().get(channelId).get(0).getTs();
                } else {
                    Thread.sleep(2000L);
                    String fileId = fileObj.getId();
                    fileObj = slack.methods(botToken).filesInfo(r -> r.file(fileId)).getFile();
                }
            }
        }
        {
            final String _ts = ts;
            ConversationsHistoryResponse response = slack.methods(botToken).conversationsHistory(r -> r
                    .channel(channelId)
                    .latest(_ts)
                    .inclusive(true)
                    .limit(1)
            );
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
            assertThat(response.getMessages().get(0).getUsername(), is("My Bot"));
            assertThat(response.getMessages().get(0).getIcons().getEmoji(), is(":chart_with_upwards_trend:"));
        }
        {
            final String _ts = ts;
            ChatDeleteResponse response = slack.methods(botToken).chatDelete(r -> r
                    .channel(channelId)
                    .ts(_ts)
            );
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }
        {
            String fileId = fileObj.getId();
            FilesDeleteResponse response = slack.methods(botToken).filesDelete(r -> r.file(fileId));
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void createImageFileAndComments() throws IOException, SlackApiException {
        File file = new File("src/test/resources/seratch.jpg");
        com.slack.api.model.File fileObj;
        {
            FilesUploadResponse response = slack.methods().filesUpload(r -> r
                    .token(userToken)
                    .channels(Arrays.asList(channelId))
                    .file(file)
                    .filename("seratch.jpg")
                    .initialComment("This is me!")
                    .title("@seratch"));
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
            fileObj = response.getFile();
            assertThat(fileObj.getTitle(), is("@seratch"));
            assertThat(fileObj.getName(), is("seratch.jpg"));
            assertThat(fileObj.getMimetype(), is("image/jpeg"));
            assertThat(fileObj.getFiletype(), is("jpg"));
            assertThat(fileObj.getPrettyType(), is("JPEG"));
            assertThat(fileObj.getSize(), is(30317));
            assertThat(fileObj.isEditable(), is(false));

            if (fileObj.getImageExifRotation() != null) {
                // This field is occasionally returned as null
                assertThat(fileObj.getImageExifRotation(), is(1));
            }
            assertThat(fileObj.getPjpeg(), is(nullValue()));
            assertThat(fileObj.getOriginalWidth(), is("400"));
            assertThat(fileObj.getThumb360Width(), is("360"));
            assertThat(fileObj.getThumb480Width(), is(nullValue()));
            assertThat(fileObj.getOriginalHeight(), is("400"));
            assertThat(fileObj.getThumb360Height(), is("360"));
            assertThat(fileObj.getThumb480Height(), is(nullValue()));

            assertThat(fileObj.getMode(), is("hosted"));
            assertThat(fileObj.isHasRichPreview(), is(false));
            assertThat(fileObj.isStarred(), is(false));
            assertThat(fileObj.isPublic(), is(true));
            assertThat(fileObj.isPublicUrlShared(), is(false));

            assertThat(fileObj.getChannels().size(), is(1));
            assertThat(fileObj.getGroups().size(), is(0));
            assertThat(fileObj.getIms().size(), is(0));

            assertThat(fileObj.getShares(), is(notNullValue()));
            assertThat(fileObj.getShares().getPublicChannels(), is(notNullValue()));
            assertThat(fileObj.getShares().getPublicChannels().get(channelId), is(notNullValue()));

            assertThat(fileObj.getShares().getPrivateChannels(), is(nullValue()));
        }

        {
            FilesInfoResponse response = slack.methods().filesInfo(FilesInfoRequest.builder()
                    .token(userToken)
                    .file(fileObj.getId())
                    .build());
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }

        {
            FilesSharedPublicURLResponse response = slack.methods().filesSharedPublicURL(
                    FilesSharedPublicURLRequest.builder().token(userToken).file(fileObj.getId()).build());
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }

        {
            FilesRevokePublicURLResponse response = slack.methods().filesRevokePublicURL(
                    FilesRevokePublicURLRequest.builder().token(userToken).file(fileObj.getId()).build());
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }

        {
            ChatDeleteResponse response = slack.methods().chatDelete(ChatDeleteRequest.builder()
                    .token(userToken)
                    .channel(channelId)
                    .ts(fileObj
                            .getShares()
                            .getPublicChannels().get(channelId).get(0)
                            .getTs())
                    .build()
            );
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }

        {
            FilesDeleteResponse response = slack.methods().filesDelete(FilesDeleteRequest.builder()
                    .token(userToken)
                    .file(fileObj.getId())
                    .build());
            assertThat(response.getError(), is(nullValue()));
            assertThat(response.isOk(), is(true));
        }
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void createFileForAThread() throws IOException, SlackApiException {
        TestChannelGenerator channelGenerator = new TestChannelGenerator(testConfig, userToken);
        Conversation channel = channelGenerator.createNewPublicChannel("test" + System.currentTimeMillis());

        try {
            ChatPostMessageResponse postMessageResponse = slack.methods().chatPostMessage(r -> r
                    .token(userToken)
                    .channel(channel.getId())
                    .text("This is a test message posted by unit tests for Java Slack SDK library")
                    .replyBroadcast(false));
            assertThat(postMessageResponse.getError(), is(nullValue()));
            assertThat(postMessageResponse.isOk(), is(true));

            ChatPostMessageResponse postThread1Response = slack.methods().chatPostMessage(r -> r
                    .token(userToken)
                    .channel(channel.getId())
                    .threadTs(postMessageResponse.getTs())
                    .text("[thread 1] This is a test message posted by unit tests for Java Slack SDK library")
                    .replyBroadcast(false));
            assertThat(postThread1Response.getError(), is(nullValue()));
            assertThat(postThread1Response.isOk(), is(true));

            File file = new File("src/test/resources/sample.txt");
            com.slack.api.model.File fileObj;
            {
                FilesUploadResponse response = slack.methods().filesUpload(r -> r
                        .token(userToken)
                        .file(file)
                        .filename("sample.txt")
                        .initialComment("initial comment")
                        .title("file title")
                        .threadTs(postThread1Response.getTs()));
                assertThat(response.getError(), is(nullValue()));
                assertThat(response.isOk(), is(true));
                fileObj = response.getFile();
            }

            {
                FilesInfoResponse response = slack.methods().filesInfo(r -> r
                        .token(userToken)
                        .file(fileObj.getId()));
                assertThat(response.getError(), is(nullValue()));
                assertThat(response.isOk(), is(true));
            }
        } finally {
            channelGenerator.archiveChannel(channel);
        }
    }

    @Test
    public void createFileForAThread_v2() throws IOException, SlackApiException {
        TestChannelGenerator channelGenerator = new TestChannelGenerator(testConfig, userToken);
        Conversation channel = channelGenerator.createNewPublicChannel("test" + System.currentTimeMillis());

        try {
            ChatPostMessageResponse postMessageResponse = slack.methods().chatPostMessage(r -> r
                    .token(userToken)
                    .channel(channel.getId())
                    .text("This is a test message posted by unit tests for Java Slack SDK library")
                    .replyBroadcast(false));
            assertThat(postMessageResponse.getError(), is(nullValue()));
            assertThat(postMessageResponse.isOk(), is(true));

            ChatPostMessageResponse postThread1Response = slack.methods().chatPostMessage(r -> r
                    .token(userToken)
                    .channel(channel.getId())
                    .threadTs(postMessageResponse.getTs())
                    .text("[thread 1] This is a test message posted by unit tests for Java Slack SDK library")
                    .replyBroadcast(false));
            assertThat(postThread1Response.getError(), is(nullValue()));
            assertThat(postThread1Response.isOk(), is(true));

            File file = new File("src/test/resources/sample.txt");
            com.slack.api.model.File fileObj;
            {
                FilesUploadV2Response response = slack.methods().filesUploadV2(r -> r
                        .token(userToken)
                        .file(file)
                        .filename("sample.txt")
                        .initialComment("initial comment")
                        .title("file title")
                        .threadTs(postThread1Response.getTs()));
                assertThat(response.getError(), is(nullValue()));
                assertThat(response.isOk(), is(true));
                fileObj = response.getFile();
            }

            {
                FilesInfoResponse response = slack.methods().filesInfo(r -> r
                        .token(userToken)
                        .file(fileObj.getId()));
                assertThat(response.getError(), is(nullValue()));
                assertThat(response.isOk(), is(true));
            }
        } finally {
            channelGenerator.archiveChannel(channel);
        }
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void issue523_text() throws IOException, SlackApiException {
        MethodsClient slackMethods = slack.methods(userToken);
        File file = new File("src/test/resources/sample.txt");
        byte[] fileData = Files.readAllBytes(Paths.get(file.toURI()));
        FilesUploadResponse response = slackMethods.filesUpload(r -> r.fileData(fileData).filename("sample.txt"));
        assertThat(response.getError(), is(nullValue()));
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void issue523_image() throws IOException, SlackApiException {
        MethodsClient slackMethods = slack.methods(userToken);
        File file = new File("src/test/resources/user_photo.jpg");
        byte[] fileData = Files.readAllBytes(Paths.get(file.toURI()));
        FilesUploadResponse response = slackMethods.filesUpload(r -> r.fileData(fileData).filename("sample.jpg"));
        assertThat(response.getError(), is(nullValue()));
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void issue523_text_no_filename() throws IOException, SlackApiException {
        MethodsClient slackMethods = slack.methods(userToken);
        File file = new File("src/test/resources/sample.txt");
        byte[] fileData = Files.readAllBytes(Paths.get(file.toURI()));
        FilesUploadResponse response = slackMethods.filesUpload(r -> r.fileData(fileData));
        // assertThat(response.getError(), is("no_file_data"));
        assertThat(response.getError(), is(nullValue()));
    }

    @Test
    public void issue523_text_no_filename_v2() throws IOException, SlackApiException {
        MethodsClient slackMethods = slack.methods(userToken);
        File file = new File("src/test/resources/sample.txt");
        byte[] fileData = Files.readAllBytes(Paths.get(file.toURI()));
        FilesUploadV2Response response = slackMethods.filesUploadV2(r -> r.fileData(fileData));
        // assertThat(response.getError(), is("no_file_data"));
        assertThat(response.getError(), is(nullValue()));
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void issue523_image_no_filename() throws IOException, SlackApiException {
        MethodsClient slackMethods = slack.methods(userToken);
        File file = new File("src/test/resources/user_photo.jpg");
        byte[] fileData = Files.readAllBytes(Paths.get(file.toURI()));
        FilesUploadResponse response = slackMethods.filesUpload(r -> r.fileData(fileData));
        // assertThat(response.getError(), is("no_file_data"));
        assertThat(response.getError(), is(nullValue()));
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void uploadAndPostMessage() throws IOException, SlackApiException, InterruptedException {
        MethodsClient slackMethods = slack.methods(botToken);

        ChatPostMessageResponse message = slackMethods.chatPostMessage(r -> r
                .channel("#random")
                .asUser(true)
                .text("Uploading a file..."));
        assertThat(message.getError(), is(nullValue()));

        String channelId = message.getChannel();

        // Share the file in a private channel
        UsersConversationsResponse userPrivateChannels = slackMethods.usersConversations(r -> r
                .types(Arrays.asList(ConversationType.PRIVATE_CHANNEL))
                .excludeArchived(true)
        );
        assertThat(userPrivateChannels.getError(), is(nullValue()));
        assertThat(userPrivateChannels.getChannels().size(), is(greaterThan(0)));

        String privateChannelId = userPrivateChannels.getChannels().get(0).getId();

        File file = new File("src/test/resources/sample.txt");
        com.slack.api.model.File fileObj;
        {
            FilesUploadResponse response = slackMethods.filesUpload(r -> r
                    .file(file)
                    .initialComment("test")
                    .filetype("text")
                    .filename("sample.txt")
                    .title("file title"));
            assertThat(response.getError(), is(nullValue()));
            fileObj = response.getFile();
        }

        {
            // This operation doesn't attach the uploaded files
            ChatUpdateResponse modification = slackMethods.chatUpdate(ChatUpdateRequest.builder()
                    .channel(channelId)
                    .ts(message.getTs())
                    .text(fileObj.getPermalink())
                    .build());
            assertThat(modification.getError(), is(nullValue()));
        }

        {
            // This operation attaches the upload file in the message.
            ChatPostMessageResponse newMessage = slackMethods.chatPostMessage(ChatPostMessageRequest.builder()
                    .channel(channelId)
                    .text(fileObj.getPermalink())
                    .asUser(true)
                    .build());
            assertThat(newMessage.getError(), is(nullValue()));
        }

        {
            ChatPostMessageResponse newMessage = slackMethods.chatPostMessage(ChatPostMessageRequest.builder()
                    .channel(privateChannelId)
                    .text(fileObj.getPermalink())
                    .unfurlLinks(true)
                    .unfurlMedia(true)
                    .build());
            assertThat(newMessage.getError(), is(nullValue()));
        }

        Thread.sleep(3_000L);

        // verify if the shares is expected
        FilesInfoResponse fileInfo = slackMethods.filesInfo(r -> r.file(fileObj.getId()));
        assertThat(fileInfo.getError(), is(nullValue()));
        assertThat(fileInfo.getFile().getShares().getPublicChannels(), is(notNullValue()));
        assertThat(fileInfo.getFile().getShares().getPrivateChannels(), is(notNullValue()));

        FilesUploadResponse uploadAndSharedInTwoTypesOfChannels = slackMethods.filesUpload(r -> r
                .file(file)
                .initialComment("test")
                .filetype("text")
                .filename("sample.txt")
                .title("file title")
                .channels(Arrays.asList(channelId, privateChannelId))
        );
        assertThat(uploadAndSharedInTwoTypesOfChannels.getError(), is(nullValue()));
        assertThat(uploadAndSharedInTwoTypesOfChannels.getFile().getShares().getPublicChannels(), is(notNullValue()));
        assertThat(uploadAndSharedInTwoTypesOfChannels.getFile().getShares().getPrivateChannels(), is(notNullValue()));
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void uploadInThreads() throws Exception {
        MethodsClient slackMethods = slack.methods(userToken);

        ChatPostMessageResponse message = slackMethods.chatPostMessage(r -> r
                .channel("#random")
                .text("Uploading a file in thread..."));
        assertThat(message.getError(), is(nullValue()));
        String threadTs = message.getTs();
        String channelId = message.getChannel();

        FilesUploadResponse upload1 = slackMethods.filesUpload(r -> r
                .channels(Arrays.asList(channelId))
                .threadTs(threadTs)
                .content("in thread")
        );
        assertThat(upload1.getError(), is(nullValue()));
        com.slack.api.model.File.ShareDetail share1 = upload1
                .getFile().getShares().getPublicChannels().get(channelId).get(0);
        assertThat(share1.getThreadTs(), is(threadTs));

        FilesUploadResponse upload2 = slackMethods.filesUpload(r -> r
                .channels(Arrays.asList(channelId))
                .threadTs(threadTs)
                .file(new File("src/test/resources/sample.txt"))
                .initialComment("test")
                .filetype("text")
                .filename("sample.txt")
                .title("file title"));
        assertThat(upload2.getError(), is(nullValue()));
        com.slack.api.model.File.ShareDetail share2 = upload2
                .getFile().getShares().getPublicChannels().get(channelId).get(0);
        assertThat(share2.getThreadTs(), is(threadTs));

        ConversationsRepliesResponse replies = slackMethods.conversationsReplies(r -> r
                .channel(message.getChannel())
                .ts(message.getTs()));
        assertThat(replies.getError(), is(nullValue()));
        assertThat(replies.getMessages().get(1).getFile(), is(nullValue()));
    }

    @Ignore // usually we don't run this test as it takes long
    @Test
    public void uploadInThreads_v2() throws Exception {
        MethodsClient slackMethods = slack.methods(userToken);

        ChatPostMessageResponse message = slackMethods.chatPostMessage(r -> r
                .channel("#random")
                .text("Uploading a file in thread..."));
        assertThat(message.getError(), is(nullValue()));
        String threadTs = message.getTs();
        String channelId = message.getChannel();

        FilesUploadV2Response upload1 = slackMethods.filesUploadV2(r -> r
                .channel(channelId)
                .threadTs(threadTs)
                .content("in thread")
        );
        assertThat(upload1.getError(), is(nullValue()));

        // To deal with the delay for reflecting shares on the server-side
        Thread.sleep(10000L);
        com.slack.api.model.File.ShareDetail share1 = slackMethods.filesInfo(r -> r.file(upload1.getFile().getId()))
                .getFile().getShares().getPublicChannels().get(channelId).get(0);
        assertThat(share1.getThreadTs(), is(threadTs));

        FilesUploadV2Response upload2 = slackMethods.filesUploadV2(r -> r
                .channel(channelId)
                .threadTs(threadTs)
                .file(new File("src/test/resources/sample.txt"))
                .initialComment("test")
                .filename("sample.txt")
                .title("file title"));
        assertThat(upload2.getError(), is(nullValue()));

        // To deal with the delay for reflecting shares on the server-side
        Thread.sleep(10000L);
        com.slack.api.model.File.ShareDetail share2 = slackMethods.filesInfo(r -> r.file(upload2.getFile().getId()))
                .getFile().getShares().getPublicChannels().get(channelId).get(0);
        assertThat(share2.getThreadTs(), is(threadTs));

        ConversationsRepliesResponse replies = slackMethods.conversationsReplies(r -> r
                .channel(message.getChannel())
                .ts(message.getTs()));
        assertThat(replies.getError(), is(nullValue()));
        assertThat(replies.getMessages().get(1).getFile(), is(nullValue()));
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void issue824_gif_files() throws IOException, SlackApiException {
        loadRandomChannel();
        MethodsClient client = slack.methods(userToken);
        File file = new File("src/test/resources/slack-logo.gif");
        byte[] fileData = Files.readAllBytes(Paths.get(file.toURI()));
        FilesUploadResponse upload = client.filesUpload(r -> r
                .fileData(fileData).channels(Arrays.asList(channelId)));
        assertThat(upload.getError(), is(nullValue()));
        FilesListResponse files = client.filesList(r -> r.channel(channelId).count(1));
        assertThat(files.getError(), is(nullValue()));
        FilesInfoResponse fileInfo = client.filesInfo(r -> r.file(upload.getFile().getId()));
        assertThat(fileInfo.getError(), is(nullValue()));
    }

    @Test
    public void issue824_gif_files_v2() throws IOException, SlackApiException {
        loadRandomChannel();
        MethodsClient client = slack.methods(userToken);
        File file = new File("src/test/resources/slack-logo.gif");
        byte[] fileData = Files.readAllBytes(Paths.get(file.toURI()));
        FilesUploadV2Response upload = client.filesUploadV2(r -> r
                .fileData(fileData).channel(channelId));
        assertThat(upload.getError(), is(nullValue()));
        FilesListResponse files = client.filesList(r -> r.channel(channelId).count(1));
        assertThat(files.getError(), is(nullValue()));
        FilesInfoResponse fileInfo = client.filesInfo(r -> r.file(upload.getFile().getId()));
        assertThat(fileInfo.getError(), is(nullValue()));
    }

    @Test
    public void issue1314_non_image_files_with_v2() throws IOException, SlackApiException {
        loadRandomChannel();
        MethodsClient client = slack.methods(botToken);
        File file = new File("src/test/resources/test.zip");
        FilesUploadV2Response upload = client.filesUploadV2(r -> r
                .file(file)
                .channel(channelId)
                .initialComment("Here you are!")
        );
        assertThat(upload.getError(), is(nullValue()));
        assertThat(upload.getFile().getName(), is("test.zip"));
        assertThat(upload.getFile().getTitle(), is("test.zip"));

        FilesUploadV2Response upload2 = client.filesUploadV2(r -> r
                .uploadFiles(Arrays.asList(FilesUploadV2Request.UploadFile.builder()
                        .file(file)
                        .build()
                ))
                .channel(channelId)
                .initialComment("Here you are!")
        );
        assertThat(upload2.getFiles().get(0).getName(), is("test.zip"));
        assertThat(upload2.getFiles().get(0).getTitle(), is("test.zip"));
        assertThat(upload2.getError(), is(nullValue()));
    }

    @Ignore // "method_deprecated" 2025-11-12 https://docs.slack.dev/changelog/2025/03/17/files-upload-extension/
    @Test
    public void fileLinks() throws Exception {
        loadRandomChannelId();
        FilesUploadResponse fileUpload = slack.methods(botToken).filesUpload(r -> r
                .channels(Arrays.asList(randomChannelId))
                .content("text file example")
        );
        assertThat(fileUpload.getError(), is(nullValue()));

        ChatPostMessageResponse newMessage = slack.methods(botToken).chatPostMessage(r -> r
                .channel(randomChannelId)
                .text("Here you are: " + fileUpload.getFile().getPermalink())
                .unfurlLinks(true)
        );
        assertThat(newMessage.getError(), is(nullValue()));

        ConversationsHistoryResponse history = slack.methods(botToken).conversationsHistory(r -> r
                .channel(randomChannelId)
                .limit(2)
        );
        assertThat(history.getError(), is(nullValue()));

        ConversationsRepliesResponse replies = slack.methods(botToken).conversationsReplies(r -> r
                .channel(randomChannelId)
                .ts(history.getMessages().get(0).getTs())
        );
        assertThat(replies.getError(), is(nullValue()));
    }

    @Test
    public void filesUploadV2_single_file() throws Exception {
        loadRandomChannelId();
        MethodsClient client = slack.methods(botToken);

        File file1 = new File("src/test/resources/sample.txt");
        FilesUploadV2Response response = client.filesUploadV2(r -> r
                .file(file1)
                .title("sample.txt")
                .filename("sample.txt")
                .snippetType("text")
                .channel(randomChannelId)
                .initialComment("Here you are :wave:")
        );
        assertThat(response.getError(), is(nullValue()));

        List<String> expectedFileIds = response.getFiles().stream()
                .map(a -> a.getId()).collect(Collectors.toList());

        int count = 0;
        ConversationsHistoryResponse history = null;
        List<String> actualFileIds = null;
        while (count < 10) {
            count++;
            history = client.conversationsHistory(r -> r
                    .channel(randomChannelId)
                    .limit(1)
            );
            if (history.getMessages().get(0).getFiles() != null) {
                actualFileIds = history.getMessages().get(0).getFiles().stream()
                        .map(a -> a.getId()).sorted().collect(Collectors.toList());
                if (actualFileIds.stream().collect(Collectors.joining(","))
                        .equals(expectedFileIds.stream().collect(Collectors.joining(",")))) {
                    break;
                }
            }
            Thread.sleep(3000L);
        }
        assertThat(history.getError(), is(nullValue()));
        assertThat(history.getMessages().get(0).getFiles(), is(notNullValue()));
        assertThat(actualFileIds, is(expectedFileIds));

        FilesInfoResponse file1info = client.filesInfo(r -> r.file(response.getFile().getId()));
        assertThat(file1info.getFile().getShares().getPublicChannels().get(randomChannelId), is(notNullValue()));
    }

    @Test
    public void filesUploadV2_two_files() throws Exception {
        loadRandomChannelId();
        MethodsClient client = slack.methods(botToken);

        File file1 = new File("src/test/resources/sample.txt");
        File file2 = new File("src/test/resources/seratch.jpg");

        FilesUploadV2Response response = client.filesUploadV2(r -> r
                .uploadFiles(Arrays.asList(
                        FilesUploadV2Request.UploadFile.builder()
                                .file(file1)
                                .filename("sample.txt")
                                .title("a")
                                .snippetType("text")
                                .build(),
                        FilesUploadV2Request.UploadFile.builder()
                                .file(file2)
                                .filename("sample.jpg")
                                .title("b")
                                .altTxt("alt text 2")
                                .build()
                ))
                .channel(randomChannelId)
                .initialComment("Here are the uploaded files :wave:")
        );

        List<String> expectedFileIds = response.getFiles().stream()
                .map(a -> a.getId()).sorted().collect(Collectors.toList());

        int count = 0;
        ConversationsHistoryResponse history = null;
        List<String> actualFileIds = null;
        while (count < 20) {
            count++;
            history = client.conversationsHistory(r -> r
                    .channel(randomChannelId)
                    .limit(1)
            );
            if (history.getMessages().get(0).getFiles() != null) {
                actualFileIds = history.getMessages().get(0).getFiles().stream()
                        .map(a -> a.getId()).sorted().collect(Collectors.toList());
                if (actualFileIds.stream().collect(Collectors.joining(","))
                        .equals(expectedFileIds.stream().collect(Collectors.joining(",")))) {
                    break;
                }
            }
            Thread.sleep(3000L);
        }
        assertThat(history.getError(), is(nullValue()));
        assertThat(history.getMessages().get(0).getFiles(), is(notNullValue()));
        assertThat(actualFileIds, is(expectedFileIds));
        FilesInfoResponse file1info = client.filesInfo(r -> r.file(response.getFiles().get(0).getId()));
        assertThat(file1info.getFile().getShares().getPublicChannels().get(randomChannelId), is(notNullValue()));
    }

    @Test
    public void filesUploadV2_manual_single_file() throws Exception {
        loadRandomChannelId();
        MethodsClient client = slack.methods(botToken);
        OkHttpClient okHttpClient = SlackHttpClient.buildOkHttpClient(slack.getConfig());

        File file1 = new File("src/test/resources/sample.txt");
        byte[] bytes1 = Files.readAllBytes(file1.toPath());
        FilesGetUploadURLExternalResponse file1Upload = client.filesGetUploadURLExternal(r -> r
                .filename("sample.txt")
                .length(bytes1.length)
                .snippetType("text")
        );
        assertThat(file1Upload.getError(), is(nullValue()));

        Response upload1Result = okHttpClient.newCall(new Request.Builder()
                .url(file1Upload.getUploadUrl())
                .post(RequestBody.create(bytes1))
                .build()).execute();
        assertThat(upload1Result.code(), is(200));
        assertThat(upload1Result.body().string(), is("OK - 57"));

        // Complete
        List<FilesCompleteUploadExternalRequest.FileDetails> files = Arrays.asList(
                FilesCompleteUploadExternalRequest.FileDetails.builder().id(file1Upload.getFileId()).title("a").build()
        );
        FilesCompleteUploadExternalResponse completion = client.filesCompleteUploadExternal(r -> r
                .files(files)
                .channelId(randomChannelId)
                .initialComment("Here is the uploaded file :wave:")
        );
        assertThat(completion.getError(), is(nullValue()));

        List<String> expectedFileIds = Arrays.asList(file1Upload.getFileId());

        int count = 0;
        ConversationsHistoryResponse history = null;
        List<String> actualFileIds = null;
        while (count < 40) {
            count++;
            history = client.conversationsHistory(r -> r
                    .channel(randomChannelId)
                    .limit(1)
            );
            if (history.getMessages().get(0).getFiles() != null) {
                actualFileIds = history.getMessages().get(0).getFiles().stream()
                        .map(a -> a.getId()).sorted().collect(Collectors.toList());
                if (actualFileIds.stream().collect(Collectors.joining(","))
                        .equals(expectedFileIds.stream().collect(Collectors.joining(",")))) {
                    break;
                }
            }
            Thread.sleep(3000L);
        }
        assertThat(history.getError(), is(nullValue()));
        assertThat(history.getMessages().get(0).getFiles(), is(notNullValue()));
        assertThat(actualFileIds, is(expectedFileIds));
        FilesInfoResponse file1info = client.filesInfo(r -> r.file(file1Upload.getFileId()));
        assertThat(file1info.getFile().getShares().getPublicChannels().get(randomChannelId), is(notNullValue()));
    }

    @Test
    public void filesUploadV2_manual_two_files() throws Exception {
        loadRandomChannelId();
        MethodsClient client = slack.methods(botToken);
        OkHttpClient okHttpClient = SlackHttpClient.buildOkHttpClient(slack.getConfig());

        // file 1
        File file1 = new File("src/test/resources/sample.txt");
        byte[] bytes1 = Files.readAllBytes(file1.toPath());
        FilesGetUploadURLExternalResponse file1Upload = client.filesGetUploadURLExternal(r -> r
                .filename("sample.txt")
                .length(bytes1.length)
                .snippetType("text")
        );
        assertThat(file1Upload.getError(), is(nullValue()));

        Response upload1Result = okHttpClient.newCall(new Request.Builder()
                .url(file1Upload.getUploadUrl())
                .post(RequestBody.create(bytes1))
                .build()).execute();
        assertThat(upload1Result.code(), is(200));
        assertThat(upload1Result.body().string(), is("OK - 57"));

        // file 2
        File file2 = new File("src/test/resources/seratch.jpg");
        byte[] bytes2 = Files.readAllBytes(file2.toPath());
        FilesGetUploadURLExternalResponse file2Upload = client.filesGetUploadURLExternal(r -> r
                .filename("sample.jpg")
                .length(bytes2.length)
                .altTxt("alt text 2")
        );
        assertThat(file2Upload.getError(), is(nullValue()));

        Response upload2Result = okHttpClient.newCall(new Request.Builder()
                .url(file2Upload.getUploadUrl())
                .post(RequestBody.create(bytes2))
                .build()).execute();
        assertThat(upload2Result.code(), is(200));
        assertThat(upload2Result.body().string(), is("OK - 29720"));

        // Complete
        List<FilesCompleteUploadExternalRequest.FileDetails> files = Arrays.asList(
                FilesCompleteUploadExternalRequest.FileDetails.builder().id(file1Upload.getFileId()).title("a").build(),
                FilesCompleteUploadExternalRequest.FileDetails.builder().id(file2Upload.getFileId()).title("b").build()
        );
        FilesCompleteUploadExternalResponse completion = client.filesCompleteUploadExternal(r -> r
                .files(files)
                .channelId(randomChannelId)
                .initialComment("Here are the uploaded files :wave:")
        );
        assertThat(completion.getError(), is(nullValue()));

        List<String> expectedFileIds = Arrays.asList(
                file1Upload.getFileId(),
                file2Upload.getFileId()
        ).stream().sorted().collect(Collectors.toList());

        int count = 0;
        ConversationsHistoryResponse history = null;
        List<String> actualFileIds = null;
        while (count < 10) {
            count++;
            history = client.conversationsHistory(r -> r
                    .channel(randomChannelId)
                    .limit(1)
            );
            if (history.getMessages().get(0).getFiles() != null) {
                actualFileIds = history.getMessages().get(0).getFiles().stream()
                        .map(a -> a.getId()).sorted().collect(Collectors.toList());
                if (actualFileIds.stream().collect(Collectors.joining(","))
                        .equals(expectedFileIds.stream().collect(Collectors.joining(",")))) {
                    break;
                }
            }
            Thread.sleep(3000L);
        }
        assertThat(history.getError(), is(nullValue()));
        assertThat(history.getMessages().get(0).getFiles(), is(notNullValue()));
        assertThat(actualFileIds, is(expectedFileIds));
        FilesInfoResponse file1info = client.filesInfo(r -> r.file(file1Upload.getFileId()));
        assertThat(file1info.getFile().getShares().getPublicChannels().get(randomChannelId), is(notNullValue()));
    }

    @Test
    public void issue1345_filesUploadV2_multiple() throws IOException, SlackApiException {
        loadRandomChannelId();
        MethodsClient slackMethods = slack.methods(userToken);

        byte[] fileData = Files.readAllBytes(Paths.get("src/test/resources/sample.txt"));

        // note: this test can be done using only one file as everything tested applies to each file individually - the only important thing is to use "uploadFiles" instead of direct values
        FilesUploadV2Request.UploadFile uploadFile = FilesUploadV2Request.UploadFile.builder().filename("issue1345_test.txt").title("issue1345 test").fileData(fileData).build();
        FilesUploadV2Response response = slackMethods.filesUploadV2(r -> r.uploadFiles(Arrays.asList(uploadFile)));

        assertThat(response.getError(), is(nullValue()));
        assertThat(response.getFiles().get(0).getName(), is("issue1345_test.txt"));
        assertThat(response.getFiles().get(0).getTitle(), is("issue1345 test"));
    }

    @Test
    public void issue1345_filesUploadV2_multiple_no_title() throws IOException, SlackApiException {
        loadRandomChannelId();
        MethodsClient slackMethods = slack.methods(userToken);

        byte[] fileData = Files.readAllBytes(Paths.get("src/test/resources/sample.txt"));

        // note: this test can be done using only one file as everything tested applies to each file individually - the only important thing is to use "uploadFiles" instead of direct values
        FilesUploadV2Request.UploadFile uploadFile = FilesUploadV2Request.UploadFile.builder().filename("issue1345_test.txt").fileData(fileData).build();
        FilesUploadV2Response response = slackMethods.filesUploadV2(r -> r.uploadFiles(Arrays.asList(uploadFile)));

        assertThat(response.getError(), is(nullValue()));
        assertThat(response.getFiles().get(0).getName(), is("issue1345_test.txt"));
        // title should default to filename
        assertThat(response.getFiles().get(0).getTitle(), is("issue1345_test.txt"));
    }

    @Test
    public void issue1345_filesUploadV2_multiple_no_filename() throws IOException, SlackApiException {
        loadRandomChannelId();
        MethodsClient slackMethods = slack.methods(userToken);

        byte[] fileData = Files.readAllBytes(Paths.get("src/test/resources/sample.txt"));

        // note: this test can be done using only one file as everything tested applies to each file individually - the only important thing is to use "uploadFiles" instead of direct values
        FilesUploadV2Request.UploadFile uploadFile = FilesUploadV2Request.UploadFile.builder().title("issue1345 test").fileData(fileData).build();
        FilesUploadV2Response response = slackMethods.filesUploadV2(r -> r.uploadFiles(Arrays.asList(uploadFile)));

        assertThat(response.getError(), is(nullValue()));
        // filename defaults to "Uploaded file", which will be converted by slack servers to be lowercase only, contain no special characters but underscores, dots and dashes, etc.
        assertThat(response.getFiles().get(0).getName(), is("Uploaded file"));
        // title should be unaffected if it has a value set
        assertThat(response.getFiles().get(0).getTitle(), is("issue1345 test"));
    }

    @Test
    public void issue1345_filesUploadV2_multiple_no_filename_no_title_file() throws IOException, SlackApiException {
        loadRandomChannelId();
        MethodsClient slackMethods = slack.methods(userToken);

        File file = new File("src/test/resources/sample.txt");

        // note: this test can be done using only one file as everything tested applies to each file individually - the only important thing is to use "uploadFiles" instead of direct values
        FilesUploadV2Request.UploadFile uploadFile = FilesUploadV2Request.UploadFile.builder().file(file).build();
        FilesUploadV2Response response = slackMethods.filesUploadV2(r -> r.uploadFiles(Arrays.asList(uploadFile)));

        assertThat(response.getError(), is(nullValue()));
        // filename defaults to "Uploaded file", which will be converted by slack servers to be lowercase only, contain no special characters but underscores, dots and dashes, etc.
        assertThat(response.getFiles().get(0).getName(), is("sample.txt"));
        // title should be unaffected if it has a value set
        assertThat(response.getFiles().get(0).getTitle(), is("sample.txt"));
    }

    @Test
    public void issue1345_filesUploadV2_multiple_no_filename_no_title() throws IOException, SlackApiException {
        loadRandomChannelId();
        MethodsClient slackMethods = slack.methods(userToken);

        byte[] fileData = Files.readAllBytes(Paths.get("src/test/resources/sample.txt"));

        // note: this test can be done using only one file as everything tested applies to each file individually - the only important thing is to use "uploadFiles" instead of direct values
        FilesUploadV2Request.UploadFile uploadFile = FilesUploadV2Request.UploadFile.builder().fileData(fileData).build();
        FilesUploadV2Response response = slackMethods.filesUploadV2(r -> r.uploadFiles(Arrays.asList(uploadFile)));

        assertThat(response.getError(), is(nullValue()));
        // filename defaults to "Uploaded file", which will be converted by slack servers to be lowercase only, contain no special characters but underscores, dots and dashes, etc.
        assertThat(response.getFiles().get(0).getName(), is("Uploaded file"));
        // title defaults to filename, which is (as this is defaulted on the client side) "Uploaded file"
        assertThat(response.getFiles().get(0).getTitle(), is("Uploaded file"));
    }

    @Test
    public void filesUploadV2_channels() throws Exception {
        loadRandomChannelId();
        loadGeneralChannelId();
        MethodsClient client = slack.methods(botToken);

        File file1 = new File("src/test/resources/sample.txt");
        FilesUploadV2Response response = client.filesUploadV2(r -> r
                .file(file1)
                .title("sample.txt")
                .filename("sample.txt")
                .snippetType("text")
                .channels(Arrays.asList(generalChannelId, randomChannelId))
                .initialComment("Here you are :wave:")
        );
        assertThat(response.getError(), is(nullValue()));

        List<String> expectedFileIds = response.getFiles().stream()
                .map(a -> a.getId()).collect(Collectors.toList());

        int count = 0;
        ConversationsHistoryResponse history = null;
        List<String> actualFileIds = null;
        while (count < 10) {
            count++;
            history = client.conversationsHistory(r -> r
                    .channel(randomChannelId)
                    .limit(1)
            );
            if (history.getMessages().get(0).getFiles() != null) {
                actualFileIds = history.getMessages().get(0).getFiles().stream()
                        .map(a -> a.getId()).sorted().collect(Collectors.toList());
                if (actualFileIds.stream().collect(Collectors.joining(","))
                        .equals(expectedFileIds.stream().collect(Collectors.joining(",")))) {
                    break;
                }
            }
            Thread.sleep(3000L);
        }
        assertThat(history.getError(), is(nullValue()));
        assertThat(history.getMessages().get(0).getFiles(), is(notNullValue()));
        assertThat(actualFileIds, is(expectedFileIds));

        FilesInfoResponse file1info = client.filesInfo(r -> r.file(response.getFile().getId()));
        assertThat(file1info.getFile().getShares().getPublicChannels().get(randomChannelId), is(notNullValue()));
    }

    @Test
    public void sharedFileWithReply_recordsReplyShareDetail() throws Exception {
        // Upload a file into a channel, reply in its thread, then read files.info so the
        // recorded shares.public entry carries the reply-dependent detail (latest_reply,
        // reply_count, reply_users, reply_users_count). Without a reply these fields are
        // absent, so the generated response types would otherwise miss them.
        File file = new File("src/test/resources/sample.txt");
        FilesUploadV2Response upload = slack.methods(botToken).filesUploadV2(r -> r
                .file(file)
                .channel(channelId)
                .filename("sample.txt")
                .title("shared file with reply"));
        assertThat(upload.getError(), is(nullValue()));
        assertThat(upload.isOk(), is(true));

        String fileId = upload.getFile().getId();

        // The share ts may not be present immediately after upload; poll files.info for it.
        String shareTs = null;
        for (int i = 0; i < 10 && shareTs == null; i++) {
            com.slack.api.model.File fileObj =
                    slack.methods(botToken).filesInfo(r -> r.file(fileId)).getFile();
            if (fileObj.getShares() != null
                    && fileObj.getShares().getPublicChannels() != null
                    && fileObj.getShares().getPublicChannels().get(channelId) != null) {
                shareTs = fileObj.getShares().getPublicChannels().get(channelId).get(0).getTs();
            }
            if (shareTs == null) {
                Thread.sleep(2000L);
            }
        }
        assertThat(shareTs, is(notNullValue()));

        // Reply in the shared message's thread so the API populates the reply detail.
        final String threadTs = shareTs;
        ChatPostMessageResponse reply = slack.methods(botToken).chatPostMessage(r -> r
                .channel(channelId)
                .threadTs(threadTs)
                .text("a reply to the shared file"));
        assertThat(reply.getError(), is(nullValue()));
        assertThat(reply.isOk(), is(true));

        // Poll files.info until the share detail reflects the reply.
        com.slack.api.model.File.ShareDetail detail = null;
        for (int i = 0; i < 10; i++) {
            com.slack.api.model.File fileObj =
                    slack.methods(botToken).filesInfo(r -> r.file(fileId)).getFile();
            com.slack.api.model.File.ShareDetail d =
                    fileObj.getShares().getPublicChannels().get(channelId).get(0);
            if (d.getLatestReply() != null) {
                detail = d;
                break;
            }
            Thread.sleep(2000L);
        }
        assertThat(detail, is(notNullValue()));
        assertThat(detail.getLatestReply(), is(notNullValue()));
        assertThat(detail.getReplyCount(), is(notNullValue()));
        assertThat(detail.getReplyUsers(), is(notNullValue()));
        assertThat(detail.getReplyUsersCount(), is(notNullValue()));

        FilesDeleteResponse deletion = slack.methods(botToken).filesDelete(r -> r.file(fileId));
        assertThat(deletion.getError(), is(nullValue()));
    }

}
