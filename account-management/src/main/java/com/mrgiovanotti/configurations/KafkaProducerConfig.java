package com.mrgiovanotti.configurations;

import java.util.HashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.mrgiovanotti.commons.Event;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

@Configuration
@RequiredArgsConstructor
public class KafkaProducerConfig {

  private final ApplicationProperties applicationProperties;

  @Bean
  public <T> ProducerFactory<String, Event<T>> producerFactory() {
    Map<String, Object> producerConfigurations = new HashMap<>();
    producerConfigurations.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG,
        applicationProperties.getKafkaBootstrapServer());
    producerConfigurations.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
    producerConfigurations.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
    return new DefaultKafkaProducerFactory<>(producerConfigurations);
  }

  @Bean
  public <T> KafkaTemplate<String, Event<T>> kafkaTemplate() {
    return new KafkaTemplate<>(producerFactory());
  }

}
