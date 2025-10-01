package com.example.aegisinventory.service;

import com.example.aegisinventory.entity.Product;
import com.example.aegisinventory.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for the ProductService class.
 * We use Mockito to mock the ProductRepository and test the service layer in isolation.
 */
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product product;

    @BeforeEach
    void setUp() {
        // Create a sample product to be used in tests
        product = new Product("Test Product", "A product for testing", 100, 19.99);
        product.setId(1L);
    }

    @Test
    void getAllProducts_ShouldReturnProductList() {
        // Arrange
        when(productRepository.findAll()).thenReturn(Collections.singletonList(product));

        // Act
        List<Product> products = productService.getAllProducts();

        // Assert
        assertNotNull(products);
        assertEquals(1, products.size());
        assertEquals("Test Product", products.get(0).getName());
        verify(productRepository).findAll();
    }

    @Test
    void getProductById_WhenProductExists_ShouldReturnProduct() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        // Act
        Optional<Product> foundProduct = productService.getProductById(1L);

        // Assert
        assertTrue(foundProduct.isPresent());
        assertEquals(product.getId(), foundProduct.get().getId());
        verify(productRepository).findById(1L);
    }

    @Test
    void getProductById_WhenProductDoesNotExist_ShouldReturnEmptyOptional() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        // Act
        Optional<Product> foundProduct = productService.getProductById(1L);

        // Assert
        assertFalse(foundProduct.isPresent());
        verify(productRepository).findById(1L);
    }

    @Test
    void addProduct_ShouldReturnSavedProduct() {
        // Arrange
        when(productRepository.save(any(Product.class))).thenReturn(product);

        // Act
        Product savedProduct = productService.addProduct(new Product());

        // Assert
        assertNotNull(savedProduct);
        assertEquals(1L, savedProduct.getId());
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void updateProduct_WhenProductExists_ShouldReturnUpdatedProduct() {
        // Arrange
        Product updatedDetails = new Product("Updated Name", "Updated Desc", 50, 29.99);
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Optional<Product> result = productService.updateProduct(1L, updatedDetails);

        // Assert
        assertTrue(result.isPresent());
        assertEquals("Updated Name", result.get().getName());
        assertEquals(50, result.get().getQuantity());
        verify(productRepository).findById(1L);
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void updateProduct_WhenProductDoesNotExist_ShouldReturnEmptyOptional() {
        // Arrange
        Product updatedDetails = new Product("Updated Name", "Updated Desc", 50, 29.99);
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        // Act
        Optional<Product> result = productService.updateProduct(1L, updatedDetails);

        // Assert
        assertFalse(result.isPresent());
        verify(productRepository).findById(1L);
        verify(productRepository, never()).save(any(Product.class));
    }

    @Test
    void deleteProduct_WhenProductExists_ShouldReturnTrue() {
        // Arrange
        when(productRepository.existsById(1L)).thenReturn(true);
        doNothing().when(productRepository).deleteById(1L);

        // Act
        boolean isDeleted = productService.deleteProduct(1L);

        // Assert
        assertTrue(isDeleted);
        verify(productRepository).existsById(1L);
        verify(productRepository).deleteById(1L);
    }

    @Test
    void deleteProduct_WhenProductDoesNotExist_ShouldReturnFalse() {
        // Arrange
        when(productRepository.existsById(1L)).thenReturn(false);

        // Act
        boolean isDeleted = productService.deleteProduct(1L);

        // Assert
        assertFalse(isDeleted);
        verify(productRepository).existsById(1L);
        verify(productRepository, never()).deleteById(1L);
    }
}
