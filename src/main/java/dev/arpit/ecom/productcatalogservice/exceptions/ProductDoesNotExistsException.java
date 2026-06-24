package dev.arpit.ecom.productcatalogservice.exceptions;

import java.util.UUID;

public class ProductDoesNotExistsException extends BaseException {
  public ProductDoesNotExistsException (UUID id) {
    super(ErrorCode.PRODUCT_DOES_NOT_EXISTS,
        "Product does not exists with id " + id,
        "Product with this id does not exists in the DB, please create the product first with this id"
    );
  }
}
