

# SocketMVC 项目 README

SocketMVC 是一个基于 Java 的开源项目，提供了一套完整的 WebSocket 和 TCP 通信解决方案。该项目包含多个模块，适用于客户端与服务端通信、消息处理、异常管理以及与 Spring 框架的集成支持。

## 模块说明

- **socketmvc-client**: 提供客户端功能，支持连接、消息发送及接收、协议编解码。
- **socketmvc-core**: 核心功能模块，包含消息处理、协议定义、异常处理以及工具类。
- **socketmvc-server**: 服务端实现，支持 TCP 和 WebSocket 通信、连接管理、消息路由。
- **socketmvc-spring-support**: 与 Spring 框架集成，支持自动配置、处理器注册及上下文管理。

## 特性

- **支持多种协议**: 包括 JSON、GZIP、Base64、HEX �16进制等。
- **消息处理**: 提供内置的消息处理器，支持命令解析、过滤链、心跳检测等。
- **高性能**: 基于 TIO 高性能网络框架，支持异步通信。
- **文件传输**: 支持二进制文件和多个文件的传输。
- **Spring 集成**: 提供与 Spring 框架的无缝集成，简化配置与管理。

## 使用场景

- 实时聊天系统
- 即时通讯应用
- 需要长连接和实时数据传输的场景

## 安装与配置

### 前提条件

- Java 1.8 或以上版本
- Maven 3.0 或以上版本
- 若集成 Spring，需要 Spring Boot 支持

### 构建项目

```bash
mvn clean package
```

### 启动服务端

使用 `Bootstrap.java` 启动服务端：
```java
public class Bootstrap {
    public static void main(String[] args) throws Exception {
        // 配置并启动服务
        SocketServerStarter serverStarter = new SocketServerStarter(new MySocketMvcConfig());
        serverStarter.start();
    }
}
```

### 启动客户端

使用 `WsClient.java` 建立 WebSocket 连接：
```java
SocketMvcConfig mvcConfig = new DefMvcConfig();
WsClient wsClient = new WsClient(mvcConfig);
wsClient.connect();
```

## 示例代码

### 消息处理

```java
@SocketControl("/chat")
public class DemoProcessor {

    @SocketCommand("/p1")
    public int p1(@SocketParam("age") Integer age, @SocketParam("name") String name, SocketChannel context) {
        // 处理消息
        return age;
    }

    @SocketCommand("/p2")
    public int p2(@SocketParam("age") Integer age, SocketChannel context) {
        return age * 2;
    }
}
```

## 异常处理

- `SocketNotConnectedException`: 当客户端未连接时抛出。
- `ResponseException`: 当响应消息异常时抛出。
- `ProcessorExecException`: 当执行处理器方法出错时抛出。

## 开发者支持

- **日志**: 使用 `Logger` 进行调试和运行日志记录。
- **编解码**: 提供多种编解码实现，如 `JsonGzipTextContentCodec`。
- **上下文管理**: 提供线程上下文管理类 `ThreadSocketChannelHandler`。

## 贡献代码

欢迎贡献代码和提交 Issues！请遵守开源协议，提交 Pull Request 前确保代码通过测试并符合编码规范。

## 协议

本项目使用 MIT 许可协议。请查看 `LICENSE` 文件了解更多细节。