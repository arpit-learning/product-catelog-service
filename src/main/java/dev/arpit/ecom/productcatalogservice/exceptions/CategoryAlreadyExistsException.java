package dev.arpit.ecom.productcatalogservice.exceptions;

import java.util.UUID;

public class CategoryAlreadyExistsException extends BaseException {
  public CategoryAlreadyExistsException (UUID id) {
    super(ErrorCode.CATEGORY_ALREADY_EXISTS,
        "Category already exists with id " + id,
        "Category with this id already exists in the DB, please try with another id"
    );
  }
}
