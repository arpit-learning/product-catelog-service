package dev.arpit.ecom.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponseDTO {
  private Long id;
  private String name;
  private String description;
  private String imageUrl;
  private Double price;
  private ProductCategoryResponseDTO category;
}
