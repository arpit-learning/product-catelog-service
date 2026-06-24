package dev.arpit.ecom.productcatalogservice.exceptions;

import java.util.UUID;

public class ProductAlreadyExistsException extends BaseException {
  public ProductAlreadyExistsException (UUID id) {
    super(ErrorCode.PRODUCT_ALREADY_EXISTS,
        "Product already exists with id " + id,
        "Product with this id already exists in the DB, please try with another id"
    );
  }
}
