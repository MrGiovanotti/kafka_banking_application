package com.mrgiovanotti.services.impl;

import com.mrgiovanotti.entities.BankingAccount;
import com.mrgiovanotti.entities.BankingMovement;
import com.mrgiovanotti.exceptions.GeneralCustomException;
import com.mrgiovanotti.repositories.BankingAccountRepository;
import com.mrgiovanotti.repositories.BankingMovementRepository;
import com.mrgiovanotti.services.BankingAccountService;
import com.mrgiovanotti.services.BankingMovementService;
import com.mrgiovanotti.utils.enums.ErrorCode;
import com.mrgiovanotti.utils.enums.MovementType;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class BankingMovementServiceImpl implements BankingMovementService {

  private final BankingAccountRepository bankingAccountRepository;
  private final BankingMovementRepository bankingMovementRepository;

  @Override
  public BankingMovement createMovement(BankingMovement bankingMovement) {
    BankingAccount bankingAccount = bankingAccountRepository.findById(
            bankingMovement.getBankingAccount().getId())
        .orElseThrow(() -> new GeneralCustomException(ErrorCode.C004));

    if (bankingMovement.getMovementType() == MovementType.WITHDRAW) {
      verifyEnoughBalanceForWithdraw(bankingAccount, bankingMovement.getAmount());
    }

    BigDecimal newBalance = bankingAccount.getTotalBalance().add(
        bankingMovement.getMovementType() == MovementType.DEPOSIT ? bankingMovement.getAmount()
            : bankingMovement.getAmount().negate());

    bankingAccount.setTotalBalance(newBalance);

    bankingMovement.setResultingBalance(newBalance);
    bankingMovement.setMovementDate(LocalDateTime.now());
    bankingMovement.setBankingAccount(bankingAccount);
    bankingAccountRepository.save(bankingAccount);

    return bankingMovementRepository.save(bankingMovement);

  }

  private void verifyEnoughBalanceForWithdraw(BankingAccount bankingAccount,
      BigDecimal amountToWithdraw) {
    if (bankingAccount.getTotalBalance().compareTo(amountToWithdraw) < 0) {
      throw new GeneralCustomException(ErrorCode.B001);
    }
  }
}
