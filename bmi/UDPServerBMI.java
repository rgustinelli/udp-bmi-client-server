package bmi;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

public class UDPServerBMI {

    public static void main(String args[]) throws Exception {

        // Creates the UDP server socket on port 9888
        DatagramSocket serverSocket = new DatagramSocket(9888);

        // Stores blocked client IPs
        Set<String> blacklist = new HashSet<>();

        // Examples:
        blacklist.add("172.17.85.240");
        blacklist.add("127.0.0.2");

        System.out.println("UDP BMI Server is running on port 9888...");

        while (true) {

            // Buffer used to receive client data
            byte[] receiveData = new byte[1024];

            // Packet used to store incoming data
            DatagramPacket receivePacket =
                    new DatagramPacket(receiveData, receiveData.length);

            // Waits for a client packet
            serverSocket.receive(receivePacket);

            // Gets client address and port
            InetAddress clientAddress = receivePacket.getAddress();
            String clientIP = clientAddress.getHostAddress();
            int clientPort = receivePacket.getPort();

            // Rejects packets from blocked IPs
            if (blacklist.contains(clientIP)) {

                System.out.println(
                        "Blocked IP detected: " + clientIP + " | Packet rejected"
                );

                continue;
            }

            // Converts received bytes into a clean string
            String data = new String(
                    receivePacket.getData(),
                    0,
                    receivePacket.getLength(),
                    StandardCharsets.UTF_8
            ).trim();

            // Validates input format
            if (!data.contains(",")) {

                sendMessage(
                        serverSocket,
                        "Invalid format. Use: weight,height (example: 70,1.75)",
                        clientAddress,
                        clientPort
                );

                continue;
            }

            // Splits weight and height
            String[] parts = data.split(",");

            // Checks if exactly two values were sent
            if (parts.length == 2) {

                try {

                    // Converts values to double
                    double weight = Double.parseDouble(parts[0]);
                    double height = Double.parseDouble(parts[1]);

                    // Prevents invalid numeric values
                    if (weight <= 0 || height <= 0) {

                        sendMessage(
                                serverSocket,
                                "Weight and height must be positive values.",
                                clientAddress,
                                clientPort
                        );

                    } else {

                        // Calculates BMI
                        double bmi = weight / (height * height);

                        // Formats response with 2 decimal places
                        String response =
                                String.format("Your BMI is: %.2f", bmi);

                        sendMessage(
                                serverSocket,
                                response,
                                clientAddress,
                                clientPort
                        );
                    }

                } catch (NumberFormatException e) {

                    // Handles invalid numeric input
                    sendMessage(
                            serverSocket,
                            "Send numeric values separated by comma.",
                            clientAddress,
                            clientPort
                    );
                }

            } else {

                sendMessage(
                        serverSocket,
                        "Send weight and height separated by comma.",
                        clientAddress,
                        clientPort
                );
            }
        }
    }

    // Sends a UDP message to the client
    public static void sendMessage(
            DatagramSocket socket,
            String message,
            InetAddress address,
            int port
    ) throws Exception {

        byte[] sendData = message.getBytes(StandardCharsets.UTF_8);

        DatagramPacket sendPacket =
                new DatagramPacket(sendData, sendData.length, address, port);

        socket.send(sendPacket);
    }
}