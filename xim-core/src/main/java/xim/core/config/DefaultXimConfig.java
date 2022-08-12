package xim.core.config;

import xim.core.codec.IPacketCodec;
import xim.core.codec.ProtocolCodecHandler;
import xim.core.filter.FilterHandler;
import xim.core.filter.IFilter;
import xim.core.processor.ProcessorMethodHandler;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DefaultXimConfig implements XIMConfig{
    ProcessorMethodHandler methodHandler;
    ProtocolCodecHandler codecHandler;
    FilterHandler filterHandler;

    @Override
    public List<? extends IpConfig> getIpConfigs() {
        return List.of(new DefaultWsIpConfig());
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


    public static class DefaultWsIpConfig implements IpConfig{

        @Override
        public boolean isEnable() {
            return true;
        }

        @Override
        public IpConfigType getType() {
            return IpConfigType.WEB_SOCKET;
        }

        @Override
        public String getID() {
            return String.valueOf(getPort());
        }

        @Override
        public String getIP() {
            return null;
        }

        @Override
        public int getPort() {
            return 6790;
        }

        @Override
        public SSL getSsl() {
            return null;
        }
    }
}
