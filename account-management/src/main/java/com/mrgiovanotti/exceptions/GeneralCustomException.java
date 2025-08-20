package com.mrgiovanotti.exceptions;

import com.mrgiovanotti.utils.enums.ErrorCode;
import lombok.Getter;

@Getter
public class GeneralCustomException extends RuntimeException{

  private ErrorCode errorCode;

  public GeneralCustomException(ErrorCode errorCode) {
    super(errorCode.getMessage());
    this.errorCode = errorCode;
  }

}
