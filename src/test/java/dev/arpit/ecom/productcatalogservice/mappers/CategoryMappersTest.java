package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.dtos.CategoryResponseDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductCategoryRequestDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductCategoryResponseDTO;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import dev.arpit.ecom.productcatalogservice.models.State;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CategoryMappersTest {

  @Test
  void test_getProductCategoryResponseDTO_withValidCategory_returnsProductCategoryResponseDTO() {
    // arrange
    Category category = new Category();
    category.setId(UUID.randomUUID());
    category.setName("Electronics");
    category.setDescription("Electronic items");
    category.setState(State.ACTIVE);

    // act
    ProductCategoryResponseDTO dto = CategoryMappers.getProductCategoryResponseDTO(category);

    // assert
    assertNotNull(dto);
    assertEquals(category.getId(), dto.getId());
    assertEquals("Electronics", dto.getName());
    assertEquals("Electronic items", dto.getDescription());
    assertEquals("ACTIVE", dto.getState());
  }

  @Test
  void test_getProductCategoryResponseDTO_withNullCategory_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> CategoryMappers.getProductCategoryResponseDTO(null));
  }

  @Test
  void test_getCategory_withValidRequestAndValidState_returnsCategory() {
    // arrange
    ProductCategoryRequestDTO dto = new ProductCategoryRequestDTO();
    dto.setName("Fashion");
    dto.setDescription("Clothing and apparel");
    dto.setState("INACTIVE");

    // act
    Category category = CategoryMappers.getCategory(dto);

    // assert
    assertNotNull(category);
    assertEquals("Fashion", category.getName());
    assertEquals("Clothing and apparel", category.getDescription());
    assertEquals(State.INACTIVE, category.getState());
  }

  @Test
  void test_getCategory_withValidRequestAndInvalidState_returnsCategoryWithActiveState() {
    // arrange
    ProductCategoryRequestDTO dto = new ProductCategoryRequestDTO();
    dto.setName("Fashion");
    dto.setDescription("Clothing and apparel");
    dto.setState("INVALID_STATE");

    // act
    Category category = CategoryMappers.getCategory(dto);

    // assert
    assertNotNull(category);
    assertEquals("Fashion", category.getName());
    assertEquals("Clothing and apparel", category.getDescription());
    assertEquals(State.ACTIVE, category.getState());
  }

  @Test
  void test_getCategory_withNullRequest_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> CategoryMappers.getCategory(null));
  }

  @Test
  void test_getCategoryResponseDTO_withValidCategory_returnsCategoryResponseDTO() {
    // arrange
    Category category = new Category();
    category.setId(UUID.randomUUID());
    category.setName("Home & Kitchen");
    category.setDescription("Home items");
    category.setState(State.ACTIVE);

    List<Product> products = new ArrayList<>();
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Blender");
    product.setDescription("Powerful blender");
    product.setPrice(49.99);
    product.setImageUrl("https://example.com/blender.jpg");
    product.setState(State.ACTIVE);
    products.add(product);
    category.setProducts(products);

    // act
    CategoryResponseDTO dto = CategoryMappers.getCategoryResponseDTO(category);

    // assert
    assertNotNull(dto);
    assertEquals(category.getId(), dto.getId());
    assertEquals("Home & Kitchen", dto.getName());
    assertEquals("Home items", dto.getDescription());
    assertEquals("ACTIVE", dto.getState());
    assertNotNull(dto.getProducts());
    assertEquals(1, dto.getProducts().size());
    assertEquals(product.getId(), dto.getProducts().get(0).getId());
    assertEquals("Blender", dto.getProducts().get(0).getName());
  }

  @Test
  void test_getCategoryResponseDTO_withNullCategory_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> CategoryMappers.getCategoryResponseDTO(null));
  }
}
