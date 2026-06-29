package dev.arpit.ecom.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CategoryProductResponseDTO {
  private UUID id;
  private String name;
  private String description;
  private String imageUrl;
  private Double price;
  private String state;
}
