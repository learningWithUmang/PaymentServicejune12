package com.umang.paymentservice12june.services;

import com.razorpay.RazorpayException;
import com.umang.paymentservice12june.strategies.PaymentGateway;
import com.umang.paymentservice12june.strategies.PaymentGatewayChooser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService implements IPaymentService{

    @Autowired
    private PaymentGatewayChooser paymentGatewayChooser;

    @Override
    public String getPaymentLink(String orderId,
                                 Long amount,
                                 String phoneNo,
                                 String name,
                                 String email) throws RazorpayException {
        PaymentGateway paymentGateway = paymentGatewayChooser.choosePaymentGateway
                ("razorpay"); //business logic to choose the gateway


        return paymentGateway.createPaymentLink(
                orderId,
                amount,
                phoneNo,
                name,
                email);
    }
}
