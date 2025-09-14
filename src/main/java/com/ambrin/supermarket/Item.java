package com.ambrin.supermarket;

import java.math.BigDecimal;

public class Item {

    private final String name;
    private final BigDecimal price;

    public Item(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    BigDecimal getPrice() {
        return price;
    }

}
