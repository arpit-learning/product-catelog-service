package dev.arpit.ecom.productcatalogservice.repositories;

import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {

  @Autowired
  private CategoryRepository categoryRepository;

  @Test
  @Transactional
  public void testFetchType() {
    List<Category> categories = categoryRepository.findAll();

    for(Category category : categories) {
      for (Product product : category.getProducts()) {
        System.out.println(product.getName());
      }
    }
  }
}
