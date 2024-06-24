package socketmvc.core.config;

public enum IpConfigType {
    WEB_SOCKET("ws"),TCP("tcp"),UDP("udp");

    String name;
    IpConfigType(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
