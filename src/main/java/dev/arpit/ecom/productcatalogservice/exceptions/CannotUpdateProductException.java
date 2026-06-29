package dev.arpit.ecom.productcatalogservice.exceptions;

import dev.arpit.ecom.productcatalogservice.dtos.DisplayMessage;
import dev.arpit.ecom.productcatalogservice.dtos.Message;

import java.util.UUID;

public class CannotUpdateProductException extends BaseException {
  public CannotUpdateProductException (UUID id) {
    super(
        ErrorCode.CAN_NOT_UPDATE_PRODUCT,
        Message.CAN_NOT_UPDATE_PRODUCT.addCustomParam(id),
        DisplayMessage.CAN_NOT_UPDATE_PRODUCT
    );
  }
}
