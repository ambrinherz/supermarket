package com.ambrin.supermarket;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cart {

    private final List<Item> items;

    public Cart() {
        items = new ArrayList<>();
    }

    List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void addItems(Item item) {
        items.add(item);
    }
}
