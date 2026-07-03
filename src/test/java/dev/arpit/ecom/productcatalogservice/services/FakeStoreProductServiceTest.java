package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.dtos.FakeStoreProductDTO;
import dev.arpit.ecom.productcatalogservice.exceptions.*;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FakeStoreProductServiceTest {
  @InjectMocks
  private FakeStoreProductService fakeStoreProductService;
  @Mock
  private RestTemplateBuilder restTemplateBuilder;
  @Mock
  private RestTemplate restTemplate;

  @Test
  public void test_getAll_withValidList_returnsValidProductsList() {
    // arrange
    FakeStoreProductDTO[] emptyArray = new FakeStoreProductDTO[5];
    for(int i = 0; i < 5; i++) {
      FakeStoreProductDTO dto = new FakeStoreProductDTO();
      dto.setId(UUID.randomUUID());
      dto.setTitle("Product " + (i + 1));
      dto.setPrice(10.0 + i);
      dto.setDescription("Description for Product " + (i + 1));
      dto.setCategory("Category " + (i + 1));
      dto.setImage("https://example.com/product" + (i + 1) + ".jpg");
      emptyArray[i] = dto;
    }
    ResponseEntity<FakeStoreProductDTO[]> mockResponse = ResponseEntity.ok(emptyArray);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any()
    )).thenReturn(mockResponse);

    // act
    List<Product> products = fakeStoreProductService.getAll();

    // assert
    assertNotNull(products);
    assertEquals(5, products.size());
    for(int i = 0; i < products.size(); i++) {
      Product product = products.get(i);
      assertEquals(emptyArray[i].getId(), product.getId());
      assertEquals(emptyArray[i].getTitle(), product.getName());
      assertEquals(emptyArray[i].getPrice(), product.getPrice());
      assertEquals(emptyArray[i].getDescription(), product.getDescription());
      assertEquals(emptyArray[i].getCategory(), product.getCategory().getName());
      assertEquals(emptyArray[i].getImage(), product.getImageUrl());
    }
  }

  @Test
  public void test_getAll_withEmptyList_returnsEmptyProductsList() {
    // arrange
    FakeStoreProductDTO[] emptyArray = new FakeStoreProductDTO[0];
    ResponseEntity<FakeStoreProductDTO[]> mockResponse = ResponseEntity.ok(emptyArray);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any()
    )).thenReturn(mockResponse);

    // act
    List<Product> products = fakeStoreProductService.getAll();

    // assert
    assertTrue(products.isEmpty());
  }

  @Test
  public void test_getAll_withInvalidStatusCode_returnsEmptyProductsList() {
    // arrange
    ResponseEntity<FakeStoreProductDTO[]> mockResponse = new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any()
    )).thenReturn(mockResponse);

    // act
    List<Product> products = fakeStoreProductService.getAll();

    // assert
    assertTrue(products.isEmpty());
  }

  @Test
  public void test_getAll_withValidResponseAndNullArray_returnsEmptyProductsList() {
    // arrange
    ResponseEntity<FakeStoreProductDTO[]> mockResponse = new ResponseEntity<>(null, HttpStatus.OK);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any()
    )).thenReturn(mockResponse);

    // act
    List<Product> products = fakeStoreProductService.getAll();

    // assert
    assertTrue(products.isEmpty());
  }

  @Test
  public void test_getAll_withStatus201_returnsValidProductsList() {
    // arrange - Test branch coverage for status code 201 (CREATED) in isValidResponse
    FakeStoreProductDTO[] productsArray = new FakeStoreProductDTO[3];
    for(int i = 0; i < 3; i++) {
      FakeStoreProductDTO dto = new FakeStoreProductDTO();
      dto.setId(UUID.randomUUID());
      dto.setTitle("Product " + (i + 1));
      dto.setPrice(10.0 + i);
      dto.setDescription("Description for Product " + (i + 1));
      dto.setCategory("Category " + (i + 1));
      dto.setImage("https://example.com/product" + (i + 1) + ".jpg");
      productsArray[i] = dto;
    }
    ResponseEntity<FakeStoreProductDTO[]> mockResponse = ResponseEntity.status(HttpStatus.CREATED).body(productsArray);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any()
    )).thenReturn(mockResponse);

    // act
    List<Product> products = fakeStoreProductService.getAll();

    // assert
    assertNotNull(products);
    assertEquals(3, products.size());
    for(int i = 0; i < products.size(); i++) {
      Product product = products.get(i);
      assertEquals(productsArray[i].getId(), product.getId());
      assertEquals(productsArray[i].getTitle(), product.getName());
      assertEquals(productsArray[i].getPrice(), product.getPrice());
      assertEquals(productsArray[i].getDescription(), product.getDescription());
      assertEquals(productsArray[i].getCategory(), product.getCategory().getName());
      assertEquals(productsArray[i].getImage(), product.getImageUrl());
    }
  }

  @Test
  public void test_getById_withValidId_returnsProduct() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    FakeStoreProductDTO dto = new FakeStoreProductDTO();
    dto.setId(productId);
    dto.setTitle("Product");
    dto.setPrice(10.0);
    dto.setDescription("Description for Product");
    dto.setCategory("Category");
    dto.setImage("https://example.com/product.jpg");
    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.ok(dto);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(productId)
    )).thenReturn(mockResponse);

    // act
    Product product = fakeStoreProductService.getById(productId);

    // assert
    assertNotNull(product);
    assertEquals(dto.getId(), product.getId());
    assertEquals(dto.getTitle(), product.getName());
    assertEquals(dto.getPrice(), product.getPrice());
    assertEquals(dto.getDescription(), product.getDescription());
    assertEquals(dto.getCategory(), product.getCategory().getName());
    assertEquals(dto.getImage(), product.getImageUrl());
  }

  @Test
  public void test_getById_withInvalidId_throwsProductDoesNotExistsException() {
    // arrange
    UUID productId = UUID.randomUUID();
    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.notFound().build();

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(productId)
    )).thenReturn(mockResponse);

    // act & assert
    assertThrows(ProductDoesNotExistsException.class, () -> fakeStoreProductService.getById(productId));
  }

  @Test
  public void test_getById_withNullId_throwsNullPointerException() {
    // arrange

    // act & assert
    assertThrows(NullPointerException.class, () -> fakeStoreProductService.getById(null));
  }

  @Test
  public void test_getById_withStatus201_returnsProduct() throws BaseException {
    // arrange - Test branch coverage for status code 201 (CREATED) in isValidResponse
    UUID productId = UUID.randomUUID();
    FakeStoreProductDTO dto = new FakeStoreProductDTO();
    dto.setId(productId);
    dto.setTitle("Product");
    dto.setPrice(10.0);
    dto.setDescription("Description for Product");
    dto.setCategory("Category");
    dto.setImage("https://example.com/product.jpg");
    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.status(HttpStatus.CREATED).body(dto);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(productId)
    )).thenReturn(mockResponse);

    // act
    Product product = fakeStoreProductService.getById(productId);

    // assert
    assertNotNull(product);
    assertEquals(dto.getId(), product.getId());
    assertEquals(dto.getTitle(), product.getName());
    assertEquals(dto.getPrice(), product.getPrice());
    assertEquals(dto.getDescription(), product.getDescription());
    assertEquals(dto.getCategory(), product.getCategory().getName());
    assertEquals(dto.getImage(), product.getImageUrl());
  }

  @Test
  public void test_create_withValidProduct_returnsCreatedProduct() throws BaseException {
    // arrange
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
    fakeStoreProductDTO.setId(product.getId());
    fakeStoreProductDTO.setTitle(product.getName());
    fakeStoreProductDTO.setPrice(product.getPrice());
    fakeStoreProductDTO.setDescription(product.getDescription());
    fakeStoreProductDTO.setCategory(product.getCategory().getName());
    fakeStoreProductDTO.setImage(product.getImageUrl());

    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.ok(fakeStoreProductDTO);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any()
    )).thenReturn(mockResponse);

    // act
    Product createdProduct = fakeStoreProductService.create(product);

    // assert
    assertNotNull(createdProduct);
    assertEquals(product.getId(), createdProduct.getId());
    assertEquals(product.getName(), createdProduct.getName());
    assertEquals(product.getPrice(), createdProduct.getPrice());
    assertEquals(product.getDescription(), createdProduct.getDescription());
    assertEquals(product.getCategory().getName(), createdProduct.getCategory().getName());
    assertEquals(product.getImageUrl(), createdProduct.getImageUrl());
  }

  @Test
  public void test_create_withValidProduct_throwsCannotCreateProductException() throws BaseException {
    // arrange
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.status(500).build();

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any()
    )).thenReturn(mockResponse);

    // act & assert
    assertThrows(CannotCreateProductException.class, () -> fakeStoreProductService.create(product));
  }

  @Test
  public void test_create_withInvalidProduct_throwsNullPointerException() {
    // arrange

    // act & assert
    assertThrows(NullPointerException.class, () -> fakeStoreProductService.create(null));
  }

  @Test
  public void test_create_withStatus201_returnsCreatedProduct() throws BaseException {
    // arrange - Test branch coverage for status code 201 (CREATED) in isValidResponse
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
    fakeStoreProductDTO.setId(product.getId());
    fakeStoreProductDTO.setTitle(product.getName());
    fakeStoreProductDTO.setPrice(product.getPrice());
    fakeStoreProductDTO.setDescription(product.getDescription());
    fakeStoreProductDTO.setCategory(product.getCategory().getName());
    fakeStoreProductDTO.setImage(product.getImageUrl());

    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.status(HttpStatus.CREATED).body(fakeStoreProductDTO);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any()
    )).thenReturn(mockResponse);

    // act
    Product createdProduct = fakeStoreProductService.create(product);

    // assert
    assertNotNull(createdProduct);
    assertEquals(product.getId(), createdProduct.getId());
    assertEquals(product.getName(), createdProduct.getName());
    assertEquals(product.getPrice(), createdProduct.getPrice());
    assertEquals(product.getDescription(), createdProduct.getDescription());
    assertEquals(product.getCategory().getName(), createdProduct.getCategory().getName());
    assertEquals(product.getImageUrl(), createdProduct.getImageUrl());
  }

  @Test
  public void test_update_withValidProductIdAndValidProduct_returnsUpdatedProduct() throws BaseException {
    // arrange
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
    fakeStoreProductDTO.setId(product.getId());
    fakeStoreProductDTO.setTitle(product.getName());
    fakeStoreProductDTO.setPrice(product.getPrice());
    fakeStoreProductDTO.setDescription(product.getDescription());
    fakeStoreProductDTO.setCategory(product.getCategory().getName());
    fakeStoreProductDTO.setImage(product.getImageUrl());

    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.ok(fakeStoreProductDTO);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(product.getId())
    )).thenReturn(mockResponse);

    // act
    Product updatedProduct = fakeStoreProductService.update(product.getId(), product);

    // assert
    assertNotNull(updatedProduct);
    assertEquals(product.getId(), updatedProduct.getId());
    assertEquals(product.getName(), updatedProduct.getName());
    assertEquals(product.getPrice(), updatedProduct.getPrice());
    assertEquals(product.getDescription(), updatedProduct.getDescription());
    assertEquals(product.getCategory().getName(), updatedProduct.getCategory().getName());
    assertEquals(product.getImageUrl(), updatedProduct.getImageUrl());
  }

  @Test
  public void test_update_withValidProductIdAndValidProduct_throwsCannotUpdateProductException() {
    // arrange
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.status(500).build();

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(product.getId())
    )).thenReturn(mockResponse);

    // act & assert
    assertThrows(CannotUpdateProductException.class, () -> fakeStoreProductService.update(product.getId(), product));
  }

  @Test
  public void test_update_withValidProductIdAndInvalidProduct_throwsNullPointerException() {
    // arrange
    UUID productId = UUID.randomUUID();

    // act & assert
    assertThrows(NullPointerException.class, () -> fakeStoreProductService.update(productId, null));
  }

  @Test
  public void test_update_withInvalidProductIdAndValidProduct_throwsNullPointerException() {
    // arrange
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    // act and assert
    assertThrows(NullPointerException.class, () -> fakeStoreProductService.update(null, product));
  }

  @Test
  public void test_update_withStatus201_returnsUpdatedProduct() throws BaseException {
    // arrange - Test branch coverage for status code 201 (CREATED) in isValidResponse
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
    fakeStoreProductDTO.setId(product.getId());
    fakeStoreProductDTO.setTitle(product.getName());
    fakeStoreProductDTO.setPrice(product.getPrice());
    fakeStoreProductDTO.setDescription(product.getDescription());
    fakeStoreProductDTO.setCategory(product.getCategory().getName());
    fakeStoreProductDTO.setImage(product.getImageUrl());

    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.status(HttpStatus.CREATED).body(fakeStoreProductDTO);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(product.getId())
    )).thenReturn(mockResponse);

    // act
    Product updatedProduct = fakeStoreProductService.update(product.getId(), product);

    // assert
    assertNotNull(updatedProduct);
    assertEquals(product.getId(), updatedProduct.getId());
    assertEquals(product.getName(), updatedProduct.getName());
    assertEquals(product.getPrice(), updatedProduct.getPrice());
    assertEquals(product.getDescription(), updatedProduct.getDescription());
    assertEquals(product.getCategory().getName(), updatedProduct.getCategory().getName());
    assertEquals(product.getImageUrl(), updatedProduct.getImageUrl());
  }

  @Test
  public void test_update_withInvalidProductIdAndInvalidProduct_throwsCannotUpdateProductException() {
    // arrange

    // act & assert
    assertThrows(NullPointerException.class, () -> fakeStoreProductService.update(null, null));
  }

  @Test
  public void test_patch_withValidProductIdAndValidProduct_returnsPatchedProduct() throws BaseException {
    // arrange
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
    fakeStoreProductDTO.setId(product.getId());
    fakeStoreProductDTO.setTitle(product.getName());
    fakeStoreProductDTO.setPrice(product.getPrice());
    fakeStoreProductDTO.setDescription(product.getDescription());
    fakeStoreProductDTO.setCategory(product.getCategory().getName());
    fakeStoreProductDTO.setImage(product.getImageUrl());

    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.ok(fakeStoreProductDTO);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(product.getId())
    )).thenReturn(mockResponse);

    // act
    Product patchedProduct = fakeStoreProductService.patch(product.getId(), product);

    // assert
    assertNotNull(patchedProduct);
    assertEquals(product.getId(), patchedProduct.getId());
    assertEquals(product.getName(), patchedProduct.getName());
    assertEquals(product.getPrice(), patchedProduct.getPrice());
    assertEquals(product.getDescription(), patchedProduct.getDescription());
    assertEquals(product.getCategory().getName(), patchedProduct.getCategory().getName());
    assertEquals(product.getImageUrl(), patchedProduct.getImageUrl());
  }

  @Test
  public void test_patch_withValidProductIdAndValidProduct_throwsCannotPatchProductException() {
    // arrange
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.status(500).build();

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(product.getId())
    )).thenReturn(mockResponse);

    // act & assert
    assertThrows(CannotPatchProductException.class, () -> fakeStoreProductService.patch(product.getId(), product));
  }

  @Test
  public void test_patch_withValidProductIdAndInvalidProduct_throwsNullPointerException() {
    // arrange
    UUID productId = UUID.randomUUID();

    // act & assert
    assertThrows(NullPointerException.class, () -> fakeStoreProductService.patch(productId, null));
  }

  @Test
  public void test_patch_withInvalidProductIdAndValidProduct_throwsNullPointerException() {
    // arrange
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    // act and assert
    assertThrows(NullPointerException.class, () -> fakeStoreProductService.patch(null, product));
  }

  @Test
  public void test_patch_withInvalidProductIdAndInvalidProduct_throwsCannotPatchProductException() {
    // arrange

    // act & assert
    assertThrows(NullPointerException.class, () -> fakeStoreProductService.patch(null, null));
  }

  @Test
  public void test_patch_withStatus201_returnsPatchedProduct() throws BaseException {
    // arrange - Test branch coverage for status code 201 (CREATED) in isValidResponse
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
    fakeStoreProductDTO.setId(product.getId());
    fakeStoreProductDTO.setTitle(product.getName());
    fakeStoreProductDTO.setPrice(product.getPrice());
    fakeStoreProductDTO.setDescription(product.getDescription());
    fakeStoreProductDTO.setCategory(product.getCategory().getName());
    fakeStoreProductDTO.setImage(product.getImageUrl());

    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.status(HttpStatus.CREATED).body(fakeStoreProductDTO);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(product.getId())
    )).thenReturn(mockResponse);

    // act
    Product patchedProduct = fakeStoreProductService.patch(product.getId(), product);

    // assert
    assertNotNull(patchedProduct);
    assertEquals(product.getId(), patchedProduct.getId());
    assertEquals(product.getName(), patchedProduct.getName());
    assertEquals(product.getPrice(), patchedProduct.getPrice());
    assertEquals(product.getDescription(), patchedProduct.getDescription());
    assertEquals(product.getCategory().getName(), patchedProduct.getCategory().getName());
    assertEquals(product.getImageUrl(), patchedProduct.getImageUrl());
  }

  @Test
  public void test_delete_withValidId_returnsProduct() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    FakeStoreProductDTO dto = new FakeStoreProductDTO();
    dto.setId(productId);
    dto.setTitle("Product");
    dto.setPrice(10.0);
    dto.setDescription("Description for Product");
    dto.setCategory("Category");
    dto.setImage("https://example.com/product.jpg");
    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.ok(dto);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(productId)
    )).thenReturn(mockResponse);

    // act
    Product product = fakeStoreProductService.delete(productId);

    // assert
    assertNotNull(product);
    assertEquals(dto.getId(), product.getId());
    assertEquals(dto.getTitle(), product.getName());
    assertEquals(dto.getPrice(), product.getPrice());
    assertEquals(dto.getDescription(), product.getDescription());
    assertEquals(dto.getCategory(), product.getCategory().getName());
    assertEquals(dto.getImage(), product.getImageUrl());
  }

  @Test
  public void test_delete_withInvalidId_throwsCannotDeleteProductException() {
    // arrange
    UUID productId = UUID.randomUUID();
    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.notFound().build();

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(productId)
    )).thenReturn(mockResponse);

    // act & assert
    assertThrows(CannotDeleteProductException.class, () -> fakeStoreProductService.delete(productId));
  }

  @Test
  public void test_delete_withNullId_throwsNullPointerException() {
    // arrange

    // act & assert
    assertThrows(NullPointerException.class, () -> fakeStoreProductService.delete(null));
  }

  @Test
  public void test_delete_withStatus201_returnsProduct() throws BaseException {
    // arrange - Test branch coverage for status code 201 (CREATED) in isValidResponse
    UUID productId = UUID.randomUUID();
    FakeStoreProductDTO dto = new FakeStoreProductDTO();
    dto.setId(productId);
    dto.setTitle("Product");
    dto.setPrice(10.0);
    dto.setDescription("Description for Product");
    dto.setCategory("Category");
    dto.setImage("https://example.com/product.jpg");
    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.status(HttpStatus.CREATED).body(dto);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(productId)
    )).thenReturn(mockResponse);

    // act
    Product product = fakeStoreProductService.delete(productId);

    // assert
    assertNotNull(product);
    assertEquals(dto.getId(), product.getId());
    assertEquals(dto.getTitle(), product.getName());
    assertEquals(dto.getPrice(), product.getPrice());
    assertEquals(dto.getDescription(), product.getDescription());
    assertEquals(dto.getCategory(), product.getCategory().getName());
    assertEquals(dto.getImage(), product.getImageUrl());
  }

  @Test
  public void test_getAll_withBodyNonNull_andStatus500_returnsEmptyProductsList() {
    // arrange - body non-null but status 500 should be treated as invalid response
    FakeStoreProductDTO[] productsArray = new FakeStoreProductDTO[2];
    for (int i = 0; i < 2; i++) {
      FakeStoreProductDTO dto = new FakeStoreProductDTO();
      dto.setId(UUID.randomUUID());
      dto.setTitle("P" + i);
      dto.setPrice(1.0 + i);
      dto.setDescription("d");
      dto.setCategory("c");
      dto.setImage("i");
      productsArray[i] = dto;
    }
    ResponseEntity<FakeStoreProductDTO[]> mockResponse = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(productsArray);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any()
    )).thenReturn(mockResponse);

    // act
    List<Product> products = fakeStoreProductService.getAll();

    // assert - should be treated as invalid response and return empty list
    assertNotNull(products);
    assertTrue(products.isEmpty());
  }

  @Test
  public void test_getById_withBodyNonNull_andStatus500_throwsProductDoesNotExistsException() {
    // arrange - body non-null but status 500 should be treated as invalid response
    UUID productId = UUID.randomUUID();
    FakeStoreProductDTO dto = new FakeStoreProductDTO();
    dto.setId(productId);
    dto.setTitle("Product");
    dto.setPrice(5.0);
    dto.setDescription("desc");
    dto.setCategory("cat");
    dto.setImage("img");

    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dto);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        eq(productId)
    )).thenReturn(mockResponse);

    // act & assert
    assertThrows(ProductDoesNotExistsException.class, () -> fakeStoreProductService.getById(productId));
  }

  @Test
  public void test_create_withBodyNonNull_andStatus500_throwsCannotCreateProductException() {
    // arrange - body non-null but status 500 should be treated as invalid response
    Product product = new Product();
    product.setId(UUID.randomUUID());
    product.setName("Product");
    product.setPrice(10.0);
    product.setDescription("Description for Product");
    product.setImageUrl("https://example.com/product.jpg");

    Category category = new Category();
    category.setName("Category");
    product.setCategory(category);

    FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
    fakeStoreProductDTO.setId(product.getId());
    fakeStoreProductDTO.setTitle(product.getName());
    fakeStoreProductDTO.setPrice(product.getPrice());
    fakeStoreProductDTO.setDescription(product.getDescription());
    fakeStoreProductDTO.setCategory(product.getCategory().getName());
    fakeStoreProductDTO.setImage(product.getImageUrl());

    ResponseEntity<FakeStoreProductDTO> mockResponse = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(fakeStoreProductDTO);

    when(restTemplateBuilder.build()).thenReturn(restTemplate);
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any()
    )).thenReturn(mockResponse);

    // act & assert
    assertThrows(CannotCreateProductException.class, () -> fakeStoreProductService.create(product));
  }

}