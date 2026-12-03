public class Main {
    public static void main(String[] args) throws InterruptedException {

        BankAccount account = new BankAccount();

        Runnable task = () -> {
            for (int i = 1; i <= 1000; i++) {
                   account.deposit(1000);
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(account.balance);
    }
}