package dev.rafanascimento.commerce.catalog.repository;

import dev.rafanascimento.commerce.catalog.model.Category;
import dev.rafanascimento.commerce.catalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByCode(String code);

    boolean existsByCode(String code);

    List<Product> findByCategoryAndActiveTrue(Category category);
}
