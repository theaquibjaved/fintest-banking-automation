

# FinTest Banking Automation

A hybrid UI and API test automation framework for the [ParaBank](https://parabank.parasoft.com/parabank/index.htm) demo banking application, built with Java, Selenium, Cucumber, TestNG and REST Assured.

## Features

- Page Object Model with a shared `BasePage` for reusable actions and explicit waits.
- BDD scenarios written in Gherkin using Cucumber.
- Dependency injection between step definitions and hooks using PicoContainer.
- Thread-safe WebDriver management using `ThreadLocal`.
- Parallel execution support using TestNG and Cucumber.
- Chrome, Edge and Firefox support, with headless mode for Chrome.
- API automation using REST Assured.
- Test data management using JSON and Excel.
- UI and API balance validation.
- Unified Extent HTML report for UI and API execution.
- Cucumber HTML and JSON reports.
- Screenshot capture after every UI step and on failure.
- Logging with Log4j2.
- Environment-based configuration for local and hosted ParaBank.
- Docker-based local ParaBank setup.
- GitHub Actions CI workflow.

## Tech Stack

| Tool | Version |
|---|---|
| Java | 21 |
| Selenium | 4.27.0 |
| Cucumber | 7.20.1 |
| TestNG | 7.10.2 |
| REST Assured | 5.5.0 |
| Extent Reports | 5.1.2 |
| Log4j2 | 2.24.3 |
| Jackson Databind | 2.18.2 |
| Apache POI | 5.3.0 |
| Build tool | Maven |
| Containerization | Docker |
| CI/CD | GitHub Actions |

## Project Structure

```text
fintest-banking-automation/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/aquib/fintest/
│   │           ├── config/
│   │           ├── driver/
│   │           ├── pages/
│   │           ├── utils/
│   │           └── reporting/
│   │
│   └── test/
│       ├── java/
│       │   └── com/aquib/fintest/
│       │       ├── stepdefinitions/
│       │       ├── runners/
│       │       ├── hooks/
│       │       └── api/
│       │
│       └── resources/
│           ├── features/
│           ├── testdata/
│           ├── config/
│           └── log4j2.xml
│
├── docs/
│   ├── test-plan/
│   │   └── Test_Plan.md
│   └── test-cases/
│       └── FinTest_Test_Scenarios_and_Cases.xlsx
│
├── .github/
│   └── workflows/
│
├── ARCHITECTURE.md
├── TEST_COVERAGE.md
├── README.md
├── pom.xml
└── .gitignore
```

## Getting Started

### Prerequisites

- JDK 21
- Maven
- Docker Desktop (for local ParaBank execution)
- Chrome, Edge or Firefox
- Git

### 1. Clone the repository

```bash
git clone https://github.com/theaquibjaved/fintest-banking-automation.git

cd fintest-banking-automation
```

### 2. Configure ParaBank environment

FinTest supports two execution environments.

| Environment | Application |
|---|---|
| Local | ParaBank running inside a Docker container |
| Hosted | Public ParaBank demo application |

**Local Docker setup**

Start the ParaBank container:

```bash
docker run -d \
  --name fintest-parabank \
  -p 8080:8080 \
  parasoft/parabank:latest
```

Local application URL:

`http://localhost:8080/parabank/index.htm`

**Hosted environment**

`https://parabank.parasoft.com/parabank/index.htm`

### 3. Create the configuration file

Create:

`src/test/resources/config/config.properties`

```properties
environment=local

local.base.url=http://localhost:8080/parabank
hosted.base.url=https://parabank.parasoft.com/parabank

browser=chrome
implicit.wait=0
explicit.wait=10
headless=false

username=YOUR_USERNAME
password=YOUR_PASSWORD

api.username=YOUR_API_USERNAME
api.password=YOUR_API_PASSWORD

api.response.time.limit=5000
```

The `environment` property selects the target application.

Override it using a Maven system property:

```bash
mvn clean test -Denv=hosted
```

Supported browsers: `chrome`, `edge`, `firefox`.

The `headless` setting applies to Chrome only.

**Security:** Keep actual credentials in your local configuration file. Never commit them to Git.

### 4. Update test data

- `src/test/resources/testdata/users.json`: Configure username, account number and transfer amount.
- `src/test/resources/testdata/users.xlsx`: Maintain user credentials and profile information in the `users` sheet.
- `src/test/resources/features/login.feature`: Update the username used in JSON and Excel scenarios.

The configured username must match the relevant test data.

## Running Tests

| Command | What runs |
|---|---|
| `mvn clean test` | UI and API tests |
| `mvn clean test -Dtest=TestRunnerTest` | Cucumber UI scenarios |
| `mvn clean test -Dtest=ApiTest` | API tests |
| `mvn clean test -Denv=hosted` | Tests against hosted ParaBank |

## Test Coverage

### UI scenarios

| Scenario | Tag |
|---|---|
| Login with valid credentials | `@login` |
| View account overview | `@accountOverview` |
| Open account details | `@accountDetails` |
| View transaction history | `@transactionHistory` |
| Transfer funds and verify balances | `@transferFunds` |
| Login using JSON test data | `@jsonTestDataLogin` |
| Login using Excel test data | `@excelTestDataLogin` |

### API tests

| Test | Validation |
|---|---|
| `getCustomer` | Retrieve customer details |
| `createAccount` | Create a checking account |
| `validateCustomerResponseTime` | Validate response time |
| `testInvalidLogin` | Verify invalid login returns HTTP 400 |
| `testMissingAuthentication` | Disabled because the endpoint does not enforce authentication |

## Parallel Execution

FinTest is designed with parallel execution support.

- `ThreadLocal` WebDriver management provides isolated browser instances per execution thread.
- TestNG provides test execution and parallel configuration.
- Cucumber supports parallel scenario execution through its TestNG DataProvider.

## Reports and Logs

FinTest generates a consolidated Extent report containing both UI and API execution results.

| Output | Location |
|---|---|
| Unified Extent HTML report | `target/extent-reports/ExtentReport.html` |
| Cucumber HTML report | `target/cucumber-reports/cucumber.html` |
| Cucumber JSON report | `target/cucumber-reports/cucumber.json` |
| Log file | `logs/fintest.log` |

## Continuous Integration

FinTest includes a GitHub Actions workflow that runs on pushes and pull requests targeting the `master` branch.

The workflow:

1. Checks out the repository.
2. Sets up Java 21.
3. Starts ParaBank using a Docker service container.
4. Creates test configuration using GitHub repository secrets.
5. Waits for ParaBank to become available.
6. Executes Maven tests using headless Chrome.
7. Uploads generated reports as workflow artifacts.

Required repository secrets:

- `PARABANK_USERNAME`
- `PARABANK_PASSWORD`

Configure them under **Settings → Secrets and variables → Actions**.

## Test Documentation

Supporting QA documentation is maintained in the `docs/` directory and project root.

| Document | Description |
|---|---|
| [Test Plan](docs/test-plan/Test_Plan.md) | Testing objectives, scope, approach, environment, risks and exit criteria |
| [Test Scenarios & Test Cases](docs/test-cases/FinTest_Test_Scenarios_and_Cases.xlsx) | Detailed test scenarios, preconditions, test steps, expected results and automation status |
| [Test Coverage](TEST_COVERAGE.md) | Overview of UI, API and integration test coverage |
| [Framework Architecture](ARCHITECTURE.md) | Framework components, architecture and execution flow |

## Known Limitations

- ParaBank is a demo banking application, so application data can be reset.
- Account numbers and balances depend on the current test environment.
- Fund transfers modify account balances.
- Account creation generates persistent test data.
- Shared test accounts can introduce state conflicts between test executions.
- CI execution still requires further stabilization.

## Author

**[Aquib Javed](https://github.com/theaquibjaved)**

GitHub Repository: [fintest-banking-automation](https://github.com/theaquibjaved/fintest-banking-automation)