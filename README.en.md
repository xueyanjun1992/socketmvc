

# SocketMVC Project README

SocketMVC is a Java-based open-source project that provides a complete WebSocket and TCP communication solution. The project consists of multiple modules and is suitable for client-server communication, message handling, exception management, and integration with the Spring framework.

## Module Description

- **socketmvc-client**: Provides client-side functionality, supporting connection, message sending and receiving, and protocol encoding/decoding.
- **socketmvc-core**: Core functional module, including message handling, protocol definitions, exception handling, and utility classes.
- **socketmvc-server**: Server-side implementation, supporting TCP and WebSocket communication, connection management, and message routing.
- **socketmvc-spring-support**: Integration with the Spring framework, supporting auto-configuration, handler registration, and context management.

## Features

- **Supports Multiple Protocols**: Including JSON, GZIP, Base64, HEX (hexadecimal), etc.
- **Message Handling**: Provides built-in message processors, supporting command parsing, filter chains, and heartbeat detection.
- **High Performance**: Based on the TIO high-performance network framework, supporting asynchronous communication.
- **File Transfer**: Supports transfer of binary files and multiple files.
- **Spring Integration**: Offers seamless integration with the Spring framework, simplifying configuration and management.

## Use Cases

- Real-time chat systems
- Instant messaging applications
- Scenarios requiring long connections and real-time data transmission

## Installation and Configuration

### Prerequisites

- Java 1.8 or higher version
- Maven 3.0 or higher version
- If integrating with Spring, Spring Boot support is required

### Build the Project

```bash
mvn clean package
```

### Start the Server

Start the server using `Bootstrap.java`:
```java
public class Bootstrap {
    public static void main(String[] args) throws Exception {
        // Configure and start the server
        SocketServerStarter serverStarter = new SocketServerStarter(new MySocketMvcConfig());
        serverStarter.start();
    }
}
```

### Start the Client

Establish a WebSocket connection using `WsClient.java`:
```java
SocketMvcConfig mvcConfig = new DefMvcConfig();
WsClient wsClient = new WsClient(mvcConfig);
wsClient.connect();
```

## Sample Code

### Message Handling

```java
@SocketControl("/chat")
public class DemoProcessor {

    @SocketCommand("/p1")
    public int p1(@SocketParam("age") Integer age, @SocketParam("name") String name, SocketChannel context) {
        // Handle message
        return age;
    }

    @SocketCommand("/p2")
    public int p2(@SocketParam("age") Integer age, SocketChannel context) {
        return age * 2;
    }
}
```

## Exception Handling

- `SocketNotConnectedException`: Thrown when the client is not connected.
- `ResponseException`: Thrown when there is an issue with the response message.
- `ProcessorExecException`: Thrown when an error occurs while executing a processor method.

## Developer Support

- **Logging**: Use `Logger` for debugging and runtime logging.
- **Encoding/Decoding**: Provides multiple encoding/decoding implementations, such as `JsonGzipTextContentCodec`.
- **Context Management**: Offers thread context management class `ThreadSocketChannelHandler`.

## Contributing Code

Contributions and issue submissions are welcome! Please follow the open-source license agreement and ensure that your code passes all tests and adheres to the coding standards before submitting a Pull Request.

## License

This project is licensed under the MIT License. Please refer to the `LICENSE` file for further details.