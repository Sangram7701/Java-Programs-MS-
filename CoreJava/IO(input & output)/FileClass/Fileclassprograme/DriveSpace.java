import java.io.File;

public class DriveSpace {
    public static void main(String[] args) {
        File file = new File("C:");

        // Total space in the drive
        long totalSpace = file.getTotalSpace();
        System.out.println("Total space on " + file + " = " + totalSpace + " bytes");

        long l = 1024 * 1024 * 1024;  // 1 GB in bytes
        System.out.println(totalSpace / l);  // Total space in GB

        // Free space in the drive
        long freeSpace = file.getFreeSpace();
        System.out.println("Free space on " + file + " = " + freeSpace + " bytes");
        System.out.println(freeSpace / l);  // Free space in GB
    }
}
