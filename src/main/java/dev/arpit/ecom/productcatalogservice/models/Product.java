package dev.arpit.ecom.productcatalogservice.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product extends BaseModel {
  private String description;
  private String imageUrl;
  private Double price;
  private Category category;
  private Double discount;

  public Product(String name, String description, Double price) {
    this(null, name, description, price, null, null);
  }

  public Product(String name, String description, Double price, String imageUrl) {
    this(null, name, description, price, null, imageUrl);
  }

  public Product(String name, String description, Double price, Category category) {
    this(null, name, description, price, category, null);
  }

  public Product(String name, String description, Double price, Category category, String imageUrl) {
    this(null, name, description, price, category, imageUrl);
  }

  public Product(Long id, String name, String description, Double price, Category category, String imageUrl) {
    super(id, name);
    this.description = description;
    this.price = price;
    this.category = category;
    this.imageUrl = imageUrl;
  }

  @Override
  public String toString() {
    return "Product{" +
        "id=" + getId() +
        ", name='" + getName() + '\'' +
        ", description='" + description + '\'' +
        ", imageUrl='" + imageUrl + '\'' +
        ", price=" + price +
        ", category=" + (category != null ? category.getName() : null) +
        ", discount=" + discount +
        '}';
  }
}
