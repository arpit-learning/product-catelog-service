package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.dtos.ProductRequestDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductResponseDTO;
import dev.arpit.ecom.productcatalogservice.models.Product;

public class ProductMappers {
  public static ProductResponseDTO getProductResponseDTO(Product product) {
    return new ProductResponseDTO(
        product.getId(),
        product.getName(),
        product.getDescription(),
        product.getImageUrl(),
        product.getPrice(),
        CategoryMappers.getProductCategoryResponseDTO(product.getCategory())
    );
  }

  public static Product getProduct(ProductRequestDTO productRequestDTO) {
    return new Product(
        productRequestDTO.getName(),
        productRequestDTO.getDescription(),
        productRequestDTO.getPrice(),
        null,
        productRequestDTO.getImageUrl()
    );
  }
}
