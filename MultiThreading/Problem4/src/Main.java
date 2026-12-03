import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        ExecutorService executorService =
                Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 5; i++) {
            int notification = i;

            executorService.submit(() -> {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                System.out.println(
                        "Sending Notification " + notification
                                + " by " + Thread.currentThread().getName()
                );
            });
        }

        executorService.shutdown();
    }
}