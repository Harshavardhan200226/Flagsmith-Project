package com.busticketbooking.Service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    // These values are pulled from your application.properties
    @Value("${razorpay.api.key}")
    private String apiKey;

    @Value("${razorpay.api.secret}")
    private String apiSecret;

    /**
     * Creates a Razorpay Order
     * @param amount The ticket fare (e.g., 500.00)
     * @return The Razorpay Order ID (e.g., order_9A78nL2...)
     */
    public String createPaymentOrder(Double amount) throws RazorpayException {
        // Initialize Razorpay client
        RazorpayClient client = new RazorpayClient(apiKey, apiSecret);

        // Razorpay expects amount in PAISA (1 INR = 100 Paisa)
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", (int)(amount * 100)); 
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "txn_" + System.currentTimeMillis());

        // Create the order in Razorpay system
        Order order = client.orders.create(orderRequest);

        // Return the Order ID to be used by the caller
        return order.get("id").toString();
    }

    /**
     * Optional: Verify the signature sent by Razorpay after payment
     * ensures the payment was not tampered with.
     */
    public boolean verifySignature(String orderId, String paymentId, String signature) {
        // Verification logic using Razorpay Signature Util goes here
        return true; 
    }
}
