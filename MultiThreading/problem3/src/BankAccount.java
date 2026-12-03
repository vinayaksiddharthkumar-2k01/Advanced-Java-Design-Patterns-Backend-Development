public class BankAccount {

    int balance = 0;

    public synchronized void deposit(int amount){
        for (int i = 1 ; i<=1000;i++){
            balance+=amount;
        }
    }


    }

