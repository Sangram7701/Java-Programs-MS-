import java.net.*;
import java.io.*;

public class MyServer {
    ServerSocket ss;
    Socket s;
    DataInputStream dis;
    DataOutputStream dos;

    public MyServer() {
        try {
            System.out.println("Server Started");

            // Correct way to create ServerSocket
            ss = new ServerSocket(10); // Port number 10 (can change to 5000 or 1234 for testing)
            
            s = ss.accept(); // Waits for client connection
            System.out.println(s);
            System.out.println("CLIENT CONNECTED");

            // Input and Output streams
            dis = new DataInputStream(s.getInputStream());
            dos = new DataOutputStream(s.getOutputStream());

            serverChat();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        new MyServer();
    }

    public void serverChat() throws IOException {
        String str;
        do {
            str = dis.readUTF();
            System.out.println("CLIENT MESSAGE: " + str);
            dos.writeUTF("Hello " + str);
            dos.flush();
        } while (!str.equals("stop"));

        // Closing resources
       /* dis.close();
        dos.close();
        s.close();
        ss.close();*/
    }
}
