# Web Automation Framework with Selenium

This project is a Web UI test automation framework developed with **Java 17, Selenium WebDriver, Cucumber, JUnit, Maven, WebDriverManager, and GitHub Actions**.

It was created as part of a QA Automation portfolio to demonstrate professional practices in Web testing, BDD, Page Object Model, browser configuration, headless execution, screenshot evidence on failure, and CI/CD-ready automated test execution.

---

## 🚀 Technologies Used

- Java 17
- Selenium WebDriver
- Cucumber
- JUnit
- Maven
- Gherkin
- WebDriverManager
- Hamcrest
- GitHub Actions

---

## 📌 Project Overview

This framework validates Web UI flows using BDD scenarios written in Gherkin.

The project uses the public SauceDemo application to demonstrate Web test automation practices, including:

- Login validation
- Negative login validation
- Product listing validation
- Shopping cart validation
- Checkout flow validation
- Negative checkout validation
- Page Object Model
- Browser configuration through system properties
- Headless execution for CI/CD
- Screenshot attachment on failed scenarios

Tested application:

```text
https://www.saucedemo.com/
```

---

## ✅ Test Scenarios Covered

The project currently covers the main Web user flows:

- Validate successful login
- Validate login with invalid credentials
- Validate locked out user login
- Validate products list
- Validate adding a product to the cart
- Validate removing a product from the cart
- Validate cart product details
- Validate complete checkout flow
- Validate checkout without required customer information

Example scenario:

```gherkin
@smoke @checkout
Scenario: Validate complete checkout flow
  Given I access the SauceDemo login page
  When I login with username "standard_user" and password "secret_sauce"
  And I add the backpack product to the cart
  And I access the shopping cart
  And I proceed to checkout
  And I fill checkout information with first name "Kauany", last name "Cardoso" and postal code "13300-000"
  And I finish the checkout
  Then I should see the checkout success message "Thank you for your order!"
```

---

## 📁 Project Structure

```text
web-automation-selenium
├── .github
│   └── workflows
│       └── web-tests.yml
├── src
│   └── test
│       ├── java
│       │   ├── config
│       │   │   └── EnvironmentConfig.java
│       │   ├── drivers
│       │   │   └── DriverFactory.java
│       │   ├── hooks
│       │   │   └── Hooks.java
│       │   ├── pages
│       │   │   ├── BasePage.java
│       │   │   ├── CartPage.java
│       │   │   ├── CheckoutPage.java
│       │   │   ├── LoginPage.java
│       │   │   └── ProductsPage.java
│       │   ├── runner
│       │   │   └── RunnerTest.java
│       │   ├── steps
│       │   │   └── SauceDemoSteps.java
│       │   └── utils
│       │       └── ScreenshotUtils.java
│       └── resources
│           └── features
│               └── sauce_demo.feature
├── .gitignore
├── pom.xml
└── README.md
```

---

## 🧱 Framework Architecture

This framework follows a layered architecture to keep the code clean, reusable, and maintainable.

### Feature Layer

Contains BDD scenarios written in Gherkin.

```text
src/test/resources/features
```

### Step Definitions Layer

Implements the Gherkin steps and performs assertions.

```text
src/test/java/steps
```

### Page Object Layer

Centralizes page elements and actions, keeping test logic separated from UI locators.

```text
src/test/java/pages
```

### Driver Layer

Centralizes WebDriver creation, browser configuration, ChromeOptions, headless execution, and driver shutdown.

```text
src/test/java/drivers
```

### Hooks Layer

Controls test setup and teardown using Cucumber hooks.

```text
src/test/java/hooks
```

### Config Layer

Centralizes environment and execution configuration such as base URL, browser, and headless mode.

```text
src/test/java/config
```

### Utils Layer

Contains reusable utilities such as screenshot capture for failed scenarios.

```text
src/test/java/utils
```

---

## 🧪 How to Run the Tests

### Prerequisites

Make sure you have installed:

- Java 17+
- Maven
- Google Chrome
- Git

### Run all tests

```bash
mvn clean test
```

### Run tests in headless mode

```bash
mvn clean test -Dheadless=true
```

### Run tests by tag

Run Web tests:

```bash
mvn clean test -Dcucumber.filter.tags="@web"
```

Run smoke tests:

```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
```

Run regression tests:

```bash
mvn clean test -Dcucumber.filter.tags="@regression"
```

Run negative tests:

```bash
mvn clean test -Dcucumber.filter.tags="@negative"
```

### Run with custom base URL

```bash
mvn clean test -DbaseUrl=https://www.saucedemo.com/
```

---

## 📊 Test Reports

After test execution, reports are generated in:

```text
target/cucumber-reports/
```

HTML report:

```text
target/cucumber-reports/cucumber.html
```

JSON report:

```text
target/cucumber-reports/cucumber.json
```

When a scenario fails, a screenshot is automatically attached to the Cucumber report.

---

## 🔄 CI/CD

This project is prepared to run with **GitHub Actions** using headless browser execution.

The pipeline performs:

- Repository checkout
- Java 17 setup
- Maven dependency cache
- Chrome browser setup
- Headless automated test execution
- Cucumber report upload as an artifact

---

## 🔎 Good Practices Applied

- BDD with Cucumber and Gherkin
- Selenium WebDriver automation
- Page Object Model
- Centralized DriverFactory
- Browser configuration with ChromeOptions
- Headless execution support
- Environment configuration using system properties
- Explicit waits through BasePage
- Screenshot capture on failed scenarios
- Tags for selective test execution
- Cucumber HTML and JSON reports
- Git-ready structure with `.gitignore`
- CI/CD-ready execution with GitHub Actions

---

## 📌 Future Improvements

- Add cross-browser execution support
- Add parallel test execution
- Add Allure Reports integration
- Add visual testing examples
- Add retry strategy for flaky tests
- Add Docker support for test execution
- Add test data externalization
- Add accessibility testing examples

---

## 👩‍💻 Author

**Kauany Cardoso**  
QA Automation Engineer focused on Web, Mobile, and API testing.

---

⭐ This project is part of my QA Automation portfolio.