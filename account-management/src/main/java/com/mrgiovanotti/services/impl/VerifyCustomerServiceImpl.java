package com.mrgiovanotti.services.impl;

import com.mrgiovanotti.configurations.ApplicationProperties;
import com.mrgiovanotti.events.VerifyCustomerEventRequest;
import com.mrgiovanotti.models.Customer;
import com.mrgiovanotti.models.CustomerVerificationResponse;
import com.mrgiovanotti.services.VerifyCustomerService;
import com.mrgiovanotti.utils.enums.EventType;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import lombok.RequiredArgsConstructor;
import org.mrgiovanotti.commons.Event;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VerifyCustomerServiceImpl implements VerifyCustomerService {

  private final KafkaTemplate<String, Event<?>> kafkaTemplate;
  private final ApplicationProperties applicationProperties;

  private final Map<String, CompletableFuture<Boolean>> pendingRequest = new ConcurrentHashMap<>();

  @Override
  public String verifyWhetherCustomerExists(Customer customer) {
    String correlationId = UUID.randomUUID().toString();
    VerifyCustomerEventRequest verifyCustomerEventRequest = new VerifyCustomerEventRequest();
    verifyCustomerEventRequest.setId(correlationId);
    verifyCustomerEventRequest.setEventType(EventType.VERIFICATION.toString());
    verifyCustomerEventRequest.setTimeStamp(LocalDateTime.now());
    verifyCustomerEventRequest.setData(customer);
    kafkaTemplate.send(applicationProperties.getRequestVerifyCustomerTopic(),
        verifyCustomerEventRequest);
    return correlationId;
  }

  @Override
  public CompletableFuture<Boolean> waitForResponse(String correlationId) {
    CompletableFuture<Boolean> future = new CompletableFuture<>();
    pendingRequest.put(correlationId, future);
    return future;
  }

  @KafkaListener(topics = "${kafka.topic.response-verify-customer}",
      containerFactory = "kafkaListenerContainerFactory",
  groupId = "group2")
  public void completeResponse(Event<CustomerVerificationResponse> event) {

    CompletableFuture<Boolean> future = pendingRequest.remove(event.getId());

    if (future != null) {
      future.complete(event.getData().isExistsCustomer());
    }

  }

}
