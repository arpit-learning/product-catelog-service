package dev.arpit.ecom.productcatalogservice.dtos;

public enum DisplayMessage {
  FETCHED_ALL_CATEGORIES("Fetched all categories successfully."),
  NO_CATEGORIES_FOUND("No categories found successfully."),
  NULL_CATEGORY_ID("Category id cannot be null. Please enter a valid category id."),
  CATEGORY_FETCHED("Category fetched successfully."),
  CATEGORY_ALREADY_EXISTS("Category with this id already exists in the DB, please try with another id."),
  CATEGORY_DOESNT_EXIST("Category with this id does not exists in the DB, please create the category first with this id."),
  FETCHED_ALL_PRODUCTS("Fetched all products successfully."),
  NO_PRODUCTS_FOUND("No products found successfully."),
  NULL_PRODUCT_ID("Product id cannot be null. Please enter a valid product id."),
  PRODUCT_FETCHED("Product fetched successfully."),
  PRODUCT_ALREADY_EXISTS("Product with this id already exists in the DB, please try with another id."),
  PRODUCT_DOESNT_EXIST("Product with this id does not exists in the DB, please first create the product with this id."),
  PRODUCT_CREATED("Product created successfully."),
  CAN_NOT_CREATE_PRODUCT("Cannot create the product with this id in the DB, please try again later."),
  NULL_PRODUCT_REQUEST_BODY("Product request body cannot be null. Please try again with valid product request body."),
  PRODUCT_PATCHED("Product patched successfully."),
  CAN_NOT_PATCH_PRODUCT("Cannot patch the product with this id in the DB, please try again later."),
  PRODUCT_UPDATED("Product updated successfully."),
  CAN_NOT_UPDATE_PRODUCT("Cannot update the product with this id in the DB, please try again later."),
  PRODUCT_DELETED("Product deleted successfully."),
  CAN_NOT_DELETE_PRODUCT("Cannot delete the product with this id in the DB, please try again later.");

  private final String value;
  private Object customParam;

  DisplayMessage (String value) {
    this.value = value;
  }

  public DisplayMessage addCustomParam (Object customParam) {
    this.customParam = customParam;
    return this;
  }

  public String getMessage () {
    return this.value + this.customParam;
  }
}
