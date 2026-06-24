package dev.arpit.ecom.productcatalogservice.exceptions;

import java.util.UUID;

public class CannotUpdateProductException extends BaseException {
  public CannotUpdateProductException (UUID id) {
    super(ErrorCode.CAN_NOT_UPDATE_PRODUCT,
        "Cannot update product with id " + id,
        "Cannot update the product with this id in the DB, please try again later"
    );
  }
}
