import java.io.*;

class DataStream1 {
    public static void main(String[] s1) throws IOException {
        
        // Writing data to the file
        FileOutputStream fout = new FileOutputStream("codesquadz.txt");
        DataOutputStream dout = new DataOutputStream(fout);

        dout.writeInt(10);
        dout.writeLong(101L);
        dout.writeBoolean(true);
        dout.writeDouble(10.9);

        dout.close();

        // Reading data from the file
        FileInputStream fin = new FileInputStream("codesquadz.txt");
        DataInputStream din = new DataInputStream(fin);

        int i = din.readInt();
        long l = din.readLong();
        boolean b = din.readBoolean();
        double d = din.readDouble();

        // Output the read values
        System.out.println(i);
        System.out.println(l);
        System.out.println(b);
        System.out.println(d);

        din.close();
    }
}
