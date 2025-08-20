package com.mrgiovanotti.utils.enums;

import lombok.Getter;

@Getter
public enum Status {

  ACTIVE("Activo"),
  INACTIVE("Inactivo");

  private final String name;

  Status(String name) {
    this.name = name;
  }
}
