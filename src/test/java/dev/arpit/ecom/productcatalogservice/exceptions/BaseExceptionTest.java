package dev.arpit.ecom.productcatalogservice.exceptions;

import dev.arpit.ecom.productcatalogservice.dtos.DisplayMessage;
import dev.arpit.ecom.productcatalogservice.dtos.Message;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class BaseExceptionTest {

  @Test
  void shouldHandleNullMessageAndDisplayMessageSafely () {
    BaseException exception = new BaseException(ErrorCode.FAILURE, null, null);

    assertNull(exception.getMessage());
    assertNull(exception.getDisplayMessage());
    assertDoesNotThrow(exception::toString);
  }

  @Test
  void shouldExposeConcreteExceptionMessages () {
    UUID id = UUID.randomUUID();
    ProductDoesNotExistsException exception = new ProductDoesNotExistsException(id);

    assertEquals(Message.PRODUCT_DOESNT_EXIST.getMessage(), exception.getMessage());
    assertEquals(DisplayMessage.PRODUCT_DOESNT_EXIST.getMessage(), exception.getDisplayMessage());
    assertEquals(ErrorCode.PRODUCT_DOES_NOT_EXISTS, exception.getErrorCode());
    assertDoesNotThrow(exception::toString);
  }
}

