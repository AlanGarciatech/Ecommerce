package org.generation.demo.repository;

import org.generation.demo.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductsRepository extends JpaRepository<Products, Long> {
    // Métodos personalizados si los necesitas
}
