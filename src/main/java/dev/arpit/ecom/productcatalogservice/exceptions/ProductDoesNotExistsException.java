package dev.arpit.ecom.productcatalogservice.exceptions;

import dev.arpit.ecom.productcatalogservice.dtos.DisplayMessage;
import dev.arpit.ecom.productcatalogservice.dtos.Message;

import java.util.UUID;

public class ProductDoesNotExistsException extends BaseException {
  public ProductDoesNotExistsException (UUID id) {
    super(
        ErrorCode.PRODUCT_DOES_NOT_EXISTS,
        Message.PRODUCT_DOESNT_EXIST.addCustomParam(id),
        DisplayMessage.PRODUCT_DOESNT_EXIST
    );
  }
}
