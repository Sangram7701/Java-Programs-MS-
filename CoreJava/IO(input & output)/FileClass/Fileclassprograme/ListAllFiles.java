import java.io.File;

public class ListAllFiles {
    public static void main(String[] args) {
        String dirPath = "D:\\"; // Directory to scan

        File dir = new File(dirPath);
        File[] list = dir.listFiles(); // Get all files and directories

        for (int i = 0; i < list.length; i++) {
            if (list[i].isFile()) {
                System.out.println(list[i].getPath() + " (File)");
            } else if (list[i].isDirectory()) {
                System.out.println(list[i].getPath() + " (Directory)");
            }
        }
    }
}
