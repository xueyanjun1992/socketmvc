package xim.core.processor;

import xim.core.context.IContext;
import xim.core.context.ImChannelContextThreadWrapper;
import xim.core.packets.basic.IPacket;
import xim.core.packets.ImPacketFactory;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;

import java.io.File;
import java.io.IOException;

public interface IBaseProcessor {

    IContext iContext = new ImChannelContextThreadWrapper();

    private IPacket setCmd(IPacket packet) {
//        IPacket threadPacket = iContext.getPacket();
//        if (threadPacket != null){
//            packet.setCommand(threadPacket.getCommand());
//        }
        return packet;
    }

    default void responsePacket(IPacket simpleParam) {
        iContext.send(setCmd(simpleParam));
    }

    default void response(Object simpleParam) {
        iContext.send(setCmd(ImPacketFactory.createSimplePacket(simpleParam)));
    }

    default void sendToUser(IPacket packet,String user) {
        iContext.sendToUser(user, setCmd(packet));
    }

    default void sendToUser(String user, Object simpleParam) {
        iContext.sendToUser(user, setCmd(ImPacketFactory.createSimplePacket(simpleParam)));
    }

    default void sendToUser(String user, Object simpleParam, File file) throws IOException {
        iContext.sendToUser(user, setCmd(ImPacketFactory.createBinPacket(simpleParam, file)));
    }

    default void sendToUser(String user, Object simpleParam, ImFile file) throws IOException {
        iContext.sendToUser(user, setCmd(ImPacketFactory.createBinPacket(simpleParam, file)));
    }

    default void sendToUser(String user, Object simpleParam, ImMultiFile file) throws IOException {
        iContext.sendToUser(user, setCmd(ImPacketFactory.createBinPacket(simpleParam, file)));
    }

    default void sendToGroup(IPacket packet,String group) {
        iContext.sendToGroup(group, setCmd(packet));
    }

    default void sendToGroup(String group, Object simpleParam) {
        iContext.sendToGroup(group, setCmd(ImPacketFactory.createSimplePacket(simpleParam)));
    }

    default void sendToGroup(String group, Object simpleParam, File file) throws IOException {
        iContext.sendToGroup(group, setCmd(ImPacketFactory.createBinPacket(simpleParam, file)));
    }

    default void sendToGroup(String group, Object simpleParam, ImFile file) throws IOException {
        iContext.sendToGroup(group, setCmd(ImPacketFactory.createBinPacket(simpleParam, file)));
    }

    default void sendToGroup(String group, Object simpleParam, ImMultiFile file) throws IOException {
        iContext.sendToGroup(group, setCmd(ImPacketFactory.createBinPacket(simpleParam, file)));
    }
}
