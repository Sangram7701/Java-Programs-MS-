import java.io.File;

public class AllDriveSpace {
    public static void main(String[] args) {
        File[] roots = File.listRoots();
        long l = 1024 * 1024 * 1024; // To convert bytes to GB

        for (int i = 0; i < roots.length; i++) {
            System.out.println(roots[i]);
            System.out.println("Free space = " + roots[i].getFreeSpace() / l + " GB");
            System.out.println("Usable space = " + roots[i].getUsableSpace() / l + " GB");
            System.out.println("Total space = " + roots[i].getTotalSpace() / l + " GB");
            System.out.println();
        }
    }
}
