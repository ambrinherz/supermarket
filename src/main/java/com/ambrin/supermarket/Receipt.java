package com.ambrin.supermarket;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

public class Receipt {

    private final Bill bill;
    private final BigDecimal amountPaid;

    Receipt(Bill bill, BigDecimal amountPaid) {
        this.bill = bill;
        this.amountPaid = amountPaid;
    }

    public int countItemsPurchased() {
        return bill.countItems();
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(bill.getItems());
    }

    public BigDecimal getAmountDue() {
        return bill.getAmountDue();
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public BigDecimal getChangeProvided() {
        return amountPaid.subtract(getAmountDue());

    }

    public long getItemCount(String itemName) {
       return bill.getItemCount(itemName);
    }
}
