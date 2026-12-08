package fr.tp.graphql.input;

import java.math.BigDecimal;

public record ProductInput(String name, String description, BigDecimal price, Integer stock, Long categoryId) {
}
