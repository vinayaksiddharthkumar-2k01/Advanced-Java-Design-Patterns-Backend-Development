//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        Runnable r = ()->{
            for (int i = 1; i<=5; i++){
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Task Running :" +i );

            }
        };

        Thread t = new Thread(r);
        t.start();
        t.join();

        System.out.println("All task are completed");
        
    }
}