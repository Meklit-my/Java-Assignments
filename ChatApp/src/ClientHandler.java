import javax.swing.*;
import java.io.*;
import java.net.*;
import java.util.*;

public class ClientHandler implements Runnable {

    private Socket socket;
    private JTextArea log;
    private List<PrintWriter> allClients;
    private PrintWriter output;
    private String username;


    public ClientHandler(Socket socket, JTextArea log, List<PrintWriter> allClients) {
        this.socket = socket;
        this.log = log;
        this.allClients = allClients;
    }

    @Override
    public void run() {
        try {

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );


            output = new PrintWriter(socket.getOutputStream(), true);


            username = input.readLine();
            log.append(username + " has joined the chat.\n");


            synchronized (allClients) {
                allClients.add(output);
            }


            broadcast(username + " has joined the chat!");


            String message;
            while ((message = input.readLine()) != null) {
                log.append(username + ": " + message + "\n");
                broadcast(username + ": " + message);
            }

        } catch (IOException e) {
            log.append(username + " disconnected.\n");
        } finally {

            synchronized (allClients) {
                allClients.remove(output);
            }
            broadcast(username + " has left the chat.");
            try { socket.close(); } catch (IOException e) {}
        }
    }


    private void broadcast(String message) {
        synchronized (allClients) {
            for (PrintWriter client : allClients) {
                client.println(message);
            }
        }
    }
}