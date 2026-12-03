public class Main {
    public static void main(String[] args) {

        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();

        Thread task1 = new Thread(t1);
        Thread task2 = new Thread(t2);

        task1.start();
        task2.start();

    }
}