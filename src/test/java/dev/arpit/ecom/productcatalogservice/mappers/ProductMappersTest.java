package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.dtos.CategoryProductResponseDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductCategoryRequestDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductRequestDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductResponseDTO;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import dev.arpit.ecom.productcatalogservice.models.State;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ProductMappersTest {

  @Test
  void test_getProductResponseDTO_withValidProduct_returnsProductResponseDTO() {
    // arrange
    Product product = new Product();
    UUID productId = UUID.randomUUID();
    product.setId(productId);
    product.setName("Test Product");
    product.setDescription("A test product");
    product.setPrice(10.50);
    product.setImageUrl("https://example.com/image.jpg");
    product.setState(State.ACTIVE);

    Category category = new Category();
    category.setId(UUID.randomUUID());
    category.setName("Electronics");
    category.setDescription("Electronics items");
    category.setState(State.ACTIVE);
    product.setCategory(category);

    // act
    ProductResponseDTO dto = ProductMappers.getProductResponseDTO(product);

    // assert
    assertNotNull(dto);
    assertEquals(productId, dto.getId());
    assertEquals("Test Product", dto.getName());
    assertEquals("A test product", dto.getDescription());
    assertEquals(10.50, dto.getPrice());
    assertEquals("https://example.com/image.jpg", dto.getImageUrl());
    assertEquals("ACTIVE", dto.getState());
    assertNotNull(dto.getCategory());
    assertEquals(category.getId(), dto.getCategory().getId());
    assertEquals("Electronics", dto.getCategory().getName());
  }

  @Test
  void test_getProductResponseDTO_withNullProduct_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> ProductMappers.getProductResponseDTO(null));
  }

  @Test
  void test_getProduct_withValidRequestAndValidState_returnsProduct() {
    // arrange
    ProductRequestDTO dto = new ProductRequestDTO();
    dto.setName("New Product");
    dto.setDescription("New product description");
    dto.setPrice(15.99);
    dto.setImageUrl("https://example.com/new.jpg");
    dto.setState("INACTIVE");

    ProductCategoryRequestDTO categoryDto = new ProductCategoryRequestDTO();
    categoryDto.setName("Books");
    categoryDto.setDescription("Reading books");
    categoryDto.setState("ACTIVE");
    dto.setCategory(categoryDto);

    // act
    Product product = ProductMappers.getProduct(dto);

    // assert
    assertNotNull(product);
    assertEquals("New Product", product.getName());
    assertEquals("New product description", product.getDescription());
    assertEquals(15.99, product.getPrice());
    assertEquals("https://example.com/new.jpg", product.getImageUrl());
    assertEquals(State.INACTIVE, product.getState());
    assertNotNull(product.getCategory());
    assertEquals("Books", product.getCategory().getName());
    assertEquals(State.ACTIVE, product.getCategory().getState());
  }

  @Test
  void test_getProduct_withValidRequestAndInvalidState_returnsProductWithActiveState() {
    // arrange
    ProductRequestDTO dto = new ProductRequestDTO();
    dto.setName("New Product");
    dto.setDescription("New product description");
    dto.setPrice(15.99);
    dto.setImageUrl("https://example.com/new.jpg");
    dto.setState("INVALID_STATE");

    ProductCategoryRequestDTO categoryDto = new ProductCategoryRequestDTO();
    categoryDto.setName("Books");
    categoryDto.setDescription("Reading books");
    categoryDto.setState("ACTIVE");
    dto.setCategory(categoryDto);

    // act
    Product product = ProductMappers.getProduct(dto);

    // assert
    assertNotNull(product);
    assertEquals(State.ACTIVE, product.getState());
  }

  @Test
  void test_getProduct_withNullRequest_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> ProductMappers.getProduct(null));
  }

  @Test
  void test_getCategoryProductResponseDTO_withValidProduct_returnsCategoryProductResponseDTO() {
    // arrange
    Product product = new Product();
    UUID productId = UUID.randomUUID();
    product.setId(productId);
    product.setName("Test Product");
    product.setDescription("A test product");
    product.setPrice(10.50);
    product.setImageUrl("https://example.com/image.jpg");
    product.setState(State.ACTIVE);

    // act
    CategoryProductResponseDTO dto = ProductMappers.getCategoryProductResponseDTO(product);

    // assert
    assertNotNull(dto);
    assertEquals(productId, dto.getId());
    assertEquals("Test Product", dto.getName());
    assertEquals("A test product", dto.getDescription());
    assertEquals(10.50, dto.getPrice());
    assertEquals("https://example.com/image.jpg", dto.getImageUrl());
    assertEquals("ACTIVE", dto.getState());
  }

  @Test
  void test_getCategoryProductResponseDTO_withNullProduct_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> ProductMappers.getCategoryProductResponseDTO(null));
  }

  @Test
  void test_getCategoryProductResponseDTOs_withValidList_returnsDTOsList() {
    // arrange
    List<Product> products = new ArrayList<>();
    for (int i = 0; i < 2; i++) {
      Product product = new Product();
      product.setId(UUID.randomUUID());
      product.setName("Product " + i);
      product.setDescription("Desc " + i);
      product.setPrice(5.0 + i);
      product.setImageUrl("https://example.com/" + i + ".jpg");
      product.setState(State.ACTIVE);
      products.add(product);
    }

    // act
    List<CategoryProductResponseDTO> dtos = ProductMappers.getCategoryProductResponseDTOs(products);

    // assert
    assertNotNull(dtos);
    assertEquals(2, dtos.size());
    for (int i = 0; i < 2; i++) {
      assertEquals(products.get(i).getId(), dtos.get(i).getId());
      assertEquals(products.get(i).getName(), dtos.get(i).getName());
      assertEquals(products.get(i).getDescription(), dtos.get(i).getDescription());
      assertEquals(products.get(i).getPrice(), dtos.get(i).getPrice());
      assertEquals(products.get(i).getImageUrl(), dtos.get(i).getImageUrl());
      assertEquals("ACTIVE", dtos.get(i).getState());
    }
  }

  @Test
  void test_getCategoryProductResponseDTOs_withNullList_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> ProductMappers.getCategoryProductResponseDTOs(null));
  }
}
