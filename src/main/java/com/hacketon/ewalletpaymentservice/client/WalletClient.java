package com.hacketon.ewalletpaymentservice.client;

import com.hacketon.ewalletpaymentservice.exception.InsufficientBalanceException;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class WalletClient {

    // Temporary in-memory wallet balance map
    private final Map<String, Double> walletStore = new HashMap<>(
            Map.of("WALLET-2001", 1500.0) // initial hardcoded balance
    );

    public Double debit(String walletId, Double amount) throws InsufficientBalanceException {
        Double balance = walletStore.get(walletId);

        if (balance == null) {
            throw new RuntimeException("Wallet not found");
        }
        if (balance < amount) {
            throw new InsufficientBalanceException("Not enough balance");
        }

        Double newBalance = balance - amount;
        walletStore.put(walletId, newBalance);
        return newBalance;
    }


}
