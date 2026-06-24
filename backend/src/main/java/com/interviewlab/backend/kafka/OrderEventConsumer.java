package com.interviewlab.backend.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {
    private static final Logger log = LoggerFactory.getLogger(OrderEventConsumer.class);

    // O Spring cria um listener em background para este metodo.
    // Quando chegar uma mensagem no topico orders.created, ele desserializa o JSON
    // para OrderCreatedEvent e chama consume(event).
    @KafkaListener(topics = "${interview-lab.kafka.order-topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(OrderCreatedEvent event) {
        log.info("Kafka consumer recebeu pedido criado: {}", event);
    }
}
