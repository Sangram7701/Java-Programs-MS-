// JarFile class is used to read the contents of a .jar file
import java.util.jar.JarFile;
// JarEntry represents a single file or directory entry from the jar
import java.util.jar.JarEntry;
// Enumeration is used to iterate over the entries in the jar file
import java.util.Enumeration;
// IOException is handled if there's an issue in reading the file
import java.io.IOException;

public class JarFileEx {

    public static void main(String args[]) throws IOException {

        // Create an object of JarFile pointing to the .jar file
        // Double backslashes (\\) are used in file path to escape the backslash character
        JarFile jarFile = new JarFile("D:\\JavaManishSir\\IO(input & output)\\Nio\\Nioprogramme\\t1.jar");

        // Get all entries (files/directories) from the jar file
        Enumeration e = jarFile.entries();

        // Loop through each entry in the jar file
        while (e.hasMoreElements()) {
            // For each entry, call the process method to print its details
            process(e.nextElement());
        }

        // Close the JarFile object to free resources
        jarFile.close();
    }

    // Method to process each entry in the jar file
    private static void process(Object obj) {

        // Cast the object to JarEntry type
        JarEntry entry = (JarEntry) obj;

        // Get the name of the entry (like file path inside jar)
        String name = entry.getName();

        // Get the original size of the entry (before compression)
        long size = entry.getSize();

        // Get the compressed size of the entry (after compression)
        long compressedSize = entry.getCompressedSize();

        // Print the entry's name, size, and compressed size separated by tabs
        System.out.println(name + "\t" + size + "\t" + compressedSize);
    }
}
