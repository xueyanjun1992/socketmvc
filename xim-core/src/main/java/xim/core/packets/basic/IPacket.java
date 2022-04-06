package xim.core.packets.basic;

import xim.core.adapter.ImComponentAdapter;

import java.nio.ByteBuffer;

public sealed interface IPacket extends IProtocolPacket,ICommandPacket permits JsonBasicPacket {


    /**
     * 获取命令码
     *
     * @return 命令码
     */
    @Override
    default String getCommand(){
        return this.getStringInTextBody(CMD_KEY);
    }

    /**
     * 获取客户端回调
     *
     * @return 客户端回调名称
     */
    @Override
    default String getClientCallback(){
        return this.getStringInTextBody(CLIENT_CALLBACK_KEY);
    }


    private String getStringInTextBody(String key){
        TextBodyObject textBodyObject = this.getTextBodyAsObject();
        if (textBodyObject != null){
            return textBodyObject.getString(key);
        }
        return null;
    }

    public static IPacket fromByteBuffer(ByteBuffer buffer){
        return ImComponentAdapter.identifyParser(buffer).parse(buffer);
    }

    public static ByteBuffer toByteBuffer(IPacket packet){
        return ImComponentAdapter.identifyParser(packet).convert(packet);
    }

}
