import java.time.LocalDate;

public class Order {
    private int orderId;
    private double amount;
    private String pincode;
    private boolean stockAvailable;
    private LocalDate couponExpiry;
    private String paymentMode;

    public Order(int orderId, double amount, String pincode,
                 boolean stockAvailable, LocalDate couponExpiry,
                 String paymentMode) {
        this.orderId = orderId;
        this.amount = amount;
        this.pincode = pincode;
        this.stockAvailable = stockAvailable;
        this.couponExpiry = couponExpiry;
        this.paymentMode = paymentMode;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPincode() {
        return pincode;
    }

    public boolean isStockAvailable() {
        return stockAvailable;
    }

    public LocalDate getCouponExpiry() {
        return couponExpiry;
    }

    public String getPaymentMode() {
        return paymentMode;
    }
}