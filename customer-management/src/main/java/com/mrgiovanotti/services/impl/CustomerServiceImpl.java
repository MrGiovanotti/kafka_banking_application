package com.mrgiovanotti.services.impl;

import static com.mrgiovanotti.utils.ExceptionUtils.executeWithHandlingException;

import com.mrgiovanotti.entities.Customer;
import com.mrgiovanotti.exceptions.GeneralCustomException;
import com.mrgiovanotti.repositories.CustomerRepository;
import com.mrgiovanotti.services.CustomerService;
import com.mrgiovanotti.utils.enums.ErrorCode;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService {

  private final CustomerRepository customerRepository;

  @Override
  public Customer createCustomer(Customer customer) {
    return executeWithHandlingException(() -> customerRepository.save(customer));
  }

  @Override
  public List<Customer> getAllCustomers() {
    return executeWithHandlingException(customerRepository::findAll);
  }

  @Override
  public Customer getCustomerById(Long id) {
    return executeWithHandlingException(() -> customerRepository.findById(id)
        .orElseThrow(() -> new GeneralCustomException(ErrorCode.C004)));
  }

  @Override
  public Customer updateCustomer(Long id, Customer customer) {
    return executeWithHandlingException(() -> customerRepository.findById(id)
        .map(retrievedCustomer -> {
          retrievedCustomer.setName(customer.getName());
          retrievedCustomer.setGender(customer.getGender());
          retrievedCustomer.setAge(customer.getAge());
          retrievedCustomer.setIdentification(customer.getIdentification());
          retrievedCustomer.setAddress(customer.getAddress());
          retrievedCustomer.setPhone(customer.getPhone());
          retrievedCustomer.setCustomerCode(customer.getCustomerCode());
          retrievedCustomer.setCustomerSecret(customer.getCustomerSecret());
          retrievedCustomer.setStatus(customer.getStatus());
          return customerRepository.save(retrievedCustomer);
        }).orElseThrow(() -> new GeneralCustomException(ErrorCode.C004)));
  }

  @Override
  public void deleteCustomer(Long id) {
    executeWithHandlingException(() -> {
      customerRepository.findById(id).ifPresent(customerRepository::delete);
      return null;
    });
  }

  @Override
  public boolean existsCustomerById(Long id) {
    return executeWithHandlingException(() -> customerRepository.existsById(id));
  }
}
