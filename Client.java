public class Client {
    public static void main(String[] args) {

        Downloader downloader = new FileDownloaderProxy();

        String fileUrl = "https://example.com/sample.pdf";
        String savePath = "downloaded_file.pdf";

        downloader.download(fileUrl, savePath);
    }
}
