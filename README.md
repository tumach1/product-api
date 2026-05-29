# Product API

Aplikacja webowa Spring Boot z REST API do zarządzania produktami.

## Technologie

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* Spring Security
* PostgreSQL
* Hibernate Validator
* Maven

## Funkcjonalności

* CRUD dla encji Product
* Połączenie z bazą danych PostgreSQL
* Warstwowa struktura aplikacji:

    * Controller
    * Service
    * Repository
* DTO dla requestów i response
* Walidacja danych wejściowych
* Globalna obsługa błędów
* Basic Authentication

## Encja Product

Produkt posiada pola:

* id
* name
* price
* quantity

## Uruchomienie projektu

### 1. Utworzenie bazy danych

W PostgreSQL należy utworzyć bazę danych:

```sql
CREATE DATABASE product_api;
```

### 2. Konfiguracja bazy danych

Plik:

```text
src/main/resources/application.properties
```

Przykładowa konfiguracja:

```properties
spring.application.name=product-api

spring.datasource.url=jdbc:postgresql://localhost:5432/product_api
spring.datasource.username=postgres
spring.datasource.password=postgres

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 3. Uruchomienie aplikacji

W IntelliJ IDEA uruchom klasę:

```text
ProductApiApplication
```

lub:

```bash
mvnw.cmd spring-boot:run
```

Aplikacja działa pod:

```text
http://localhost:8080
```

## Autoryzacja

Aplikacja używa Basic Authentication.

Dane logowania:

```text
login: admin
hasło: password
```

## Endpointy API

### Pobranie wszystkich produktów

```http
GET /api/products
```

### Pobranie produktu po ID

```http
GET /api/products/{id}
```

### Dodanie produktu

```http
POST /api/products
```

Przykładowe body:

```json
{
  "name": "Laptop",
  "price": 3000,
  "quantity": 5
}
```

### Aktualizacja produktu

```http
PUT /api/products/{id}
```

### Usunięcie produktu

```http
DELETE /api/products/{id}
```

## Walidacja danych

Przykład błędnego requesta:

```json
{
  "name": "",
  "price": -10,
  "quantity": -5
}
```

Przykładowa odpowiedź:

```json
{
  "blad": "Błąd walidacji danych",
  "pola": {
    "name": "Nazwa nie może być pusta",
    "price": "Cena musi być większa lub równa 0",
    "quantity": "Ilość musi być większa lub równa 0"
  }
}
```

## Autor

Oleksandr Illiashenko
