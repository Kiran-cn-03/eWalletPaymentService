package com.hacketon.ewalletpaymentservice.model;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Data
public class Payment {

    @Id
    @Column(name = "payment_id")
    private String paymentId;

    @Column(name = "transaction_id", nullable = false, unique = true)
    private String transactionId;

    @Column(name = "wallet_id", nullable = false)
    private String walletId;

    @Column(name = "merchant_id", nullable = false)
    private String merchantId;

    @Column(nullable = false)
    private Double amount;

    @Column(name = "wallet_fee")
    private Double walletFee;        // fee collected from wallet (e.g., 20.0)

    @Column(name = "merchant_credit")
    private Double merchantCredit;   // credited amount after fee deduction

    @Column(nullable = false)
    private String status;           // SUCCESS / FAILED

    @Column
    private String reason;           // only for failed transactions

    @Column(nullable = false)
    private LocalDateTime timestamp; // transaction time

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

    public String getWalletId() {
        return walletId;
    }

    public void setWalletId(String walletId) {
        this.walletId = walletId;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
