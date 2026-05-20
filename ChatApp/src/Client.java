import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class Client {

    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;
    private String username;


    private JFrame window;
    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;

    public Client(String serverAddress, String username) {
        this.username = username;


        window = new JFrame("ChatApp  —  " + username);
        window.setSize(500, 550);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new BorderLayout());


        JLabel nameLabel = new JLabel("  Logged in as: " + username, JLabel.LEFT);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 13));
        nameLabel.setOpaque(true);
        nameLabel.setBackground(new Color(52, 73, 94));
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setPreferredSize(new Dimension(500, 35));
        window.add(nameLabel, BorderLayout.NORTH);


        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setMargin(new Insets(10, 10, 10, 10));
        window.add(new JScrollPane(chatArea), BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel(new BorderLayout());
        messageField = new JTextField();
        messageField.setFont(new Font("Arial", Font.PLAIN, 14));
        messageField.setPreferredSize(new Dimension(0, 40));
        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Arial", Font.BOLD, 13));
        sendButton.setBackground(new Color(52, 152, 219));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);
        bottomPanel.add(messageField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        window.add(bottomPanel, BorderLayout.SOUTH);

        window.setVisible(true);

        try {
            socket = new Socket(serverAddress, 5000);
            input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            output = new PrintWriter(socket.getOutputStream(), true);


            output.println(username);


            Thread listenerThread = new Thread(() -> {
                try {
                    String message;
                    while ((message = input.readLine()) != null) {
                        String finalMessage = message;

                        SwingUtilities.invokeLater(() -> {
                            chatArea.append(finalMessage + "\n");
                        });
                    }
                } catch (IOException e) {
                    SwingUtilities.invokeLater(() -> {
                        chatArea.append("Disconnected from server.\n");
                    });
                }
            });
            listenerThread.setDaemon(true);
            listenerThread.start();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(window, "Could not connect to server!");
        }


        sendButton.addActionListener(e -> sendMessage());


        messageField.addActionListener(e -> sendMessage());
    }

    private void sendMessage() {
        String message = messageField.getText().trim();
        if (!message.isEmpty()) {
            output.println(message);
            messageField.setText("");
        }
    }

    public static void main(String[] args) {

        String username = JOptionPane.showInputDialog(
                null,
                "Enter your username:",
                "Welcome to ChatApp",
                JOptionPane.PLAIN_MESSAGE
        );

        if (username != null && !username.trim().isEmpty()) {
            new Client("localhost", username.trim());
        }
    }
}