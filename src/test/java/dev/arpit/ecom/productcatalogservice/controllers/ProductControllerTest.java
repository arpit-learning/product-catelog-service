package dev.arpit.ecom.productcatalogservice.controllers;

import dev.arpit.ecom.productcatalogservice.dtos.*;
import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.exceptions.ErrorCode;
import dev.arpit.ecom.productcatalogservice.exceptions.ProductAlreadyExistsException;
import dev.arpit.ecom.productcatalogservice.exceptions.ProductDoesNotExistsException;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import dev.arpit.ecom.productcatalogservice.models.State;
import dev.arpit.ecom.productcatalogservice.services.IProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@SpringBootTest
class ProductControllerTest {

  @Autowired
  private ProductController productController;

  // arrange
  @MockBean
  @Qualifier("storage")
  private IProductService productService;

  @Test
  public void test_getAllProducts_with_nonEmptyProductsList_returnsProductsSuccessfully() {
    // arrange
    Random random = new Random();
    ResponseDTO<List<ProductResponseDTO>> responseDto = new ResponseDTO<>();
    List<ProductResponseDTO> productResponseDTOList = new ArrayList<>();
    List<Product> productList = new ArrayList<>();

    for(int i = 0; i < 5; i++) {
      UUID productId = UUID.randomUUID();
      UUID productCategoryId = UUID.randomUUID();
      Double price = random.nextDouble() * 10000;
      State state = random.nextBoolean() ? State.ACTIVE : State.INACTIVE;
      State categoryState = random.nextBoolean() ? State.ACTIVE : State.INACTIVE;

      ProductResponseDTO productResponseDTO = new ProductResponseDTO();
      productResponseDTO.setId(productId);
      productResponseDTO.setName("Name " + i);
      productResponseDTO.setDescription("Description " + i);
      productResponseDTO.setPrice(price);
      productResponseDTO.setState(state.toString());
      productResponseDTO.setImageUrl("https://abc.xyz/image=" + i);

      ProductCategoryResponseDTO productCategoryResponseDTO = new ProductCategoryResponseDTO();
      productCategoryResponseDTO.setId(productCategoryId);
      productCategoryResponseDTO.setName("Category Name " + i);
      productCategoryResponseDTO.setDescription("Category Description " + i);
      productCategoryResponseDTO.setState(categoryState.toString());
      productResponseDTO.setCategory(productCategoryResponseDTO);

      productResponseDTOList.add(productResponseDTO);

      Product product = new Product();
      product.setId(productId);
      product.setName("Name " + i);
      product.setDescription("Description " + i);
      product.setPrice(price);
      product.setState(state);
      product.setImageUrl("https://abc.xyz/image=" + i);

      Category category = new Category();
      category.setId(productCategoryId);
      category.setName("Category Name " + i);
      category.setDescription("Category Description " + i);
      category.setState(categoryState);
      product.setCategory(category);

      productList.add(product);
    }

    ResponseMetaDTO responseMetaDto = new ResponseMetaDTO();
    responseMetaDto.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDto.setMessage(Message.FETCHED_ALL_PRODUCTS);
    responseMetaDto.setDisplayMessage(DisplayMessage.FETCHED_ALL_PRODUCTS);

    responseDto.setData(productResponseDTOList);
    responseDto.setMeta(responseMetaDto);
    ResponseEntity<ResponseDTO<List<ProductResponseDTO>>> responseEntity = new ResponseEntity<>(
        responseDto,
        HttpStatus.OK
    );

    when(productService.getAll()).thenReturn(productList);

    // act
    ResponseEntity<ResponseDTO<List<ProductResponseDTO>>> actualResponseEntity = productController.getAllProducts();

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<List<ProductResponseDTO>> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertNotNull(actualResponseDTO);
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    List<ProductResponseDTO> actualProductResponseDTOList = actualResponseDTO.getData();
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertNotNull(actualProductResponseDTOList);
    for (int i = 0; i < actualProductResponseDTOList.size(); i++) {
      ProductResponseDTO productResponseDTO = productResponseDTOList.get(i);
      ProductResponseDTO actualProductResponseDto = actualProductResponseDTOList.get(i);
      ProductCategoryResponseDTO productCategoryResponseDTO = productResponseDTO.getCategory();
      ProductCategoryResponseDTO actualProductCategoryResponseDto = actualProductResponseDto.getCategory();

      assertNotNull(actualProductResponseDto);
      assertEquals(productResponseDTO.getId(), actualProductResponseDto.getId());
      assertEquals(productResponseDTO.getName(), actualProductResponseDto.getName());
      assertEquals(productResponseDTO.getDescription(), actualProductResponseDto.getDescription());
      assertEquals(productResponseDTO.getPrice(), actualProductResponseDto.getPrice());
      assertEquals(productResponseDTO.getImageUrl(), actualProductResponseDto.getImageUrl());
      assertEquals(productResponseDTO.getState(), actualProductResponseDto.getState());
      assertEquals(productCategoryResponseDTO.getId(), actualProductCategoryResponseDto.getId());
      assertEquals(productCategoryResponseDTO.getName(), actualProductCategoryResponseDto.getName());
      assertEquals(productCategoryResponseDTO.getDescription(), actualProductCategoryResponseDto.getDescription());
      assertEquals(productCategoryResponseDTO.getState(), actualProductCategoryResponseDto.getState());
    }
    assertNotNull(actualResponseMetaDTO);
    assertEquals(responseMetaDto.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDto.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDto.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_getAllProducts_with_emptyProductsList_returnsHTTPNotFoundResponseSuccessfully() {
    // arrange
    ResponseDTO<List<ProductResponseDTO>> responseDto = new ResponseDTO<>();
    ResponseMetaDTO responseMetaDto = new ResponseMetaDTO();
    responseMetaDto.setErrorCode(ErrorCode.FAILURE);
    responseMetaDto.setMessage(Message.NO_PRODUCTS_FOUND);
    responseMetaDto.setDisplayMessage(DisplayMessage.NO_PRODUCTS_FOUND);
    responseDto.setMeta(responseMetaDto);
    ResponseEntity<ResponseDTO<List<ProductResponseDTO>>> responseEntity = new ResponseEntity<>(
        responseDto,
        HttpStatus.NOT_FOUND
    );
    when(productService.getAll()).thenReturn(List.of());

    // act
    ResponseEntity<ResponseDTO<List<ProductResponseDTO>>> actualResponseEntity = productController.getAllProducts();

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<List<ProductResponseDTO>> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertNotNull(actualResponseDTO);
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    List<ProductResponseDTO> actualProductResponseDTOList = actualResponseDTO.getData();
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertNull(actualProductResponseDTOList);
    assertNotNull(actualResponseMetaDTO);
    assertEquals(responseMetaDto.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDto.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDto.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_getProductById_with_validId_returnsProductSuccessfully() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    UUID categoryId = UUID.randomUUID();

    ResponseDTO<ProductResponseDTO> responseDto = new ResponseDTO<>();

    ProductResponseDTO productResponseDTO = new ProductResponseDTO();
    productResponseDTO.setId(productId);
    productResponseDTO.setName("ABC");
    productResponseDTO.setDescription("XYZ");
    productResponseDTO.setPrice(1000D);
    productResponseDTO.setImageUrl("https://abc.xyz/tuv");
    productResponseDTO.setState("ACTIVE");

    ProductCategoryResponseDTO productCategoryResponseDTO = new ProductCategoryResponseDTO();
    productCategoryResponseDTO.setId(categoryId);
    productCategoryResponseDTO.setName("Category ABC");
    productCategoryResponseDTO.setDescription("Category XYZ");
    productCategoryResponseDTO.setState("ACTIVE");
    productResponseDTO.setCategory(productCategoryResponseDTO);

    ResponseMetaDTO responseMetaDto = new ResponseMetaDTO();
    responseMetaDto.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDto.setMessage(Message.PRODUCT_FETCHED.addCustomParam(productId));
    responseMetaDto.setDisplayMessage(DisplayMessage.PRODUCT_FETCHED);

    responseDto.setData(productResponseDTO);
    responseDto.setMeta(responseMetaDto);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDto,
        HttpStatus.OK
    );


    Product product = new Product();
    product.setId(productId);
    product.setName("ABC");
    product.setDescription("XYZ");
    product.setPrice(1000D);
    product.setImageUrl("https://abc.xyz/tuv");
    product.setState(State.ACTIVE);

    Category category = new Category();
    category.setId(categoryId);
    category.setName("Category ABC");
    category.setDescription("Category XYZ");
    category.setState(State.ACTIVE);
    product.setCategory(category);

    when(productService.getById(productId)).thenReturn(product);

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.getProductById(productId);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();

    // assert
    assertNotNull(actualResponseEntity);
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDto = actualResponseDTO.getData();
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    ProductCategoryResponseDTO actualProductCategoryResponseDto = actualProductResponseDto.getCategory();
    assertNotNull(actualProductResponseDto);
    assertNotNull(actualResponseMetaDTO);
    assertEquals(responseMetaDto.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDto.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDto.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
    assertEquals(productResponseDTO.getId(), actualProductResponseDto.getId());
    assertEquals(productResponseDTO.getName(), actualProductResponseDto.getName());
    assertEquals(productResponseDTO.getDescription(), actualProductResponseDto.getDescription());
    assertEquals(productResponseDTO.getPrice(), actualProductResponseDto.getPrice());
    assertEquals(productResponseDTO.getImageUrl(), actualProductResponseDto.getImageUrl());
    assertEquals(productResponseDTO.getState(), actualProductResponseDto.getState());
    assertEquals(productCategoryResponseDTO.getId(), actualProductCategoryResponseDto.getId());
    assertEquals(productCategoryResponseDTO.getName(), actualProductCategoryResponseDto.getName());
    assertEquals(productCategoryResponseDTO.getDescription(), actualProductCategoryResponseDto.getDescription());
    assertEquals(productCategoryResponseDTO.getState(), actualProductCategoryResponseDto.getState());
  }

  @Test
  public void test_getProductById_with_invalidId_throwsProductDoesNotExistException() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();

    when(productService.getById(productId)).thenThrow(ProductDoesNotExistsException.class);

    // act and assert
    assertThrows(ProductDoesNotExistsException.class, () -> productController.getProductById(productId));
  }

  @Test
  public void test_getProductById_with_nullId_returnsHTTPBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    UUID productId = null;

    ResponseDTO<ProductResponseDTO> responseDto = new ResponseDTO<>();

    ResponseMetaDTO responseMetaDto = new ResponseMetaDTO();
    responseMetaDto.setErrorCode(ErrorCode.FAILURE);
    responseMetaDto.setMessage(Message.NULL_PRODUCT_ID);
    responseMetaDto.setDisplayMessage(DisplayMessage.NULL_PRODUCT_ID);

    responseDto.setMeta(responseMetaDto);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDto,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.getProductById(productId);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();

    // assert
    assertNotNull(actualResponseEntity);
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDto = actualResponseDTO.getData();
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertNull(actualProductResponseDto);
    assertNotNull(actualResponseMetaDTO);
    assertEquals(responseMetaDto.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDto.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDto.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_createProduct_with_validRequestBody_returnsCreatedProductSuccessfully() throws BaseException {
    // arrange
    ProductRequestDTO productRequestDTO = new ProductRequestDTO();
    productRequestDTO.setName("Product A");
    productRequestDTO.setDescription("Product Description A");
    productRequestDTO.setPrice(10000D);
    productRequestDTO.setImageUrl("https://abc.xyz/i=tuv");
    productRequestDTO.setState("ACTIVE");
    ProductCategoryRequestDTO productCategoryRequestDTO = new ProductCategoryRequestDTO();
    productCategoryRequestDTO.setName("Product Category A");
    productCategoryRequestDTO.setDescription("Product Category Description A");
    productCategoryRequestDTO.setState("ACTIVE");
    productRequestDTO.setCategory(productCategoryRequestDTO);

    UUID productId = UUID.randomUUID();
    UUID categoryId = UUID.randomUUID();
    ResponseDTO<ProductResponseDTO> responseDto = new ResponseDTO<>();
    ProductResponseDTO productResponseDTO = new ProductResponseDTO();
    productResponseDTO.setId(productId);
    productResponseDTO.setName("Product A");
    productResponseDTO.setDescription("Product Description A");
    productResponseDTO.setPrice(10000D);
    productResponseDTO.setImageUrl("https://abc.xyz/i=tuv");
    productResponseDTO.setState("ACTIVE");
    ProductCategoryResponseDTO productCategoryResponseDTO = new ProductCategoryResponseDTO();
    productCategoryResponseDTO.setId(categoryId);
    productCategoryResponseDTO.setName("Product Category A");
    productCategoryResponseDTO.setDescription("Product Category Description A");
    productCategoryResponseDTO.setState("ACTIVE");
    productResponseDTO.setCategory(productCategoryResponseDTO);
    responseDto.setData(productResponseDTO);
    ResponseMetaDTO responseMetaDto = new ResponseMetaDTO();
    responseMetaDto.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDto.setMessage(Message.PRODUCT_CREATED);
    responseMetaDto.setDisplayMessage(DisplayMessage.PRODUCT_CREATED);
    responseDto.setMeta(responseMetaDto);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDto,
        HttpStatus.CREATED
    );

    Product product = new Product();
    product.setId(productId);
    product.setName("Product A");
    product.setDescription("Product Description A");
    product.setPrice(10000D);
    product.setImageUrl("https://abc.xyz/i=tuv");
    product.setState(State.ACTIVE);
    Category category = new Category();
    category.setId(categoryId);
    category.setName("Product Category A");
    category.setDescription("Product Category Description A");
    category.setState(State.ACTIVE);
    product.setCategory(category);

    when(productService.create(any(Product.class))).thenReturn(product);

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.createProduct(productRequestDTO);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertNotNull(actualResponseDTO);
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    ProductCategoryResponseDTO actualProductCategoryResponseDTO = actualProductResponseDTO.getCategory();
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(productResponseDTO.getId(), actualProductResponseDTO.getId());
    assertEquals(productResponseDTO.getName(), actualProductResponseDTO.getName());
    assertEquals(productResponseDTO.getDescription(), actualProductResponseDTO.getDescription());
    assertEquals(productResponseDTO.getPrice(), actualProductResponseDTO.getPrice());
    assertEquals(productResponseDTO.getImageUrl(), actualProductResponseDTO.getImageUrl());
    assertEquals(productResponseDTO.getState(), actualProductResponseDTO.getState());
    assertEquals(productCategoryResponseDTO.getId(), actualProductCategoryResponseDTO.getId());
    assertEquals(productCategoryResponseDTO.getName(), actualProductCategoryResponseDTO.getName());
    assertEquals(productCategoryResponseDTO.getDescription(), actualProductCategoryResponseDTO.getDescription());
    assertEquals(productCategoryResponseDTO.getState(), actualProductCategoryResponseDTO.getState());
    assertEquals(responseMetaDto.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDto.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDto.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_createProduct_with_alreadyExistProductRequestBody_throwsProductAlreadyExistsException() throws BaseException {
    // arrange
    ProductRequestDTO productRequestDTO = new ProductRequestDTO();
    productRequestDTO.setName("Product A");
    productRequestDTO.setDescription("Product Description A");
    productRequestDTO.setPrice(10000D);
    productRequestDTO.setImageUrl("https://abc.xyz/i=tuv");
    productRequestDTO.setState("ACTIVE");
    ProductCategoryRequestDTO productCategoryRequestDTO = new ProductCategoryRequestDTO();
    productCategoryRequestDTO.setName("Product Category A");
    productCategoryRequestDTO.setDescription("Product Category Description A");
    productCategoryRequestDTO.setState("ACTIVE");
    productRequestDTO.setCategory(productCategoryRequestDTO);

    when(productService.create(any(Product.class))).thenThrow(ProductAlreadyExistsException.class);

    // act and assert
    assertThrows(ProductAlreadyExistsException.class, () -> productController.createProduct(productRequestDTO));
  }

  @Test
  public void test_createProduct_with_nullRequestBody_returnsHTTPBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    ResponseDTO<ProductResponseDTO> responseDto = new ResponseDTO<>();
    ResponseMetaDTO responseMetaDto = new ResponseMetaDTO();
    responseMetaDto.setErrorCode(ErrorCode.FAILURE);
    responseMetaDto.setMessage(Message.NULL_PRODUCT_REQUEST_BODY);
    responseMetaDto.setDisplayMessage(DisplayMessage.NULL_PRODUCT_REQUEST_BODY);
    responseDto.setMeta(responseMetaDto);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDto,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.createProduct(null);

    // assert
    assertNotNull(actualResponseEntity);
    assertEquals(responseEntity.getStatusCode(), actualResponseEntity.getStatusCode());
    ResponseDTO<ProductResponseDTO> actualResponseDto = actualResponseEntity.getBody();
    assertNotNull(actualResponseDto);
    assertNull(actualResponseDto.getData());
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDto.getMeta();
    assertNotNull(actualResponseMetaDTO);
    assertEquals(responseMetaDto.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDto.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDto.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_updateProduct_with_validIDAndValidRequestBody_returnsUpdatedProductSuccessfully() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    UUID categoryId = UUID.randomUUID();
    ProductRequestDTO productRequestDTO = new ProductRequestDTO();
    productRequestDTO.setName("Product A");
    productRequestDTO.setDescription("Product Description A");
    productRequestDTO.setPrice(10000D);
    productRequestDTO.setImageUrl("https://abc.xyz?i=tuv");
    productRequestDTO.setState("ACTIVE");
    ProductCategoryRequestDTO productCategoryRequestDTO = new ProductCategoryRequestDTO();
    productCategoryRequestDTO.setName("Product Category A");
    productCategoryRequestDTO.setDescription("Product Category Description A");
    productCategoryRequestDTO.setState("ACTIVE");
    productRequestDTO.setCategory(productCategoryRequestDTO);

    Product product = new Product();
    product.setId(productId);
    product.setName("Product A");
    product.setDescription("Product Description A");
    product.setPrice(10000D);
    product.setImageUrl("https://abc.xyz?i=tuv");
    product.setState(State.ACTIVE);
    Category category = new Category();
    category.setId(categoryId);
    category.setName("Product Category A");
    category.setDescription("Product Category Description A");
    category.setState(State.ACTIVE);
    product.setCategory(category);

    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ProductResponseDTO productResponseDTO = new ProductResponseDTO();
    productResponseDTO.setId(productId);
    productResponseDTO.setName("Product A");
    productResponseDTO.setDescription("Product Description A");
    productResponseDTO.setPrice(10000D);
    productResponseDTO.setImageUrl("https://abc.xyz?i=tuv");
    productResponseDTO.setState("ACTIVE");
    ProductCategoryResponseDTO productCategoryResponseDTO = new ProductCategoryResponseDTO();
    productCategoryResponseDTO.setId(categoryId);
    productCategoryResponseDTO.setName("Product Category A");
    productCategoryResponseDTO.setDescription("Product Category Description A");
    productCategoryResponseDTO.setState("ACTIVE");
    productResponseDTO.setCategory(productCategoryResponseDTO);
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.PRODUCT_UPDATED);
    responseMetaDTO.setDisplayMessage(DisplayMessage.PRODUCT_UPDATED);
    responseDTO.setData(productResponseDTO);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );

    when(productService.update(eq(productId), any(Product.class))).thenReturn(product);

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.updateProduct(productId, productRequestDTO);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertEquals(productResponseDTO.getId(), actualProductResponseDTO.getId());
    assertEquals(productResponseDTO.getName(), actualProductResponseDTO.getName());
    assertEquals(productResponseDTO.getDescription(), actualProductResponseDTO.getDescription());
    assertEquals(productResponseDTO.getPrice(), actualProductResponseDTO.getPrice());
    assertEquals(productResponseDTO.getImageUrl(), actualProductResponseDTO.getImageUrl());
    assertEquals(productResponseDTO.getState(), actualProductResponseDTO.getState());
    ProductCategoryResponseDTO actualProductCategoryResponseDTO = actualProductResponseDTO.getCategory();
    assertEquals(productCategoryResponseDTO.getId(), actualProductCategoryResponseDTO.getId());
    assertEquals(productCategoryResponseDTO.getName(), actualProductCategoryResponseDTO.getName());
    assertEquals(productCategoryResponseDTO.getDescription(), actualProductCategoryResponseDTO.getDescription());
    assertEquals(productCategoryResponseDTO.getState(), actualProductCategoryResponseDTO.getState());
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_updateProduct_with_validIDAndNullRequestBody_returnsHTTPBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();

    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
    responseMetaDTO.setMessage(Message.NULL_PRODUCT_REQUEST_BODY);
    responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_REQUEST_BODY);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.updateProduct(productId, null);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertNull(actualProductResponseDTO);
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_updateProduct_with_invalidIDAndValidRequestBody_throwsProductDoesntExistException() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    ProductRequestDTO productRequestDTO = new ProductRequestDTO();
    productRequestDTO.setName("Product A");
    productRequestDTO.setDescription("Product Description A");
    productRequestDTO.setPrice(10000D);
    productRequestDTO.setImageUrl("https://abc.xyz?i=tuv");
    productRequestDTO.setState("ACTIVE");
    ProductCategoryRequestDTO productCategoryRequestDTO = new ProductCategoryRequestDTO();
    productCategoryRequestDTO.setName("Product Category A");
    productCategoryRequestDTO.setDescription("Product Category Description A");
    productCategoryRequestDTO.setState("ACTIVE");
    productRequestDTO.setCategory(productCategoryRequestDTO);

    when(productService.update(eq(productId), any(Product.class))).thenThrow(ProductDoesNotExistsException.class);

    // act and assert
    assertThrows(ProductDoesNotExistsException.class, () -> productController.updateProduct(productId, productRequestDTO));
  }

  @Test
  public void test_updateProduct_with_invalidIDAndNullRequestBody_returnsHTTPBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();

    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
    responseMetaDTO.setMessage(Message.NULL_PRODUCT_REQUEST_BODY);
    responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_REQUEST_BODY);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.updateProduct(productId, null);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertNull(actualProductResponseDTO);
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_updateProduct_with_nullIDAndValidRequestBody_returnsHTTPBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    ProductRequestDTO productRequestDTO = new ProductRequestDTO();
    productRequestDTO.setName("Product A");
    productRequestDTO.setDescription("Product Description A");
    productRequestDTO.setPrice(10000D);
    productRequestDTO.setImageUrl("https://abc.xyz?i=tuv");
    productRequestDTO.setState("ACTIVE");
    ProductCategoryRequestDTO productCategoryRequestDTO = new ProductCategoryRequestDTO();
    productCategoryRequestDTO.setName("Product Category A");
    productCategoryRequestDTO.setDescription("Product Category Description A");
    productCategoryRequestDTO.setState("ACTIVE");
    productRequestDTO.setCategory(productCategoryRequestDTO);

    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
    responseMetaDTO.setMessage(Message.NULL_PRODUCT_ID);
    responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_ID);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.updateProduct(null, productRequestDTO);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertNull(actualProductResponseDTO);
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_updateProduct_with_nullIDAndNullRequestBody_returnsHTTPBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
    responseMetaDTO.setMessage(Message.NULL_PRODUCT_ID);
    responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_ID);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.updateProduct(null, null);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertNull(actualProductResponseDTO);
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_patchProduct_with_validIDAndValidRequestBody_returnsPatchedProductSuccessfully() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    UUID categoryId = UUID.randomUUID();
    ProductRequestDTO productRequestDTO = new ProductRequestDTO();
    productRequestDTO.setName("Product A");
    productRequestDTO.setDescription("Product Description A");
    productRequestDTO.setPrice(10000D);
    productRequestDTO.setImageUrl("https://abc.xyz?i=tuv");
    productRequestDTO.setState("ACTIVE");
    ProductCategoryRequestDTO productCategoryRequestDTO = new ProductCategoryRequestDTO();
    productCategoryRequestDTO.setName("Product Category A");
    productCategoryRequestDTO.setDescription("Product Category Description A");
    productCategoryRequestDTO.setState("ACTIVE");
    productRequestDTO.setCategory(productCategoryRequestDTO);

    Product product = new Product();
    product.setId(productId);
    product.setName("Product A");
    product.setDescription("Product Description A");
    product.setPrice(10000D);
    product.setImageUrl("https://abc.xyz?i=tuv");
    product.setState(State.ACTIVE);
    Category category = new Category();
    category.setId(categoryId);
    category.setName("Product Category A");
    category.setDescription("Product Category Description A");
    category.setState(State.ACTIVE);
    product.setCategory(category);

    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ProductResponseDTO productResponseDTO = new ProductResponseDTO();
    productResponseDTO.setId(productId);
    productResponseDTO.setName("Product A");
    productResponseDTO.setDescription("Product Description A");
    productResponseDTO.setPrice(10000D);
    productResponseDTO.setImageUrl("https://abc.xyz?i=tuv");
    productResponseDTO.setState("ACTIVE");
    ProductCategoryResponseDTO productCategoryResponseDTO = new ProductCategoryResponseDTO();
    productCategoryResponseDTO.setId(categoryId);
    productCategoryResponseDTO.setName("Product Category A");
    productCategoryResponseDTO.setDescription("Product Category Description A");
    productCategoryResponseDTO.setState("ACTIVE");
    productResponseDTO.setCategory(productCategoryResponseDTO);
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.PRODUCT_PATCHED);
    responseMetaDTO.setDisplayMessage(DisplayMessage.PRODUCT_PATCHED);
    responseDTO.setData(productResponseDTO);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );

    when(productService.patch(eq(productId), any(Product.class))).thenReturn(product);

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.patchProduct(productId, productRequestDTO);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertEquals(productResponseDTO.getId(), actualProductResponseDTO.getId());
    assertEquals(productResponseDTO.getName(), actualProductResponseDTO.getName());
    assertEquals(productResponseDTO.getDescription(), actualProductResponseDTO.getDescription());
    assertEquals(productResponseDTO.getPrice(), actualProductResponseDTO.getPrice());
    assertEquals(productResponseDTO.getImageUrl(), actualProductResponseDTO.getImageUrl());
    assertEquals(productResponseDTO.getState(), actualProductResponseDTO.getState());
    ProductCategoryResponseDTO actualProductCategoryResponseDTO = actualProductResponseDTO.getCategory();
    assertEquals(productCategoryResponseDTO.getId(), actualProductCategoryResponseDTO.getId());
    assertEquals(productCategoryResponseDTO.getName(), actualProductCategoryResponseDTO.getName());
    assertEquals(productCategoryResponseDTO.getDescription(), actualProductCategoryResponseDTO.getDescription());
    assertEquals(productCategoryResponseDTO.getState(), actualProductCategoryResponseDTO.getState());
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_patchProduct_with_validIDAndNullRequestBody_returnsHTTPBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();

    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
    responseMetaDTO.setMessage(Message.NULL_PRODUCT_REQUEST_BODY);
    responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_REQUEST_BODY);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.patchProduct(productId, null);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertNull(actualProductResponseDTO);
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_patchProduct_with_invalidIDAndValidRequestBody_throwsProductDoesntExistException() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    ProductRequestDTO productRequestDTO = new ProductRequestDTO();
    productRequestDTO.setName("Product A");
    productRequestDTO.setDescription("Product Description A");
    productRequestDTO.setPrice(10000D);
    productRequestDTO.setImageUrl("https://abc.xyz?i=tuv");
    productRequestDTO.setState("ACTIVE");
    ProductCategoryRequestDTO productCategoryRequestDTO = new ProductCategoryRequestDTO();
    productCategoryRequestDTO.setName("Product Category A");
    productCategoryRequestDTO.setDescription("Product Category Description A");
    productCategoryRequestDTO.setState("ACTIVE");
    productRequestDTO.setCategory(productCategoryRequestDTO);

    when(productService.patch(eq(productId), any(Product.class))).thenThrow(ProductDoesNotExistsException.class);

    // act and assert
    assertThrows(ProductDoesNotExistsException.class, () -> productController.patchProduct(productId, productRequestDTO));
  }

  @Test
  public void test_patchProduct_with_invalidIDAndNullRequestBody_returnsHTTPBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();

    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
    responseMetaDTO.setMessage(Message.NULL_PRODUCT_REQUEST_BODY);
    responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_REQUEST_BODY);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.patchProduct(productId, null);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertNull(actualProductResponseDTO);
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_patchProduct_with_nullIDAndValidRequestBody_returnsHTTPBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    ProductRequestDTO productRequestDTO = new ProductRequestDTO();
    productRequestDTO.setName("Product A");
    productRequestDTO.setDescription("Product Description A");
    productRequestDTO.setPrice(10000D);
    productRequestDTO.setImageUrl("https://abc.xyz?i=tuv");
    productRequestDTO.setState("ACTIVE");
    ProductCategoryRequestDTO productCategoryRequestDTO = new ProductCategoryRequestDTO();
    productCategoryRequestDTO.setName("Product Category A");
    productCategoryRequestDTO.setDescription("Product Category Description A");
    productCategoryRequestDTO.setState("ACTIVE");
    productRequestDTO.setCategory(productCategoryRequestDTO);

    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
    responseMetaDTO.setMessage(Message.NULL_PRODUCT_ID);
    responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_ID);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.patchProduct(null, productRequestDTO);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertNull(actualProductResponseDTO);
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_patchProduct_with_nullIDAndNullRequestBody_returnsHTTPBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
    responseMetaDTO.setMessage(Message.NULL_PRODUCT_ID);
    responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_ID);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.patchProduct(null, null);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertNull(actualProductResponseDTO);
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_deleteProduct_with_validID_returnsDeletedProductSuccessfully() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();
    UUID categoryId = UUID.randomUUID();

    Product product = new Product();
    product.setId(productId);
    product.setName("Product A");
    product.setDescription("Product Description A");
    product.setPrice(10000D);
    product.setImageUrl("https://abc.xyz?i=tuv");
    product.setState(State.ACTIVE);
    Category category = new Category();
    category.setId(categoryId);
    category.setName("Product Category A");
    category.setDescription("Product Category Description A");
    category.setState(State.ACTIVE);
    product.setCategory(category);

    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ProductResponseDTO productResponseDTO = new ProductResponseDTO();
    productResponseDTO.setId(productId);
    productResponseDTO.setName("Product A");
    productResponseDTO.setDescription("Product Description A");
    productResponseDTO.setPrice(10000D);
    productResponseDTO.setImageUrl("https://abc.xyz?i=tuv");
    productResponseDTO.setState("ACTIVE");
    ProductCategoryResponseDTO productCategoryResponseDTO = new ProductCategoryResponseDTO();
    productCategoryResponseDTO.setId(categoryId);
    productCategoryResponseDTO.setName("Product Category A");
    productCategoryResponseDTO.setDescription("Product Category Description A");
    productCategoryResponseDTO.setState("ACTIVE");
    productResponseDTO.setCategory(productCategoryResponseDTO);
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.PRODUCT_DELETED);
    responseMetaDTO.setDisplayMessage(DisplayMessage.PRODUCT_DELETED);
    responseDTO.setData(productResponseDTO);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );

    when(productService.delete(eq(productId))).thenReturn(product);

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.deleteProduct(productId);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertEquals(productResponseDTO.getId(), actualProductResponseDTO.getId());
    assertEquals(productResponseDTO.getName(), actualProductResponseDTO.getName());
    assertEquals(productResponseDTO.getDescription(), actualProductResponseDTO.getDescription());
    assertEquals(productResponseDTO.getPrice(), actualProductResponseDTO.getPrice());
    assertEquals(productResponseDTO.getImageUrl(), actualProductResponseDTO.getImageUrl());
    assertEquals(productResponseDTO.getState(), actualProductResponseDTO.getState());
    ProductCategoryResponseDTO actualProductCategoryResponseDTO = actualProductResponseDTO.getCategory();
    assertEquals(productCategoryResponseDTO.getId(), actualProductCategoryResponseDTO.getId());
    assertEquals(productCategoryResponseDTO.getName(), actualProductCategoryResponseDTO.getName());
    assertEquals(productCategoryResponseDTO.getDescription(), actualProductCategoryResponseDTO.getDescription());
    assertEquals(productCategoryResponseDTO.getState(), actualProductCategoryResponseDTO.getState());
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }

  @Test
  public void test_deleteProduct_with_invalidID_throwsProductDoesntExistException() throws BaseException {
    // arrange
    UUID productId = UUID.randomUUID();

    when(productService.delete(eq(productId))).thenThrow(ProductDoesNotExistsException.class);

    // act and assert
    assertThrows(ProductDoesNotExistsException.class, () -> productController.deleteProduct(productId));
  }

  @Test
  public void test_deleteProduct_with_nullID_returnsHTTPBadRequestResponseSuccessfully() throws BaseException {
    // arrange
    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
    responseMetaDTO.setMessage(Message.NULL_PRODUCT_ID);
    responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_ID);
    responseDTO.setMeta(responseMetaDTO);
    ResponseEntity<ResponseDTO<ProductResponseDTO>> responseEntity = new ResponseEntity<>(
        responseDTO,
        HttpStatus.BAD_REQUEST
    );

    // act
    ResponseEntity<ResponseDTO<ProductResponseDTO>> actualResponseEntity = productController.deleteProduct(null);

    // assert
    assertNotNull(actualResponseEntity);
    ResponseDTO<ProductResponseDTO> actualResponseDTO = actualResponseEntity.getBody();
    HttpStatusCode actualStatusCode = actualResponseEntity.getStatusCode();
    assertEquals(responseEntity.getStatusCode(), actualStatusCode);
    assertNotNull(actualResponseDTO);
    ProductResponseDTO actualProductResponseDTO = actualResponseDTO.getData();
    assertNull(actualProductResponseDTO);
    ResponseMetaDTO actualResponseMetaDTO = actualResponseDTO.getMeta();
    assertEquals(responseMetaDTO.getErrorCode(), actualResponseMetaDTO.getErrorCode());
    assertEquals(responseMetaDTO.getMessage(), actualResponseMetaDTO.getMessage());
    assertEquals(responseMetaDTO.getDisplayMessage(), actualResponseMetaDTO.getDisplayMessage());
  }
}