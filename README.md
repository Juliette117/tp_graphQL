# TP GraphQL — Catalogue e-commerce

## Compiler et lancer

Utiliser `mvnw.cmd`. Maven installé localement peut également être utilisé : `mvn clean verify` et `mvn spring-boot:run`.

- GraphiQL : <http://localhost:8080/graphiql>
- API : `POST http://localhost:8080/graphql`
- Console H2 : <http://localhost:8080/h2-console>

Connexion H2 : URL JDBC `jdbc:h2:mem:catalogue`, utilisateur `sa`, mot de passe vide. Les données sont réinitialisées à chaque démarrage, conformément au sujet. L’application écoute sur l’interface locale ; `PORT=8081 java -jar target/tp-graphql-0.0.1-SNAPSHOT.jar` permet de choisir un autre port.

## Essayer dans GraphiQL

```graphql
query Catalogue {
  categories {
    id
    name
    products {
      id
      name
      price
      stock
      category { name }
      reviews { id author comment rating createdAt }
    }
  }
}
```

```graphql
mutation {
  createCategory(input: {name: "Maison", description: "Équipement"}) {
    id
    name
  }
}
```

Avec curl :

```bash
curl http://localhost:8080/graphql \
  -H 'Content-Type: application/json' \
  -d '{"query":"{ products { id name price category { name } reviews { author rating } } }"}'
```




