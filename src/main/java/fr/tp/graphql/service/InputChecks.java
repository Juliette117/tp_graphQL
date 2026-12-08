package fr.tp.graphql.service;

final class InputChecks {
    private InputChecks() {
    }

    static void requiredText(String value, String field) {
        if (value == null || value.isBlank() || value.length() > 255) {
            throw new IllegalArgumentException(field + " doit contenir entre 1 et 255 caractères");
        }
    }

    static void optionalText(String value, String field) {
        if (value != null && value.length() > 2000) {
            throw new IllegalArgumentException(field + " ne doit pas dépasser 2000 caractères");
        }
    }
}
