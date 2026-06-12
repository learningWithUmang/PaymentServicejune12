package com.umang.paymentservice12june.strategies;

import org.springframework.stereotype.Component;

@Component
public class Stripe implements PaymentGateway{
    @Override
    public String createPaymentLink(String orderId, Long amount, String phoneNo, String name, String email) {
        return null;
    }
}
