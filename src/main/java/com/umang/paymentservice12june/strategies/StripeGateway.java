package com.umang.paymentservice12june.strategies;

import com.stripe.Stripe;
import com.stripe.model.PaymentLink;
import com.stripe.model.Price;
import com.stripe.param.PaymentLinkCreateParams;
import com.stripe.param.PriceCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StripeGateway implements PaymentGateway{

    @Value("${stripe.apikey}")
    private String stripeApiKey;
    @Override
    public String createPaymentLink(String orderId, Long amount, String phoneNo, String name, String email) {
        try {
            Stripe.apiKey = stripeApiKey;
            Price price = createPrice(amount);

            PaymentLinkCreateParams params =
                    PaymentLinkCreateParams.builder()
                            .addLineItem(
                                    PaymentLinkCreateParams.LineItem.builder()
                                            .setPrice(price.getId())
                                            .setQuantity(1L)
                                            .build()
                            ).setAfterCompletion(PaymentLinkCreateParams.AfterCompletion.builder()
                                    .setType(PaymentLinkCreateParams.AfterCompletion.Type.REDIRECT)
                                    .setRedirect(PaymentLinkCreateParams.AfterCompletion.Redirect.builder()
                                            .setUrl("https://scaler.com")
                                            .build())
                                    .build())
                            .build();
            PaymentLink paymentLink = PaymentLink.create(params);
            return  paymentLink.getUrl();
        }catch (Exception ex){
            throw new RuntimeException("Error creating payment link in Stripe: " + ex.getMessage());
        }
    }

    private Price createPrice(Long amount) {
        try {
            PriceCreateParams params =
                    PriceCreateParams.builder()
                            .setCurrency("usd")
                            .setUnitAmount(amount)
                            .setRecurring(
                                    PriceCreateParams.Recurring.builder()
                                            .setInterval(PriceCreateParams.Recurring.Interval.MONTH)
                                            .build()
                            )
                            .setProductData(
                                    PriceCreateParams.ProductData.builder().setName("Gold Plan").build()
                            )
                            .build();
            Price price = Price.create(params);
            return price;
        }catch (Exception e){
            throw new RuntimeException("Error creating price in Stripe: " + e.getMessage());
        }
    }
}
