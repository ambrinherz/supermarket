package com.ambrin.supermarket;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

public class Bill {

    private final List<Item> items;

    Bill(List<Item> items) {
        this.items = items;
    }

    public BigDecimal getAmountDue() {
        return items.stream()
                .map(Item::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    int countItems() {
        return items.size();
    }

    List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }
}
