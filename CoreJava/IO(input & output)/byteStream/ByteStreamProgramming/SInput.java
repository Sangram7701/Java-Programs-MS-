import java.io.*;
import java.util.Enumeration;

class SInput {
    public static void main(String s1[]) throws IOException {
        SequenceInputStream sin = new SequenceInputStream(new MyEnum());
        DataInputStream din = new DataInputStream(sin);
        String s = "";
        while ((s = din.readLine()) != null) {
            System.out.println(s);
        }
        din.close();
    }
}

class MyEnum implements Enumeration<InputStream> {
    private InputStream[] in;
    private int i = -1;

    MyEnum() {
        try {
            in = new InputStream[]{new FileInputStream("chachi.txt"), 
                                 new FileInputStream("chacha.txt"), 
                                 new FileInputStream("pss.txt")};
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize input streams", e);
        }
    }

    public boolean hasMoreElements() {
        System.out.println("hasMoreElements");
        return ++i < in.length;
    }

    public InputStream nextElement() {
        System.out.println("nextElement " + i);
        if (i >= 0 && i < in.length) {
            return in[i];
        }
        throw new NoSuchElementException("No more elements");
    }
}