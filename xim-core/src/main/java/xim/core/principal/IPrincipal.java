package xim.core.principal;

import org.tio.core.ChannelContext;

/**
 * im系统，聊天对端实体
 */
public interface IPrincipal {
    String getName();
    String getId();
    ChannelContext getImContext();
}
