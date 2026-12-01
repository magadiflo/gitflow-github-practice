package dev.magadiflo.gitflow.app.dto;

import java.math.BigDecimal;

public record ProductRequest(String name,
                             BigDecimal price) {
}
