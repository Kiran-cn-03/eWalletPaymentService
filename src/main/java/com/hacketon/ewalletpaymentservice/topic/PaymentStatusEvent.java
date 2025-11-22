package com.hacketon.ewalletpaymentservice.topic;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentStatusEvent {
    private String paymentId;
    private String transactionId;
    private String status;
    private Double walletFee;
    private Double merchantCredit;
    private LocalDateTime timestamp;

    public PaymentStatusEvent(String paymentId, String transactionId, String status,
                              Double walletFee, Double merchantCredit, LocalDateTime timestamp) {
        this.paymentId = paymentId;
        this.transactionId = transactionId;
        this.status = status;
        this.walletFee = walletFee;
        this.merchantCredit = merchantCredit;
        this.timestamp = timestamp;
    }


    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getWalletFee() {
        return walletFee;
    }

    public void setWalletFee(Double walletFee) {
        this.walletFee = walletFee;
    }

    public Double getMerchantCredit() {
        return merchantCredit;
    }

    public void setMerchantCredit(Double merchantCredit) {
        this.merchantCredit = merchantCredit;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}

