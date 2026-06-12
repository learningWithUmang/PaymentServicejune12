package com.umang.paymentservice12june.controllers;

import com.razorpay.RazorpayException;
import com.umang.paymentservice12june.dtos.PaymentRequestDTO;
import com.umang.paymentservice12june.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    /*
    getPayment Link
     */

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public String getPaymentLink(@RequestBody PaymentRequestDTO paymentRequestDto) throws RazorpayException {
        return paymentService.getPaymentLink(
                paymentRequestDto.getOrderId(),
                paymentRequestDto.getAmount(),
                paymentRequestDto.getPhoneNo(),
                paymentRequestDto.getName(),
                paymentRequestDto.getEmail()
        );
    }
}
/*
a=2,b=3,c=6
 */
