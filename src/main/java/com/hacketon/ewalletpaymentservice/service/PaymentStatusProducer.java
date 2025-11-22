package com.hacketon.ewalletpaymentservice.service;

import com.hacketon.ewalletpaymentservice.topic.PaymentStatusEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentStatusProducer {

    private final KafkaTemplate<String, PaymentStatusEvent> kafkaTemplate;

    @Value("${kafka.topic.payment-status}")
    private String topic;

    public PaymentStatusProducer(KafkaTemplate<String, PaymentStatusEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(PaymentStatusEvent event) {
        kafkaTemplate.send(topic,event.getPaymentId(), event);
        System.out.println("📌 Payment status event sent to Kafka → " + event);
    }
}

