package dev.magadiflo.gitflow.app.service;

import dev.magadiflo.gitflow.app.dto.ProductRequest;
import dev.magadiflo.gitflow.app.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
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

    public List<Product> findAll() {
        return List.copyOf(this.products.values());
    }

    public Product create(ProductRequest productRequest) {
        Long id = this.sequence.incrementAndGet();
        Product product = new Product(
                id,
                productRequest.name(),
                productRequest.price()
        );
        this.products.put(id, product);
        return product;
    }

    private void save(Long id, String name, String price) {
        this.products.put(id, new Product(id, name, new BigDecimal(price)));
    }
}
