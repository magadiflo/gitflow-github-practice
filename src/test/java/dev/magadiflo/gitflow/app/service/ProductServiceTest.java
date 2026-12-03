package dev.magadiflo.gitflow.app.service;

import dev.magadiflo.gitflow.app.dto.ProductRequest;
import dev.magadiflo.gitflow.app.model.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductServiceTest {

    private final ProductService productService = new ProductService();

    @Test
    void shouldListInitialProducts() {
        assertThat(this.productService.findAll(null, null)).hasSize(3);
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
        assertThat(this.productService.findAll(null, null))
                .contains(product);
    }

    @Test
    void shouldRejectBlankName() {
        ProductRequest request = new ProductRequest(" ", new BigDecimal("900.00"));

        assertThatThrownBy(() -> this.productService.create(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Product name is required");
    }

    @Test
    void shouldRejectNegativePrice() {
        ProductRequest request = new ProductRequest("Monitor", new BigDecimal("-1.00"));

        assertThatThrownBy(() -> this.productService.create(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Product price must be greater than zero");
    }
}
