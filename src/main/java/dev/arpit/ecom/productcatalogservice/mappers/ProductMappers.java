package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.dtos.ProductCategoryResponseDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductRequestDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductResponseDTO;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import lombok.NonNull;

public class ProductMappers {
  public static @NonNull ProductResponseDTO getProductResponseDTO(@NonNull Product product) {
    ProductResponseDTO productResponseDTO = new ProductResponseDTO();
    ProductCategoryResponseDTO productCategoryResponseDTO = CategoryMappers.getProductCategoryResponseDTO(product.getCategory());
    productResponseDTO.setId(product.getId());
    productResponseDTO.setName(product.getName());
    productResponseDTO.setDescription(product.getDescription());
    productResponseDTO.setImageUrl(product.getImageUrl());
    productResponseDTO.setPrice(product.getPrice());
    productResponseDTO.setCategory(productCategoryResponseDTO);
    return productResponseDTO;
  }

  public static @NonNull Product getProduct(@NonNull ProductRequestDTO productRequestDTO) {
    Product product = new Product();
    Category category = CategoryMappers.getCategory(productRequestDTO.getCategory());
    product.setId(productRequestDTO.getId());
    product.setName(productRequestDTO.getName());
    product.setDescription(productRequestDTO.getDescription());
    product.setPrice(productRequestDTO.getPrice());
    product.setCategory(category);
    product.setImageUrl(productRequestDTO.getImageUrl());
    return product;
  }
}
