package dev.arpit.ecom.productcatalogservice.repositories;

import dev.arpit.ecom.productcatalogservice.models.Category;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
  @NonNull Optional<Category> findById(@NonNull Long id);
  @NonNull Category save(@NonNull Category category);
}
