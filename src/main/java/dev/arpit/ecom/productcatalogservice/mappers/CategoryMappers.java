package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.dtos.ProductCategoryResponseDTO;
import dev.arpit.ecom.productcatalogservice.models.Category;

public class CategoryMappers {
  public static ProductCategoryResponseDTO getProductCategoryResponseDTO(Category category) {
    return new ProductCategoryResponseDTO(
        category.getId(),
        category.getName(),
        category.getDescription()
    );
  }
}
