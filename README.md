# Java UDP Shopping Basket

A small Java client-server project demonstrating communication over UDP.
The client uses a `BasketProxy` to send serialized requests to a UDP server. The server manages two shopping baskets and supports adding, searching, and listing items.

## Features

- UDP client-server communication
- Proxy-based access to remote basket objects
- Java object serialization for request messages
- Two independent shopping baskets
- Add, search, and list operations

## Project Structure

```text
src/
├── Basket.java
├── BasketProxy.java
├── ClientMain.java
├── Item.java
├── Main.java
├── Message.java
├── UDPClient.java
└── UDPServer.java
```

## Requirements

- Java Development Kit (JDK) 17 or newer

## Compile

Run these commands from the project directory:

### Windows Command Prompt

```bat
mkdir build
javac -d build src\*.java
```

### Linux, macOS, or Git Bash

```bash
mkdir -p build
javac -d build src/*.java
```

## Run the UDP Application

First start the server:

```bash
java -cp build UDPServer
```

Then open a second terminal and start the client:

```bash
java -cp build ClientMain
```

The server listens on UDP port `6789` on `localhost`.

## Local Basket Demo

The `Main` class demonstrates the basket without network communication:

```bash
java -cp build Main
```

## Main Classes

- `UDPServer`: Receives and processes UDP requests.
- `BasketProxy`: Provides client-side methods for remote basket operations.
- `ClientMain`: Demonstrates communication with two remote baskets.
- `Message`: Serializable request object containing the target object, method, and parameters.
- `Basket` and `Item`: Domain classes for shopping basket data.

## Notes

This project is intended for learning purposes. Java object deserialization should not be used with untrusted network input in a production system.
