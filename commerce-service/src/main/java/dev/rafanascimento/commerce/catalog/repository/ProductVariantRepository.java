package dev.rafanascimento.commerce.catalog.repository;

import dev.rafanascimento.commerce.catalog.model.Product;
import dev.rafanascimento.commerce.catalog.model.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {

    Optional<ProductVariant> findByCode(String code);

    List<ProductVariant> findByProductAndActiveTrue(Product product);

}
