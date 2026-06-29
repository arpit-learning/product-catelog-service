package dev.arpit.ecom.productcatalogservice.exceptions;

import dev.arpit.ecom.productcatalogservice.dtos.DisplayMessage;
import dev.arpit.ecom.productcatalogservice.dtos.Message;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BaseException extends Exception {
  private Message messageObj;
  private DisplayMessage displayMessageObj;
  @Getter
  private ErrorCode errorCode;

  public BaseException (ErrorCode errorCode, Message message, DisplayMessage displayMessage) {
    this.messageObj = message;
    this.displayMessageObj = displayMessage;
    this.errorCode = errorCode;
  }

  public String getMessage() {
    return this.messageObj.getMessage();
  }

  public String getDisplayMessage() {
    return this.displayMessageObj.getMessage();
  }
}
