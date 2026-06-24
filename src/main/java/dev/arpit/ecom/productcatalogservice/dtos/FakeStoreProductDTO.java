package dev.arpit.ecom.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class FakeStoreProductDTO {
  private UUID id;
  private String title;
  private String description;
  private String category;
  private Double price;
  private String image;
}
