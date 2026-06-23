package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.models.Product;
import lombok.NonNull;

import java.util.List;

public interface IProductService {
  @NonNull List<Product> getAll();
  @NonNull Product getById(@NonNull Long id) throws BaseException;
  @NonNull Product create(@NonNull Product product) throws BaseException;
  @NonNull Product update(@NonNull Long id, @NonNull Product product) throws BaseException;
  @NonNull Product patch(@NonNull Long id, @NonNull Product product) throws BaseException;
  @NonNull Product delete(@NonNull Long id) throws BaseException;
}
