import java.util.concurrent.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(3);
        OrderService orderService = new OrderService();

        Order order1 = new Order(101, 1500);
        Order order2 = new Order(102, 2500);
        Order order3 = new Order(103, -1);

        System.out.println("Processing Orders");

        Callable<String> task1 = () -> orderService.processOrder(order1);
        Callable<String> task2 = () -> orderService.processOrder(order2);
        Callable<String> task3 = () -> orderService.processOrder(order3);


        Future<String> future1 = executorService.submit(task1);
        Future<String> future2 = executorService.submit(task2);
        Future<String> future3 = executorService.submit(task3);

        System.out.println(future1.get());
        System.out.println(future2.get());
        System.out.println(future3.get());

        executorService.shutdown();
        }


}