package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.exceptions.*;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import dev.arpit.ecom.productcatalogservice.models.State;
import dev.arpit.ecom.productcatalogservice.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StorageProductServiceTest {

  @InjectMocks
  private StorageProductService storageProductService;

  @Mock
  private ProductRepository productRepository;

  @Mock
  private ICategoryService categoryService;

  @Test
  public void test_getAll_withProductsList_returnsProductsList() {
    // arrange
    List<Product> mockProducts = new ArrayList<>();
    for (int i = 0; i < 3; i++) {
      Product product = new Product();
      product.setId(UUID.randomUUID());
      product.setName("Product " + i);
      product.setPrice(10.0 + i);
      product.setDescription("Description " + i);
      product.setImageUrl("https://example.com/image" + i + ".jpg");
      product.setState(State.ACTIVE);
      mockProducts.add(product);
    }

    when(productRepository.findAll()).thenReturn(mockProducts);

    // act
    List<Product> result = storageProductService.getAll();

    // assert
    assertNotNull(result);
    assertEquals(3, result.size());
    for (int i = 0; i < 3; i++) {
      assertEquals(mockProducts.get(i).getId(), result.get(i).getId());
      assertEquals(mockProducts.get(i).getName(), result.get(i).getName());
      assertEquals(mockProducts.get(i).getPrice(), result.get(i).getPrice());
      assertEquals(mockProducts.get(i).getDescription(), result.get(i).getDescription());
      assertEquals(mockProducts.get(i).getImageUrl(), result.get(i).getImageUrl());
      assertEquals(mockProducts.get(i).getState(), result.get(i).getState());
    }
    verify(productRepository, times(1)).findAll();
  }

  @Test
  public void test_getAll_withEmptyList_returnsEmptyList() {
    // arrange
    when(productRepository.findAll()).thenReturn(new ArrayList<>());

    // act
    List<Product> result = storageProductService.getAll();

    // assert
    assertNotNull(result);
    assertTrue(result.isEmpty());
    verify(productRepository, times(1)).findAll();
  }

  @Test
  public void test_getById_withValidId_returnsProduct() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    Product mockProduct = new Product();
    mockProduct.setId(productId);
    mockProduct.setName("Test Product");
    mockProduct.setPrice(50.0);
    mockProduct.setState(State.ACTIVE);

    when(productRepository.findById(productId)).thenReturn(Optional.of(mockProduct));

    // act
    Product result = storageProductService.getById(productId);

    // assert
    assertNotNull(result);
    assertEquals(productId, result.getId());
    assertEquals("Test Product", result.getName());
    assertEquals(50.0, result.getPrice());
    verify(productRepository, times(1)).findById(productId);
  }

  @Test
  public void test_getById_withInvalidId_throwsProductDoesNotExistsException() {
    // arrange
    UUID productId = UUID.randomUUID();
    when(productRepository.findById(productId)).thenReturn(Optional.empty());

    // act & assert
    assertThrows(ProductDoesNotExistsException.class, () -> storageProductService.getById(productId));
    verify(productRepository, times(1)).findById(productId);
  }

  @Test
  public void test_getById_withNullId_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> storageProductService.getById(null));
  }

  @Test
  public void test_create_withNullProduct_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> storageProductService.create(null));
  }

  @Test
  public void test_create_whenProductAlreadyExists_throwsProductAlreadyExistsException() {
    // arrange
    Product inputProduct = new Product();
    inputProduct.setName("Already Exists");

    Category category = new Category();
    category.setName("Category");
    inputProduct.setCategory(category);

    Product existingProduct = new Product();
    existingProduct.setId(inputProduct.getId());

    when(productRepository.findById(any(UUID.class))).thenReturn(Optional.of(existingProduct));

    // act & assert
    assertThrows(ProductAlreadyExistsException.class, () -> storageProductService.create(inputProduct));
  }

  @Test
  public void test_create_whenCategoryExists_savesProductSuccessfully() throws BaseException {
    // arrange
    Product inputProduct = new Product();
    inputProduct.setName("New Product");
    inputProduct.setPrice(99.9);

    Category category = new Category();
    category.setName("Existing Category");
    inputProduct.setCategory(category);

    when(productRepository.findById(any(UUID.class))).thenReturn(Optional.empty());
    when(categoryService.getById(any(UUID.class))).thenReturn(category);
    when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

    // act
    Product result = storageProductService.create(inputProduct);

    // assert
    assertNotNull(result);
    assertEquals("New Product", result.getName());
    assertNotNull(result.getId());
    assertEquals(category, result.getCategory());
    verify(categoryService, times(1)).getById(any(UUID.class));
    verify(categoryService, never()).create(any(Category.class));
    verify(productRepository, times(1)).save(any(Product.class));
  }

  @Test
  public void test_create_whenCategoryDoesNotExist_createsCategoryAndSavesProductSuccessfully() throws BaseException {
    // arrange
    Product inputProduct = new Product();
    inputProduct.setName("New Product");
    inputProduct.setPrice(99.9);

    Category category = new Category();
    category.setName("New Category");
    inputProduct.setCategory(category);

    Category createdCategory = new Category();
    createdCategory.setId(UUID.randomUUID());
    createdCategory.setName("New Category");

    when(productRepository.findById(any(UUID.class))).thenReturn(Optional.empty());
    when(categoryService.getById(any(UUID.class))).thenThrow(new CategoryDoesNotExistsException(UUID.randomUUID()));
    when(categoryService.create(any(Category.class))).thenReturn(createdCategory);
    when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

    // act
    Product result = storageProductService.create(inputProduct);

    // assert
    assertNotNull(result);
    assertEquals("New Product", result.getName());
    assertEquals(createdCategory, result.getCategory());
    verify(categoryService, times(1)).getById(any(UUID.class));
    verify(categoryService, times(1)).create(any(Category.class));
    verify(productRepository, times(1)).save(any(Product.class));
  }

  @Test
  public void test_create_withNullCategory_throwsNullPointerException() {
    // arrange
    Product inputProduct = new Product();
    inputProduct.setName("No Category");
    inputProduct.setCategory(null);

    when(productRepository.findById(any(UUID.class))).thenReturn(Optional.empty());

    // act & assert
    assertThrows(NullPointerException.class, () -> storageProductService.create(inputProduct));
  }

  @Test
  public void test_update_withNullProduct_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> storageProductService.update(UUID.randomUUID(), null));
  }

  @Test
  public void test_update_withNullId_throwsNullPointerException() {
    // arrange
    Product product = new Product();
    product.setId(UUID.randomUUID());

    // act & assert
    assertThrows(NullPointerException.class, () -> storageProductService.update(null, product));
  }

  @Test
  public void test_update_whenProductExists_returnsUpdatedProduct() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    Product product = new Product();
    product.setId(productId);
    product.setName("Updated Name");

    when(productRepository.findById(productId)).thenReturn(Optional.of(product));
    when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

    // act
    Product result = storageProductService.update(productId, product);

    // assert
    assertNotNull(result);
    assertEquals("Updated Name", result.getName());
    verify(productRepository, times(1)).findById(productId);
    verify(productRepository, times(1)).save(product);
  }

  @Test
  public void test_update_whenProductDoesNotExist_throwsProductDoesNotExistsException() {
    // arrange
    UUID productId = UUID.randomUUID();
    Product product = new Product();
    product.setId(productId);

    when(productRepository.findById(productId)).thenReturn(Optional.empty());

    // act & assert
    assertThrows(ProductDoesNotExistsException.class, () -> storageProductService.update(productId, product));
    verify(productRepository, times(1)).findById(productId);
    verify(productRepository, never()).save(any(Product.class));
  }

  @Test
  public void test_patch_withNullProduct_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> storageProductService.patch(UUID.randomUUID(), null));
  }

  @Test
  public void test_patch_withNullId_throwsNullPointerException() {
    // arrange
    Product product = new Product();
    product.setId(UUID.randomUUID());

    // act & assert
    assertThrows(NullPointerException.class, () -> storageProductService.patch(null, product));
  }

  @Test
  public void test_patch_whenProductExists_returnsPatchedProduct() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    Product product = new Product();
    product.setId(productId);
    product.setName("Patched Name");

    when(productRepository.findById(productId)).thenReturn(Optional.of(product));
    when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

    // act
    Product result = storageProductService.patch(productId, product);

    // assert
    assertNotNull(result);
    assertEquals("Patched Name", result.getName());
    verify(productRepository, times(1)).findById(productId);
    verify(productRepository, times(1)).save(product);
  }

  @Test
  public void test_patch_whenProductDoesNotExist_throwsProductDoesNotExistsException() {
    // arrange
    UUID productId = UUID.randomUUID();
    Product product = new Product();
    product.setId(productId);

    when(productRepository.findById(productId)).thenReturn(Optional.empty());

    // act & assert
    assertThrows(ProductDoesNotExistsException.class, () -> storageProductService.patch(productId, product));
    verify(productRepository, times(1)).findById(productId);
    verify(productRepository, never()).save(any(Product.class));
  }

  @Test
  public void test_delete_withNullId_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> storageProductService.delete(null));
  }

  @Test
  public void test_delete_whenProductDoesNotExist_throwsProductDoesNotExistsException() {
    // arrange
    UUID productId = UUID.randomUUID();
    when(productRepository.findById(productId)).thenReturn(Optional.empty());

    // act & assert
    assertThrows(ProductDoesNotExistsException.class, () -> storageProductService.delete(productId));
    verify(productRepository, times(1)).findById(productId);
    verify(productRepository, never()).deleteById(any(UUID.class));
    verify(productRepository, never()).save(any(Product.class));
  }

  @Test
  public void test_delete_whenProductIsActive_setsStateToInactiveAndSaves() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    Product product = new Product();
    product.setId(productId);
    product.setState(State.ACTIVE);

    when(productRepository.findById(productId)).thenReturn(Optional.of(product));
    when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

    // act
    Product result = storageProductService.delete(productId);

    // assert
    assertNotNull(result);
    assertEquals(State.INACTIVE, result.getState());
    assertNotNull(result.getUpdatedAt());
    verify(productRepository, times(1)).findById(productId);
    verify(productRepository, times(1)).save(product);
    verify(productRepository, never()).deleteById(any(UUID.class));
  }

  @Test
  public void test_delete_whenProductIsInactive_deletesProductFromDatabase() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    Product product = new Product();
    product.setId(productId);
    product.setState(State.INACTIVE);

    when(productRepository.findById(productId)).thenReturn(Optional.of(product));

    // act
    Product result = storageProductService.delete(productId);

    // assert
    assertNotNull(result);
    assertEquals(product, result);
    verify(productRepository, times(1)).findById(productId);
    verify(productRepository, times(1)).deleteById(productId);
    verify(productRepository, never()).save(any(Product.class));
  }
}