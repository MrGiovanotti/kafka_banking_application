package com.mrgiovanotti.services;

import com.mrgiovanotti.models.Customer;
import org.mrgiovanotti.commons.Event;

public interface VerifyCustomerService {

  void verifyIfCustomerExists(Event<Customer> event);

}
