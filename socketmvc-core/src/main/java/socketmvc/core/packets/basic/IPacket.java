package socketmvc.core.packets.basic;

public sealed interface IPacket extends IProtocolPacket,ICommandPacket,IAttrPacket permits JsonBasicPacket {

    /**
     * 获取命令码
     *
     * @return 命令码
     */
    @Override
    String getCommand();

    /**
     * 获取客户端回调
     *
     * @return 客户端回调名称
     */
    @Override
    String getResponseKey();

    /**
     * 获取本包是否是客户端回复过来的回调包
     *
     * @return true代表是回复包
     */
    @Override
    boolean isResponsePkt();

    /**
     * 设置本包是回复包
     *
     * @param isResponsePkt true代表是回复包
     */
    @Override
    void setResponsePkt(boolean isResponsePkt);

    //    private String getStringInTextBody(String key){
//        TextBodyObj textBodyObj = this.getTextBodyAsObj();
//        if (textBodyObj != null){
//            return textBodyObj.getString(key);
//        }
//        return null;
//    }

}
