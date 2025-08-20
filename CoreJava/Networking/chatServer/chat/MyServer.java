import java.net.*;
import java.io.*;
import java.util.*;

public class MyServer {
    private ArrayList<Socket> activeConnections;  // Stores active client sockets
    private ArrayList<String> chatMessages;       // Stores chat messages
    private ServerSocket serverSocket;
    private int flags;

    public MyServer() {
        try {
            activeConnections = new ArrayList<>();
            chatMessages = new ArrayList<>();
            serverSocket = new ServerSocket(8);  // Server runs on port 8
            System.out.println("Server Started");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New Client Connected");
                activeConnections.add(clientSocket);
                
                // Start a new thread for each client
                Runnable clientHandler = new ClientHandler(clientSocket, activeConnections, chatMessages);
                Thread clientThread = new Thread(clientHandler);
                clientThread.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new MyServer();
    }
}

class ClientHandler implements Runnable {
    private Socket clientSocket;
    private ArrayList<Socket> activeConnections;
    private ArrayList<String> chatMessages;

    public ClientHandler(Socket socket, ArrayList<Socket> connections, ArrayList<String> messages) {
        this.clientSocket = socket;
        this.activeConnections = connections;
        this.chatMessages = messages;
    }

    @Override
    public void run() {
        try {
            DataInputStream inputStream = new DataInputStream(clientSocket.getInputStream());
            String message;

            while ((message = inputStream.readUTF()) != null) {
                if (message.startsWith("*")) {
                    System.out.println("System Message: " + message);
                } 
                else if (message.startsWith("(")) {
                    // Handle special command (e.g., removing a user)
                    String username = extractUsername(message);
                    removeUser(username);
                } 
                else {
                    // Broadcast message to all clients
                    chatMessages.add(message);
                    broadcastMessage(message);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String extractUsername(String message) {
        char[] chars = message.toCharArray();
        int spaceIndex = -1;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == ' ') {
                spaceIndex = i;
                break;
            }
        }
        return (spaceIndex != -1) ? message.substring(2, spaceIndex) : "";
    }

    private void removeUser(String username) {
        for (int i = 0; i < chatMessages.size(); i++) {
            String storedMessage = chatMessages.get(i);
            String storedUsername = extractUsername(storedMessage);
            if (storedUsername.equals(username)) {
                chatMessages.remove(i);
                activeConnections.remove(i);
                System.out.println(username + " removed.");
                break;
            }
        }
    }

    private void broadcastMessage(String message) {
        Iterator<Socket> iterator = activeConnections.iterator();
        while (iterator.hasNext()) {
            try {
                Socket receiver = iterator.next();
                DataOutputStream outputStream = new DataOutputStream(receiver.getOutputStream());
                outputStream.writeUTF(message);
                outputStream.flush();
            } catch (Exception e) {
                iterator.remove();  // Remove disconnected clients
                e.printStackTrace();
            }
        }
    }
}