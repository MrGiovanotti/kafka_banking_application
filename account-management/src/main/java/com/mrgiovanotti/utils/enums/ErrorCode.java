package com.mrgiovanotti.utils.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {

  C001("Violación de la integridad de los datos.", HttpStatus.CONFLICT),
  C002("Error al tratar de acceder a la base de datos.", HttpStatus.CONFLICT),
  C003("Error desconocido.", HttpStatus.INTERNAL_SERVER_ERROR),
  C004("Recurso no encontrado", HttpStatus.NOT_FOUND),
  B001("Saldo insuficiente", HttpStatus.BAD_REQUEST);

  private final String  message;
  private final HttpStatus httpStatus;



}
