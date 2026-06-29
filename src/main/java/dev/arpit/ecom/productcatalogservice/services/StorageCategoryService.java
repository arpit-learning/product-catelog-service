package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.exceptions.CategoryAlreadyExistsException;
import dev.arpit.ecom.productcatalogservice.exceptions.CategoryDoesNotExistsException;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.repositories.CategoryRepository;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class StorageCategoryService implements ICategoryService {
  @Autowired
  private CategoryRepository categoryRepository;

  @Override
  public @NonNull List<Category> getAll () {
    return categoryRepository.findAll();
  }

  @Override
  public @NonNull Category getById (@NonNull UUID id) throws BaseException {
    return categoryRepository.findById(id).orElseThrow(() -> new CategoryDoesNotExistsException(id));
  }

  @Override
  public @NonNull Category create(@NonNull Category category) throws BaseException {
    Optional<Category> categoryOptional = categoryRepository.findById(category.getId());

    if (categoryOptional.isPresent()) {
      throw new CategoryAlreadyExistsException(category.getId());
    }

    return categoryRepository.save(category);
  }
}
