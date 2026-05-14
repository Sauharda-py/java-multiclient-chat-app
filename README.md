# Java Multi-Client Chat Application

A real-time multi-client chat application built using Java Socket Programming and Multithreading.

---

## Features

- Real-time messaging
- Multi-client support
- Client-server architecture
- Broadcast messaging
- Username support
- Exit command support (`!exit`)
- Java multithreading

---

## Technologies Used

- Java 8
- TCP Sockets
- Multithreading
- Networking

---

## Project Structure

```text
src/
└── chat_app/
    ├── ClientCode.java
    ├── Server.java
    └── ClientHandler.java
```

---

## How to Run

### Compile

```bash
javac -d . chat_app/*.java
```

### Run Server

```bash
java chat_app.Server
```

### Run Client

```bash
java chat_app.ClientCode
```

Open multiple terminals to connect multiple clients.

---

## Future Improvements

- GUI using Swing or JavaFX
- Private messaging
- Message timestamps
- File sharing
- Encryption
- Persistent chat history

---

## Learning Outcomes

This project helped in understanding:

- Java Socket Programming
- TCP/IP communication
- Multithreading
- Concurrent client handling
- Real-time systems

---

## Author

Sauharda Chatterjee