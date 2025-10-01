package com.example.aegisinventory.repository;

import com.example.aegisinventory.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Product entity.
 * This interface handles all database operations for Products.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // JpaRepository provides CRUD functionality (save, findById, findAll, delete, etc.)
    // Custom query methods can be added here if needed.
}