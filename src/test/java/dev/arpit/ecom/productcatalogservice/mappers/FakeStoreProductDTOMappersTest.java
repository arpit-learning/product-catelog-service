package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.dtos.FakeStoreProductDTO;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class FakeStoreProductDTOMappersTest {

  @Test
  void test_getProduct_withValidDTO_returnsProduct() {
    // arrange
    FakeStoreProductDTO dto = new FakeStoreProductDTO();
    UUID productId = UUID.randomUUID();
    dto.setId(productId);
    dto.setTitle("Test Product");
    dto.setPrice(19.99);
    dto.setDescription("A test product");
    dto.setCategory("Electronics");
    dto.setImage("https://example.com/image.jpg");

    // act
    Product product = FakeStoreProductDTOMappers.getProduct(dto);

    // assert
    assertNotNull(product);
    assertEquals(productId, product.getId());
    assertEquals("Test Product", product.getName());
    assertEquals(19.99, product.getPrice());
    assertEquals("A test product", product.getDescription());
    assertNotNull(product.getCategory());
    assertEquals("Electronics", product.getCategory().getName());
    assertEquals("https://example.com/image.jpg", product.getImageUrl());
  }

  @Test
  void test_getProduct_withNullDTO_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> FakeStoreProductDTOMappers.getProduct(null));
  }

  @Test
  void test_getFakeStoreProductDTO_withValidProduct_returnsDTO() {
    // arrange
    Product product = new Product();
    UUID productId = UUID.randomUUID();
    product.setId(productId);
    product.setName("Test Product");
    product.setPrice(19.99);
    product.setDescription("A test product");
    product.setImageUrl("https://example.com/image.jpg");

    Category category = new Category();
    category.setName("Electronics");
    product.setCategory(category);

    // act
    FakeStoreProductDTO dto = FakeStoreProductDTOMappers.getFakeStoreProductDTO(product);

    // assert
    assertNotNull(dto);
    assertEquals(productId, dto.getId());
    assertEquals("Test Product", dto.getTitle());
    assertEquals(19.99, dto.getPrice());
    assertEquals("A test product", dto.getDescription());
    assertEquals("Electronics", dto.getCategory());
    assertEquals("https://example.com/image.jpg", dto.getImage());
  }

  @Test
  void test_getFakeStoreProductDTO_withNullProduct_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> FakeStoreProductDTOMappers.getFakeStoreProductDTO(null));
  }

  @Test
  void test_getFakeStoreProductDTO_withProductHavingNullCategory_throwsNullPointerException() {
    // arrange
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("No Category Product");
    product.setCategory(null);

    // act & assert
    assertThrows(NullPointerException.class, () -> FakeStoreProductDTOMappers.getFakeStoreProductDTO(product));
  }
}
