package com.tanmay.spring.service;

import org.springframework.stereotype.Service;

@Service
public class CommisionService {
    public double calculateCommision(double price) {
        return new TradeQuote("Buy", 1, price).fee.doubleValue();
    }
}
