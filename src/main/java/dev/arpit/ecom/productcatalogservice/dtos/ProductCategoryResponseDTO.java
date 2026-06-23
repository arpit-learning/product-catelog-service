package dev.arpit.ecom.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductCategoryResponseDTO {
  private Long id;
  private String name;
  private String description;
}
