# OpenWeatherMap API Automation Framework

[![OpenWeatherMap API Tests](https://github.com/5372pamella/OpenWeatherMap-RestAssured/actions/workflows/maven.yml/badge.svg)](https://github.com/5372pamella/OpenWeatherMap-RestAssured/actions/workflows/maven.yml)

## 1. Project Overview

This project is a REST API automation testing framework developed using **Java, RestAssured, and TestNG**.

The framework automates positive and negative test scenarios for the OpenWeatherMap Weather Stations API.

The main objective is to validate API functionality, verify HTTP response status codes, and perform response body assertions to ensure the API behaves as expected.

This project demonstrates practical API automation testing skills, including request specification, payload management, response validation, test dependencies, and reusable framework components.

## 2. Technologies and Tools

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| RestAssured 5.5.0 | REST API automation |
| TestNG 7.11.0 | Test execution and test management |
| Maven | Dependency and project management |
| Hamcrest | Response body assertions |
| IntelliJ IDEA | Development environment |
| Git | Version control |
| GitHub | Source code repository |
| OpenWeatherMap API | API under test |

## 3. API Under Test

**API:** OpenWeatherMap Weather Stations API

**Base URL:**
`https://api.openweathermap.org/data/3.0`

**Endpoint:**
`/stations`

The framework tests the following HTTP methods:

- POST – Create a weather station.
- GET – Retrieve all weather stations.
- GET – Retrieve a weather station by ID.
- PUT – Update an existing weather station.
- DELETE – Delete a weather station.

## 4. Project Structure

The project follows a modular structure to promote code reusability and maintainability.

```text
OpenWeatherMapRestAssured
│
├── src
│   └── test
│       └── java
│           │
│           ├── commons
│           │   ├── BasePath.java
│           │   └── TestData.java
│           │
│           ├── payloadbuilder
│           │   └── StationPayload.java
│           │
│           ├── requestbuilder
│           │   └── BaseRequest.java
│           │
│           └── tests
│               ├── WeatherStationPositiveTests.java
│               └── WeatherStationNegativeTests.java
│
├── pom.xml
└── README.md
```

### Package Responsibilities

**commons**
- `BasePath.java` – Stores the API base URL and endpoint constants.
- `TestData.java` – Stores shared test data and retrieves the API key from an environment variable.

**payloadbuilder**
- `StationPayload.java` – Builds request payloads for creating and updating weather stations.

**requestbuilder**
- `BaseRequest.java` – Provides a reusable RestAssured request specification, including the base URI, JSON content type, and API key.

**tests**
- `WeatherStationPositiveTests.java` – Contains positive API test scenarios.
- `WeatherStationNegativeTests.java` – Contains negative API test scenarios.

## 5. Test Coverage

The framework contains **14 automated test scenarios**, covering both positive and negative API behaviour.

### 5.1 Positive Test Scenarios

| No. | Test Scenario | Expected Status |
|---|---|---|
| 1 | Create a weather station | 201 |
| 2 | Retrieve all weather stations | 200 |
| 3 | Retrieve a weather station by ID | 200 |
| 4 | Update an existing weather station | 200 |
| 5 | Verify the updated weather station | 200 |
| 6 | Delete a weather station | 204 |
| 7 | Verify the deleted weather station | 404 |

Positive tests validate successful API operations, response status codes, and relevant response body fields.

### 5.2 Negative Test Scenarios

| No. | Test Scenario | Expected Status |
|---|---|---|
| 1 | Retrieve a non-existing weather station | 404 |
| 2 | Create a station without a name | 400 |
| 3 | Create a station with an empty name | 400 |
| 4 | Create a station with an invalid latitude | 400 |
| 5 | Create a station with an invalid longitude | 400 |
| 6 | Retrieve stations using an invalid API key | 401 |
| 7 | Retrieve a station using an invalid ID format | 400 |

Negative tests validate how the API handles invalid input, missing data, invalid credentials, and unsuccessful requests.

## 6. Framework Features

The framework incorporates the following features:

- **Reusable Request Specification:** Centralised request configuration using RestAssured.
- **Payload Builder:** Separate methods for creating and updating weather station request bodies.
- **Centralised Configuration:** Shared API paths and test data.
- **Environment Variable:** Secure API key configuration without hardcoding credentials.
- **TestNG Annotations:** Test organisation and execution dependencies.
- **Hamcrest Matchers:** Response body validation using assertions such as `equalTo()`, `hasItem()`, and other matchers.
- **Positive and Negative Testing:** Validation of successful and unsuccessful API operations.
- **Test Dependencies:** Ensures dependent operations execute in the required order.

## 7. Prerequisites

Before running the project, ensure the following are installed:

1. Java Development Kit (JDK) 21 or later.
2. Apache Maven.
3. IntelliJ IDEA or another Java IDE.
4. Git.
5. A valid OpenWeatherMap API key with access to the Weather Stations API.

## 8. Project Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/5372pamella/OpenWeatherMap-RestAssured.git
```

Navigate into the project directory:

```bash
cd OpenWeatherMapRestAssured
```

### Step 2: Configure the API Key

The framework retrieves the API key from an environment variable named:

`OPENWEATHER_API_KEY`

The API key is not hardcoded in the source code.

**Windows PowerShell:**

```powershell
[Environment]::SetEnvironmentVariable(
    "OPENWEATHER_API_KEY",
    "YOUR_API_KEY",
    "User"
)
```

Replace `YOUR_API_KEY` with your own valid API key.

Restart IntelliJ IDEA or open a new terminal after setting the environment variable so the updated environment is available.

**macOS/Linux:**

```bash
export OPENWEATHER_API_KEY="YOUR_API_KEY"
```

Do not commit your actual API key or other credentials to GitHub.

### Step 3: Install Maven Dependencies

From the project root directory, run:

```bash
mvn clean install
```

This downloads the required dependencies and builds the project.

## 9. Running the Tests

To execute the complete test suite:

```bash
mvn test
```

To execute the positive test class individually, run it from IntelliJ IDEA:

`WeatherStationPositiveTests.java`

To execute the negative test class individually, run:

`WeatherStationNegativeTests.java`

The tests can also be executed directly from IntelliJ IDEA by right-clicking the relevant test class and selecting **Run**.

## 10. Test Execution Results

The complete test suite was successfully executed during development.

| Test Category | Tests | Passed | Failed |
|---|---:|---:|---:|
| Positive Tests | 7 | 7 | 0 |
| Negative Tests | 7 | 7 | 0 |
| **Total** | **14** | **14** | **0** |

**Overall Result: 14/14 tests passed (100% pass rate).**

These results represent the successful test execution during project development.

## 11. Skills Demonstrated

This project demonstrates practical experience with:

- Java programming.
- REST API automation testing.
- RestAssured.
- HTTP methods and status codes.
- JSON request and response validation.
- Positive and negative testing techniques.
- TestNG test organisation and dependencies.
- Hamcrest assertions.
- Reusable automation framework design.
- Maven dependency management.
- Environment variable configuration.
- Git and GitHub version control.

## 12. Future Improvements

Potential enhancements for future development include:

- Integrating automated test execution with GitHub Actions.
- Adding detailed test execution reports.
- Implementing additional API validation scenarios.
- Improving test data management.
- Introducing data-driven testing.
- Enhancing logging and failure diagnostics.

## 13. Repository

**GitHub Repository:**

[OpenWeatherMap RestAssured API Automation Framework](https://github.com/5372pamella/OpenWeatherMap-RestAssured)

---

**Author:** Sphindile Pamella Luthuli

**Project:** OpenWeatherMap API Automation Framework

**Focus:** REST API Automation Testing