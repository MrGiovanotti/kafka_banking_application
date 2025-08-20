package com.mrgiovanotti.exceptions;

import com.mrgiovanotti.utils.enums.ErrorCode;
import lombok.Getter;

@Getter
public class GeneralCustomException extends RuntimeException{

  private final ErrorCode code;

  public GeneralCustomException(ErrorCode code) {
    super(code.getMessage());
    this.code = code;
  }

}
