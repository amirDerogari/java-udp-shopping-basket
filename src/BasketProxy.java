import java.net.*;
import java.io.*;

public class BasketProxy {
    private String objectName;
    private String serverName;
    private int serverPort;

    public BasketProxy(String objectName, String serverName) {
        this.objectName = objectName;
        this.serverName = serverName;
        this.serverPort = 6789;
    }

    public void addItem(String name, double price, int quantity) {
        Message msg = new Message(
                objectName,
                "addItem",
                new Object[]{name, price, quantity}
        );

        String reply = sendRequest(msg);
        System.out.println("addItem reply: " + reply);
    }

    public String getName() {
        Message msg = new Message(
                objectName,
                "getName",
                new Object[]{}
        );

        return sendRequest(msg);
    }

    public Item searchItem(String name) {
        Message msg = new Message(
                objectName,
                "searchItem",
                new Object[]{name}
        );

        String reply = sendRequest(msg);

        if (reply.equals("NOT_FOUND")) {
            return null;
        }

        String[] parts = reply.split(";");

        return new Item(
                parts[0],
                Double.parseDouble(parts[1]),
                Integer.parseInt(parts[2])
        );
    }

    public String getItems() {
        Message msg = new Message(
                objectName,
                "getItems",
                new Object[]{}
        );

        return sendRequest(msg);
    }

    private String sendRequest(Message msg) {
        try {
            DatagramSocket socket = new DatagramSocket();

            ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
            ObjectOutputStream objectStream = new ObjectOutputStream(byteStream);

            objectStream.writeObject(msg);
            objectStream.flush();

            byte[] data = byteStream.toByteArray();

            InetAddress serverAddress = InetAddress.getByName(serverName);

            DatagramPacket request = new DatagramPacket(
                    data,
                    data.length,
                    serverAddress,
                    serverPort
            );

            socket.send(request);

            byte[] buffer = new byte[5000];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);

            socket.receive(reply);

            String replyText = new String(
                    reply.getData(),
                    0,
                    reply.getLength()
            );

            socket.close();

            return replyText;

        } catch (SocketException e) {
            System.out.println("Socket Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }

        return "ERROR";
    }
}