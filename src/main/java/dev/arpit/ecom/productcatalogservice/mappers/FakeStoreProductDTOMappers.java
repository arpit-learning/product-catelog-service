package dev.arpit.ecom.productcatalogservice.mappers;

import dev.arpit.ecom.productcatalogservice.dtos.FakeStoreProductDTO;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import lombok.NonNull;

public class FakeStoreProductDTOMappers {
  public static @NonNull Product getProduct(@NonNull FakeStoreProductDTO fakeStoreProductDTO) {
    Product product = new Product();
    Category category = FakeStoreCategoryDTOMappers.getCategory(fakeStoreProductDTO.getCategory());
    product.setId(fakeStoreProductDTO.getId());
    product.setName(fakeStoreProductDTO.getTitle());
    product.setDescription(fakeStoreProductDTO.getDescription());
    product.setPrice(fakeStoreProductDTO.getPrice());
    product.setCategory(category);
    product.setImageUrl(fakeStoreProductDTO.getImage());
    return product;
  }

  public static @NonNull FakeStoreProductDTO getFakeStoreProductDTO(@NonNull Product product) {
    FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
    String fakeStoreCategory = FakeStoreCategoryDTOMappers.getFakeStoreCategoryDTO(product.getCategory());
    fakeStoreProductDTO.setId(product.getId());
    fakeStoreProductDTO.setTitle(product.getName());
    fakeStoreProductDTO.setDescription(product.getDescription());
    fakeStoreProductDTO.setCategory(fakeStoreCategory);
    fakeStoreProductDTO.setPrice(product.getPrice());
    fakeStoreProductDTO.setImage(product.getImageUrl());
    return fakeStoreProductDTO;
  }
}
