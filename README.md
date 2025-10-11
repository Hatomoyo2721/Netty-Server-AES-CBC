# Netty-Server-AES-CBC

This project is a **Netty-based TCP server** that communicates securely with a Netty client using **AES-CBC encryption**.  
It demonstrates how to build a lightweight encrypted message exchange system in Java.

---

## 📘 Overview

The server receives encrypted messages from clients, decrypts them using AES-CBC, and processes the content according to the defined protocol.

This repository is paired with the client project:  
👉 [Netty-Client-AES-CBC](https://github.com/Hatomoyo2721/Netty-Client-AES-CBC)

---

## ⚙️ Features

- Built on **Netty 4.x** (asynchronous and non-blocking I/O).
- Uses **AES-CBC** for symmetric encryption.
- Optionally integrates with **RSA key pairs** for secure key exchange.
- Stores encryption metadata in a **SQLite database (`keys.db`)**. [SQLite Browser](https://sqlitebrowser.org/)
- Modular and easy to extend for authentication or logging.

---
