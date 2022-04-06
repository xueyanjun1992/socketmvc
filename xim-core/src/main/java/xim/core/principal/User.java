package xim.core.principal;

import org.tio.core.ChannelContext;

public class User implements IPrincipal{

    private String id;
    private String name;
    private ChannelContext imContext;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setImContext(ChannelContext imContext) {
        this.imContext = imContext;
    }

    @Override
    public String getName() {
        return id;
    }

    @Override
    public String getId() {
        return name;
    }

    @Override
    public ChannelContext getImContext() {
        return imContext;
    }
}
