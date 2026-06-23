package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.models.Category;
import lombok.NonNull;

public class FakeStoreCategoryDTOMappers {
  public static @NonNull Category getCategory(@NonNull String categoryName) {
    Category category = new Category();
    category.setName(categoryName);
    return category;
  }

  public static @NonNull String getFakeStoreCategoryDTO(@NonNull Category category) {
    return category.getName();
  }
}
