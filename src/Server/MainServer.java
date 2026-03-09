package Server;

import java.net.*;
import java.io.*;
import java.util.Date;

public class MainServer {
    public static void main(String[] args) {
        DatagramSocket dSocket = null;
        try {
            int port = 3000;

            // si crea il socket e si associa alla porta specifica (bind)
            dSocket = new DatagramSocket(port);
            System.out.println("Apertura porta in corso!");

            while (true) {
                System.out.println("Server in ascolto sulla porta " + port + "!\n");

                // AB di INPUT
                byte[] bufferIn = new byte[256];

                // si crea un datagramma UDP in cui trasportare il buffer
                DatagramPacket inPacket = new DatagramPacket(bufferIn, bufferIn.length);

                // si ricevono i byte dal client - METODO BLOCCANTE
                dSocket.receive(inPacket);

                // si recupera l'indirizzo IP e la porta UDP del client
                InetAddress clientAddress = inPacket.getAddress();
                int clientPort = inPacket.getPort();

                // si stampa il messaggio ricevuto (PAYLOAD), l'offset è da dove parto
                String messageIn = new String(inPacket.getData(), 0, inPacket.getLength());
                System.out.println("SONO IL CLIENT " + clientAddress +
                        ":" + clientPort + " -> " + messageIn);

                // si crea un oggetto Date con la data corrente
                Date d = new Date();
                // si crea il messaggio del server in uscita
                String messageOut = d.toString();
                byte[] bufferOut = messageOut.getBytes();

                // si crea un datagramma UDP di risposta e si invia al client
                // 1. array di byte  2. lunghezza  3. IP client  4. porta client
                DatagramPacket outPacket = new DatagramPacket(
                        bufferOut, bufferOut.length, clientAddress, clientPort);
                dSocket.send(outPacket);
                System.out.println("Risposta inviata!");
            }

            // dSocket.close(); -> fuori dal ciclo, non raggiungibile

        } catch (BindException e) {  // porta occupata
            System.err.println("Errore porta già in uso");
        } catch (SocketException e) { // dSocket
            System.err.println("Errore Socket");
        } catch (IOException e) {
            System.err.println("Errore di I/O");
        }
    }
}