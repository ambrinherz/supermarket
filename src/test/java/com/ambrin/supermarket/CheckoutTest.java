package com.ambrin.supermarket;

import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CheckoutTest {

    private BigDecimal pizzaPrice;
    private BigDecimal cokePrice;

    @Before
    public void setup() {
        pizzaPrice = new BigDecimal(5);
        cokePrice = new BigDecimal(1.50);
    }

    @Test
    public void should_generateReceiptWithNoItems_when_checkingOutEmptyCart() {
        Register register = new Register();
        Bill bill = register.scan(new Cart());
        Receipt receipt = register.pay(bill, new Payment(bill.getAmountDue()));
        assertEquals(0, receipt.countItemsPurchased());
    }

    @Test
    public void should_generateReceiptWithSingleItem_when_checkingOutOneItem() {
        Cart cart = new Cart();
        cart.addItems(new Item("pizza", pizzaPrice));

        Register register = new Register();
        Bill bill = register.scan(cart);
        Receipt receipt = register.pay(bill, new Payment(bill.getAmountDue()));
        assertEquals(1, receipt.countItemsPurchased());
    }

    @Test
    public void should_generateReceiptWithMultipleItems_when_checkingOutMultipleItems() {
        Cart cart = new Cart();
        cart.addItems(new Item("pizza", pizzaPrice));
        cart.addItems(new Item("coke", cokePrice));

        Register register = new Register();
        Bill bill = register.scan(cart);
        Receipt receipt = register.pay(bill, new Payment(bill.getAmountDue()));
        assertEquals(2, receipt.countItemsPurchased());
    }

    @Test
    public void should_generateReceiptShowingItemsBought_when_checkingOut() {
        Cart cart = new Cart();
        cart.addItems(new Item("pizza", pizzaPrice));
        cart.addItems(new Item("coke", cokePrice));

        Register register = new Register();
        Bill bill = register.scan(cart);
        Receipt receipt = register.pay(bill, new Payment(bill.getAmountDue()));
        assertTrue(receipt.getItems().stream().anyMatch(item -> isNamed(item, "pizza")));
        assertTrue(receipt.getItems().stream().anyMatch(item -> isNamed(item, "coke")));
    }

    @Test
    public void should_generateReceiptShowingZeroAmountDue_when_checkingOutNoItems() {
        Register register = new Register();
        Bill bill = register.scan(new Cart());
        Receipt receipt = register.pay(bill, new Payment(bill.getAmountDue()));
        assertEquals(BigDecimal.ZERO, receipt.getAmountDue());
    }

    @Test
    public void should_generateReceiptShowingAmountDue_when_checkingOutSingleItem() {
        Cart cart = new Cart();
        cart.addItems(new Item("pizza", pizzaPrice));

        Register register = new Register();
        Bill bill = register.scan(cart);
        Receipt receipt = register.pay(bill, new Payment(bill.getAmountDue()));
        assertEquals(pizzaPrice, receipt.getAmountDue());
    }

    @Test
    public void should_generateReceiptShowingAmountDue_when_checkingOutMultipleItems() {
        Cart cart = new Cart();
        cart.addItems(new Item("pizza", pizzaPrice));
        cart.addItems(new Item("coke", cokePrice));

        Register register = new Register();
        Bill bill = register.scan(cart);
        Receipt receipt = register.pay(bill, new Payment(bill.getAmountDue()));
        assertEquals(pizzaPrice.add(cokePrice), receipt.getAmountDue());
    }

    @Test
    public void should_returnBillWithAmountDue_when_checkingOutZeroItems() {
        Register register = new Register();
        Bill bill = register.scan(new Cart());
        assertEquals(BigDecimal.ZERO, bill.getAmountDue());
    }

    @Test
    public void should_returnBillWithAmountDue_when_checkingOutOneItem() {
        Cart cart = new Cart();
        cart.addItems(new Item("pizza", pizzaPrice));

        Register register = new Register();
        Bill bill = register.scan(cart);
        assertEquals(pizzaPrice, bill.getAmountDue());
    }

    @Test
    public void should_returnBillWithAmountDue_when_checkingOutMultipleItems() {
        Cart cart = new Cart();
        cart.addItems(new Item("pizza", pizzaPrice));
        cart.addItems(new Item("coke", cokePrice));

        Register register = new Register();
        Bill bill = register.scan(cart);
        assertEquals(pizzaPrice.add(cokePrice), bill.getAmountDue());
    }

    @Test
    public void should_returnReceiptWithAmountPaid_when_checkingOut() {
        Cart cart = new Cart();
        cart.addItems(new Item("pizza", pizzaPrice));
        cart.addItems(new Item("coke", cokePrice));

        Register register = new Register();
        Bill bill = register.scan(cart);

        Payment payment = new Payment(bill.getAmountDue());
        Receipt receipt = register.pay(bill, payment);
        assertEquals(payment.getAmount(), receipt.getAmountPaid());
    }

    @Test
    public void should_returnReceiptWithChangeProvided_when_checkingOut() {
        Cart cart = new Cart();
        cart.addItems(new Item("coke", cokePrice));

        Register register = new Register();
        Bill bill = register.scan(cart);

        BigDecimal overPayment = new BigDecimal(10.25);
        BigDecimal paymentAmount = bill.getAmountDue().add(overPayment);
        Payment payment = new Payment(paymentAmount);

        Receipt receipt = register.pay(bill, payment);
        assertEquals(0, overPayment.compareTo(receipt.getChangeProvided()));
    }

    private boolean isNamed(Item item, String name) {
        return item.getName().equals(name);
    }
}
