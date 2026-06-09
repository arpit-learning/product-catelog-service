package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.models.Product;

import java.util.List;

public interface IProductService {
  List<Product> getAllProducts();
  Product getProductById(Long id);
  Product createProduct(Product product);
  Product updateProduct(Long id, Product product);
  Product patchProduct(Long id, Product product);
}
