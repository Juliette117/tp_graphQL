INSERT INTO categories (name, description) VALUES ('Informatique', 'Ordinateurs et accessoires');
INSERT INTO categories (name, description) VALUES ('Livres', 'Livres techniques et romans');

INSERT INTO products (name, description, price, stock, category_id)
VALUES ('Clavier mécanique', 'Clavier AZERTY USB', 89.90, 15, 1);
INSERT INTO products (name, description, price, stock, category_id)
VALUES ('Apprendre GraphQL', 'Guide pratique des API GraphQL', 29.90, 30, 2);

INSERT INTO reviews (author, comment, rating, created_at, product_id)
VALUES ('Alice', 'Très agréable à utiliser', 5, CURRENT_TIMESTAMP, 1);
INSERT INTO reviews (author, comment, rating, created_at, product_id)
VALUES ('Bob', 'Exemples clairs et utiles', 4, CURRENT_TIMESTAMP, 2);
