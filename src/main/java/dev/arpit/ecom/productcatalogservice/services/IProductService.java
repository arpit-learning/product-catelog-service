package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.models.Product;

import java.util.List;

public interface IProductService {
  List<Product> getAll();
  Product getById(Long id);
  Product create(Product product);
  Product update(Long id, Product product);
  Product patch(Long id, Product product);
  Product delete(Long id);
}
