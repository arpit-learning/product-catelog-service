package dev.arpit.ecom.productcatalogservice.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Category extends BaseModel {
  private String description;
  private List<Product> products;

  public Category(String name, String description) {
    super(name);
    this.description = description;
  }

  public Category(Long id, String name, String description) {
    super(id, name);
    this.description = description;
  }
}
