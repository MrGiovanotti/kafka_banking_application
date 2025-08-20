package com.mrgiovanotti.models;

import com.mrgiovanotti.utils.enums.ErrorCode;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomError implements Serializable {

  private ErrorCode code;
  private String message;

}
