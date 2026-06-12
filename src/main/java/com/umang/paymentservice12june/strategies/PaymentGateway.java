package com.umang.paymentservice12june.strategies;

import com.razorpay.RazorpayException;

public interface PaymentGateway {
    String createPaymentLink(String orderId,
                            Long amount,
                            String phoneNo,
                            String name,
                            String email) throws RazorpayException;
}
