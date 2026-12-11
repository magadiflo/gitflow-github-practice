package dev.magadiflo.gitflow.app.service;

import dev.magadiflo.gitflow.app.dto.ProductRequest;
import dev.magadiflo.gitflow.app.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final Map<Long, Product> products = new ConcurrentSkipListMap<>();
    private final AtomicLong sequence = new AtomicLong(3);

    public ProductService() {
        this.save(1L, "Laptop", "3500.00");
        this.save(2L, "Mouse", "80.00");
        this.save(3L, "Keyboard", "150.00");
    }

    public List<Product> findAll(String name, BigDecimal maxPrice) {
        return this.products.values().stream()
                .filter(product -> name == null || this.normalize(product.name()).contains(this.normalize(name)))
                .filter(product -> maxPrice == null || product.price().compareTo(maxPrice) <= 0)
                .toList();
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(this.products.get(id));
    }

    public Product create(ProductRequest productRequest) {
        this.validate(productRequest);

        Long id = this.sequence.incrementAndGet();
        Product product = new Product(
                id,
                productRequest.name(),
                productRequest.price()
        );
        this.products.put(id, product);
        return product;
    }

    private void validate(ProductRequest productRequest) {
        if (Objects.isNull(productRequest.name()) || productRequest.name().isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }

        if (Objects.isNull(productRequest.price()) || productRequest.price().signum() <= 0) {
            throw new IllegalArgumentException("Product price must be greater than zero");
        }
    }

    // Normaliza el texto para comparar sin distinguir mayúsculas y minúsculas
    private String normalize(String value) {
        return value.toLowerCase();
    }

    private void save(Long id, String name, String price) {
        this.products.put(id, new Product(id, name, new BigDecimal(price)));
    }
}
