package util.mock_server;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.ServerConnector;
import org.eclipse.jetty.servlet.ServletHandler;

public class MockWebApiServer {

    private final Server server;
    private final ServerConnector connector;

    public MockWebApiServer() {
        this.server = new Server();
        this.connector = LoopbackConnector.ephemeral(server);
        this.server.addConnector(connector);
        ServletHandler handler = new ServletHandler();
        server.setHandler(handler);
        handler.addServletWithMapping(MockWebApi.class, "/*");
    }

    public int getPort() {
        return connector.getLocalPort();
    }

    public String getMethodsEndpointPrefix() {
        return "http://127.0.0.1:" + getPort() + "/api/";
    }

    public void start() throws Exception {
        server.start();
    }

    public void stop() throws Exception {
        server.stop();
        server.join();
    }
}
