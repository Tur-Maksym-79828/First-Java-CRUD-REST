# First Java CRUD – REST API

Customer management REST API built with Java and Spring Boot.

**Student ID:** 79828

## Running the application

Requirements: JDK 21 or newer. No database installation is needed.

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux / macOS:

```bash
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`. Swagger UI is available at `http://localhost:8080/swagger-ui.html`.

Data is stored in an H2 file database in the `data/` directory, so it is kept between restarts.

Run the tests:

```powershell
.\mvnw.cmd test
```

## API endpoints

| Method | Endpoint                    | Description                        | Status codes  |
|--------|-----------------------------|------------------------------------|---------------|
| GET    | `/api/customers`            | Return all customers               | 200           |
| GET    | `/api/customers?name=John`  | Filter by first or last name (partial, case-insensitive) | 200 |
| GET    | `/api/customers/{id}`       | Return a customer by ID            | 200, 400, 404 |
| POST   | `/api/customers`            | Create a customer                  | 201, 400      |
| PUT    | `/api/customers/{id}`       | Update a customer                  | 200, 400, 404 |
| DELETE | `/api/customers/{id}`       | Delete a customer                  | 204, 400, 404 |
| GET    | `/api/customers/statistics` | Total number of customers and contributor student ID | 200 |
| GET    | `/api/info`                 | Application information (no authentication) | 200  |

All fields (`firstName`, `lastName`, `email`) are required and `email` must be a valid address.

## Example requests

The commands below use `curl` in a Bash shell (on Windows use Git Bash).

```bash
curl -i -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Smith","email":"john.smith@example.com"}'

curl -i http://localhost:8080/api/customers

curl -i http://localhost:8080/api/customers/1

curl -i "http://localhost:8080/api/customers?name=John"

curl -i -X PUT http://localhost:8080/api/customers/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Brown","email":"john.brown@example.com"}'

curl -i -X DELETE http://localhost:8080/api/customers/1

curl -i http://localhost:8080/api/customers/statistics

curl -i http://localhost:8080/api/info
```

Response of `/api/info`:

```json
{"studentId":"79828","applicationName":"First-Java-CRUD-REST","version":"1.0.0"}
```

## Pull Requests

This assignment was completed by one person using a second GitHub account, as permitted by the lecturer.

- Statistics endpoint: https://github.com/Tur-Maksym-79828/First-Java-CRUD-REST/pull/1

## Screenshots

### Application running locally

![Application running locally](doc/01-application-running.png)

### POST – create a customer (201)

![POST – create a customer (201)](doc/02-post-create.png)

### GET – all customers (200)

![GET – all customers (200)](doc/03-get-all.png)

### GET – customer by ID (200)

![GET – customer by ID (200)](doc/04-get-by-id.png)

### PUT – update a customer (200)

![PUT – update a customer (200)](doc/05-put-update.png)

### Filtering by name (200)

![Filtering by name (200)](doc/06-filter-by-name.png)

### DELETE – delete a customer (204)

![DELETE – delete a customer (204)](doc/07-delete.png)

### Error – customer not found (404)

![Error – customer not found (404)](doc/08-error-404.png)

### Error – invalid data (400)

![Error – invalid data (400)](doc/09-error-400.png)

### Application information (200)

![Application information (200)](doc/10-info.png)

### Customer statistics (200)

![Customer statistics](doc/11-statistics.png)
