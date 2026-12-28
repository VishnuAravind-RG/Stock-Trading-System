package com.tanmay.spring.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Simulator policy. Round the gross once, then the fee, to two decimal places. */
public final class TradeQuote {
    public final String side;
    public final BigDecimal gross;
    public final int percent;
    public final BigDecimal fee;
    public final BigDecimal net;

    public TradeQuote(String category, int quantity, double unitPrice) {
        if (!"Buy".equalsIgnoreCase(category) && !"Sell".equalsIgnoreCase(category))
            throw new IllegalArgumentException("Select Buy or Sell.");
        if (quantity <= 0 || !Double.isFinite(unitPrice) || unitPrice <= 0)
            throw new IllegalArgumentException("Use a positive quantity and price.");

        side = "Buy".equalsIgnoreCase(category) ? "Buy" : "Sell";
        gross = BigDecimal.valueOf(unitPrice).multiply(BigDecimal.valueOf(quantity))
                .setScale(2, RoundingMode.HALF_UP);
        if (gross.signum() <= 0 || !Double.isFinite(gross.doubleValue()))
            throw new IllegalArgumentException("Trade value outside supported range.");
        percent = rate(gross);
        fee = gross.multiply(BigDecimal.valueOf(percent)).movePointLeft(2)
                .setScale(2, RoundingMode.HALF_UP);
        net = side.equals("Buy") ? gross.add(fee) : gross.subtract(fee);
    }

    private static int rate(BigDecimal value) {
        if (value.compareTo(BigDecimal.valueOf(100)) < 0) return 0;
        if (value.compareTo(BigDecimal.valueOf(500)) < 0) return 3;
        if (value.compareTo(BigDecimal.valueOf(1500)) < 0) return 6;
        if (value.compareTo(BigDecimal.valueOf(3000)) < 0) return 12;
        if (value.compareTo(BigDecimal.valueOf(10000)) < 0) return 24;
        return 30;
    }
}
