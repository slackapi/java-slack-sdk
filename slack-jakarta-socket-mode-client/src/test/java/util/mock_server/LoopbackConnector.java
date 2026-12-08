package util.mock_server;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.ServerConnector;

public final class LoopbackConnector {

    private LoopbackConnector() {
    }

    public static ServerConnector ephemeral(Server server) {
        ServerConnector connector = new ServerConnector(server);
        connector.setHost("127.0.0.1");
        connector.setPort(0);
        return connector;
    }
}
