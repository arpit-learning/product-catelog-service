package dev.arpit.ecom.productcatalogservice.repositories;

import dev.arpit.ecom.productcatalogservice.models.Category;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {
  @NonNull List<Category> findAll();
  @NonNull Optional<Category> findById(@NonNull UUID id);
  @NonNull Category save(@NonNull Category category);
}
