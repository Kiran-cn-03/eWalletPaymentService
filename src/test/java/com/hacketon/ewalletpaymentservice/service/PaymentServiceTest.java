package com.hacketon.ewalletpaymentservice.service;


import com.hacketon.ewalletpaymentservice.exception.InsufficientBalanceException;
import com.hacketon.ewalletpaymentservice.model.Payment;
import com.hacketon.ewalletpaymentservice.repository.PaymentRepository;
import com.hacketon.ewalletpaymentservice.request.PaymentRequest;
import com.hacketon.ewalletpaymentservice.response.PaymentResponse;
import com.hacketon.ewalletpaymentservice.topic.PaymentStatusEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private PaymentStatusProducer paymentStatusProducer;

    @InjectMocks
    private PaymentService paymentService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testProcessPayment_Success() {
        // given request
        PaymentRequest request = new PaymentRequest();
        request.setTransactionId("TXN100");
        request.setWalletId("WALLET-1");
        request.setAmount(500.0);
        request.setCurrency("INR");
        request.setMerchantId("MERCHANT-1");

        // mock saved Payment entity
        Payment saved = new Payment();
        saved.setPaymentId("PAY-123");
        saved.setTransactionId("TXN100");
        saved.setAmount(500.0);
        saved.setWalletFee(10.0);
        saved.setMerchantCredit(490.0);
        saved.setStatus("SUCCESS");
        saved.setTimestamp(LocalDateTime.now());

        when(paymentRepository.save(any(Payment.class))).thenReturn(saved);

        // when
        PaymentResponse response = paymentService.processPayment(request);

        // then
        assertEquals("PAY-123", response.getPaymentId());
        assertEquals("TXN100", response.getTransactionId());
        assertEquals("SUCCESS", response.getStatus());

        verify(paymentRepository, times(1)).save(any(Payment.class));
        verify(paymentStatusProducer, times(1))
                .send(any(PaymentStatusEvent.class));
    }

    @Test
    void testProcessPayment_InsufficientBalance() {
        PaymentRequest request = new PaymentRequest();
        request.setTransactionId("TXN200");
        request.setWalletId("WALLET-1");
        request.setAmount(5000.0);  // high amount → insufficient

        assertThrows(InsufficientBalanceException.class, () ->
                paymentService.processPayment(request)
        );

        verify(paymentRepository, never()).save(any());
        verify(paymentStatusProducer, never())
                .send(any(PaymentStatusEvent.class));
    }
}
