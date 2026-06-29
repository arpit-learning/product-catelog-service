package dev.arpit.ecom.productcatalogservice.dtos;

public enum Message {
  FETCHED_ALL_CATEGORIES("Fetched all categories with size being "),
  NO_CATEGORIES_FOUND("No categories found"),
  NULL_CATEGORY_ID("Category id cannot be null"),
  CATEGORY_FETCHED("Category fetched successfully with id "),
  CATEGORY_ALREADY_EXISTS("Category already exists with id "),
  CATEGORY_DOESNT_EXIST("Category does not exists with id "),
  FETCHED_ALL_PRODUCTS("Fetched all products with size being "),
  NO_PRODUCTS_FOUND("No products found"),
  NULL_PRODUCT_ID("Product id cannot be null"),
  PRODUCT_FETCHED("Product fetched successfully with id "),
  PRODUCT_ALREADY_EXISTS("Product already exists with id "),
  PRODUCT_DOESNT_EXIST("Product does not exists with id "),
  PRODUCT_CREATED("Product created with id "),
  CAN_NOT_CREATE_PRODUCT("Cannot create product with id "),
  NULL_PRODUCT_REQUEST_BODY("Product request body cannot be null"),
  PRODUCT_PATCHED("Product patched with id "),
  CAN_NOT_PATCH_PRODUCT("Cannot patch product with id "),
  PRODUCT_UPDATED("Product updated with id "),
  CAN_NOT_UPDATE_PRODUCT("Cannot update product with id "),
  PRODUCT_DELETED("Product deleted with id "),
  CAN_NOT_DELETE_PRODUCT("Cannot delete product with id ");
  private final String value;
  private Object customParam;

  Message (String value) {
    this.value = value;
  }

  public Message addCustomParam (Object customParam) {
    this.customParam = customParam;
    return this;
  }

  public String getMessage () {
    return this.value + this.customParam;
  }
}
