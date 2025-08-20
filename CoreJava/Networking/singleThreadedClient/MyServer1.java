import java.net.*;
import java.io.*;

public class MyServer1 {
    ServerSocket ss;
    Socket s;
    DataInputStream dis;
    DataOutputStream dos;

    public MyServer1() {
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
        new MyServer1();
    }

    public void serverChat() throws IOException {
        String str,s1;
        do {
            str = dis.readUTF();
            System.out.println("CLIENT MESSAGE: " + str);
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			s1=br.readLine();
			dos.writeUTF(s1);
            dos.flush();
        } while (!s1.equals("stop"));

        // Closing resources
       /* dis.close();
        dos.close();
        s.close();
        ss.close();*/
    }
}
