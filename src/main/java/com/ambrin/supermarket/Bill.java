package com.ambrin.supermarket;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bill {

    private final List<Item> items;
    private final List<Coupon> coupons;

    Bill(List<Item> items) {
        this.items = items;
        this.coupons = Collections.emptyList();
    }

    Bill(List<Item> items, List<Coupon> coupons) {
        this.items = items;
        this.coupons = coupons;
    }

    public BigDecimal getAmountDue() {
        List<Coupon> couponPool = new ArrayList<>(coupons);

        BigDecimal amountDue = BigDecimal.ZERO;

        for (Item item : items) {
            Coupon discountCoupon = getDiscountCoupon(item, couponPool);
            couponPool.remove(discountCoupon);

            BigDecimal price = item.getPrice().subtract(discountCoupon.getDiscount());
            amountDue = amountDue.add(price);
        }
        return amountDue;
    }

    private Coupon getDiscountCoupon(Item item, List<Coupon> couponPool) {
        return couponPool.stream()
                .filter(coupon -> coupon.getName().equals(item.getName()))
                .findFirst()
                .orElse(Coupon.EMPTY_COUPON);
    }

    int countItems() {
        return items.size();
    }

    List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    long getItemCount(String itemName) {
        return items.stream()
                .filter(item -> item.getName().equals(itemName))
                .count();
    }
}
