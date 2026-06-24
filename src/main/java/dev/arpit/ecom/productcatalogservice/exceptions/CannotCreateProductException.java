package dev.arpit.ecom.productcatalogservice.exceptions;

import java.util.UUID;

public class CannotCreateProductException extends BaseException {
  public CannotCreateProductException (UUID id) {
    super(ErrorCode.CAN_NOT_CREATE_PRODUCT,
        "Cannot create product with id " + id,
        "Cannot create the product with this id in the DB, please try again later"
    );
  }
}
