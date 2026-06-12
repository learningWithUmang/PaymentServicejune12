package com.umang.paymentservice12june.configurations;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RazorpayClientConfig {
    @Value("${razorpay.keyId}") //environment variables
    private String razorpayKey;

    @Value("${razorpay.keySecret}")
    private String razorpaySecret;
    @Bean
    public RazorpayClient getRazorpayClient() throws RazorpayException {
        return new RazorpayClient(razorpayKey, razorpaySecret);
    }
}

/*
At the deployment, you can set environment variables in your server
 */