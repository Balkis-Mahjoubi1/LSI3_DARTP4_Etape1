package serverPacket;

import java.net.*;
import java.util.*;

public class ServerUDP {
    // Liste pour mémoriser les adresses des clients connectés
    private static final List<SocketAddress> clients = new ArrayList<>();

    public static void main(String[] args) {
        final int PORT = 1234;
        byte[] buffer = new byte[1024];

        try (DatagramSocket serverSocket = new DatagramSocket(PORT)) {
            System.out.println("✅ Serveur UDP démarré sur le port " + PORT);

            while (true) {
                // Réception du message d’un client
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                serverSocket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());
                SocketAddress clientAddress = packet.getSocketAddress();

                // Si nouveau client, l’ajouter à la liste
                if (!clients.contains(clientAddress)) {
                    clients.add(clientAddress);
                    System.out.println("👤 Nouveau client connecté : " + clientAddress);
                }

                System.out.println("📩 Message reçu de " + clientAddress + " → " + message);

                // Diffuser le message à tous les autres clients
                broadcastMessage(serverSocket, message, clientAddress);
            }
        } catch (Exception e) {
            System.err.println("❌ Erreur serveur : " + e.getMessage());
        }
    }

    // Méthode pour diffuser un message à tous les clients sauf l’expéditeur
    private static void broadcastMessage(DatagramSocket socket, String message, SocketAddress sender) {
        for (SocketAddress client : clients) {
            if (!client.equals(sender)) {
                try {
                    byte[] data = message.getBytes();
                    DatagramPacket packet = new DatagramPacket(data, data.length, client);
                    socket.send(packet);
                } catch (Exception e) {
                    System.err.println("⚠️ Erreur lors de l’envoi à " + client);
                }
            }
        }
    }
}
