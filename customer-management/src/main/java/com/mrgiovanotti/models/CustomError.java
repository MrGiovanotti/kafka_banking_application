package com.mrgiovanotti.models;

import com.mrgiovanotti.utils.enums.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomError implements Serializable {

  private ErrorCode code;
  private String message;

}
