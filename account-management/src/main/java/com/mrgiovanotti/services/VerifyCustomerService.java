package com.mrgiovanotti.services;

import com.mrgiovanotti.models.Customer;
import java.util.concurrent.CompletableFuture;

public interface VerifyCustomerService {

  String verifyWhetherCustomerExists(Customer customer);

  public CompletableFuture<Boolean> waitForResponse(String correlationId);

}
