package com.hacketon.ewalletpaymentservice.controller;

import com.hacketon.ewalletpaymentservice.exception.DuplicateTransactionException;
import com.hacketon.ewalletpaymentservice.exception.InsufficientBalanceException;
import com.hacketon.ewalletpaymentservice.request.PaymentRequest;
import com.hacketon.ewalletpaymentservice.response.PaymentResponse;
import com.hacketon.ewalletpaymentservice.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class paymentController {

    public PaymentService paymentService;
    public paymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> processPayment(@RequestBody PaymentRequest req) throws InsufficientBalanceException, DuplicateTransactionException {
        return ResponseEntity.ok(paymentService.processPayment(req));
    }

    @GetMapping("/{paymentId}")
    public ResponseEntity<PaymentResponse> getPaymentStatus(@PathVariable String paymentId) {
        PaymentResponse response = paymentService.getPaymentStatus(paymentId);
        return ResponseEntity.ok(response);
    }
}
