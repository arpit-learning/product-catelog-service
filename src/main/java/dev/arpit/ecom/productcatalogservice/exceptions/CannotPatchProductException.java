package dev.arpit.ecom.productcatalogservice.exceptions;

import java.util.UUID;

public class CannotPatchProductException extends BaseException {
  public CannotPatchProductException (UUID id) {
    super(ErrorCode.CAN_NOT_PATCH_PRODUCT,
        "Cannot patch product with id " + id,
        "Cannot patch the product with this id in the DB, please try again later"
    );
  }
}
