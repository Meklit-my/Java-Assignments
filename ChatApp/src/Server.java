
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;
import java.util.*;
import java.util.List;

public class Server {

    // stores all connected clients so we can send messages to everyone
    static List<PrintWriter> allClients = new ArrayList<>();


    public static void main(String[] args) {

        // Server window section
        JFrame window = new JFrame("Chat Server - Running on Port 5000");
        JTextArea log = new JTextArea();
        log.setEditable(false);
        log.setFont(new Font("Monospaced", Font.PLAIN, 13));
        window.add(new JScrollPane(log));
        window.setSize(500, 400);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);


        try {
            ServerSocket server = new ServerSocket(5000);
            log.append("Server started. Waiting for clients...\n");


            while (true) {
                Socket clientSocket = server.accept();
                log.append("New client connected!\n");


                ClientHandler handler = new ClientHandler(clientSocket, log, allClients);
                Thread t = new Thread(handler);
                t.start();
            }

        } catch (IOException e) {
            log.append("Server error: " + e.getMessage() + "\n");
        }
    }
}