// UDPClient.java
import java.net.*;
import java.io.*;

public class UDPClient {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();

            Message msg = new Message(
                    "basket1",
                    "addItem",
                    new Object[]{"milk", 1.5, 3}
            );

            ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
            ObjectOutputStream objectStream = new ObjectOutputStream(byteStream);

            objectStream.writeObject(msg);
            objectStream.flush();

            byte[] data = byteStream.toByteArray();

            InetAddress serverAddress = InetAddress.getByName("localhost");
            int serverPort = 6789;

            DatagramPacket request = new DatagramPacket(
                    data,
                    data.length,
                    serverAddress,
                    serverPort
            );

            socket.send(request);
            System.out.println("Message is Sent!");

            byte[] buffer = new byte[1000];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);

            socket.receive(reply);

            String replyText = new String(
                    reply.getData(),
                    0,
                    reply.getLength()
            );

            System.out.println("Server reply: " + replyText);

            socket.close();

        } catch (SocketException e) {
            System.out.println("Socket Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}