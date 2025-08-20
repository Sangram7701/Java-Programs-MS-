import java.io.*;

class DataStream2 {
    public static void main(String s1[]) throws IOException {
        DataInputStream din = new DataInputStream(System.in);
        FileOutputStream fout = new FileOutputStream("appsquadz4.txt");
        PrintStream dout = new PrintStream(fout);
        String s = "";

        while (true) {
            s = din.readLine();
            if (s == null || s.equals("stop")) {
                break; // Exit loop if "stop" is entered or input ends
            }
            dout.println(s);
        }
        
        din.close();
        dout.close();
    }
}