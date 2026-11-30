package dev.magadiflo.gitflow.app.service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProductServiceTest {

    private final ProductService productService = new ProductService();

    @Test
    void shouldListInitialProducts() {
        assertThat(this.productService.findAll()).hasSize(3);
    }
}
