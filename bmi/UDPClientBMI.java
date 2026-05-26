package bmi; 
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class UDPClientBMI {

    public static void main(String args[]) throws Exception {

        // Creates the UDP socket used by the client
        DatagramSocket clientSocket = new DatagramSocket();

        // Server address (localhost = current machine)
        InetAddress IPAddress = InetAddress.getByName("localhost");

        // Reads user input from keyboard
        BufferedReader inFromUser =
                new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter weight and height in the format: weight,height");
        System.out.println("Example: 80.5,1.75");
        System.out.println("Type 'exit' to close the program.");

        while (true) {

            String input = inFromUser.readLine().trim();

            // Ends the client execution
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Program terminated.");
                break;
            }

            // Converts the message to bytes
            byte[] sendData = input.getBytes(StandardCharsets.UTF_8);

            // Buffer used to receive server response
            byte[] receiveData = new byte[1024];

            // Creates the UDP packet to send
            DatagramPacket sendPacket =
                    new DatagramPacket(sendData, sendData.length, IPAddress, 9888);

            // Sends packet to the server
            clientSocket.send(sendPacket);

            // Packet used to store received response
            DatagramPacket receivePacket =
                    new DatagramPacket(receiveData, receiveData.length);

            // Waits for server response
            clientSocket.receive(receivePacket);

            // Converts received bytes into a string
            String serverResponse = new String(
                    receivePacket.getData(),
                    0,
                    receivePacket.getLength(),
                    StandardCharsets.UTF_8
            );

            System.out.println("SERVER RESPONSE: " + serverResponse);
        }

        // Releases socket resources
        clientSocket.close();
    }
}