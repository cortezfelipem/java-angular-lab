package com.interviewlab.backend.kafka;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderEventProducer {
    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;
    private final String topicName;

    public OrderEventProducer(
            KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate,
            @Value("${interview-lab.kafka.order-topic}") String topicName
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
    }

    public void publish(OrderCreatedEvent event) {
        // Kafka e uma peca externa: aqui temos apenas o codigo cliente que publica no broker.
        // O broker esta no docker-compose como servico "kafka"; este producer fala com ele.
        // A key event.orderId() ajuda o Kafka a manter eventos do mesmo pedido na mesma particao.
        // Em producao voce trataria retry, DLQ e observabilidade. Aqui o foco e enxergar o fluxo.
        kafkaTemplate.send(topicName, event.orderId(), event);
    }
}
