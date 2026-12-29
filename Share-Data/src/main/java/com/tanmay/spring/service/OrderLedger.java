package com.tanmay.spring.service;

import java.math.BigDecimal;

/** Cash flow for a single history page, using the same per-order policy as receipts. */
public final class OrderLedger {
    private BigDecimal debits = BigDecimal.ZERO.setScale(2);
    private BigDecimal proceeds = debits;
    private BigDecimal fees = debits;
    private int included;
    private int skipped;

    public void record(String side, int quantity, double price) {
        try {
            TradeQuote quote = new TradeQuote(side, quantity, price);
            if ("Buy".equals(quote.side)) debits = debits.add(quote.net);
            else proceeds = proceeds.add(quote.net);
            fees = fees.add(quote.fee);
            included++;
        } catch (IllegalArgumentException invalidOrder) {
            skipped++;
        }
    }

    public String getDebits() { return debits.toPlainString(); }
    public String getProceeds() { return proceeds.toPlainString(); }
    public String getFees() { return fees.toPlainString(); }
    public String getFlow() { return proceeds.subtract(debits).toPlainString(); }
    public int getIncluded() { return included; }
    public int getSkipped() { return skipped; }
}
