# Secure Chat Demo

A Java-based demonstration of secure communication using RSA and AES encryption algorithms. This project shows how to implement secure message exchange between two parties (Alice and Bob) using a combination of symmetric and asymmetric encryption.

## Project Overview

This project demonstrates a secure communication system where:
1. Two users (Alice and Bob) can exchange encrypted messages
2. Messages are protected using both RSA (asymmetric) and AES (symmetric) encryption
3. The system implements a hybrid encryption approach for better security and performance

## Files and Their Purpose

### 1. SecureChatDemo.java
The main demonstration file that shows the complete workflow of secure communication. It:
- Creates RSA key pairs for both Alice and Bob
- Demonstrates the key exchange process
- Shows how messages are encrypted and decrypted
- Provides a working example of the entire secure communication process

### 2. AESUtil.java
Handles all AES (Advanced Encryption Standard) operations. This file:
- Generates AES keys for symmetric encryption
- Encrypts messages using AES
- Decrypts messages using AES
- Provides utility methods for encoding/decoding keys

### 3. RSAKeyPairGenerator.java
Manages RSA key pair generation and operations. This file:
- Generates public-private key pairs
- Provides methods to access public and private keys
- Handles RSA key management

## How It Works

1. **Key Generation**:
   - RSA key pairs are generated for both Alice and Bob
   - An AES key is generated for symmetric encryption

2. **Key Exchange**:
   - Alice encrypts the AES key using Bob's RSA public key
   - Bob decrypts the AES key using his RSA private key

3. **Secure Communication**:
   - Messages are encrypted using the AES key
   - Recipients can decrypt messages using the same AES key

## Running the Project

1. Make sure you have Java Development Kit (JDK) installed
2. Compile all Java files:
   ```bash
   javac *.java
   ```
3. Run the demo:
   ```bash
   java SecureChatDemo
   ```

## Security Features

- **Hybrid Encryption**: Uses both RSA and AES for optimal security and performance
- **Asymmetric Encryption**: RSA for secure key exchange
- **Symmetric Encryption**: AES for efficient message encryption
- **Base64 Encoding**: For safe transmission of encrypted data

## Example Output

```
Encrypted Message: [Base64 encoded encrypted message]
Decrypted Message: Hello Bob, this is a secure message!
```

## Technical Notes

- Uses Java's built-in security and cryptography libraries
- Implements industry-standard encryption algorithms
- Demonstrates proper key exchange mechanisms
- Shows practical implementation of hybrid cryptography

## Educational Purpose

This project serves as an educational tool to understand:
- How encryption works in real-world applications
- The difference between symmetric and asymmetric encryption
- Safe key exchange practices
- Implementation of secure communication protocols