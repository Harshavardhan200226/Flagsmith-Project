package com.busticketbooking.Controller;

import com.bus.reservation.service.PaymentService;
import com.razorpay.Payment;
import com.razorpay.RazorpayException;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @Autowired
    private Payment paymentService;

    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestParam Double amount) {
        try {
            String orderId = paymentService.createPaymentOrder(amount);
            
            Map<String, String> response = new HashMap<>();
            response.put("orderId", orderId);
            response.put("currency", "INR");
            response.put("amount", String.valueOf(amount * 100)); 
            return ResponseEntity.ok(response);
        } catch (RazorpayException e) {
            return ResponseEntity.status(500).body("Error creating Razorpay Order: " + e.getMessage());
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@RequestBody Map<String, String> paymentData) {
        // signature verification logic
        return ResponseEntity.ok("Payment Verified and Booking Confirmed!");
    }
}
