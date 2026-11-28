package server;

import java.net.*;
import java.util.*;

public class Server {

    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket(null);
        socket.bind(new InetSocketAddress(1234));

        ArrayList<SocketAddress> clients = new ArrayList<>();

        System.out.println("Serveur demarre");

        while (true) {
            byte[] buffer = new byte[1024];
            DatagramPacket paquet = new DatagramPacket(buffer, buffer.length);
            socket.receive(paquet);

            SocketAddress adresse = paquet.getSocketAddress();

            if (!clients.contains(adresse)) {
                clients.add(adresse);
            }

            String message = new String(
                    paquet.getData(), 0, paquet.getLength()
            );

            System.out.println(message);

            for (SocketAddress client : clients) {
                if (!client.equals(adresse)) {
                    DatagramPacket p = new DatagramPacket(
                            paquet.getData(),
                            paquet.getLength(),
                            client
                    );
                    socket.send(p);
                }
            }
        }
    }
}