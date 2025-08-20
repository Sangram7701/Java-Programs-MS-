import java.net.*;
import java.io.*;

public class URLReader {
    public static void main(String[] args) throws Exception {
        URL google = new URL("http://www.google.com/");
        BufferedReader in = new BufferedReader(new InputStreamReader(google.openStream()));

        PrintWriter out = new PrintWriter("abc1.html"); // yaha file create hogi

        String inputLine;
        while ((inputLine = in.readLine()) != null) {
            System.out.println(inputLine);  // console me print
            out.println(inputLine);         // file me save
        }

        in.close();
        out.close();

        System.out.println("abc.html file ban gayi!");
    }
}
