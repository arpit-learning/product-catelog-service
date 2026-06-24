package dev.arpit.ecom.productcatalogservice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Type;

import java.util.List;

@Getter
@Setter
@Entity
public class Category extends BaseModel {
  private String description;
  @OneToMany(mappedBy = "category")
//  @FetchType(FetchType.LAZY)
  private List<Product> products;
}
