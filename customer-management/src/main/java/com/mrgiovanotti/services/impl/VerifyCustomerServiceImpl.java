package com.mrgiovanotti.services.impl;

import com.mrgiovanotti.configurations.ApplicationProperties;
import com.mrgiovanotti.events.VerifyCustomerEventResponse;
import com.mrgiovanotti.models.Customer;
import com.mrgiovanotti.models.CustomerVerificationResponse;
import com.mrgiovanotti.services.CustomerService;
import com.mrgiovanotti.services.VerifyCustomerService;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.mrgiovanotti.commons.Event;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VerifyCustomerServiceImpl implements VerifyCustomerService {

  private final ApplicationProperties applicationProperties;
  private final KafkaTemplate<String, Event<?>> kafkaTemplate;
  private final CustomerService customerService;

  @Override
  @KafkaListener(topics = "${kafka.topic.request-verify-customer}",
  containerFactory = "kafkaListenerContainerFactory",
  groupId = "customer-service")
  public void verifyIfCustomerExists(Event<Customer> event) {
    Long customerId = event.getData().getId();
    boolean customerExists = customerService.existsCustomerById(customerId);
    VerifyCustomerEventResponse response = new VerifyCustomerEventResponse();
    response.setId(event.getId());
    response.setEventType(event.getEventType());
    response.setTimeStamp(LocalDateTime.now());
    response.setData(new CustomerVerificationResponse(customerId, customerExists));
    kafkaTemplate.send(applicationProperties.getResponseVerifyCustomerTopic(), response);
  }
}
