package com.ambrin.supermarket;

import java.math.BigDecimal;

public class Coupon {

    static final Coupon EMPTY_COUPON = new Coupon("EMPTY", BigDecimal.ZERO);

    private final String itemName;
    private final BigDecimal discount;

    public Coupon(String itemName, BigDecimal discount) {
        this.itemName = itemName;
        this.discount = discount;
    }

    String getName() {
        return itemName;
    }

    BigDecimal getDiscount() {
        return discount;
    }
}
