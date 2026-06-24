package com.interviewlab.backend.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    // Ninguem chama este metodo manualmente. O Spring encontra @Configuration no startup,
    // executa os metodos @Bean e registra o NewTopic no contexto.
    // Com spring-kafka, o KafkaAdmin usa esse bean para garantir que o topico exista no broker.
    @Bean
    NewTopic ordersTopic(@Value("${interview-lab.kafka.order-topic}") String topicName) {
        return TopicBuilder.name(topicName).partitions(1).replicas(1).build();
    }
}
