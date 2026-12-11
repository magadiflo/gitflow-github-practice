package dev.magadiflo.gitflow.app.service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProductFindByIdTest {

    private final ProductService productService = new ProductService();

    @Test
    void shouldFindProductById() {
        assertThat(this.productService.findById(1L))
                .hasValueSatisfying(product -> assertThat(product.name()).isEqualTo("Laptop"));
    }

    @Test
    void shouldReturnEmptyWhenProductDoesNotExist() {
        assertThat(this.productService.findById(11L)).isEmpty();
    }
}