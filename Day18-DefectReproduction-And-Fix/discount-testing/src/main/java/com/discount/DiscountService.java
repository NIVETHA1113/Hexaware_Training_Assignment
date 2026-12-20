package com.discount;

public class DiscountService {

    public double calculatePrice(double amount,
                                 boolean coupon,
                                 boolean loyalty) {

        double discount = 0;

        if (coupon) {
            discount += 10;
        }

        if (loyalty) {
            discount += 5;
        }

        return applyDiscount(amount, discount);
    }

    public double applyDiscount(double amount, double discount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        if (discount < 0) {
            throw new IllegalArgumentException("Invalid discount");
        }

        discount = Math.min(discount, 20);

        return amount - (amount * discount / 100);
    }
}