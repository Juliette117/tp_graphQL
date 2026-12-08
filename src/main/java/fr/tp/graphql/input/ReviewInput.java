package fr.tp.graphql.input;

public record ReviewInput(String author, String comment, Integer rating, Long productId) {
}
