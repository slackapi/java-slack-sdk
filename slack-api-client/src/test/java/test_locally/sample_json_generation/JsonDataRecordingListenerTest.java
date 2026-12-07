package test_locally.sample_json_generation;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.slack.api.SlackConfig;
import com.slack.api.util.http.listener.HttpResponseListener;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.junit.After;
import org.junit.Test;
import util.sample_json_generation.JsonDataRecordingListener;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class JsonDataRecordingListenerTest {

    Path sampleFile = new File("../json-logs/samples/api/test.jsonDataRecordingListener.json").toPath();
    Path rawFile = new File("../json-logs/raw/api/test.jsonDataRecordingListener.json").toPath();

    @After
    public void tearDown() throws Exception {
        Files.deleteIfExists(sampleFile);
        Files.deleteIfExists(rawFile);
    }

    @Test
    public void concurrentResponsesForOneMethodKeepEveryField() throws Exception {
        JsonDataRecordingListener listener = new JsonDataRecordingListener();
        SlackConfig config = new SlackConfig();
        Request request = new Request.Builder().url("https://slack.com/api/test.jsonDataRecordingListener").build();
        for (int i = 0; i < 20; i++) {
            StringBuilder body = new StringBuilder("{");
            for (int j = 0; j < 200; j++) {
                body.append(j == 0 ? "" : ",").append("\"field_").append(i).append("_").append(j).append("\":\"value\"");
            }
            body.append("}");
            Response response = new Response.Builder()
                    .request(request)
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .body(ResponseBody.create(body.toString(), MediaType.get("application/json")))
                    .build();
            listener.accept(new HttpResponseListener.State(config, response, body.toString()));
        }
        assertThat(listener.getRemainingBackgroundJobCount() > 1, is(true));

        long deadline = System.currentTimeMillis() + 30_000;
        while (!listener.isAllDone() && System.currentTimeMillis() < deadline) {
            Thread.sleep(100);
        }
        assertThat(listener.isAllDone(), is(true));

        String sample = new String(Files.readAllBytes(sampleFile), StandardCharsets.UTF_8);
        JsonObject recorded = JsonParser.parseString(sample).getAsJsonObject();
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 200; j++) {
                assertThat("field_" + i + "_" + j, recorded.has("field_" + i + "_" + j), is(true));
            }
        }
    }
}
