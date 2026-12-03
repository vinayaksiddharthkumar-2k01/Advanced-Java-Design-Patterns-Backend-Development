public class UPIPayment implements PaymentProcessor{
    @Override
    public void pay(double amount) {
        System.out.println("Upi payment :"+amount);
    }
}
