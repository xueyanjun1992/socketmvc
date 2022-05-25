package xim.core.packets.basic;

/**
 * 命令标记包
 * @author xueyanjun
 */
public interface ICommandPacket {

    String CMD_KEY = "@cmd";
    String PARAMS_KEY = "@par";
    String RESPONSE_KEY = "@cbn";
    String IS_RESPONSE_KEY = "@iscb";

    /**
     * 设置命令码
     */
    void setCommand(String command);

    /**
     * 获取命令码
     * @return 命令码
     */
    String getCommand();

    /**
     * 获取客户端回调
     * @return 客户端回调名称
     */
    String getResponseKey();

    /**
     * 获取客户端回调
     * @return 客户端回调名称
     */
    void setResponseKey(String echo);

}
