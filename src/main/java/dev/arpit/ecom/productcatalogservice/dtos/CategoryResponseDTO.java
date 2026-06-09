package dev.arpit.ecom.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CategoryResponseDTO {
  private Long id;
  private String name;
  private String description;
  private List<CategoryProductResponseDTO> products;
}
