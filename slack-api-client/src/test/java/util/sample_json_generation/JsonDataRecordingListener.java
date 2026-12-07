package util.sample_json_generation;

import com.slack.api.util.http.listener.HttpResponseListener;
import com.slack.api.util.thread.DaemonThreadExecutorServiceProvider;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

import static java.util.stream.Collectors.joining;

@Slf4j
public class JsonDataRecordingListener extends HttpResponseListener {

    private final CopyOnWriteArrayList<String> remaining = new CopyOnWriteArrayList<>();
    private final String threadGroupName = "slack-unit-test-JsonDataRecordingListener";
    private final ExecutorService executorService = DaemonThreadExecutorServiceProvider.getInstance().createThreadPoolExecutor(threadGroupName, 1);

    public boolean isAllDone() {
        if (remaining.size() > 0) {
            log.debug("remaining: {} ({})",
                    remaining.size(),
                    remaining.stream().map(r -> "`" + (r.length() > 30 ? r.substring(0, 30) : r) + "...`").collect(joining(",", "[", "]")));
        }
        return getRemainingBackgroundJobCount() == 0;
    }

    public int getRemainingBackgroundJobCount() {
        return remaining.size();
    }

    public void clearRemainingBackgroundJobCount() {
        remaining.clear();
    }

    @Override
    public void accept(State state) {
        String body = state.getParsedResponseBody();
        String bodyPrefix = body != null && body.length() > 100 ? body.substring(0, 100) + "..." : body;
        remaining.add(bodyPrefix);
        executorService.submit(() -> {
            try {
                JsonDataRecorder recorder = new JsonDataRecorder(state.getConfig(), "../json-logs");
                recorder.writeMergedResponse(state.getResponse(), body);
            } catch (IOException e) {
                log.error("Failed to write JSON files because {}", e.getMessage(), e);
            } finally {
                remaining.remove(bodyPrefix);
            }
        });
    }
}
