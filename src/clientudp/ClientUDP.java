package clientudp;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientUDP {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 1234;
    
    public static void main(String[] args) throws Exception {
        // Le client crée un socket UDP
        DatagramSocket socket = new DatagramSocket();
        Scanner scanner = new Scanner(System.in);
        
        // Demander le nom d'utilisateur
        System.out.print("Entrez votre nom d'utilisateur: ");
        String username = scanner.nextLine();
        System.out.println("Connecté au serveur. Tapez vos messages (Ctrl+C pour quitter)...");
        
        // Boucle d'envoi des messages
        while (true) {
            System.out.print("> ");
            String message = scanner.nextLine();
            // Formater le message avec le nom d'utilisateur
            String messageFormate = "[" + username + "]: " + message;
            
            // Convertir le message en tableau de bytes
            byte[] buffer = messageFormate.getBytes();
            int length = buffer.length;
            
            // Préparer le paquet UDP
            DatagramPacket donneesEmises = new DatagramPacket(
                buffer, length, InetAddress.getByName(SERVER_HOST), SERVER_PORT);
            // Envoyer le paquet au serveur
            socket.send(donneesEmises);
            System.out.println("Message envoyé au serveur");
        }
    }
}
