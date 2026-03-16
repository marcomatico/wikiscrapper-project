# Wiki Scrapper

A multi-module Maven project developed to solve a technical interview challenge.

## Project Structure

-   `domain`: contains the core domain logic (`WikiScrapper`,
    interfaces, exceptions, unit tests)
-   `app`: contains the Spring Boot REST layer, configuration wiring,
    HTML/JSON clients, and integration tests

## Design Decisions

-   **BFS + visited set** to avoid infinite loops between pages that
    reference each other circularly
-   **Strategy via the `WikiPageReader` interface** to allow
    interchangeable use of `HtmlWikiPageReader` and `JsonWikiPageReader`
-   **Repository as a domain port** (`WikiPageRepository`) to keep the
    `domain` module independent from other modules
-   **Spring profiles**:
    -   `html` -\> uses the HTML client
    -   `json` -\> uses the JSON client
-   **404 handling** implemented with `WikiPageNotFoundException` and
    `@RestControllerAdvice`

## Running Tests

``` bash
mvn test
```

## Running the Application

### HTML profile

``` bash
mvn -pl app spring-boot:run -Dspring-boot.run.profiles=html
```

### JSON profile

``` bash
mvn -pl app spring-boot:run -Dspring-boot.run.profiles=json
```

## Endpoint

``` http
POST /wiki/scrap
Content-Type: application/json

"http://wikiscrapper.test/site1"
```

-   returns `200 OK` if the root link exists
-   returns `404 Not Found` if the root link does not exist

## Notes

In this project I used an **in-memory repository** only to make the
application runnable and testable in isolation.

In a real environment, `InMemoryWikiPageRepository` can be replaced with
the provided repository implementation without modifying the domain
module.
