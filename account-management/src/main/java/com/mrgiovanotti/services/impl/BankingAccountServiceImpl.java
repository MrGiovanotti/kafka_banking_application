package com.mrgiovanotti.services.impl;

import com.mrgiovanotti.entities.BankingAccount;
import com.mrgiovanotti.exceptions.GeneralCustomException;
import com.mrgiovanotti.models.Customer;
import com.mrgiovanotti.repositories.BankingAccountRepository;
import com.mrgiovanotti.services.BankingAccountService;
import com.mrgiovanotti.services.VerifyCustomerService;
import com.mrgiovanotti.utils.enums.ErrorCode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class BankingAccountServiceImpl implements BankingAccountService {

  private final VerifyCustomerService verifyCustomerService;
  private final BankingAccountRepository bankingAccountRepository;

  @Override
  public BankingAccount create(BankingAccount entity)
      throws ExecutionException, InterruptedException, TimeoutException {

    boolean exists = verifyIfCustomerExists(entity.getCustomerId());

    if (!exists) {
      throw new GeneralCustomException(ErrorCode.C004);
    }
    entity.setStartDate(LocalDateTime.now());
    entity.setTotalBalance(entity.getInitialBalance());

    BankingAccount savedAccount;
    try {
      savedAccount = bankingAccountRepository.save(entity);
    } catch (DataIntegrityViolationException e) {
      throw new GeneralCustomException(ErrorCode.C001);
    }

    return savedAccount;

  }

  @Override
  public BankingAccount findById(Long id) {
    return bankingAccountRepository.findById(id)
        .orElseThrow(() -> new GeneralCustomException(ErrorCode.C004));
  }

  @Override
  public List<BankingAccount> findAll() {
    return bankingAccountRepository.findAll();
  }

  @Override
  public BankingAccount update(Long id, BankingAccount entity)
      throws ExecutionException, InterruptedException, TimeoutException {

    BankingAccount bankingAccount = bankingAccountRepository.findById(id)
        .orElseThrow(() -> new GeneralCustomException(ErrorCode.C004));

    boolean exists = verifyIfCustomerExists(entity.getCustomerId());

    if (!exists) {
      throw new GeneralCustomException(ErrorCode.C004);
    }
    bankingAccount.setAccountNumber(entity.getAccountNumber());
    bankingAccount.setInitialBalance(entity.getInitialBalance());
    bankingAccount.setTotalBalance(entity.getTotalBalance());
    bankingAccount.setAccountType(entity.getAccountType());
    bankingAccount.setCustomerId(entity.getCustomerId());

    BankingAccount savedAccount;
    try {
      savedAccount = bankingAccountRepository.save(bankingAccount);
    } catch (DataIntegrityViolationException e) {
      throw new GeneralCustomException(ErrorCode.C001);
    }

    return savedAccount;
  }

  @Override
  public void delete(Long id) {
    BankingAccount bankingAccount = bankingAccountRepository.findById(id)
        .orElseThrow(() -> new GeneralCustomException(ErrorCode.C004));
    bankingAccountRepository.delete(bankingAccount);
  }

  private boolean verifyIfCustomerExists(Long customerId)
      throws ExecutionException, InterruptedException, TimeoutException {
    Customer customer = new Customer(customerId);
    CompletableFuture<Boolean> future = verifyCustomerService.waitForResponse(
        verifyCustomerService.verifyWhetherCustomerExists(customer));

    return future.get(3, TimeUnit.SECONDS);
  }

}
