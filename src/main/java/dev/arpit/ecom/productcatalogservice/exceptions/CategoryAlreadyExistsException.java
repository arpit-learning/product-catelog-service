package dev.arpit.ecom.productcatalogservice.exceptions;

import dev.arpit.ecom.productcatalogservice.dtos.DisplayMessage;
import dev.arpit.ecom.productcatalogservice.dtos.Message;

import java.util.UUID;

public class CategoryAlreadyExistsException extends BaseException {
  public CategoryAlreadyExistsException (UUID id) {
    super(
        ErrorCode.CATEGORY_ALREADY_EXISTS,
        Message.CATEGORY_ALREADY_EXISTS.addCustomParam(id),
        DisplayMessage.CATEGORY_ALREADY_EXISTS
    );
  }
}
