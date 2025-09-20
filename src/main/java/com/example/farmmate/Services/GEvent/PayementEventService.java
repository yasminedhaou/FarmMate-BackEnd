package com.example.farmmate.Services.GEvent;

import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.PayementEvent;
import com.example.farmmate.Entities.Guser.User;
import com.example.farmmate.Repositories.GEvent.PaymentRepositoryEvent;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@AllArgsConstructor
public class PayementEventService implements IPayementEvent {
    @Autowired
    private  PaymentRepositoryEvent  payemnmentRepositoryEvent;


    @Override
    public void savePayment(PaymentIntent intent, User user, Evenement event) {
        PayementEvent payment = new PayementEvent();
        payment.setStripePaymentId(intent.getId());
        payment.setAmount(intent.getAmount() / 100.0); // Stripe = centimes
        payment.setPaymentDate(LocalDateTime.now());
        payment.setStatus(intent.getStatus());
        payment.setUser(user);
        payment.setEvenement(event);

        payemnmentRepositoryEvent.save(payment);
    }



    public Map<String, String> createPaymentIntent(Map<String, Object> data) throws Exception {
        int amount = (Integer) data.get("amount"); // en centimes

        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount((long) amount)
                .setCurrency("eur")
                .build();

        PaymentIntent intent = PaymentIntent.create(params);

        Map<String, String> response = new HashMap<>();
        response.put("clientSecret", intent.getClientSecret());

        return response;
    }
}
