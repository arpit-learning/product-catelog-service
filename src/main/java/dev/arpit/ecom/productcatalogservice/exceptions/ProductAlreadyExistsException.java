package dev.arpit.ecom.productcatalogservice.exceptions;

import dev.arpit.ecom.productcatalogservice.dtos.DisplayMessage;
import dev.arpit.ecom.productcatalogservice.dtos.Message;

import java.util.UUID;

public class ProductAlreadyExistsException extends BaseException {
  public ProductAlreadyExistsException (UUID id) {
    super(
        ErrorCode.PRODUCT_ALREADY_EXISTS,
        Message.PRODUCT_ALREADY_EXISTS.addCustomParam(id),
        DisplayMessage.PRODUCT_ALREADY_EXISTS
    );
  }
}
