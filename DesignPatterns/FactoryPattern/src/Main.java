
public class Main {
    public static void main(String[] args) {
    PaymentProcessor processor = PaymentFactory.create("UPI");
    processor.pay(1400);
    }
}