package dev.arpit.ecom.productcatalogservice.repositories;

import dev.arpit.ecom.productcatalogservice.models.Product;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
  @NonNull List<Product> findAll ();
  @NonNull Optional<Product> findById (@NonNull Long id);
  @NonNull Product save (@NonNull Product product);
  void deleteById (@NonNull Long id);
}
