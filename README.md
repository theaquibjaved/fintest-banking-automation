# FinTest Banking Automation

A UI and API test automation framework for the [ParaBank](https://parabank.parasoft.com/parabank/index.htm) demo banking application, built with Java, Selenium, Cucumber, TestNG and REST Assured.

## Features

- Page Object Model with a shared `BasePage` for explicit waits and actions
- BDD scenarios written in Gherkin
- Dependency injection between step definitions and hooks (PicoContainer)
- Thread-safe WebDriver (`ThreadLocal`) with parallel scenario execution
- Chrome, Edge and Firefox support, with headless mode for Chrome
- API tests with REST Assured
- Test data from JSON and Excel
- Cucumber HTML, JSON and Extent reports, with a screenshot after every step
- Logging with Log4j2
- CI with GitHub Actions

## Tech Stack

| Tool | Version |
|---|---|
| Java | 21 |
| Selenium | 4.27.0 |
| Cucumber | 7.20.1 |
| TestNG | 7.10.2 |
| REST Assured | 5.5.0 |
| Log4j2 | 2.24.3 |
| Jackson Databind | 2.18.2 |
| Apache POI | 5.3.0 |
| Extent Reports Cucumber 7 Adapter | 1.14.0 |
| Build tool | Maven |

## Project Structure

```
fintest-banking-automation/
├── .github/workflows/ci.yml      # CI pipeline
├── pom.xml
├── testng.xml                    # Suite file for the Cucumber runner
└── src/
    ├── main/java/com/aquib/fintest/
    │   ├── config/               # ConfigReader
    │   ├── driver/               # DriverFactory
    │   ├── pages/                # Page objects
    │   └── utils/                # LoggerUtil
    └── test/
        ├── java/com/aquib/fintest/
        │   ├── api/              # API specs and tests
        │   ├── context/          # TestContext
        │   ├── hooks/            # Browser setup, teardown, screenshots
        │   ├── runners/          # TestRunnerTest
        │   ├── stepdefinitions/
        │   ├── testdata/         # UserData model
        │   └── utils/            # ExcelReader, JsonReader
        └── resources/
            ├── config/           # config.properties.example
            ├── features/         # login.feature
            └── testdata/         # users.json, users.xlsx
```

## Getting Started

### Prerequisites

- JDK 21
- Maven
- Chrome, Edge or Firefox
- A registered [ParaBank](https://parabank.parasoft.com/parabank/register.htm) user with at least two accounts (needed for the transfer scenario)

### 1. Clone the repository

```bash
git clone https://github.com/theaquibjaved/fintest-banking-automation.git
cd fintest-banking-automation
```

### 2. Create the configuration file

Create `src/test/resources/config/config.properties`:

```properties
browser=chrome
headless=false
base.url=https://parabank.parasoft.com/parabank/index.htm
implicit.wait=0
explicit.wait=10
username=YOUR_USERNAME
password=YOUR_PASSWORD
```

`browser` accepts `chrome`, `edge` or `firefox`. The `headless` setting applies to Chrome only.

### 3. Update the test data

- `src/test/resources/testdata/users.json`: set `username`, `accountNumber`, `expectedBalance` and `transferAmount` to match your ParaBank account.
- `src/test/resources/testdata/users.xlsx`: sheet `users`, with a header row followed by `username`, `password`, `firstName`, `lastName`.
- `src/test/resources/features/login.feature`: replace `"aquib"` with your username.

The username in `config.properties` must also exist in `users.json`.

## Running Tests

| Command | What runs |
|---|---|
| `mvn clean test` | API tests and `@smoke` scenarios |
| `mvn clean test -Dtest=TestRunnerTest` | `@smoke` scenarios only |
| `mvn clean test -Dtest=ApiTest` | API tests only |
| `mvn clean test -Dtest=TestRunnerTest -Dcucumber.filter.tags="@smoke or not @smoke"` | All UI scenarios |

## Test Coverage

### UI scenarios

| Scenario | Tag      |
|---|----------|
| Login with valid credentials | `@login`         |
| View account overview and verify balance | `@accountOverview`        |
| Open account details | `@accountDetails`        |
| View transaction history | `@transactionHistory`        |
| Transfer funds between accounts and verify balances | `@transferFunds`        |
| Login using JSON test data | `@jsonTestDataLogin` |
| Login using Excel test data | `@excelTestDataLogin`        |

### API tests

| Test | Checks |
|---|---|
| `getCustomer` | Customer details are returned |
| `createAccount` | A new checking account is created |
| `validateCustomerResponseTime` | Response arrives within 5 seconds |
| `testInvalidLogin` | Invalid credentials return HTTP 400 |
| `testMissingAuthentication` | Disabled, because ParaBank does not enforce authentication on this endpoint |

## Reports and Logs

| Output | Location |
|---|---|
| Cucumber HTML report | `target/cucumber-reports/cucumber.html` |
| Cucumber JSON report | `target/cucumber-reports/cucumber.json` |
| Extent report | Timestamped folder under `target/extent-reports/` |
| Log file | `logs/fintest.log` |

## Continuous Integration

The GitHub Actions workflow runs on pushes and pull requests to `master`. It runs the tests with headless Chrome and uploads the reports as artifacts.

Add these repository secrets under **Settings → Secrets and variables → Actions**:

- `PARABANK_USERNAME`
- `PARABANK_PASSWORD`

## Known Limitations

- ParaBank is a shared public demo, so its data can be reset at any time. Account numbers and balances may then need updating.
- The transfer scenario changes account balances, so `expectedBalance` can become outdated after a run.
- Scenarios run in parallel against the same user, so a transfer can affect balance checks running at the same time.
- `createAccount` opens a new account for the demo user on every run.

## Author

**[Aquib Javed](https://github.com/theaquibjaved)**