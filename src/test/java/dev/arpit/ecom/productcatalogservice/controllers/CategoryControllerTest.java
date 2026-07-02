package dev.arpit.ecom.productcatalogservice.controllers;

import dev.arpit.ecom.productcatalogservice.dtos.*;
import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.exceptions.CategoryDoesNotExistsException;
import dev.arpit.ecom.productcatalogservice.exceptions.ErrorCode;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import dev.arpit.ecom.productcatalogservice.models.State;
import dev.arpit.ecom.productcatalogservice.services.ICategoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class CategoryControllerTest {
  @Autowired
  private CategoryController categoryController;

  @MockBean
  private ICategoryService categoryService;

  @Test
  public void test_getAllCategories_withValidList_returnsCategoriesListSuccessfully() {
    // arrange
    Random random = new Random();
    List<Category> categories = new ArrayList<>();
    List<CategoryResponseDTO> categoryResponseDTOS = new ArrayList<>();

    for(int i = 0; i < 5; i++) {
      UUID categoryId = UUID.randomUUID();
      State categoryState = random.nextBoolean() ? State.ACTIVE : State.INACTIVE;

      Category category = new Category();
      category.setId(categoryId);
      category.setName("Category " + i);
      category.setDescription("Category Description " + i);
      category.setState(categoryState);

      CategoryResponseDTO categoryResponseDTO = new CategoryResponseDTO();
      categoryResponseDTO.setId(category.getId());
      categoryResponseDTO.setName(category.getName());
      categoryResponseDTO.setDescription(category.getDescription());
      categoryResponseDTO.setState(category.getState().toString());

      List<Product> products = new ArrayList<>();
      List<CategoryProductResponseDTO> categoryProductResponseDTOS = new ArrayList<>();

      for(int j = 0; j < 5; j++) {
        UUID productId = UUID.randomUUID();
        double productPrice = random.nextDouble() * 100;
        State productState = random.nextBoolean() ? State.ACTIVE : State.INACTIVE;

        Product product = new Product();
        product.setId(productId);
        product.setName("Product " + j);
        product.setDescription("Product Description " + j);
        product.setPrice(productPrice);
        product.setState(productState);
        product.setCategory(category);

        CategoryProductResponseDTO categoryProductResponseDTO = new CategoryProductResponseDTO();
        categoryProductResponseDTO.setId(product.getId());
        categoryProductResponseDTO.setName(product.getName());
        categoryProductResponseDTO.setDescription(product.getDescription());
        categoryProductResponseDTO.setPrice(product.getPrice());
        categoryProductResponseDTO.setState(product.getState().toString());

        products.add(product);
        categoryProductResponseDTOS.add(categoryProductResponseDTO);
      }

      category.setProducts(products);
      categoryResponseDTO.setProducts(categoryProductResponseDTOS);

      categories.add(category);
      categoryResponseDTOS.add(categoryResponseDTO);
    }

    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.FETCHED_ALL_CATEGORIES.addCustomParam(categories.size()));
    responseMetaDTO.setDisplayMessage(DisplayMessage.FETCHED_ALL_CATEGORIES);
    ResponseDTO<List<CategoryResponseDTO>> responseDTO = new ResponseDTO<>();
    responseDTO.setData(categoryResponseDTOS);
    responseDTO.setMeta(responseMetaDTO);

    ResponseEntity<ResponseDTO<List<CategoryResponseDTO>>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );

    when(categoryService.getAll()).thenReturn(categories);

    // act
    ResponseEntity<ResponseDTO<List<CategoryResponseDTO>>> actualResponseEntity = categoryController.getAllCategories();

    // assert
    assertNotNull(actualResponseEntity);
    assertEquals(responseEntity.getStatusCode(), actualResponseEntity.getStatusCode());
    assertNotNull(actualResponseEntity.getBody());
    ResponseDTO<List<CategoryResponseDTO>> actualResponseDTO = actualResponseEntity.getBody();
    assertNotNull(actualResponseDTO);
    assertEquals(responseDTO.getMeta().getErrorCode(), actualResponseDTO.getMeta().getErrorCode());
    assertEquals(responseDTO.getMeta().getMessage(), actualResponseDTO.getMeta().getMessage());
    assertEquals(responseDTO.getMeta().getDisplayMessage(), actualResponseDTO.getMeta().getDisplayMessage());
    assertNotNull(actualResponseDTO.getData());
    assertEquals(responseDTO.getData().size(), actualResponseDTO.getData().size());
    for(int i = 0; i < responseDTO.getData().size(); i++) {
      CategoryResponseDTO expectedCategoryResponseDTO = responseDTO.getData().get(i);
      CategoryResponseDTO actualCategoryResponseDTO = actualResponseDTO.getData().get(i);

      assertEquals(expectedCategoryResponseDTO.getId(), actualCategoryResponseDTO.getId());
      assertEquals(expectedCategoryResponseDTO.getName(), actualCategoryResponseDTO.getName());
      assertEquals(expectedCategoryResponseDTO.getDescription(), actualCategoryResponseDTO.getDescription());
      assertEquals(expectedCategoryResponseDTO.getState(), actualCategoryResponseDTO.getState());
      assertNotNull(actualCategoryResponseDTO.getProducts());
      assertEquals(expectedCategoryResponseDTO.getProducts().size(), actualCategoryResponseDTO.getProducts().size());

      for(int j = 0; j < expectedCategoryResponseDTO.getProducts().size(); j++) {
        CategoryProductResponseDTO expectedCategoryProductResponseDTO = expectedCategoryResponseDTO.getProducts().get(j);
        CategoryProductResponseDTO actualCategoryProductResponseDTO = actualCategoryResponseDTO.getProducts().get(j);

        assertEquals(expectedCategoryProductResponseDTO.getId(), actualCategoryProductResponseDTO.getId());
        assertEquals(expectedCategoryProductResponseDTO.getName(), actualCategoryProductResponseDTO.getName());
        assertEquals(expectedCategoryProductResponseDTO.getDescription(), actualCategoryProductResponseDTO.getDescription());
        assertEquals(expectedCategoryProductResponseDTO.getPrice(), actualCategoryProductResponseDTO.getPrice());
        assertEquals(expectedCategoryProductResponseDTO.getState(), actualCategoryProductResponseDTO.getState());
      }
    }
  }

  @Test
  public void test_getAllCategories_withEmptyList_returnsHttpNotFoundResponseSuccessfully() {
    // arrange
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
    responseMetaDTO.setMessage(Message.NO_CATEGORIES_FOUND);
    responseMetaDTO.setDisplayMessage(DisplayMessage.NO_CATEGORIES_FOUND);
    ResponseDTO<List<CategoryResponseDTO>> responseDTO = new ResponseDTO<>();
    responseDTO.setMeta(responseMetaDTO);

    ResponseEntity<ResponseDTO<List<CategoryResponseDTO>>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.NOT_FOUND
    );

    when(categoryService.getAll()).thenReturn(List.of());

    // act
    ResponseEntity<ResponseDTO<List<CategoryResponseDTO>>> actualResponseEntity = categoryController.getAllCategories();

    // assert
    assertNotNull(actualResponseEntity);
    assertEquals(responseEntity.getStatusCode(), actualResponseEntity.getStatusCode());
    assertNotNull(actualResponseEntity.getBody());
    ResponseDTO<List<CategoryResponseDTO>> actualResponseDTO = actualResponseEntity.getBody();
    assertNotNull(actualResponseDTO);
    assertEquals(responseDTO.getMeta().getErrorCode(), actualResponseDTO.getMeta().getErrorCode());
    assertEquals(responseDTO.getMeta().getMessage(), actualResponseDTO.getMeta().getMessage());
    assertEquals(responseDTO.getMeta().getDisplayMessage(), actualResponseDTO.getMeta().getDisplayMessage());
    assertNull(actualResponseDTO.getData());
  }

  @Test
  public void test_getCategoryById_withValidId_returnsCategorySuccessfully() throws BaseException {
    // arrange
    UUID categoryId = UUID.randomUUID();
    State categoryState = State.ACTIVE;

    Category category = new Category();
    CategoryResponseDTO categoryResponseDTO = new CategoryResponseDTO();

    category.setId(categoryId);
    category.setName("Category");
    category.setDescription("Category Description");
    category.setState(categoryState);

    categoryResponseDTO.setId(category.getId());
    categoryResponseDTO.setName(category.getName());
    categoryResponseDTO.setDescription(category.getDescription());
    categoryResponseDTO.setState(category.getState().toString());

    List<Product> products = new ArrayList<>();
    List<CategoryProductResponseDTO> categoryProductResponseDTOS = new ArrayList<>();

    for(int i = 0; i < 5; i++) {
      Product product = new Product();
      CategoryProductResponseDTO categoryProductResponseDTO = new CategoryProductResponseDTO();

      product.setId(UUID.randomUUID());
      product.setName("Product " + (i + 1));
      product.setDescription("Product Description " + (i + 1));
      product.setPrice(100.00 * (i + 1));
      product.setState(State.ACTIVE);
      product.setCategory(category);
      products.add(product);

      categoryProductResponseDTO.setId(product.getId());
      categoryProductResponseDTO.setName(product.getName());
      categoryProductResponseDTO.setDescription(product.getDescription());
      categoryProductResponseDTO.setPrice(product.getPrice());
      categoryProductResponseDTO.setState(product.getState().toString());
      categoryProductResponseDTOS.add(categoryProductResponseDTO);
    }

    category.setProducts(products);
    categoryResponseDTO.setProducts(categoryProductResponseDTOS);

    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.CATEGORY_FETCHED.addCustomParam(category.getId()));
    responseMetaDTO.setDisplayMessage(DisplayMessage.CATEGORY_FETCHED);
    ResponseDTO<CategoryResponseDTO> responseDTO = new ResponseDTO<>();
    responseDTO.setData(categoryResponseDTO);
    responseDTO.setMeta(responseMetaDTO);

    ResponseEntity<ResponseDTO<CategoryResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );

    when(categoryService.getById(categoryId)).thenReturn(category);

    // act
    ResponseEntity<ResponseDTO<CategoryResponseDTO>> actualResponseEntity = categoryController.getCategoryById(categoryId);

    // assert
    assertNotNull(actualResponseEntity);
    assertEquals(responseEntity.getStatusCode(), actualResponseEntity.getStatusCode());
    ResponseDTO<CategoryResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    assertNotNull(actualResponseDTO);
    assertEquals(responseDTO.getMeta().getErrorCode(), actualResponseDTO.getMeta().getErrorCode());
    assertEquals(responseDTO.getMeta().getMessage(), actualResponseDTO.getMeta().getMessage());
    assertEquals(responseDTO.getMeta().getDisplayMessage(), actualResponseDTO.getMeta().getDisplayMessage());
    assertNotNull(actualResponseDTO.getData());
    CategoryResponseDTO actualCategoryResponseDTO = actualResponseDTO.getData();
    assertEquals(responseDTO.getData().getId(), actualCategoryResponseDTO.getId());
    assertEquals(responseDTO.getData().getName(), actualCategoryResponseDTO.getName());
    assertEquals(responseDTO.getData().getDescription(), actualCategoryResponseDTO.getDescription());
    assertEquals(responseDTO.getData().getState(), actualCategoryResponseDTO.getState());
    assertEquals(responseDTO.getData().getProducts().size(), actualCategoryResponseDTO.getProducts().size());
    for(int i = 0; i < responseDTO.getData().getProducts().size(); i++) {
      CategoryProductResponseDTO expectedCategoryProductResponseDTO = responseDTO.getData().getProducts().get(i);
      CategoryProductResponseDTO actualCategoryProductResponseDTO = actualCategoryResponseDTO.getProducts().get(i);

      assertEquals(expectedCategoryProductResponseDTO.getId(), actualCategoryProductResponseDTO.getId());
      assertEquals(expectedCategoryProductResponseDTO.getName(), actualCategoryProductResponseDTO.getName());
      assertEquals(expectedCategoryProductResponseDTO.getDescription(), actualCategoryProductResponseDTO.getDescription());
      assertEquals(expectedCategoryProductResponseDTO.getPrice(), actualCategoryProductResponseDTO.getPrice());
      assertEquals(expectedCategoryProductResponseDTO.getState(), actualCategoryProductResponseDTO.getState());
    }
  }

  @Test
  public void test_getCategoryById_withInvalidId_throwsCategoryDoesNotExistException() throws BaseException {
    // arrange
    UUID categoryId = UUID.randomUUID();

    when(categoryService.getById(categoryId)).thenThrow(CategoryDoesNotExistsException.class);

    // act and assert
    assertThrows(CategoryDoesNotExistsException.class, () -> categoryController.getCategoryById(categoryId));
  }

  @Test
  public void test_getCategoryById_withNullId_returnsHttpBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
    responseMetaDTO.setMessage(Message.NULL_CATEGORY_ID);
    responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_CATEGORY_ID);
    ResponseDTO<CategoryResponseDTO> responseDTO = new ResponseDTO<>();
    responseDTO.setMeta(responseMetaDTO);

    ResponseEntity<ResponseDTO<CategoryResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<CategoryResponseDTO>> actualResponseEntity = categoryController.getCategoryById(null);

    // assert
    assertNotNull(actualResponseEntity);
    assertEquals(responseEntity.getStatusCode(), actualResponseEntity.getStatusCode());
    ResponseDTO<CategoryResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    assertNotNull(actualResponseDTO);
    assertEquals(responseDTO.getMeta().getErrorCode(), actualResponseDTO.getMeta().getErrorCode());
    assertEquals(responseDTO.getMeta().getMessage(), actualResponseDTO.getMeta().getMessage());
    assertEquals(responseDTO.getMeta().getDisplayMessage(), actualResponseDTO.getMeta().getDisplayMessage());
    assertNull(actualResponseDTO.getData());
  }

}