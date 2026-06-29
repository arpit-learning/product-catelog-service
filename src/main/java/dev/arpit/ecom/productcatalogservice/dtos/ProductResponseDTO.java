package dev.arpit.ecom.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class ProductResponseDTO {
  private UUID id;
  private String name;
  private String description;
  private String imageUrl;
  private Double price;
  private ProductCategoryResponseDTO category;
  private String state;
}
