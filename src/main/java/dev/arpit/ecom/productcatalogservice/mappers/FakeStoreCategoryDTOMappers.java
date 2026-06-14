package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.models.Category;

public class FakeStoreCategoryDTOMappers {
  public static Category getCategory(String categoryName) {
    return new Category(categoryName, null);
  }

  public static String getFakeStoreCategoryDTO(Category category) {
    if (category != null) {
      return category.getName();
    }
    return null;
  }
}
