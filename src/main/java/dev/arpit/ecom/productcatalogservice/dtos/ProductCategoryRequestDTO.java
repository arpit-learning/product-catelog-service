package dev.arpit.ecom.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductCategoryRequestDTO {
  private Long id;
  private String name;
  private String description;
}
