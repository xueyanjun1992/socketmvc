package xim.core.processor;

import xim.core.context.IContext;
import xim.core.context.ImChannelContext;
import xim.core.context.ImChannelContextThreadWrapper;
import xim.core.packets.basic.IPacket;
import xim.core.packets.ImPacketStaticFactory;
import xim.core.packets.basic.JsonBasicPacket;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;

import java.io.File;
import java.io.IOException;

public interface IBaseProcessor {

    IContext iContext = new ImChannelContextThreadWrapper();


    default void responsePacket(IPacket response) {
        ImChannelContext context = ((ImChannelContextThreadWrapper) iContext).getContext();
        IPacket packet = context.getPacket();
        if (packet != null){
            response.setResponseKey(packet.getResponseKey());
        }
        context.send(response);
    }

    default void response(Object simpleParam) {
        JsonBasicPacket response = ImPacketStaticFactory.createSimplePacket(simpleParam);
        responsePacket(response);
    }

    default void sendToUser(IPacket packet,String user) {
        iContext.sendToUser(user, (packet));
    }

    default void sendToUser(String user, Object simpleParam) {
        iContext.sendToUser(user, (ImPacketStaticFactory.createSimplePacket(simpleParam)));
    }

    default void sendToUser(String user, Object simpleParam, File file) throws IOException {
        iContext.sendToUser(user, (ImPacketStaticFactory.createBinPacket(simpleParam, file)));
    }

    default void sendToUser(String user, Object simpleParam, ImFile file) throws IOException {
        iContext.sendToUser(user, (ImPacketStaticFactory.createBinPacket(simpleParam, file)));
    }

    default void sendToUser(String user, Object simpleParam, ImMultiFile file) throws IOException {
        iContext.sendToUser(user, (ImPacketStaticFactory.createBinPacket(simpleParam, file)));
    }

    default void sendToGroup(IPacket packet,String group) {
        iContext.sendToGroup(group, (packet));
    }

    default void sendToGroup(String group, Object simpleParam) {
        iContext.sendToGroup(group, (ImPacketStaticFactory.createSimplePacket(simpleParam)));
    }

    default void sendToGroup(String group, Object simpleParam, File file) throws IOException {
        iContext.sendToGroup(group, (ImPacketStaticFactory.createBinPacket(simpleParam, file)));
    }

    default void sendToGroup(String group, Object simpleParam, ImFile file) throws IOException {
        iContext.sendToGroup(group, (ImPacketStaticFactory.createBinPacket(simpleParam, file)));
    }

    default void sendToGroup(String group, Object simpleParam, ImMultiFile file) throws IOException {
        iContext.sendToGroup(group, (ImPacketStaticFactory.createBinPacket(simpleParam, file)));
    }
}
