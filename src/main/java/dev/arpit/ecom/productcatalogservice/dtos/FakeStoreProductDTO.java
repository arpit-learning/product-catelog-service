package dev.arpit.ecom.productcatalogservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class FakeStoreProductDTO {
  private Long id;
  private String title;
  private String description;
  private String category;
  private Double price;
  private String image;

  @Override
  public String toString() {
    return "FakeStoreProductDTO{" +
        "id=" + id +
        ", title='" + title + '\'' +
        ", description='" + description + '\'' +
        ", category='" + category + '\'' +
        ", price=" + price +
        ", image='" + image + '\'' +
        '}';
  }
}
