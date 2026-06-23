package dev.arpit.ecom.productcatalogservice.exceptions;

public class CannotDeleteProductException extends BaseException {
  public CannotDeleteProductException (Long id) {
    super(ErrorCode.CAN_NOT_DELETE_PRODUCT,
        "Cannot delete product with id " + id,
        "Cannot delete the product with this id in the DB, please try again later"
    );
  }
}
