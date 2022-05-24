package xim.spring.support;

import xim.core.codec.IPacketCodec;
import xim.core.config.XIMConfig;
import xim.core.filter.IFilter;
import java.util.Collection;
import java.util.List;


public interface XIMSpringConfig {
    /**
     * 是否开启websocket服务
     * @return true开启
     */
    boolean getEnableWs();

    /**
     * 获取ws绑定ip
     * @return ip
     */
    String getWsIP();
    /**
     * websocket 端口
     * @return 端口
     */
    int getWsPort();

    /**
     * 获取websocket ssl配置
     * @return ssl配置
     */
    XIMConfig.SSL getWsSsl();

    /**
     * 是否开启TCP服务
     * @return true开启
     */
    boolean getEnableTcp();

    /**
     * 获取tcp绑定ip
     * @return ip
     */
    String getTcpIP();
    /**
     * tcp 端口
     * @return 端口
     */
    int getTcpPort();
    /**
     * 获取tcp ssl配置
     * @return ssl配置
     */
    XIMConfig.SSL getTcpSsl();


    /**
     * 获取过滤器
     * @return Filters
     */
    Collection<IFilter> getFilters();

    /**
     * 获取数据包编解码器
     * @return Codecs
     */
    Collection<IPacketCodec> getPacketCodecs();

}
