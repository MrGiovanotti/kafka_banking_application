package com.mrgiovanotti.utils;

import com.mrgiovanotti.exceptions.GeneralCustomException;
import com.mrgiovanotti.utils.enums.ErrorCode;
import java.util.function.Supplier;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ExceptionUtils {

  public static <T> T executeWithHandlingException(Supplier<T> action) {
    try {
      return action.get();
    } catch (DataIntegrityViolationException exception) {
      log.error("Violación a la integridad de los datos: {}", exception.getMessage(), exception);
      throw new GeneralCustomException(ErrorCode.C001);
    } catch (DataAccessException exception) {
      log.error("Error al acceder a los datos: {}", exception.getMessage(), exception);
      throw new GeneralCustomException(ErrorCode.C002);
    } catch (GeneralCustomException exception) {
      throw exception;
    } catch (Exception exception) {
      log.error("Error inesperado: {}", exception.getMessage(), exception);
      throw  new GeneralCustomException(ErrorCode.C003);
    }
  }

}
