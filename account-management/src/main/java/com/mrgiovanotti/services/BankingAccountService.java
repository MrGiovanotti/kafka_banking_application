package com.mrgiovanotti.services;

import com.mrgiovanotti.entities.BankingAccount;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

public interface BankingAccountService {

  BankingAccount create(BankingAccount entity)
      throws ExecutionException, InterruptedException, TimeoutException;

  BankingAccount findById(Long id);

  List<BankingAccount> findAll();

  BankingAccount update(Long id, BankingAccount entity)
      throws ExecutionException, InterruptedException, TimeoutException;

  void delete(Long id);

}
