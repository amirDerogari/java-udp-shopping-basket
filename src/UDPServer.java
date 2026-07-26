import java.net.*;
import java.io.*;

public class UDPServer {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(6789);
            System.out.println("UDP Server is running...");

            Basket basket1 = new Basket("basket1");
            Basket basket2 = new Basket("basket2");

            byte[] buffer = new byte[5000];

            while (true) {
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                socket.receive(request);

                ByteArrayInputStream byteStream =
                        new ByteArrayInputStream(request.getData(), 0, request.getLength());

                ObjectInputStream objectStream = new ObjectInputStream(byteStream);

                Message msg = (Message) objectStream.readObject();

                String replyText = handleRequest(msg, basket1, basket2);

                byte[] replyBytes = replyText.getBytes();

                DatagramPacket reply = new DatagramPacket(
                        replyBytes,
                        replyBytes.length,
                        request.getAddress(),
                        request.getPort()
                );

                socket.send(reply);
            }

        } catch (SocketException e) {
            System.out.println("Socket Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Class Error: " + e.getMessage());
        }
    }

    private static String handleRequest(Message msg, Basket basket1, Basket basket2) {
        String objectName = msg.getObjectName();
        String methodName = msg.getMethodName();
        Object[] parameters = msg.getParameters();

        Basket basket;

        if (objectName.equals("basket1")) {
            basket = basket1;
        } else if (objectName.equals("basket2")) {
            basket = basket2;
        } else {
            return "ERROR: unknown basket";
        }

        if (methodName.equals("getName")) {
            return basket.getName();
        }

        if (methodName.equals("addItem")) {
            String itemName = (String) parameters[0];
            double price = (double) parameters[1];
            int quantity = (int) parameters[2];

            basket.addItem(itemName, price, quantity);

            return "OK";
        }

        if (methodName.equals("searchItem")) {
            String itemName = (String) parameters[0];

            Item item = basket.searchItem(itemName);

            if (item == null) {
                return "NOT_FOUND";
            }

            return item.getName() + ";" + item.getPrice() + ";" + item.getQuantity();
        }

        if (methodName.equals("getItems")) {
            String result = "";

            for (Item item : basket.getItem()) {
                result = result
                        + item.getName()
                        + ";"
                        + item.getPrice()
                        + ";"
                        + item.getQuantity()
                        + "|";
            }

            return result;
        }

        return "ERROR: unknown method";
    }
}