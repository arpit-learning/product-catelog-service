package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.exceptions.CategoryAlreadyExistsException;
import dev.arpit.ecom.productcatalogservice.exceptions.CategoryDoesNotExistsException;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.repositories.CategoryRepository;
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
class StorageCategoryServiceTest {

  @InjectMocks
  private StorageCategoryService storageCategoryService;

  @Mock
  private CategoryRepository categoryRepository;

  @Test
  public void test_getAll_withCategoriesList_returnsCategoriesList() {
    // arrange
    List<Category> mockCategories = new ArrayList<>();
    for (int i = 0; i < 2; i++) {
      Category category = new Category();
      category.setId(UUID.randomUUID());
      category.setName("Category " + i);
      category.setDescription("Description " + i);
      mockCategories.add(category);
    }

    when(categoryRepository.findAll()).thenReturn(mockCategories);

    // act
    List<Category> result = storageCategoryService.getAll();

    // assert
    assertNotNull(result);
    assertEquals(2, result.size());
    for (int i = 0; i < 2; i++) {
      assertEquals(mockCategories.get(i).getId(), result.get(i).getId());
      assertEquals(mockCategories.get(i).getName(), result.get(i).getName());
      assertEquals(mockCategories.get(i).getDescription(), result.get(i).getDescription());
    }
    verify(categoryRepository, times(1)).findAll();
  }

  @Test
  public void test_getAll_withEmptyList_returnsEmptyList() {
    // arrange
    when(categoryRepository.findAll()).thenReturn(new ArrayList<>());

    // act
    List<Category> result = storageCategoryService.getAll();

    // assert
    assertNotNull(result);
    assertTrue(result.isEmpty());
    verify(categoryRepository, times(1)).findAll();
  }

  @Test
  public void test_getById_withValidId_returnsCategory() throws BaseException {
    // arrange
    UUID categoryId = UUID.randomUUID();
    Category mockCategory = new Category();
    mockCategory.setId(categoryId);
    mockCategory.setName("Test Category");
    mockCategory.setDescription("Test Description");

    when(categoryRepository.findById(categoryId)).thenReturn(Optional.of(mockCategory));

    // act
    Category result = storageCategoryService.getById(categoryId);

    // assert
    assertNotNull(result);
    assertEquals(categoryId, result.getId());
    assertEquals("Test Category", result.getName());
    assertEquals("Test Description", result.getDescription());
    verify(categoryRepository, times(1)).findById(categoryId);
  }

  @Test
  public void test_getById_withInvalidId_throwsCategoryDoesNotExistsException() {
    // arrange
    UUID categoryId = UUID.randomUUID();
    when(categoryRepository.findById(categoryId)).thenReturn(Optional.empty());

    // act & assert
    assertThrows(CategoryDoesNotExistsException.class, () -> storageCategoryService.getById(categoryId));
    verify(categoryRepository, times(1)).findById(categoryId);
  }

  @Test
  public void test_getById_withNullId_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> storageCategoryService.getById(null));
  }

  @Test
  public void test_create_withNullCategory_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> storageCategoryService.create(null));
  }

  @Test
  public void test_create_whenCategoryAlreadyExists_throwsCategoryAlreadyExistsException() {
    // arrange
    UUID categoryId = UUID.randomUUID();
    Category inputCategory = new Category();
    inputCategory.setId(categoryId);
    inputCategory.setName("New Category");

    Category existingCategory = new Category();
    existingCategory.setId(categoryId);

    when(categoryRepository.findById(categoryId)).thenReturn(Optional.of(existingCategory));

    // act & assert
    assertThrows(CategoryAlreadyExistsException.class, () -> storageCategoryService.create(inputCategory));
    verify(categoryRepository, times(1)).findById(categoryId);
    verify(categoryRepository, never()).save(any(Category.class));
  }

  @Test
  public void test_create_whenCategoryDoesNotExist_savesCategorySuccessfully() throws BaseException {
    // arrange
    UUID categoryId = UUID.randomUUID();
    Category inputCategory = new Category();
    inputCategory.setId(categoryId);
    inputCategory.setName("New Category");
    inputCategory.setDescription("New Description");

    when(categoryRepository.findById(categoryId)).thenReturn(Optional.empty());
    when(categoryRepository.save(any(Category.class))).thenAnswer(invocation -> invocation.getArgument(0));

    // act
    Category result = storageCategoryService.create(inputCategory);

    // assert
    assertNotNull(result);
    assertEquals(categoryId, result.getId());
    assertEquals("New Category", result.getName());
    assertEquals("New Description", result.getDescription());
    verify(categoryRepository, times(1)).findById(categoryId);
    verify(categoryRepository, times(1)).save(inputCategory);
  }
}