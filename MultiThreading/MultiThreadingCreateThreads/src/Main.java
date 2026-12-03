public class Main {
    public static void main(String[] args) throws InterruptedException {

  Runnable t = ()->{for(int i = 1;i<=5;i++)
  {System.out.println(i);}
  };

  Thread t1 = new Thread(t);
  Thread t2 = new Thread(t);

  t1.start();
  t2.start();

  t1.join();
  t2.join();


        System.out.println("Main thread finished");

}}