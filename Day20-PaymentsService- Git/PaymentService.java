public class PaymentService {

    public void processPayment(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid payment amount");
        } else {
            System.out.println("Payment transaction completed: " + amount);
        }
    }
}