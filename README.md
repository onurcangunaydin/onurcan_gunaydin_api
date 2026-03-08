# Petstore API Test Automation Framework

A Java-based API test automation framework for the Petstore REST API. Provides comprehensive testing of Pet CRUD operations using REST Assured and TestNG.

## Tech Stack

| Technology | Version |
|------------|---------|
| Java | 21 |
| Maven | 3.x |
| REST Assured | 5.5.0 |
| TestNG | 7.10.2 |
| Jackson | 2.18.2 |
| Allure | 2.29.1 |
| AspectJ | 1.9.24 |

## Project Structure

```
src/
├── main/java/com/petstore/
│   ├── endpoints/
│   │   └── PetEndpoint.java        # REST API client methods
│   └── models/
│       ├── Pet.java                 # Pet model (Java Record)
│       ├── Category.java            # Category model
│       └── Tag.java                 # Tag model
└── test/java/com/petstore/tests/
    ├── BaseApiTest.java             # Base test class & configuration
    └── PetCrudTest.java             # Pet CRUD test scenarios
```

## API Endpoints Under Test

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/pet` | Create a new pet |
| GET | `/pet/{petId}` | Get pet by ID |
| PUT | `/pet` | Update an existing pet |
| DELETE | `/pet/{petId}` | Delete a pet |
| GET | `/pet/findByStatus?status={status}` | Find pets by status |

**Base URL:** `https://petstore.swagger.io/v2`

## Test Scenarios

### Positive Tests
- **testCreatePet** - Creates a pet and validates the response
- **testGetPet** - Retrieves a created pet and verifies all fields
- **testUpdatePet** - Updates pet name/status and verifies persistence
- **testDeletePet** - Deletes a pet and verifies 404 on subsequent GET
- **testFindByStatus** - Searches pets by status filter

### Negative Tests
- **testGetNonExistingPet** - Validates 404 for a non-existing pet
- **testCreatePetWithInvalidBody** - Validates error on invalid JSON body
- **testDeleteNonExistingPet** - Validates 404 when deleting a non-existing pet

## Setup

### Prerequisites
- Java 21+
- Maven 3.x

### Install Dependencies

```bash
mvn clean install -DskipTests
```

## Running Tests

### Run All Tests

```bash
mvn test
```

### Generate & Serve Allure Report

```bash
mvn allure:serve
```

This analyzes test results and opens an interactive report in the browser.

### Save Allure Report

```bash
mvn allure:report
```

The report is saved to `target/site/allure-maven-plugin/`.

## Reporting

The framework provides detailed test reports through Allure integration:

- **Epic:** Petstore API
- **Feature:** Pet CRUD Operations
- **Severity Levels:** BLOCKER, CRITICAL, NORMAL, MINOR
- Automatic HTTP request/response logging
- Detailed failure reports with full trace
