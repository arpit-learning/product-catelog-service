package dev.arpit.ecom.productcatalogservice.models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public abstract class BaseModel {
  private Long id;
  private String name;
  private LocalDateTime created_at;
  private LocalDateTime updated_at;
  private State state;

  public BaseModel(String name) {
    this.name = name;
  }

  public BaseModel(Long id, String name) {
    this.id = id;
    this.name = name;
  }
}
