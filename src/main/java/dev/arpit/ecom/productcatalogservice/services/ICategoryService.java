package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.models.Category;
import lombok.NonNull;

public interface ICategoryService {
  @NonNull Category findById(@NonNull Long id) throws BaseException;
  @NonNull Category save(@NonNull Category category) throws BaseException;
}
