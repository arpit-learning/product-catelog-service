package dev.arpit.ecom.productcatalogservice.exceptions;

import dev.arpit.ecom.productcatalogservice.dtos.DisplayMessage;
import dev.arpit.ecom.productcatalogservice.dtos.Message;

import java.util.UUID;

public class CategoryDoesNotExistsException extends BaseException {
  public CategoryDoesNotExistsException (UUID id) {
    super(
        ErrorCode.CATEGORY_DOES_NOT_EXISTS,
        Message.CATEGORY_DOESNT_EXIST.addCustomParam(id),
        DisplayMessage.CATEGORY_DOESNT_EXIST
    );
  }
}
