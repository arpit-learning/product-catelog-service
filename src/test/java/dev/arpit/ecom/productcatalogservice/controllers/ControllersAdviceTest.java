package dev.arpit.ecom.productcatalogservice.controllers;

import static org.junit.jupiter.api.Assertions.*;

import dev.arpit.ecom.productcatalogservice.dtos.DisplayMessage;
import dev.arpit.ecom.productcatalogservice.dtos.Message;
import dev.arpit.ecom.productcatalogservice.dtos.ResponseDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ResponseMetaDTO;
import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.exceptions.ProductAlreadyExistsException;
import dev.arpit.ecom.productcatalogservice.exceptions.ProductDoesNotExistsException;
import dev.arpit.ecom.productcatalogservice.exceptions.ErrorCode;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class ControllersAdviceTest {
  @InjectMocks
  private ControllersAdvice advice;

  @AfterEach
  void resetMutableEnums() {
    // Message enum instances are mutated via addCustomParam in exception constructors.
    // Reset the common ones used by tests to avoid cross-test contamination.
    Message.PRODUCT_DOESNT_EXIST.addCustomParam(null);
    Message.PRODUCT_ALREADY_EXISTS.addCustomParam(null);
  }

  @Test
  void test_productDoesNotExistException_returnsNotFoundAndMeta() {
    // arrange
    UUID id = UUID.randomUUID();
    ProductDoesNotExistsException ex = new ProductDoesNotExistsException(id);

    // act
    ResponseEntity<ResponseDTO<?>> response = advice.productDoesNotExistException(ex);

    // assert
    assertNotNull(response);
    assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    ResponseDTO<?> body = response.getBody();
    assertNotNull(body);
    ResponseMetaDTO meta = body.getMeta();
    assertNotNull(meta);
    assertEquals(ErrorCode.PRODUCT_DOES_NOT_EXISTS, meta.getErrorCode());
    assertEquals(ex.getMessageObj(), meta.getMessage());
    assertEquals(ex.getDisplayMessageObj(), meta.getDisplayMessage());
  }

  @Test
  void test_productAlreadyExistsException_returnsConflictAndMeta() {
	  // arrange
    UUID id = UUID.randomUUID();
	  ProductAlreadyExistsException ex = new ProductAlreadyExistsException(id);

  	// act
    ResponseEntity<ResponseDTO<?>> response = advice.productAlreadyExistsException(ex);

    // assert
    assertNotNull(response);
    assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    ResponseDTO<?> body = response.getBody();
    assertNotNull(body);
    ResponseMetaDTO meta = body.getMeta();
    assertNotNull(meta);
    assertEquals(ErrorCode.PRODUCT_ALREADY_EXISTS, meta.getErrorCode());
    assertEquals(ex.getMessageObj(), meta.getMessage());
    assertEquals(ex.getDisplayMessageObj(), meta.getDisplayMessage());
  }

  @Test
  void test_handleBaseException_returnsBadRequestAndMeta() {
    // arrange
    // use an explicit Message/DisplayMessage that does not require custom params
    BaseException ex = new BaseException(ErrorCode.FAILURE, Message.NULL_PRODUCT_ID, DisplayMessage.NULL_PRODUCT_ID);

    // act
	  ResponseEntity<ResponseDTO<?>> response = advice.handleBaseException(ex);

    // assert
    assertNotNull(response);
    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    ResponseDTO<?> body = response.getBody();
    assertNotNull(body);
    ResponseMetaDTO meta = body.getMeta();
    assertNotNull(meta);
    assertEquals(ErrorCode.FAILURE, meta.getErrorCode());
    assertEquals(Message.NULL_PRODUCT_ID, meta.getMessage());
    assertEquals(DisplayMessage.NULL_PRODUCT_ID, meta.getDisplayMessage());
  }

}