# TestGIT

## Selenium TestNG POM Project

This project provides a Selenium automation framework using Java, TestNG, and the
Page Object Model (POM) design pattern. It includes a sample login test for
`https://the-internet.herokuapp.com`.

### Project Structure

```
src
├── main
│   └── java
│       └── com.example
│           ├── config
│           ├── driver
│           └── pages
└── test
    ├── java
    │   └── com.example.tests
    └── resources
        └── config.properties
```

### Prerequisites

- Java 17+
- Maven
- Chrome, Firefox, or Edge installed locally

### Configuration

Edit `src/test/resources/config.properties` to change the base URL, browser,
headless mode, and timeouts. You can also override values via system properties:

```
mvn test -Dbrowser=firefox -Dheadless=true -DtimeoutSeconds=15
```

### Run Tests

```
mvn test
```

The TestNG suite is defined in `testng.xml`.