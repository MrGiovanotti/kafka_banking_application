package com.mrgiovanotti.configurations;

import java.util.HashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.mrgiovanotti.commons.Event;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;

@EnableKafka
@Configuration
@RequiredArgsConstructor
public class KafkaConsumerConfig {

  private final ApplicationProperties applicationProperties;

  private static final String EVENTS_PACKAGE = "com.mrgiovanotti.events";

  @Bean
  public <T> ConsumerFactory<String, Event<T>> consumerFactory() {
    Map<String, Object> consumerConfigurations = new HashMap<>();
    consumerConfigurations.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
        applicationProperties.getKafkaBootstrapServer());
    consumerConfigurations.put(JsonDeserializer.TRUSTED_PACKAGES, EVENTS_PACKAGE);
    final JsonDeserializer<Event<T>> jsonDeserializer = new JsonDeserializer<>();
    return new DefaultKafkaConsumerFactory<>(consumerConfigurations, new StringDeserializer(),
        jsonDeserializer);
  }

  @Bean
  public <T> ConcurrentKafkaListenerContainerFactory<String, Event<T>>
  kafkaListenerContainerFactory() {

    ConcurrentKafkaListenerContainerFactory<String, Event<T>> listenerContainerFactory =
        new ConcurrentKafkaListenerContainerFactory<>();
    listenerContainerFactory.setConsumerFactory(consumerFactory());
    return listenerContainerFactory;

  }

}
