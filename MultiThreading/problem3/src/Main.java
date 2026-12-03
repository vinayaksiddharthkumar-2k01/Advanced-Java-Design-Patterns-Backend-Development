//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        BankAccount bankAccount = new BankAccount();

        Runnable task = ()->bankAccount.deposit(1000);

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);


        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(bankAccount.balance);
    }
}