package com.hacketon.ewalletpaymentservice.configuration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.kafka.config.TopicBuilder;

public class kafkaConfiguration {

    public NewTopic topic() {
        return TopicBuilder.name("payment-status").build();
    }
}
