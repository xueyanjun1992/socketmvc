package socketmvc.core.packets.basic;

public interface IAttrPacket {

    /**
     * 设置属性
     * @param key k
     * @param val v
     */
    void setAttr(String key,Object val);

    /**
     * 获取属性
     * @param key k
     * @return v
     */
    <T> T getAttr(String key,Class<T> clazz);

}
