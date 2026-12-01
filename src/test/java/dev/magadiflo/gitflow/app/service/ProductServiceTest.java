package dev.magadiflo.gitflow.app.service;

import dev.magadiflo.gitflow.app.dto.ProductRequest;
import dev.magadiflo.gitflow.app.model.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class ProductServiceTest {

    private final ProductService productService = new ProductService();

    @Test
    void shouldListInitialProducts() {
        assertThat(this.productService.findAll()).hasSize(3);
    }

    @Test
    void shouldCreateProduct() {
        ProductRequest request = new ProductRequest("Monitor", new BigDecimal("900.00"));
        Product product = this.productService.create(request);

        assertThat(product)
                .extracting(Product::id, Product::name)
                .containsExactly(4L, "Monitor");
        assertThat(product.price())
                .isEqualByComparingTo("900.00");
        assertThat(this.productService.findAll())
                .contains(product);
    }
}
