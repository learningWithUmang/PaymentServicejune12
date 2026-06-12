package com.umang.paymentservice12june.services;

import com.razorpay.RazorpayException;

public interface IPaymentService {
    String getPaymentLink(String orderId,
                          Long amount,
                          String phoneNo,
                          String name,
                          String email) throws RazorpayException;
}
