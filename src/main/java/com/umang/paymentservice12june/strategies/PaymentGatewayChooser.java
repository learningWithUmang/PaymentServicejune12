package com.umang.paymentservice12june.strategies;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentGatewayChooser {
    @Autowired
    private StripeGateway stripe;

    @Autowired
    private Razorpay razorpay;

    @Autowired
    private PhonePe phonePe;
    public PaymentGateway choosePaymentGateway(String gatewayName) { //businees logic to choose the gateway
        switch (gatewayName.toLowerCase()) {
            case "stripe":
                return stripe;
            case "razorpay":
                return razorpay;
            case "phonepe":
                return phonePe;
            default:
                throw new IllegalArgumentException("Unsupported payment gateway: " + gatewayName);
        }
    }
}
