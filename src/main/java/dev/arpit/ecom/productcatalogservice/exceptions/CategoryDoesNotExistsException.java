package dev.arpit.ecom.productcatalogservice.exceptions;

import java.util.UUID;

public class CategoryDoesNotExistsException extends BaseException {
  public CategoryDoesNotExistsException (UUID id) {
    super(ErrorCode.CATEGORY_DOES_NOT_EXISTS,
        "Category does not exists with id " + id,
        "Category with this id does not exists in the DB, please create the product first with this id"
    );
  }
}
