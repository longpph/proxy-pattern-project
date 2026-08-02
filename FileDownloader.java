import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;

public class FileDownloader implements Downloader {

    private String userAgent;

    public FileDownloader(String userAgent) {
        this.userAgent = userAgent;
    }

    @Override
    public void download(String fileUrl, String destination) {
        try {
            URI uri = new URI(fileUrl);
            URL url = uri.toURL();
            URLConnection connection = url.openConnection();

            connection.setRequestProperty("User-Agent", userAgent);

            BufferedInputStream in = new BufferedInputStream(connection.getInputStream());
            FileOutputStream fileOutputStream = new FileOutputStream(destination);

            byte[] dataBuffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = in.read(dataBuffer, 0, 1024)) != -1) {
                fileOutputStream.write(dataBuffer, 0, bytesRead);
            }

            fileOutputStream.close();
            in.close();

            System.out.println("Download thành công!");

        } catch (IOException e) {
            System.out.println("Lỗi khi download: " + e.getMessage());
        }
    }
}