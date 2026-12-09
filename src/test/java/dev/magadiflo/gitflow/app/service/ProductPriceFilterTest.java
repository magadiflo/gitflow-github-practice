package dev.magadiflo.gitflow.app.service;

import dev.magadiflo.gitflow.app.model.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class ProductPriceFilterTest {

    private final ProductService productService = new ProductService();

    @Test
    void shouldFilterProductsByMaxPrice() {
        assertThat(this.productService.findAll(null, new BigDecimal("100.00")))
                .extracting(Product::name)
                .containsExactly("Mouse");
    }

    @Test
    void shouldIncludeProductsWithPriceEqualToMaxPrice() {
        assertThat(this.productService.findAll(null, new BigDecimal("80.00")))
                .extracting(Product::name)
                .containsExactly("Mouse");
    }
}
