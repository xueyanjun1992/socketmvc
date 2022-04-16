package xim.core;

import xim.core.context.IContext;
import xim.core.context.IServerContext;
import xim.core.context.ImServerContext;
import xim.core.packets.basic.IPacket;

import java.util.ArrayList;
import java.util.List;

public class XIM {

    public static IServerContext serverContext;

    public static void sendToUser(String user, IPacket packet) {
        serverContext.sendToUser(user,packet);
    }

    public static void sendToGroup(String group, IPacket packet) {
        serverContext.sendToGroup(group,packet);
    }

    public static void bindUser(IContext context, String user) {
        serverContext.bindUser(context,user);
    }

    public static void bindGroup(IContext context,String group) {
        serverContext.bindGroup(context,group);
    }

    public static void unbindUser(IContext context,String user) {
        serverContext.unbindUser(context,user);
    }

    public static void unbindUser(String user) {
        serverContext.unbindUser(user);
    }

    public static void unbindGroup(IContext context,String group) {
        serverContext.unbindGroup(context,group);
    }

    public static void unbindGroup(String group,String user) {
        serverContext.unbindGroup(group,user);
    }

    public static void send(IContext context,IPacket packet){
        serverContext.send(context,packet);
    }

    public static boolean getUserIsOnline(String user) {
        return serverContext.getUserIsOnline(user);
    }
}
