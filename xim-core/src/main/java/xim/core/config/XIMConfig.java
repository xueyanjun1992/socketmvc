package xim.core.config;

import xim.core.codec.IPacketCodec;
import xim.core.codec.ProtocolCodecHandler;
import xim.core.filter.FilterHandler;
import xim.core.filter.IFilter;
import xim.core.processor.ProcessorMethodHandler;

import java.util.Collection;
import java.util.List;
import java.util.Set;

public interface XIMConfig {

    List<? extends IpConfig> getIpConfigs();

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

    ProcessorMethodHandler getProcessorMethodHandler();

    ProtocolCodecHandler getProtocolCodecHandler();

    FilterHandler getFilterHandler();


    interface IpConfig{
        /**
         * 获取ip配置是否启用
         * @return 是否启用
         */
        boolean isEnable();
        /**
         * 获取ip配置协议类型
         * @return 协议类型
         */
        IpConfigType getType();

        /**
         * 获取配置唯一标识
         * @return 唯一标识
         */
        String getID();
        /**
         * 获取绑定ip
         * @return ip
         */
        String getIP();
        /**
         * socket 端口
         * @return 端口
         */
        int getPort();
        /**
         * 获取socket ssl配置
         * @return ssl配置
         */
        SSL getSsl();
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
