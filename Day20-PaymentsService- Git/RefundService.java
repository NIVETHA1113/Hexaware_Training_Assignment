public class RefundService {

    public void processRefund(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid refund amount");
        } else {
            System.out.println("Refund transaction completed! " + amount);
        }
    }
    public void generateRefundReceipt() {
    System.out.println("Refund receipt generated successfully");
}
}