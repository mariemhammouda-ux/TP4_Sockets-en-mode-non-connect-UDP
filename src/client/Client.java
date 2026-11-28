package client;

import java.net.*;
import java.util.*;
import thread.Reception;

public class Client {

    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket();
        Scanner sc = new Scanner(System.in);

        System.out.print("Votre nom : ");
        String nom = sc.nextLine();

        Reception t = new Reception(socket);
        t.start();

        InetAddress adresse = InetAddress.getByName("localhost");

        while (true) {
            System.out.print("Message : ");
            String message = sc.nextLine();

            if (message.equalsIgnoreCase("exit")) {
                break;
            }

            message = "[" + nom + "] : " + message;
            byte[] buffer = message.getBytes();

            DatagramPacket p = new DatagramPacket(
                    buffer, buffer.length, adresse, 1234
            );

            socket.send(p);
        }

        socket.close();
        sc.close();
    }
}