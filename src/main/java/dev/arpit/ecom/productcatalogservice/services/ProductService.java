package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.models.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService {
  @Override
  public List<Product> getAllProducts () {
    return List.of();
  }

  @Override
  public Product getProductById (Long id) {
    return null;
  }

  @Override
  public Product createProduct (Product product) {
    return null;
  }

  @Override
  public Product updateProduct (Long id, Product product) {
    return null;
  }

  @Override
  public Product patchProduct (Long id, Product product) {
    return null;
  }
}
