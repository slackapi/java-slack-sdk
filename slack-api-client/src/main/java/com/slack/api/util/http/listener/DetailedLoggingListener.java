package com.slack.api.util.http.listener;

import lombok.extern.slf4j.Slf4j;
import okhttp3.Headers;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import static java.util.stream.Collectors.joining;

/**
 * An HTTP response listener that prints the details of request/response mainly for debugging purposes.
 */
@Slf4j
public class DetailedLoggingListener extends HttpResponseListener {

    // The same secret-bearing response fields as ResponsePrettyPrintingListener
    private static final Pattern SECRET_RESPONSE_FIELD = Pattern.compile(
            "\"(token|access_token|refresh_token|id_token|new_token|bot_access_token"
                    + "|client_secret|signing_secret|verification_token)\":\"[^\"]+?\"");

    private static final Pattern INCOMING_WEBHOOK_URL = Pattern.compile(
            "(\"incoming_webhook\":\\{[^{}]*?\"url\":\")[^\"]+?\"");

    @Override
    public void accept(State state) {
        if (log.isDebugEnabled()) {
            Response response = state.getResponse();
            String body = state.getParsedResponseBody();
            if (!state.getConfig().isLibraryMaintainerMode()) {
                body = redactResponseBody(response, body);
            }

            Buffer requestBody = new Buffer();
            RequestBody requestBodyObj = response.request().body();
            try {
                if (requestBodyObj != null) {
                    requestBodyObj.writeTo(requestBody);
                }
            } catch (IOException e) {
                log.error("Failed to read the request body because {}", e.getMessage(), e);
            }

            String textRequestBody = null;
            try {
                if (state.isRequestBodyBinary()) {
                    textRequestBody = "(binary)";
                } else {
                    textRequestBody = requestBody.buffer().readUtf8();
                    if (!state.getConfig().isLibraryMaintainerMode()) {
                        if (textRequestBody.contains("refresh_token=")) {
                            textRequestBody = textRequestBody.replaceAll(
                                    "(^|&)refresh_token=[^\\&]+", "$1refresh_token=(redacted)");
                        }
                        if (textRequestBody.contains("client_secret=")) {
                            textRequestBody = textRequestBody.replaceAll(
                                    "(^|&)client_secret=[^\\&]+", "$1client_secret=(redacted)");
                        }
                        if (textRequestBody.contains("token=")) {
                            textRequestBody = textRequestBody.replaceAll(
                                    "(^|&)token=[^\\&]+", "$1token=(redacted)");
                        }
                        if (textRequestBody.contains("new_token=")) {
                            textRequestBody = textRequestBody.replaceAll(
                                    "(^|&)new_token=[^\\&]+", "$1new_token=(redacted)");
                        }
                        if (textRequestBody.contains("code=")) {
                            textRequestBody = textRequestBody.replaceAll(
                                    "(^|&)code=[^\\&]+", "$1code=(redacted)");
                        }
                        if (textRequestBody.contains("code_verifier=")) {
                            textRequestBody = textRequestBody.replaceAll(
                                    "(^|&)code_verifier=[^\\&]+", "$1code_verifier=(redacted)");
                        }
                        if (textRequestBody.contains("assertion=")) {
                            textRequestBody = textRequestBody.replaceAll(
                                    "(^|&)assertion=[^\\&]+", "$1assertion=(redacted)");
                        }
                    }
                }
            } catch (Exception e) {
                log.debug("Failed to read request body because {}, error: {}", e.getMessage(), e.getClass().getCanonicalName());
            }

            Long contentLength = null;
            try {
                contentLength = requestBodyObj != null ? requestBodyObj.contentLength() : 0;
            } catch (IOException e) {
                log.error("Failed to read the content length because {}", e.getMessage(), e);
            }

            Headers originalRequestHeaders = response.request().headers();
            List<String> requestHeaders = new ArrayList<>();
            for (String headerName : originalRequestHeaders.names()) {
                if (headerName.toLowerCase(Locale.ENGLISH).equals("authorization")
                        && !state.getConfig().isLibraryMaintainerMode()) {
                    requestHeaders.add(headerName + ": (redacted)");
                } else {
                    requestHeaders.add(headerName + ": " + originalRequestHeaders.get(headerName));
                }
            }
            String requestHeaderLines = requestHeaders.stream().collect(joining("\n")) + "\n";

            log.debug("\n[Request URL]\n{} {}\n" +
                            "[Specified Request Headers]\n{}" +
                            "[Request Body]\n{}\n\n" +
                            "Content-Type: {}\n" +
                            "Content Length: {}\n" +
                            "\n" +
                            "[Response Status]\n{} {}\n" +
                            "[Response Headers]\n{}" +
                            "[Response Body]\n{}\n",
                    response.request().method(),
                    response.request().url(),
                    requestHeaderLines,
                    textRequestBody,
                    requestBodyObj != null ? requestBodyObj.contentType() : null,
                    contentLength,
                    response.code(),
                    response.message(),
                    response.headers(),
                    body);
        }
    }

    private static String redactResponseBody(Response response, String body) {
        String redacted = SECRET_RESPONSE_FIELD.matcher(body).replaceAll("\"$1\":\"(redacted)\"");
        redacted = INCOMING_WEBHOOK_URL.matcher(redacted).replaceAll("$1(redacted)\"");
        // The Socket Mode WebSocket URL carries a connection ticket
        if (response.request().url().encodedPath().endsWith("apps.connections.open")) {
            redacted = redacted.replaceAll("\"url\":\"[^\"]+?\"", "\"url\":\"(redacted)\"");
        }
        return redacted;
    }
}
