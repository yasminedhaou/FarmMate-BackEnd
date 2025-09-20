package com.example.farmmate.Controller.GEvent;

import com.example.farmmate.Services.GEvent.IPayementEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
@RestController
@RequestMapping("/api/payments")
@CrossOrigin("*")
public class PaymentControllerEvent {
    @Autowired
    private IPayementEvent paymentService;

    @PostMapping("/create-payment-intent")
    public ResponseEntity<Map<String, String>> createPaymentIntent(@RequestBody Map<String, Object> data) throws Exception {
        return ResponseEntity.ok(paymentService.createPaymentIntent(data));
    }

}
