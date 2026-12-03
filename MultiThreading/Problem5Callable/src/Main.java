import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Callable<Integer> task = ()->{
            int monthlySalary = 30000;
            int numOfMonths = 12;
            int annualSalary = monthlySalary*numOfMonths;
        return annualSalary;
    };
        Future<Integer> future = executorService.submit(task);
        Integer result = future.get();
        System.out.println(result);

        executorService.shutdown();
}}