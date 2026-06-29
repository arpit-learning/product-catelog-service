package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.dtos.CategoryResponseDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductCategoryRequestDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductCategoryResponseDTO;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.State;
import lombok.NonNull;

import java.util.List;
import java.util.stream.Stream;

public class CategoryMappers {
  public static @NonNull ProductCategoryResponseDTO getProductCategoryResponseDTO(@NonNull Category category) {
    ProductCategoryResponseDTO productCategoryResponseDTO = new ProductCategoryResponseDTO();
    productCategoryResponseDTO.setId(category.getId());
    productCategoryResponseDTO.setName(category.getName());
    productCategoryResponseDTO.setDescription(category.getDescription());
    productCategoryResponseDTO.setState(category.getState().toString());
    return productCategoryResponseDTO;
  }

  public static @NonNull Category getCategory(@NonNull ProductCategoryRequestDTO categoryRequestDTO) {
    Category category = new Category();
    category.setName(categoryRequestDTO.getName());
    category.setDescription(categoryRequestDTO.getDescription());
    String stateStr = categoryRequestDTO.getState();
    List<String> availableStates = Stream.of(State.values())
        .map(State::toString)
        .toList();

    if(!availableStates.contains(stateStr)) {
      stateStr = State.ACTIVE.toString();
    }

    category.setState(State.valueOf(stateStr));
    return category;
  }

  public static @NonNull CategoryResponseDTO getCategoryResponseDTO(@NonNull Category category) {
    CategoryResponseDTO categoryResponseDTO = new CategoryResponseDTO();
    categoryResponseDTO.setId(category.getId());
    categoryResponseDTO.setName(category.getName());
    categoryResponseDTO.setDescription(category.getDescription());
    categoryResponseDTO.setState(category.getState().toString());
    categoryResponseDTO.setProducts(ProductMappers.getCategoryProductResponseDTOs(category.getProducts()));
    return categoryResponseDTO;
  }
}
