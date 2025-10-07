package com.example.aegisinventory.service;

import com.example.aegisinventory.entity.Product;
import com.example.aegisinventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for managing products.
 * Handles the business logic for inventory operations.
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Retrieves all products from the inventory.
     * @return a list of all products.
     */
    @Transactional(readOnly = true)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Retrieves a product by its ID.
     * @param id The ID of the product to retrieve.
     * @return an Optional containing the product if found, or an empty Optional otherwise.
     */
    @Transactional(readOnly = true)
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    /**
     * Adds a new product to the inventory.
     * @param product The product to add.
     * @return the saved product.
     */
    @Transactional
    public Product addProduct(Product product) {
        // In a real application, you might add validation logic here.
        return productRepository.save(product);
    }

    /**
     * Updates an existing product.
     * @param id The ID of the product to update.
     * @param productDetails The new details for the product.
     * @return an Optional containing the updated product if it exists, or an empty Optional otherwise.
     */
    @Transactional
    public Optional<Product> updateProduct(Long id, Product productDetails) {
        return productRepository.findById(id)
                .map(existingProduct -> {
                    existingProduct.setName(productDetails.getName());
                    existingProduct.setDescription(productDetails.getDescription());
                    existingProduct.setQuantity(productDetails.getQuantity());
                    existingProduct.setPrice(productDetails.getPrice());
                    return productRepository.save(existingProduct);
                });
    }

    /**
     * Deletes a product from the inventory.
     * @param id The ID of the product to delete.
     * @return true if the product was deleted, false otherwise.
     */
    @Transactional
    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
//I would any day choose being seen as naive over having double standards and not doing anything in the face of injustice