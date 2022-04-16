package xim.core.config;

import xim.core.codec.IPacketCodec;
import xim.core.codec.ProtocolCodecHolder;
import xim.core.filter.FilterHolder;
import xim.core.filter.IFilter;
import xim.core.processor.ProcessorMethodHolder;

import java.util.Collection;
import java.util.Set;

public interface XIMConfig {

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
    SSL getWsSsl();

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
    SSL getTcpSsl();

    /**
     * 获取扫描处理器的包路径
     * @return 包路径
     */
    Set<String> getProcessorScanPackage();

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

    default ProcessorMethodHolder getProcessorMethodHolder(){
        return new ProcessorMethodHolder();
    }
    default ProtocolCodecHolder getProtocolCodecHolder(){
        return new ProtocolCodecHolder();
    }
    default FilterHolder getFilterHolder(){
        return new FilterHolder();
    }
    /**
     * SSL配置项目
     */
    interface SSL{
       String getKeyStoreFile();
       String getTrustStoreFile();
       String getPassword();
    }
}
