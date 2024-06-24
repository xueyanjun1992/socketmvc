package socketmvc.spring.support;


import socketmvc.core.codec.IPacketCodec;
import socketmvc.core.config.SocketMvcConfig;
import socketmvc.core.filter.IFilter;
import java.util.Collection;

public interface SocketMvcSpringConfig extends SocketMvcConfig.IpConfig {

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
