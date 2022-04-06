package xim.core.packets.biz;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

public interface IMessage<C> {

    /**
     * 获取消息唯一id
     * @return id
     */
    String getId() ;

    /**
     * 获取消息类型
     * @return 类型
     */
    String getCmd();

    /**
     * 获取消息创建时间
     * @return 时间戳
     */
    Long getCreateTime();

    /**
     * 获取消息内容
     * @return 消息内容
     */
    C getContent();



    default String toJsonStr(){
        return JSON.toJSONString(this);
    }
    default byte[] toBytes(){
        return JSON.toJSONBytes(this);
    }

    public abstract static class Builder<T extends IMessage , B extends IMessage.Builder<T,B>>{
        /**
         * 消息创建时间
         */
        protected Long createTime;
        /**
         * 消息id，全局唯一
         */
        protected String id ;
        /**
         * 消息cmd命令;
         */
        protected Integer cmd ;
        /**
         * 扩展字段;
         */
        protected JSONObject extras;

        private final B builder = this.getThis();

        /**
         * 供子类获取自身builder抽象类;
         */
        protected abstract B getThis();

        public B setCreateTime(Long createTime) {
            this.createTime = createTime;
            return builder;
        }
        public B setId(String id) {
            this.id = id;
            return builder;
        }
        public B setCmd(Integer cmd) {
            this.cmd = cmd;
            return builder;
        }
        public B addExtra(String key , Object value) {
            if (null != value) {
                if (null == extras) {
                    this.extras = new JSONObject();
                }
                this.extras.put(key, value);
            }
            return builder;
        }

        /**
         * 供子类实现的抽象构建对象
         */
        public abstract T build();
    }
}
