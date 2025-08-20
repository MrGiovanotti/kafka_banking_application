package com.mrgiovanotti.entities;

import com.mrgiovanotti.utils.enums.MovementType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "banking_movement")
public class BankingMovement implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  private String description;

  @Column(name = "movement_type", nullable = false)
  @NotNull(message = "Movement type cannot be null.")
  private MovementType movementType;

  @Column(nullable = false)
  @NotNull(message = "Amount cannot be null.")
  private BigDecimal amount;

  @Column(name = "movement_date", nullable = false)
  private LocalDateTime movementDate;

  @Column(name = "resulting_balance", nullable = false)
  private BigDecimal resultingBalance;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "banking_account_id", referencedColumnName = "id")
  @NotNull(message = "Banking account id cannot be null.")
  private BankingAccount bankingAccount;

}
