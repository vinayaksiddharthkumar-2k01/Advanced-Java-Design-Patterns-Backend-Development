    class PaymentFactory {

    public static PaymentProcessor create(String type) {
        if (type.equalsIgnoreCase("UPI")) {
            return new UPIPayment();
        }

        if (type.equalsIgnoreCase("CARD")) {
            return new CardPayment();
        }

        throw new IllegalArgumentException("Unsupported payment type");
    }
}