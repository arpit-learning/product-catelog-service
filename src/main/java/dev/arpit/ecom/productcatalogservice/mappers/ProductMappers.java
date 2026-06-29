package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.dtos.CategoryProductResponseDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductCategoryResponseDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductRequestDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductResponseDTO;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import dev.arpit.ecom.productcatalogservice.models.State;
import lombok.NonNull;

import java.util.List;
import java.util.stream.Stream;

public class ProductMappers {
  public static @NonNull ProductResponseDTO getProductResponseDTO(@NonNull Product product) {
    ProductResponseDTO productResponseDTO = new ProductResponseDTO();
    ProductCategoryResponseDTO productCategoryResponseDTO = CategoryMappers.getProductCategoryResponseDTO(product.getCategory());
    productResponseDTO.setId(product.getId());
    productResponseDTO.setName(product.getName());
    productResponseDTO.setDescription(product.getDescription());
    productResponseDTO.setPrice(product.getPrice());
    productResponseDTO.setImageUrl(product.getImageUrl());
    productResponseDTO.setState(product.getState().toString());
    productResponseDTO.setCategory(productCategoryResponseDTO);
    return productResponseDTO;
  }

  public static @NonNull Product getProduct(@NonNull ProductRequestDTO productRequestDTO) {
    Product product = new Product();
    Category category = CategoryMappers.getCategory(productRequestDTO.getCategory());
    product.setName(productRequestDTO.getName());
    product.setDescription(productRequestDTO.getDescription());
    product.setPrice(productRequestDTO.getPrice());
    product.setImageUrl(productRequestDTO.getImageUrl());
    String stateStr = productRequestDTO.getState();
    List<String> availableStates = Stream.of(State.values())
        .map(State::toString)
        .toList();

    if(!availableStates.contains(stateStr)) {
      stateStr = State.ACTIVE.toString();
    }

    product.setState(State.valueOf(stateStr));
    product.setCategory(category);
    return product;
  }

  public static @NonNull CategoryProductResponseDTO getCategoryProductResponseDTO(@NonNull Product product) {
    CategoryProductResponseDTO categoryProductResponseDTO = new CategoryProductResponseDTO();
    categoryProductResponseDTO.setId(product.getId());
    categoryProductResponseDTO.setName(product.getName());
    categoryProductResponseDTO.setDescription(product.getDescription());
    categoryProductResponseDTO.setPrice(product.getPrice());
    categoryProductResponseDTO.setImageUrl(product.getImageUrl());
    categoryProductResponseDTO.setState(product.getState().toString());
    return categoryProductResponseDTO;
  }

  public static @NonNull List<CategoryProductResponseDTO> getCategoryProductResponseDTOs(@NonNull List<Product> products) {
    return products
        .stream()
        .map(ProductMappers::getCategoryProductResponseDTO)
        .toList();
  }
}
