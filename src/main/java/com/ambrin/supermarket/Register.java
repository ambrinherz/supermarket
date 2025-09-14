package com.ambrin.supermarket;

import java.util.List;

public class Register {

    public Bill scan(Cart cart) {
        return new Bill(cart.getItems());
    }

    public Bill scan(Cart cart, List<Coupon> coupons) {
        return new Bill(cart.getItems(),coupons);
    }

    public Receipt pay(Bill bill, Payment payment) {
        return new Receipt(bill, payment.getAmount());
    }
}
