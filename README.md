# UDP BMI Client-Server Application

A simple Java UDP client-server application for BMI (Body Mass Index) calculation.

The client sends weight and height values to the server using UDP sockets.  
The server validates the input, calculates the BMI, and sends the result back to the client.

---

## Concepts and Technologies

- Java
- UDP Sockets
- DatagramSocket
- DatagramPacket
- UTF-8 Encoding

---

## Project Structure

```text
udp-bmi-client-server/
│
├── README.md
├── .gitignore
└── bmi/
    ├── UDPClientBMI.java
    └── UDPServerBMI.java
```

---

## Features

- UDP client-server communication
- BMI calculation
- Input validation
- IP blacklist support
- UTF-8 encoding
- Error handling
- Continuous client-server communication loop

---

## How to Compile

Open the terminal in the project root directory and run:

```bash
javac bmi/*.java
```

---

## How to Run

Start the server:

```bash
java bmi.UDPServerBMI
```

Open another terminal and run the client:

```bash
java bmi.UDPClientBMI
```

---

## Example

Client Input:

```text
70,1.75
```

Server Response:

```text
Your BMI is: 22.86
```

BMI Formula:

```text
BMI = weight / (height * height)
```

---

## Notes

- The application uses UDP communication.
- The server runs continuously until manually terminated.
- Some IP addresses can be blocked using the blacklist system.
- The default server port is `9888`.

---

## Author

Rodrigo Secundo  
Computer Science Student  
GitHub: [@rgustinelli](https://github.com/rgustinelli)