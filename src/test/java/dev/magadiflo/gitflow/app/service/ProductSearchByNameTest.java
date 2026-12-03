package dev.magadiflo.gitflow.app.service;

import dev.magadiflo.gitflow.app.model.Product;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProductSearchByNameTest {

    private final ProductService productService = new ProductService();

    @Test
    void shouldFilterProductsByName() {
        assertThat(this.productService.findAll("top", null))
                .extracting(Product::name)
                .containsExactly("Laptop");
    }
}
