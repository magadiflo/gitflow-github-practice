package dev.magadiflo.gitflow.app.model;

import java.math.BigDecimal;

public record Product(Long id,
                      String name,
                      BigDecimal price) {
}
