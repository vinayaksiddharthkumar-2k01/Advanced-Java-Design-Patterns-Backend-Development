public class CardPayment implements PaymentProcessor{
    @Override
    public void pay(double amount) {
        System.out.println("Card Payment :"+amount);
    }
}
