# Hello World API

A simple Java-based HTTP API that validates a user-provided name and returns a greeting based on predefined rules.

## Tech Stack

- Java 17
- Spring Boot
- Maven
- JUnit 5

## How to Run

1. Open IntelliJ Idea
2. Open Terminal
3. Then run `./mvnw spring-boot:run`
4. This will start application

## API Endpoint

### GET /hello-world

#### Query Parameter
- `name` (optional)

#### Behavior
- If the first letter of `name` is between **A–M** (case-insensitive), the API responds with **200 OK**
- If the first letter is between **N–Z**, or the input is missing or invalid, the API responds with **400 Bad Request**

By default app will run on port 8080. 

## Sample Outputs

### Valid
```http
{
  "message": "Hello Bob"
}
```

### Invalid
```http
{
  "error": "Invalid Input"
}
```

## How to Run Tests

1. Open IntelliJ Idea
2. Open Terminal
3. Then run `./mvnw test`
4. This will run test and give output like follow

```text
Results:
 
 Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
```