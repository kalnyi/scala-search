# scala-search

A single-page employee search application built as a POC with Scala 2.13 and Akka HTTP.

## Features

- Search employees by name, surname or email (case-insensitive, partial match)
- In-memory employee store seeded from a CSV file
- REST API with JSON responses
- Interactive Swagger UI with OpenAPI 3.0 documentation

## Tech stack

| Layer | Technology |
|---|---|
| Language | Scala 2.13 |
| HTTP server | Akka HTTP 10.2 |
| JSON | spray-json |
| Tests | ScalaTest 3.2 + Akka HTTP TestKit |

## Getting started

**Prerequisites:** JDK 11+, sbt 1.9+

```bash
git clone https://github.com/kalnyi/scala-search.git
cd scala-search
sbt run
```

The server starts at **http://localhost:8080**. Press `ENTER` in the terminal to stop it.

## Endpoints

| Method | Path | Description |
|---|---|---|
| `GET` | `/` | Search UI |
| `GET` | `/search?q={term}` | JSON search API |
| `GET` | `/swagger` | Swagger UI |
| `GET` | `/api-docs` | OpenAPI 3.0 spec |

## Running tests

```bash
sbt test
```

31 tests across two suites: `EmployeeDbSpec` (search logic) and `RoutesSpec` (HTTP routes).
