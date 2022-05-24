package xim.core.config;

import xim.core.codec.IPacketCodec;
import xim.core.codec.ProtocolCodecHandler;
import xim.core.filter.FilterHandler;
import xim.core.filter.IFilter;
import xim.core.processor.ProcessorMethodHandler;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class DefaultXimConfig implements XIMConfig{
    ProcessorMethodHandler methodHandler;
    ProtocolCodecHandler codecHandler;
    FilterHandler filterHandler;

    /**
     * 是否开启websocket服务
     *
     * @return true开启
     */
    @Override
    public boolean getEnableWs() {
        return true;
    }

    /**
     * 获取ws绑定ip
     *
     * @return ip
     */
    @Override
    public String getWsIP() {
        return null;
    }

    /**
     * websocket 端口
     *
     * @return 端口
     */
    @Override
    public int getWsPort() {
        return 6790;
    }

    /**
     * 获取websocket ssl配置
     *
     * @return ssl配置
     */
    @Override
    public SSL getWsSsl() {
        return null;
    }

    /**
     * 是否开启TCP服务
     *
     * @return true开启
     */
    @Override
    public boolean getEnableTcp() {
        return true;
    }

    /**
     * 获取tcp绑定ip
     *
     * @return ip
     */
    @Override
    public String getTcpIP() {
        return null;
    }

    /**
     * tcp 端口
     *
     * @return 端口
     */
    @Override
    public int getTcpPort() {
        return 6791;
    }

    /**
     * 获取tcp ssl配置
     *
     * @return ssl配置
     */
    @Override
    public SSL getTcpSsl() {
        return null;
    }

    /**
     * 获取扫描处理器的包路径
     *
     * @return 包路径
     */
    @Override
    public Set<String> getProcessorScanPackage() {
        return new HashSet<>();
    }

    /**
     * 获取过滤器
     *
     * @return
     */
    @Override
    public Collection<IFilter> getFilters() {
        return null;
    }

    /**
     * 获取数据包编解码器
     *
     * @return Codecs
     */
    @Override
    public Collection<IPacketCodec> getPacketCodecs() {
        return null;
    }


    @Override
    public ProcessorMethodHandler getProcessorMethodHandler() {
        if (methodHandler == null){
            methodHandler = new ProcessorMethodHandler();
        }
        return methodHandler;
    }

    @Override
    public ProtocolCodecHandler getProtocolCodecHandler() {
        if (codecHandler == null){
            codecHandler =  new ProtocolCodecHandler();
        }
        return codecHandler;
    }

    @Override
    public FilterHandler getFilterHandler() {
        if (filterHandler == null){
            filterHandler = new FilterHandler();
        }
        return filterHandler;
    }
}
