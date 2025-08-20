import java.net.*;
import java.io.*;

public class URLConnectionReader {
    public static void main(String[] args) throws Exception {
        URL google = new URL("http://www.google.com/");
        URLConnection yc = google.openConnection();
        BufferedReader in = new BufferedReader(new InputStreamReader(yc.getInputStream()));

        PrintWriter out = new PrintWriter("abc.html"); // File banayega

        String inputLine;
        while ((inputLine = in.readLine()) != null) {
            out.println(inputLine); // file me likho
        }

        in.close();
        out.close();
        System.out.println("abc.html file ban gayi!");
    }
}
