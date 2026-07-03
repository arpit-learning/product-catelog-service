package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.models.Category;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FakeStoreCategoryDTOMappersTest {

  @Test
  void test_getCategory_withValidString_returnsCategory() {
    // arrange
    String categoryName = "Electronics";

    // act
    Category category = FakeStoreCategoryDTOMappers.getCategory(categoryName);

    // assert
    assertNotNull(category);
    assertEquals("Electronics", category.getName());
  }

  @Test
  void test_getCategory_withNullString_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> FakeStoreCategoryDTOMappers.getCategory(null));
  }

  @Test
  void test_getFakeStoreCategoryDTO_withValidCategory_returnsString() {
    // arrange
    Category category = new Category();
    category.setName("Jewelery");

    // act
    String result = FakeStoreCategoryDTOMappers.getFakeStoreCategoryDTO(category);

    // assert
    assertEquals("Jewelery", result);
  }

  @Test
  void test_getFakeStoreCategoryDTO_withNullCategory_throwsNullPointerException() {
    // act & assert
    assertThrows(NullPointerException.class, () -> FakeStoreCategoryDTOMappers.getFakeStoreCategoryDTO(null));
  }
}
