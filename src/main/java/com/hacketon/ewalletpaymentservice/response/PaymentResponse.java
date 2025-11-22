package com.hacketon.ewalletpaymentservice.response;


import java.time.LocalDateTime;

public class PaymentResponse {
    private String paymentId;
    private String transactionId;
    private String status;
    private Double walletBalance;
    private Double merchantCredit;
    private Double walletFee;
    private String reason;
    private LocalDateTime timestamp;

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

    public Double getWalletBalance() {
        return walletBalance;
    }

    public void setWalletBalance(Double walletBalance) {
        this.walletBalance = walletBalance;
    }

    public Double getMerchantCredit() {
        return merchantCredit;
    }

    public void setMerchantCredit(Double merchantCredit) {
        this.merchantCredit = merchantCredit;
    }

    public Double getWalletFee() {
        return walletFee;
    }

    public void setWalletFee(Double walletFee) {
        this.walletFee = walletFee;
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