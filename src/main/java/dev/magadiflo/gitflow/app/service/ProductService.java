package dev.magadiflo.gitflow.app.service;

import dev.magadiflo.gitflow.app.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;

@Service
public class ProductService {

    private final Map<Long, Product> products = new ConcurrentSkipListMap<>();

    public ProductService() {
        this.save(1L, "Laptop", "3500.00");
        this.save(2L, "Mouse", "80.00");
        this.save(3L, "Keyboard", "150.00");
    }

    public List<Product> findAll() {
        return List.copyOf(this.products.values());
    }

    private void save(Long id, String name, String price) {
        this.products.put(id, new Product(id, name, new BigDecimal(price)));
    }
}
