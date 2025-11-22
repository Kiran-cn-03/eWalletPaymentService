package com.hacketon.ewalletpaymentservice.service;

import com.hacketon.ewalletpaymentservice.client.MerchantClient;
import com.hacketon.ewalletpaymentservice.client.WalletClient;
import com.hacketon.ewalletpaymentservice.exception.DuplicateTransactionException;
import com.hacketon.ewalletpaymentservice.exception.InsufficientBalanceException;
import com.hacketon.ewalletpaymentservice.exception.PaymentNotFoundException;
import com.hacketon.ewalletpaymentservice.model.Payment;
import com.hacketon.ewalletpaymentservice.repository.PaymentRepository;
import com.hacketon.ewalletpaymentservice.request.PaymentRequest;
import com.hacketon.ewalletpaymentservice.response.PaymentResponse;
import com.hacketon.ewalletpaymentservice.topic.PaymentStatusEvent;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {

    private final MerchantClient merchantClient;
    private final WalletClient walletClient;
    private final PaymentRepository paymentRepository;
    //@Autowired
    //private PaymentStatusProducer producer;// REST call to Wallet service

    public PaymentService(MerchantClient merchantClient, WalletClient walletClient, PaymentRepository paymentRepository) {
        this.merchantClient = merchantClient;
        this.walletClient = walletClient;
        this.paymentRepository = paymentRepository;
    }
    //private final MerchantClient merchantClient;

    public PaymentResponse processPayment(PaymentRequest req) throws InsufficientBalanceException {

        String paymentId = UUID.randomUUID().toString();

        try {
            Payment existing = paymentRepository.findByTransactionId(req.getTransactionId())
                    .orElse(null);

            if (existing != null) {
                throw new DuplicateTransactionException(
                        "TransactionId is not unique new payment needs new transaction id: " + req.getTransactionId()
                );
            }
            // 1. Debit wallet
            Double newBalance = walletClient.debit(req.getWalletId(), req.getAmount());

            // 2. Calculate fee (example: 20 = flat)
            double walletFee = 20.0;
            double merchantCredit = req.getAmount() - walletFee;

            // 3. Credit merchant
            merchantClient.credit(req.getMerchantId(), merchantCredit);

            // 4. Save success
            Payment entity = new Payment();
            entity.setPaymentId(paymentId);
            entity.setTransactionId(req.getTransactionId());
            entity.setWalletId(req.getWalletId());
            entity.setMerchantId(req.getMerchantId());
            entity.setAmount(req.getAmount());
            entity.setWalletFee(walletFee);
            entity.setMerchantCredit(merchantCredit);
            entity.setStatus("SUCCESS");
            entity.setTimestamp(LocalDateTime.now());
            paymentRepository.save(entity);

           /* PaymentStatusEvent event = new PaymentStatusEvent(
                    entity.getPaymentId(),
                    entity.getTransactionId(),
                    entity.getStatus(),
                    null,
                    null,
                    entity.getTimestamp()
            );
            producer.send(event);*/

            /*return PaymentResponse.builder()
                    .paymentId(paymentId)
                    .transactionId(req.getTransactionId())
                    .status("SUCCESS")
                    .walletBalance(newBalance)
                    .merchantCredit(merchantCredit)
                    .timestamp(LocalDateTime.now())
                    .build();*/
            PaymentResponse response = new PaymentResponse();
            response.setPaymentId(paymentId);
            response.setTransactionId(req.getTransactionId());
            response.setStatus("SUCCESS");
            response.setWalletBalance(newBalance);
            response.setMerchantCredit(merchantCredit);
            response.setTimestamp(LocalDateTime.now());
            return response;


        } catch (InsufficientBalanceException ex) {
            // Save failed
            Payment entity = new Payment();
            entity.setPaymentId(paymentId);
            entity.setTransactionId(req.getTransactionId());
            entity.setWalletId(req.getWalletId());
            entity.setMerchantId(req.getMerchantId());
            entity.setAmount(req.getAmount());
            entity.setStatus("FAILED");
            entity.setReason("Insufficient Balance");
            entity.setTimestamp(LocalDateTime.now());
            /*PaymentStatusEvent event = new PaymentStatusEvent(
                    entity.getPaymentId(),
                    entity.getTransactionId(),
                    entity.getStatus(),
                    null,
                    null,
                    entity.getTimestamp()
            );
            producer.send(event);*/
            paymentRepository.save(entity);

            /*return PaymentResponse.builder()
                    .paymentId(paymentId)
                    .transactionId(req.getTransactionId())
                    .status("FAILED")
                    .reason("Insufficient Balance")
                    .timestamp(LocalDateTime.now())
                    .build();*/
            throw ex;

        }
    }

    public PaymentResponse getPaymentStatus(String paymentId) {
        try {
            Payment entity = paymentRepository.findById(paymentId)
                    .orElse(null); // return null if not found

            if (entity == null) {
                throw new PaymentNotFoundException("Invalid paymentId: " + paymentId);
            }



            PaymentResponse response = new PaymentResponse();
            response.setPaymentId(entity.getPaymentId());
            response.setTransactionId(entity.getTransactionId());
            response.setStatus(entity.getStatus());
            response.setWalletFee(entity.getWalletFee());
            response.setMerchantCredit(entity.getMerchantCredit());
            response.setTimestamp(entity.getTimestamp());

            return response;
        }
        catch (PaymentNotFoundException ex) {
            System.out.println(ex.getMessage());
            throw ex;
        }
        catch (DuplicateTransactionException ex){
            throw ex;
        }
        catch (Exception ex) {
            // unexpected exception
            throw new RuntimeException("Something went wrong while fetching payment status", ex);
        }
    }
}
