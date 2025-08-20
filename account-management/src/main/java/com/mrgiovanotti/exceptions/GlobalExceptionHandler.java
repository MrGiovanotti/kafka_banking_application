package com.mrgiovanotti.exceptions;

import com.mrgiovanotti.models.CustomError;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(GeneralCustomException.class)
  public ResponseEntity<CustomError> handleGeneralCustomException(
      GeneralCustomException exception) {
    return new ResponseEntity<>(new CustomError(exception.getErrorCode(), exception.getMessage()),
        exception.getErrorCode().getHttpStatus());
  }

}
