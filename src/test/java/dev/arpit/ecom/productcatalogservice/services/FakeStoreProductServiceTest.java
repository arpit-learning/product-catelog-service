package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.dtos.FakeStoreProductDTO;
import dev.arpit.ecom.productcatalogservice.models.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@SpringBootTest
@SuppressWarnings("unchecked")
class FakeStoreProductServiceTest {
  @Autowired
  private FakeStoreProductService fakeStoreProductService;

  @MockBean
  private RestTemplateBuilder restTemplateBuilder;

  @MockBean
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
    // Use lenient stubbing to match any execute call with Object... varargs
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        new Object[0]  // Use empty Object array to specify the varargs overload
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
    // Use lenient stubbing to match any execute call with Object... varargs
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        new Object[0]  // Use empty Object array to specify the varargs overload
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
    // Use lenient stubbing to match any execute call with Object... varargs
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        new Object[0]  // Use empty Object array to specify the varargs overload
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
    // Use lenient stubbing to match any execute call with Object... varargs
    when(restTemplate.execute(
        anyString(),
        any(),
        any(),
        any(),
        new Object[0]  // Use empty Object array to specify the varargs overload
    )).thenReturn(mockResponse);

    // act
    List<Product> products = fakeStoreProductService.getAll();

    // assert
    assertTrue(products.isEmpty());
  }
}