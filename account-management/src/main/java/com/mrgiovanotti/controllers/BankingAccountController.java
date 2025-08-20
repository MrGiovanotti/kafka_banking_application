package com.mrgiovanotti.controllers;

import com.mrgiovanotti.entities.BankingAccount;
import com.mrgiovanotti.services.BankingAccountService;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/banking-accounts")
@RequiredArgsConstructor
public class BankingAccountController {

  private final BankingAccountService bankingAccountService;

  @PostMapping
  public ResponseEntity<BankingAccount> create(@RequestBody BankingAccount bankingAccount)
      throws ExecutionException, InterruptedException, TimeoutException {
    return ResponseEntity.ok(bankingAccountService.create(bankingAccount));
  }

  @GetMapping
  public ResponseEntity<List<BankingAccount>> list() {
    return ResponseEntity.ok(bankingAccountService.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<BankingAccount> view(@PathVariable Long id) {
    return ResponseEntity.ok(bankingAccountService.findById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<BankingAccount> update(@PathVariable Long id,
      @RequestBody BankingAccount bankingAccount)
      throws ExecutionException, InterruptedException, TimeoutException {
    return ResponseEntity.ok(bankingAccountService.update(id, bankingAccount));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    bankingAccountService.delete(id);
    return ResponseEntity.noContent().build();
  }

}
