package ru.netology.creditapplicationservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Value("${credit.kafka.topic}")
    String TopicName;

    @Bean
    public NewTopic creditApplicationCreditTopic(){
        return TopicBuilder.name(TopicName).partitions(1).replicas(1).build();

    }
}
