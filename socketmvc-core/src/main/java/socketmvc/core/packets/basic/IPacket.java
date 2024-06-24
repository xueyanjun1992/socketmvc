package socketmvc.core.packets.basic;

public sealed interface IPacket extends IProtocolPacket,ICommandPacket,IAttrPacket permits JsonBasicPacket {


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
    default String getResponseKey(){
        return this.getStringInTextBody(RESPONSE_KEY);
    }


    private String getStringInTextBody(String key){
        TextBodyObj textBodyObj = this.getTextBodyAsObj();
        if (textBodyObj != null){
            return textBodyObj.getString(key);
        }
        return null;
    }

}
