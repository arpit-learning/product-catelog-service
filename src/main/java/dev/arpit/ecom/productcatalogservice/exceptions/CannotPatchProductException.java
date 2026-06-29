package dev.arpit.ecom.productcatalogservice.exceptions;

import dev.arpit.ecom.productcatalogservice.dtos.DisplayMessage;
import dev.arpit.ecom.productcatalogservice.dtos.Message;

import java.util.UUID;

public class CannotPatchProductException extends BaseException {
  public CannotPatchProductException (UUID id) {
    super(
        ErrorCode.CAN_NOT_PATCH_PRODUCT,
        Message.CAN_NOT_PATCH_PRODUCT.addCustomParam(id),
        DisplayMessage.CAN_NOT_PATCH_PRODUCT
    );
  }
}
