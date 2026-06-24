package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.exceptions.CategoryDoesNotExistsException;
import dev.arpit.ecom.productcatalogservice.exceptions.ProductAlreadyExistsException;
import dev.arpit.ecom.productcatalogservice.exceptions.ProductDoesNotExistsException;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.models.Product;
import dev.arpit.ecom.productcatalogservice.models.State;
import dev.arpit.ecom.productcatalogservice.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Qualifier("storage")
@Service("storage_product_service")
public class StorageProductService implements IProductService {

  @Autowired
  private ProductRepository productRepository;
  @Autowired
  private ICategoryService categoryService;

  @Override
  public @NonNull List<Product> getAll () {
    return productRepository.findAll();
  }

  @Override
  public @NonNull Product getById (@NonNull UUID id) throws BaseException {
    return productRepository.findById(id).orElseThrow(() -> new ProductDoesNotExistsException(id));
  }

  @Override
  @Transactional
  public @NonNull Product create (@NonNull Product product) throws BaseException {
    product.setId(IProductService.generateId());
    Optional<Product> optionalProduct = productRepository.findById(product.getId());

    if (optionalProduct.isPresent()) {
      throw new ProductAlreadyExistsException(product.getId());
    }

    Category category = product.getCategory();
    try {
      category.setId(ICategoryService.generateId());
      categoryService.findById(category.getId());
    } catch (CategoryDoesNotExistsException e) {
      product.setCategory(categoryService.create(category));
    }

    return productRepository.save(product);
  }

  @Override
  public @NonNull Product update (@NonNull UUID id, @NonNull Product product) throws BaseException {
    Optional<Product> optionalProduct = productRepository.findById(product.getId());

    if (optionalProduct.isEmpty()) {
      throw new ProductDoesNotExistsException(product.getId());
    }

    return productRepository.save(product);
  }

  @Override
  public @NonNull Product patch (@NonNull UUID id, @NonNull Product product) throws BaseException {
    Optional<Product> optionalProduct = productRepository.findById(product.getId());

    if (optionalProduct.isEmpty()) {
      throw new ProductDoesNotExistsException(product.getId());
    }

    return productRepository.save(product);
  }

  @Override
  public @NonNull Product delete (@NonNull UUID id) throws BaseException {
    Optional<Product> optionalProduct = productRepository.findById(id);

    if (optionalProduct.isEmpty()) {
      throw new ProductDoesNotExistsException(id);
    }

    Product product = optionalProduct.get();

    if (product.getState().equals(State.ACTIVE)) {
      product.setState(State.INACTIVE);
      product.setUpdatedAt(LocalDateTime.now());
      return productRepository.save(product);
    }

    productRepository.deleteById(id);
    return product;
  }
}
