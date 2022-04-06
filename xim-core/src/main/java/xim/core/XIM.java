package xim.core;

import java.util.ArrayList;
import java.util.List;

public class XIM {

    private final static List<ImServer> XIM_SERVERS = new ArrayList<>();

    public static void addImServer(ImServer server){
        ImServer imServer = getImServer(server.name);
        if (imServer != null){
            throw new RuntimeException("服务名称不能相同");
        }
        XIM_SERVERS.add(server);
    }

    public static void delImServer(ImServer server){
        XIM_SERVERS.remove(server);
    }

    public static List<ImServer> getAllImServers(){
        return XIM_SERVERS;
    }

    public static ImServer getImServer(String serverName){
        for (ImServer ximServer : XIM_SERVERS) {
            if (ximServer.name.equals(serverName)){
                return ximServer;
            }
        }
        return null;
    }

}
