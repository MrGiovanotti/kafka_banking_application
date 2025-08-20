package com.mrgiovanotti.entities;

import com.mrgiovanotti.models.Person;
import com.mrgiovanotti.utils.enums.Status;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "customers")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Customer extends Person {

  @Column(name = "customer_code")
  private String customerCode;

  @Column(name = "customer_secret")
  private String customerSecret;


  private Status status;


}
