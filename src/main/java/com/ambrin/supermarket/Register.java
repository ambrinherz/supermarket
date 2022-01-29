package com.ambrin.supermarket;

public class Register {

    public Bill scan(Cart cart) {
        return new Bill(cart.getItems());
    }

    public Receipt pay(Bill bill, Payment payment) {
        return new Receipt(bill, payment.getAmount());
    }
}
