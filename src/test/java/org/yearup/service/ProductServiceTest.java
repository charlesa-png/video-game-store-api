package org.yearup.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest
{
    @Mock
    private ProductRepository productRepository;

    private ProductService productService;

    @BeforeEach
    public void setUp()
    {
        productService = new ProductService(productRepository);
    }

    @Test
    public void search_shouldReturn_allProducts()
    {
        // arrange
        Product featured = new Product();
        featured.setName("Minecraft");
        featured.setFeatured(true);

        Product nonFeatured = new Product();
        nonFeatured.setName("Cyberpunk 2077");
        nonFeatured.setFeatured(false);

        when(productRepository.findAll())
                .thenReturn(List.of(featured, nonFeatured));

        // act
        List<Product> actual = productService.search(
                null, null, null, null);

        // assert
        assertEquals(2, actual.size());
        assertTrue(actual.contains(featured));
        assertTrue(actual.contains(nonFeatured));
    }

    @Test
    public void search_shouldReturn_productsWithinMaxPrice()
    {
        // arrange
        Product affordable = new Product();
        affordable.setName("Minecraft");
        affordable.setPrice(new BigDecimal("26.95"));
        affordable.setFeatured(false);

        Product expensive = new Product();
        expensive.setName("Halo Infinite");
        expensive.setPrice(new BigDecimal("59.99"));
        expensive.setFeatured(true);

        when(productRepository.findAll())
                .thenReturn(List.of(affordable, expensive));

        // act
        List<Product> actual = productService.search(
                null, null, new BigDecimal("50.00"), null);

        // assert
        assertEquals(1, actual.size());
        assertTrue(actual.contains(affordable));
        assertFalse(actual.contains(expensive));
    }

    @Test
    public void update_shouldSave_updatedStock()
    {
        // arrange
        int productId = 1;

        Product existing = new Product();
        existing.setProductId(productId);
        existing.setStock(10);

        Product incoming = new Product();
        incoming.setStock(50);

        when(productRepository.findById(productId))
                .thenReturn(Optional.of(existing));

        when(productRepository.save(existing))
                .thenReturn(existing);

        // act
        Product actual = productService.update(productId, incoming);

        // assert
        assertEquals(50, actual.getStock());
        verify(productRepository).save(existing);
    }
}