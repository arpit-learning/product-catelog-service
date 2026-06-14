package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.dtos.FakeStoreProductDTO;
import dev.arpit.ecom.productcatalogservice.models.Product;

public class FakeStoreProductDTOMappers {
  public static Product getProduct(FakeStoreProductDTO fakeStoreProductDTO) {
    return new Product(
      fakeStoreProductDTO.getId(),
      fakeStoreProductDTO.getTitle(),
      fakeStoreProductDTO.getDescription(),
      fakeStoreProductDTO.getPrice(),
      FakeStoreCategoryDTOMappers.getCategory(fakeStoreProductDTO.getCategory()),
      fakeStoreProductDTO.getImage()
    );
  }

  public static FakeStoreProductDTO getFakeStoreProductDTO(Product product) {
    return new FakeStoreProductDTO(
        product.getId(),
        product.getName(),
        product.getDescription(),
        FakeStoreCategoryDTOMappers.getFakeStoreCategoryDTO(product.getCategory()),
        product.getPrice(),
        product.getImageUrl()
    );
  }
}
