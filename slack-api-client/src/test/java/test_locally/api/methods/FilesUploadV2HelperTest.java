package test_locally.api.methods;

import com.slack.api.RequestConfigurator;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.impl.FilesUploadV2Helper;
import com.slack.api.methods.request.files.FilesCompleteUploadExternalRequest;
import com.slack.api.methods.request.files.FilesUploadV2Request;
import com.slack.api.methods.response.files.FilesCompleteUploadExternalResponse;
import com.slack.api.model.block.LayoutBlock;
import com.slack.api.model.block.SectionBlock;
import com.slack.api.model.block.composition.PlainTextObject;
import com.slack.api.util.http.SlackHttpClient;
import okhttp3.OkHttpClient;
import org.junit.Test;
import org.mockito.ArgumentCaptor;

import java.util.Collections;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class FilesUploadV2HelperTest {

    @Test
    @SuppressWarnings("unchecked")
    public void completeUploadsPropagatesBlocks() throws Exception {
        // GIVEN
        MethodsClient client = mock(MethodsClient.class);
        when(client.getSlackHttpClient()).thenReturn(new SlackHttpClient(new OkHttpClient()));

        FilesCompleteUploadExternalResponse response = new FilesCompleteUploadExternalResponse();
        response.setOk(true);
        response.setFiles(Collections.emptyList());

        ArgumentCaptor<RequestConfigurator<FilesCompleteUploadExternalRequest.FilesCompleteUploadExternalRequestBuilder>> captor =
                ArgumentCaptor.forClass(RequestConfigurator.class);
        when(client.filesCompleteUploadExternal(captor.capture())).thenReturn(response);

        List<LayoutBlock> blocks = Collections.<LayoutBlock>singletonList(SectionBlock.builder()
                .text(PlainTextObject.builder().text("File uploaded!").build())
                .build());
        String blocksAsString = "[{\"type\":\"section\",\"text\":{\"type\":\"plain_text\",\"text\":\"File uploaded!\"}}]";
        FilesUploadV2Request request = FilesUploadV2Request.builder()
                .blocks(blocks)
                .blocksAsString(blocksAsString)
                .build();

        // WHEN
        new FilesUploadV2Helper(client).completeUploads(request, Collections.emptyList());

        // THEN
        FilesCompleteUploadExternalRequest completeRequest = captor.getValue()
                .configure(FilesCompleteUploadExternalRequest.builder())
                .build();
        assertThat(completeRequest.getBlocks(), is(blocks));
        assertThat(completeRequest.getBlocksAsString(), is(blocksAsString));
    }

    @Test
    @SuppressWarnings("unchecked")
    public void completeUploadsPropagatesFileShareMessageCustomizations() throws Exception {
        // GIVEN
        MethodsClient client = mock(MethodsClient.class);
        when(client.getSlackHttpClient()).thenReturn(new SlackHttpClient(new OkHttpClient()));

        FilesCompleteUploadExternalResponse response = new FilesCompleteUploadExternalResponse();
        response.setOk(true);
        response.setFiles(Collections.emptyList());

        ArgumentCaptor<RequestConfigurator<FilesCompleteUploadExternalRequest.FilesCompleteUploadExternalRequestBuilder>> captor =
                ArgumentCaptor.forClass(RequestConfigurator.class);
        when(client.filesCompleteUploadExternal(captor.capture())).thenReturn(response);

        FilesUploadV2Request request = FilesUploadV2Request.builder()
                .iconEmoji(":chart_with_upwards_trend:")
                .iconUrl("https://www.example.com/icon.png")
                .username("My Bot")
                .build();

        // WHEN
        new FilesUploadV2Helper(client).completeUploads(request, Collections.emptyList());

        // THEN
        FilesCompleteUploadExternalRequest completeRequest = captor.getValue()
                .configure(FilesCompleteUploadExternalRequest.builder())
                .build();
        assertThat(completeRequest.getIconEmoji(), is(":chart_with_upwards_trend:"));
        assertThat(completeRequest.getIconUrl(), is("https://www.example.com/icon.png"));
        assertThat(completeRequest.getUsername(), is("My Bot"));
    }

    @Test
    public void requestKeepsTheReleasedAllArgsConstructor() {
        FilesUploadV2Request request = new FilesUploadV2Request(
                "xoxb-", null, null, "howdy", "sample.txt", null, null, null, null,
                true, null, null, "C00000000", null, null, null, null);

        assertThat(request.getContent(), is("howdy"));
        assertThat(request.getChannel(), is("C00000000"));
        assertThat(request.getIconEmoji(), is(nullValue()));
        assertThat(request.getIconUrl(), is(nullValue()));
        assertThat(request.getUsername(), is(nullValue()));
    }
}
