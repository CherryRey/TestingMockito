package com.name.productstorage.service;

import com.name.productstorage.model.Product;
import com.name.productstorage.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void getProductById_shouldReturnProduct_whenProductExists() {
        // Given
        Product product = new Product();
        product.setId(1);
        product.setName("Laptop");
        product.setDescription("Gaming laptop");
        product.setPrice(999.99);

        when(productRepository.findById(1)).thenReturn(Optional.of(product));

        // When
        Optional<Product> result = productService.getProductById(1);

        // Then
        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
        assertEquals("Laptop", result.get().getName());
        assertEquals("Gaming laptop", result.get().getDescription());
        assertEquals(999.99, result.get().getPrice());
        verify(productRepository, times(1)).findById(1);
    }

    @Test
    void getAllProducts_shouldReturnAllProducts() {
        // Given
        Product product1 = new Product();
        product1.setId(1);
        product1.setName("Laptop");
        product1.setDescription("Gaming laptop");
        product1.setPrice(999.99);

        Product product2 = new Product();
        product2.setId(2);
        product2.setName("Mouse");
        product2.setDescription("Wireless mouse");
        product2.setPrice(29.99);

        when(productRepository.findAll()).thenReturn(Arrays.asList(product1, product2));

        // When
        List<Product> result = productService.getAllProducts();

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Laptop", result.get(0).getName());
        assertEquals("Mouse", result.get(1).getName());
        verify(productRepository, times(1)).findAll();
    }
}
