package com.mrgiovanotti.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CustomerVerificationResponse implements Serializable {

  @JsonProperty("customer_id")
  private Long customerId;

  private boolean existsCustomer;

}
