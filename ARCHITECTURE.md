# FinTest – Framework Architecture

## 1. Overview

FinTest is a hybrid UI and API automation framework built using Java. It follows a layered architecture to keep test scenarios, application interactions, configuration, test data, and reporting responsibilities separate.

## 2. High-Level Architecture

```text
                 Test Execution Layer
                         |
              +----------+----------+
              |                     |
        Cucumber Tests           API Tests
              |                     |
        Step Definitions         ApiTest
              |                     |
        Page Objects          Request Specifications
              |                     |
        Selenium WebDriver       REST Assured
              |                     |
              +----------+----------+
                         |
                  ParaBank Application
                         |
                Reporting & Logging
```

## 3. Framework Components

### Test Layer
- **Feature Files:** Define UI test scenarios using Gherkin.
- **Step Definitions:** Connect Gherkin steps with Java implementation.
- **Test Runner:** Executes Cucumber scenarios through TestNG.
- **ApiTest:** Contains standalone API automation tests.

### Page Object Model
- **BasePage:** Provides reusable browser interaction methods and explicit waits.
- **LoginPage:** Handles login-related interactions.
- **DashboardPage:** Handles dashboard navigation.
- **AccountsOverviewPage:** Handles account overview and account details.
- Other page classes encapsulate their respective page interactions.

### Driver Management
- `DriverFactory` manages WebDriver creation and lifecycle.
- `ThreadLocal<WebDriver>` maintains separate driver instances per execution thread.
- Browser configuration is controlled through the framework configuration.

### API Layer
- REST Assured handles API requests and response validation.
- `RequestSpec` centralizes request configuration.
- `ResponseSpec` centralizes common response expectations.
- API tests validate customer information, login, account creation, and response behaviour.

### Test Data Management
- JSON files provide structured test data.
- Excel utilities support reading test data from spreadsheets.
- POJOs represent structured test data.
- Scenario Context supports sharing data between Cucumber steps.

### Configuration
- `ConfigReader` loads framework configuration.
- Environment-specific base URLs support local and hosted execution.
- Browser, wait, headless, and credential settings are configurable.
- Actual configuration and credentials are kept outside version control.

### Reporting and Logging
- `ExtentReportManager` manages the consolidated Extent HTML report.
- `CucumberExtentPlugin` captures Cucumber scenario results.
- `ApiTestListener` captures TestNG API test results.
- Log4j2 provides framework logging.
- Screenshots are captured and attached to reports when applicable.

## 4. Execution Flow

### UI Test Execution

1. TestNG invokes the Cucumber test runner.
2. Cucumber reads the feature files.
3. Step Definitions execute the corresponding Java methods.
4. Page Objects perform browser interactions.
5. DriverFactory provides the WebDriver instance.
6. Assertions validate the application behaviour.
7. CucumberExtentPlugin records scenario results.

### API Test Execution

1. TestNG invokes the API test methods.
2. RequestSpec provides the common request configuration.
3. REST Assured sends the API request.
4. ResponseSpec provides common response expectations.
5. Assertions validate the response.
6. ApiTestListener records the test results.

### Consolidated Reporting

Both UI and API execution results are written to the consolidated Extent report:

`target/extent-reports/ExtentReport.html`

## 5. Parallel Execution

The framework uses `ThreadLocal<WebDriver>` to support independent WebDriver instances across execution threads.

TestNG and Cucumber provide parallel execution capabilities. Actual scenario parallelism depends on the runner's DataProvider configuration and execution settings. The current runner configuration should be checked before enabling parallel execution.

## 6. Environment Support

The framework supports:

- **Local:** ParaBank running through Docker.
- **Hosted:** Public ParaBank application.

The environment is selected through the `env` system property or the configuration file.

## 7. Design Principles

- Separation of concerns
- Page Object Model
- Reusable request and response specifications
- Centralized configuration
- Thread-safe WebDriver management
- Data-driven testing
- Reusable reporting and logging components
- Maintainable and scalable test structure