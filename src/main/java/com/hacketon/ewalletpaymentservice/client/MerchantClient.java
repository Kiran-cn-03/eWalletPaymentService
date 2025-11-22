package com.hacketon.ewalletpaymentservice.client;

import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class MerchantClient {

    private final Map<String, Double> merchantStore =
            new HashMap<>(Map.of("MERCHANT-5001", 0.0)); // initial merchant balance
    public void credit(String merchantId, Double amount) {
        Double current = merchantStore.getOrDefault(merchantId, 0.0);
        current += amount;
        merchantStore.put(merchantId, current);
    }
}
