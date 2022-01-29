package com.ambrin.supermarket;

import java.math.BigDecimal;

public class Payment {

    private final BigDecimal amount;

    public Payment(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
