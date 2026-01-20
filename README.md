# Java Selenium TestNG POM Framework

This project is a ready-to-run Selenium automation framework using Java, TestNG,
and the Page Object Model (POM) design pattern.

## Tech Stack

- Java 17
- Maven
- Selenium
- TestNG
- WebDriverManager

## Project Structure

```
src
├── main
│   └── java
│       └── com/example/framework
│           ├── base
│           │   └── DriverFactory.java
│           ├── pages
│           │   ├── BasePage.java
│           │   └── LoginPage.java
│           └── utils
│               └── ConfigLoader.java
└── test
    ├── java
    │   └── com/example/tests
    │       ├── BaseTest.java
    │       └── LoginTest.java
    └── resources
        ├── config.properties
        └── testng.xml
```

## Configuration

Edit `src/test/resources/config.properties`:

```
browser=chrome
headless=false
baseUrl=https://the-internet.herokuapp.com
implicitWait=5
explicitWait=10
```

## Run Tests

```bash
mvn test
```

## Notes

- The sample test uses https://the-internet.herokuapp.com/login.
- Drivers are handled automatically by WebDriverManager.