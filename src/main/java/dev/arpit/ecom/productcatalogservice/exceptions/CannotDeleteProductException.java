package dev.arpit.ecom.productcatalogservice.exceptions;

import dev.arpit.ecom.productcatalogservice.dtos.DisplayMessage;
import dev.arpit.ecom.productcatalogservice.dtos.Message;

import java.util.UUID;

public class CannotDeleteProductException extends BaseException {
  public CannotDeleteProductException (UUID id) {
    super(
        ErrorCode.CAN_NOT_DELETE_PRODUCT,
        Message.CAN_NOT_DELETE_PRODUCT.addCustomParam(id),
        DisplayMessage.CAN_NOT_DELETE_PRODUCT
    );
  }
}
