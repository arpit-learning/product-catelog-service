package dev.arpit.ecom.productcatalogservice.services;

import com.github.f4b6a3.uuid.UuidCreator;
import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.models.Category;
import lombok.NonNull;

import java.util.List;
import java.util.UUID;

public interface ICategoryService {
  @NonNull
  List<Category> getAll ();
  @NonNull Category getById (@NonNull UUID id) throws BaseException;
  @NonNull Category create (@NonNull Category category) throws BaseException;
  static UUID generateId () {
    return UuidCreator.getTimeOrderedEpoch();
  }
}
