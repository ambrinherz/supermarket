package com.ambrin.supermarket;

import com.sun.tools.javac.util.List;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;

import static org.junit.Assert.assertEquals;

public class CouponTest {

    private BigDecimal pizzaPrice;

    @Before
    public void setUp(){
        pizzaPrice = new BigDecimal("5");
    }

    @Test
    public void should_applyDiscount_when_purchasingOneItemWithOneCoupon() {
        Cart cart = new Cart();
        cart.addItems(new Item("pizza", pizzaPrice));

        Register register = new Register();
        Bill bill = register.scan(cart, List.of(new Coupon("pizza", new BigDecimal("1"))));

        assertEquals(new BigDecimal("4"), bill.getAmountDue());
    }

    @Test
    public void should_applyDiscount_when_purchasingTwoItemsWithOneCoupon() {
        Cart cart = new Cart();
        cart.addItems(new Item("pizza", pizzaPrice));
        cart.addItems(new Item("pizza", pizzaPrice));

        Register register = new Register();
        Bill bill = register.scan(cart, List.of(new Coupon("pizza", new BigDecimal("1"))));

        assertEquals(new BigDecimal("9"), bill.getAmountDue());
    }
}
