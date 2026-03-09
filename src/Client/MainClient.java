package Client;

import java.net.*;
import java.io.*;

public class MainClient {
    public static void main(String[] args) {
        DatagramSocket dSocket = null;
        try {
            // si usa getLocalHost() se il server è sulla stessa macchina locale
            // altrimenti si deve conoscere l'IP del server (es. 192.168.1.10)
            // = "127.0.0.1" -> DNS locale -> localhost -> 127.0.0.1
            InetAddress serverAddress = InetAddress.getLocalHost();
            System.out.println("Indirizzo del server trovato!");

            // DPO - socket senza bind esplicito
            dSocket = new DatagramSocket();

            // si prepara il datagramma con i dati da inviare
            // 1. array di byte  2. tutto  3. IP  4. porta
            String message = "Ciao Server!";
            DatagramPacket outPacket = new DatagramPacket(
                    message.getBytes(), message.length(), serverAddress, 3000);

            // si inviano i dati
            dSocket.send(outPacket);

            // si prepara il buffer di ricezione
            byte[] buffer = new byte[256];
            // datagramma UDP per ricevere i dati del buffer
            DatagramPacket inPacket = new DatagramPacket(buffer, buffer.length);

            // si accetta il datagramma di risposta - METODO BLOCCANTE
            // viene stampato solo dopo che il server ha inviato un messaggio
            dSocket.receive(inPacket);

            // si estrae il messaggio (PAYLOAD) - inizio: 0, fine: getLength()
            String response = new String(inPacket.getData(), 0, inPacket.getLength());
            System.out.println("Il server ha inviato i dati!");
            System.out.println("Data e ora del server: " + response);

            // si chiude la comunicazione
            dSocket.close();
            System.out.println("Comunicazione chiusa!");

        } catch (UnknownHostException e) {  // DNS
            System.err.println("Errore DNS");
        } catch (SocketException e) {       // dSocket...
            System.err.println("Errore Socket");
        } catch (IOException e) {
            System.err.println("Errore di I/O");
        }
    }
}