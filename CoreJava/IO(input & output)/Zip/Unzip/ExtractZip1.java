import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class ExtractZip1 {
    public static void main(String[] args) {
        try {
            ZipFile zipFile = new ZipFile("test1.zip");
            Enumeration<?> enu = zipFile.entries();

            while (enu.hasMoreElements()) {
                ZipEntry zipEntry = (ZipEntry) enu.nextElement();
                String name = zipEntry.getName();
                System.out.println("name = " + name);

                InputStream is = zipFile.getInputStream(zipEntry);
                FileOutputStream fos = new FileOutputStream(name);

                int length;
                byte[] buffer = new byte[1024];

                while ((length = is.read(buffer)) != -1) {
                    fos.write(buffer, 0, length);
                }

                is.close();
                fos.close();
            }

            zipFile.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
