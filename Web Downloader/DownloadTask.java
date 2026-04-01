
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class DownloadTask implements Callable<String> {
    private String url;
    private int taskId;

    public DownloadTask(String url, int taskId) {
        this.url = url;
        this.taskId = taskId;
    }

    @Override
    public String call() throws Exception {
        StringBuilder content = new StringBuilder();
        try {
            URL urlObj = new URL(url);
            BufferedReader reader = new BufferedReader(new InputStreamReader(urlObj.openStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
            reader.close();
        } catch (Exception e) {
            content.append("Error downloading: ").append(e.getMessage());
        }
        return url;
        }

    public static void main(String[] args) throws InterruptedException {
        String[] urls = {
            "http://example.com/page1",
            "http://example.com/page2",
            "http://example.com/page3",
            "http://example.com/page4",
            "http://example.com/page5"
        };

        int numTask = urls.length;

        ExecutorService executer = Executors.newCachedThreadPool();

        Future<String>[] futures = new Future[numTask];
        for (int i = 0; i < numTask; i++) {
            futures[i] = executer.submit(new DownloadTask(urls[i],i));
        }

        for (int i = 0; i < numTask; i++) {
            String content;
            try {
                content = futures[i].get();
                System.out.println("Page " + i + " size: " + content.length() + " chars");
            } 
            catch (ExecutionException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            
        }

        executer.shutdown();
        executer.awaitTermination(30, TimeUnit.SECONDS);
    }
}
