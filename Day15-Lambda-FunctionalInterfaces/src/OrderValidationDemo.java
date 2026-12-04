import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public class OrderValidationDemo {
public static Optional<Order> findOrderById(List<Order> orders, int id) {
    return orders.stream()
                 .filter(o -> o.getOrderId() == id)
                 .findFirst();
}
    public static void main(String[] args) {

        Order order = new Order(101, 1500, "600001",
                true, LocalDate.now().plusDays(10), "UPI");

        // Task 1: Validation rules

        Predicate<Order> validAmount =
                o -> o.getAmount() > 0;

        Predicate<Order> validPincode =
                o -> o.getPincode().matches("[1-9][0-9]{5}");
                // 1st character must be from 1 to 9, and remaining 5 characters can be 0-9

        Predicate<Order> validStock =
                o -> o.isStockAvailable();

        Predicate<Order> validCoupon =
                o -> !o.getCouponExpiry().isBefore(LocalDate.now());
                // isBefore checks whether today's date is before the expiry date

        Predicate<Order> validPayment =
                o -> o.getPaymentMode().equalsIgnoreCase("UPI")
                || o.getPaymentMode().equalsIgnoreCase("Card")
                || o.getPaymentMode().equalsIgnoreCase("COD");

        System.out.println("Amount valid: " + validAmount.test(order));
        System.out.println("Pincode valid: " + validPincode.test(order));
        System.out.println("Stock available: " + validStock.test(order));
        System.out.println("Coupon valid: " + validCoupon.test(order));
        System.out.println("Payment valid: " + validPayment.test(order));

        // Task 2: Create 10 sample orders

List<Order> orders = Arrays.asList(
    new Order(101, 1500, "600001", true, LocalDate.now().plusDays(10), "UPI"),
    new Order(102, -500, "600002", true, LocalDate.now().plusDays(5), "Card"),
    new Order(103, 2000, "123", true, LocalDate.now().plusDays(8), "COD"),
    new Order(104, 800, "600004", false, LocalDate.now().plusDays(3), "UPI"),
    new Order(105, 1200, "600005", true, LocalDate.now().minusDays(2), "Card"),
    new Order(106, 900, "600006", true, LocalDate.now().plusDays(6), "Cheque"),
    new Order(107, 2500, "600007", true, LocalDate.now().plusDays(4), "Card"),
    new Order(108, 3000, "600008", true, LocalDate.now().plusDays(7), "COD"),
    new Order(109, 0, "600009", true, LocalDate.now().plusDays(2), "UPI"),
    new Order(110, 4500, "600010", true, LocalDate.now().plusDays(9), "UPI")
);
Predicate<Order> validOrder = validAmount
        .and(validPincode)
        .and(validStock)
        .and(validCoupon)
        .and(validPayment);
// checking all 5 validation rules 

System.out.println("\nValid Orders:");

orders.stream()
      .filter(validOrder) // filter those items in orders list that pass all 5 validation rules
      .forEach(o -> System.out.println("Order ID: " + o.getOrderId()));

    // check the orders that have either invalid amount or invalid pincode
      Predicate<Order> invalidAmountOrPincode =
        validAmount.negate().or(validPincode.negate());
System.out.println("\nOrders with Invalid Amount or Pincode:");

orders.stream()
      .filter(invalidAmountOrPincode)
      .forEach(o -> System.out.println("Order ID: " + o.getOrderId()));
      

      // Task 3: Calculate payable amount and tax

Function<Double, Double> calculateTax =
        amount -> amount * 0.18;

UnaryOperator<Double> applyDiscount =
        amount -> amount - (amount * 0.10);

BiFunction<Double, Double, Double> calculatePayable =
        (amount, tax) -> amount + tax;

System.out.println("\nPayable Amount Calculation:");

orders.stream()
      .filter(validOrder)
      .forEach(o -> {
          double amount = o.getAmount();
          double discountedAmount = applyDiscount.apply(amount);
          double tax = calculateTax.apply(discountedAmount);
          double payable = calculatePayable.apply(discountedAmount, tax);

          System.out.println("\nOrder ID: " + o.getOrderId());
          System.out.println("Original Amount: " + amount);
          System.out.println("Discounted Amount: " + discountedAmount);
          System.out.println("Tax: " + tax);
          System.out.println("Final Payable Amount: " + payable);
      });

// Task 4: Optional and null handling

System.out.println("\nOptional and Null Handling:");

// Using map() and orElse()
double orderAmount = findOrderById(orders, 101)
        .map(o -> o.getAmount())
        .orElse(0.0);

System.out.println("Order 101 Amount: " + orderAmount);

// Searching for a non-existing order
double missingAmount = findOrderById(orders, 999)
        .map(o -> o.getAmount())
        .orElse(0.0);

System.out.println("Order 999 Amount: " + missingAmount);

// Using orElseThrow()
try {
    Order foundOrder = findOrderById(orders, 999)
            .orElseThrow(() -> new RuntimeException("Order not found"));

    System.out.println("Order ID: " + foundOrder.getOrderId());
} catch (RuntimeException e) {
    System.out.println(e.getMessage());
}


    }
}