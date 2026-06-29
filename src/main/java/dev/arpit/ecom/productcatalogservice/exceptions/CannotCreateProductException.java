package dev.arpit.ecom.productcatalogservice.exceptions;

import dev.arpit.ecom.productcatalogservice.dtos.DisplayMessage;
import dev.arpit.ecom.productcatalogservice.dtos.Message;

import java.util.UUID;

public class CannotCreateProductException extends BaseException {
  public CannotCreateProductException (UUID id) {
    super(
        ErrorCode.CAN_NOT_CREATE_PRODUCT,
        Message.CAN_NOT_CREATE_PRODUCT.addCustomParam(id),
        DisplayMessage.CAN_NOT_CREATE_PRODUCT
    );
  }
}
