package com.umang.paymentservice12june.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stripe/webhooks")
public class StripeWebhookController {
    @PostMapping
    public void handleStripeWebhook(@RequestBody String event) {
        // Handle the Stripe webhook event here
        System.out.println("Received Stripe webhook event: " + event);
    }
}
/*
Creating an payment link
making a purchase
 */