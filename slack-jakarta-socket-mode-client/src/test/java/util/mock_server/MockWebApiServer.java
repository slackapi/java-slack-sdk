package util.mock_server;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.ServerConnector;
import org.eclipse.jetty.servlet.ServletHandler;

public class MockWebApiServer {

    private final Server server;
    private final ServerConnector connector;

    public MockWebApiServer() {
        this(0);
    }

    public MockWebApiServer(int port) {
        this.server = new Server();
        this.connector = new ServerConnector(server);
        // Bind to the loopback address the clients use; port 0 lets the OS assign a free port on start
        this.connector.setHost("127.0.0.1");
        this.connector.setPort(port);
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
