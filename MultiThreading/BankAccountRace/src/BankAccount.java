
public class BankAccount {
    int balance = 0;

    public synchronized void deposit(int amount) {
        balance += amount;
    }
}
