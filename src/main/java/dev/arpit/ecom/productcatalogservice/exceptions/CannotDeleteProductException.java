package dev.arpit.ecom.productcatalogservice.exceptions;

import java.util.UUID;

public class CannotDeleteProductException extends BaseException {
  public CannotDeleteProductException (UUID id) {
    super(ErrorCode.CAN_NOT_DELETE_PRODUCT,
        "Cannot delete product with id " + id,
        "Cannot delete the product with this id in the DB, please try again later"
    );
  }
}
