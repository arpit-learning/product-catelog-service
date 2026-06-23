package dev.arpit.ecom.productcatalogservice.exceptions;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseException extends Exception {
  private String displayMessage;
  private ErrorCode errorCode;

  public BaseException (ErrorCode errorCode, String message, String displayMessage) {
    super(message);
    this.displayMessage = displayMessage;
    this.errorCode = errorCode;
  }
}
