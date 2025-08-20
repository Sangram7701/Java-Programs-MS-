import java.io.*;

public class CharToByteExample {
    public static void main(String[] args) {
        try (FileOutputStream fos = new FileOutputStream("output.txt");
             OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");
             BufferedWriter bw = new BufferedWriter(osw)) {

            bw.write("Hello Sangram!");
            bw.newLine();
            bw.write("Ye character stream se byte stream mein gaya.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
