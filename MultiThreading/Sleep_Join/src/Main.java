//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new PrintMessage();
        t.start();
        t.join();
        System.out.println("All Tasks Completed");

    }
}