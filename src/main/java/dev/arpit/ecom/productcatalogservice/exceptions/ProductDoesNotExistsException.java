package dev.arpit.ecom.productcatalogservice.exceptions;

public class ProductDoesNotExistsException extends BaseException {
  public ProductDoesNotExistsException (Long id) {
    super(ErrorCode.PRODUCT_DOES_NOT_EXISTS,
        "Product does not exists with id " + id,
        "Product with this id does not exists in the DB, please create the product first with this id"
    );
  }
}
