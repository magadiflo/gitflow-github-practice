package dev.magadiflo.gitflow.app.controller;

import dev.magadiflo.gitflow.app.dto.ProductRequest;
import dev.magadiflo.gitflow.app.model.Product;
import dev.magadiflo.gitflow.app.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/api/{version}/products", version = "1")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> findAll(@RequestParam(required = false) String name,
                                                 @RequestParam(required = false) BigDecimal maxPrice) {
        return ResponseEntity.ok(this.productService.findAll(name, maxPrice));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Product> findById(@PathVariable Long id) {
        return ResponseEntity.of(this.productService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody ProductRequest productRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(this.productService.create(productRequest));
    }

    // Convierte los errores de validación en una respuesta 400 Bad Request
    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleIllegalArgument(IllegalArgumentException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());
    }
}
