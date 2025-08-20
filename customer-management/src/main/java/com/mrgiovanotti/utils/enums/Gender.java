package com.mrgiovanotti.utils.enums;

import lombok.Getter;

@Getter
public enum Gender {

  MALE("Masculino"),
  FEMALE("Femenino");

  private final String name;

  Gender(String name) {
    this.name = name;
  }

}
