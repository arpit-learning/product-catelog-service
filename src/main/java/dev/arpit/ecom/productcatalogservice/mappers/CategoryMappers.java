package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.dtos.ProductCategoryRequestDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductCategoryResponseDTO;
import dev.arpit.ecom.productcatalogservice.models.Category;
import lombok.NonNull;

public class CategoryMappers {
  public static @NonNull ProductCategoryResponseDTO getProductCategoryResponseDTO(@NonNull Category category) {
    ProductCategoryResponseDTO productCategoryResponseDTO = new ProductCategoryResponseDTO();
    productCategoryResponseDTO.setId(category.getId());
    productCategoryResponseDTO.setName(category.getName());
    productCategoryResponseDTO.setDescription(category.getDescription());
    return productCategoryResponseDTO;
  }

  public static @NonNull Category getCategory(@NonNull ProductCategoryRequestDTO categoryRequestDTO) {
    Category category = new Category();
    category.setId(categoryRequestDTO.getId());
    category.setName(categoryRequestDTO.getName());
    category.setDescription(categoryRequestDTO.getDescription());
    return category;
  }
}
