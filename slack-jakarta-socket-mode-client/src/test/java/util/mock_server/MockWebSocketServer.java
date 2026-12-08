package util.mock_server;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.ServerConnector;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.websocket.server.NativeWebSocketServletContainerInitializer;
import org.eclipse.jetty.websocket.server.WebSocketUpgradeFilter;

import javax.servlet.ServletException;

public class MockWebSocketServer {

    public static final String WEB_SOCKET_SERVER_PORT = "WEB_SOCKET_SERVER_PORT";

    private final Server server;
    private final ServerConnector connector;

    public MockWebSocketServer() {
        server = new Server();
        connector = new ServerConnector(server);
        // Bind to the loopback address the clients use; port 0 lets the OS assign a free port on start
        connector.setHost("127.0.0.1");
        connector.setPort(0);
        server.addConnector(connector);

        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");
        server.setHandler(context);

        NativeWebSocketServletContainerInitializer initializer = new NativeWebSocketServletContainerInitializer();
        initializer.getDefaultFrom(context.getServletContext()).addMapping("/*", MockSocketMode.class);

        try {
            WebSocketUpgradeFilter upgradeFilter = WebSocketUpgradeFilter.configureContext(context);
            context.setAttribute(WebSocketUpgradeFilter.class.getName() + ".SCI", upgradeFilter);
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }
    }

    public int getPort() {
        return connector.getLocalPort();
    }

    public void start() throws Exception {
        server.start();
        System.setProperty(WEB_SOCKET_SERVER_PORT, String.valueOf(getPort()));
    }

    public void stop() throws Exception {
        server.stop();
        server.join();
        System.clearProperty(WEB_SOCKET_SERVER_PORT);
    }

}
