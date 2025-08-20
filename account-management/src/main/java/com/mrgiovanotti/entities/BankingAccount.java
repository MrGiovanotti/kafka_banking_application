package com.mrgiovanotti.entities;

import com.mrgiovanotti.utils.enums.AccountType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Entity
@Getter
@Setter
@Table(name = "banking_account")
public class BankingAccount implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "account_number", unique = true, nullable = false)
  @Length(max = 10, min = 6)
  private String accountNumber;

  @Column(name = "initial_balance", nullable = false)
  @Min(0)
  private BigDecimal initialBalance;

  @Column(name = "total_balance")
  private BigDecimal totalBalance;

  @Column(name = "start_date")
  private LocalDateTime startDate;

  @Column(name = "account_type")
  private AccountType accountType;

  @Column(name = "customer_id")
  private Long customerId;


}
