package com.example.farmmate.Services.GEvent;

import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.Guser.User;
import com.stripe.model.PaymentIntent;

import java.util.Map;

public interface IPayementEvent {
    public void savePayment(PaymentIntent intent, User user, Evenement event) ;
    Map<String, String> createPaymentIntent(Map<String, Object> data) throws Exception;


    }
