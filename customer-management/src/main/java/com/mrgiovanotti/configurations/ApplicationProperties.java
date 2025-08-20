package com.mrgiovanotti.configurations;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Getter
@Component
public class ApplicationProperties {

  @Value("${kafka.bootstrap-server}")
  private String kafkaBootstrapServer;

  @Value("${kafka.topic.request-verify-customer}")
  private String requestVerifyCustomerTopic;

  @Value("${kafka.topic.response-verify-customer}")
  private String responseVerifyCustomerTopic;

}
