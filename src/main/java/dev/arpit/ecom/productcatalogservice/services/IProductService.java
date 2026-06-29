package dev.arpit.ecom.productcatalogservice.services;

import com.github.f4b6a3.uuid.UuidCreator;
import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.models.Product;
import lombok.NonNull;

import java.util.List;
import java.util.UUID;

public interface IProductService {
  @NonNull List<Product> getAll ();
  @NonNull Product getById (@NonNull UUID id) throws BaseException;
  @NonNull Product create (@NonNull Product product) throws BaseException;
  @NonNull Product update (@NonNull UUID id, @NonNull Product product) throws BaseException;
  @NonNull Product patch (@NonNull UUID id, @NonNull Product product) throws BaseException;
  @NonNull Product delete (@NonNull UUID id) throws BaseException;
  static UUID generateId () {
    return UuidCreator.getTimeOrderedEpoch();
  }
}
