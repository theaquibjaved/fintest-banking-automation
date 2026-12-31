# FinTest – Banking Application Test Plan

## 1. Document Information

| Field | Details |
|---|---|
| Project Name | FinTest – Banking Test Automation Framework |
| Application Under Test | ParaBank |
| Document Type | Test Plan |
| Version | 1.0 |
| Testing Type | Functional, UI, API and Integration Testing |
| Automation Framework | Java, Selenium, Cucumber, TestNG, REST Assured |
| Build Tool | Maven |

## 2. Objective

The objective of this test plan is to define the testing scope, approach, environment, resources, risks and exit criteria for validating the ParaBank application using the FinTest automation framework.

The primary goal is to validate banking workflows, verify application functionality, test API behaviour and ensure consistency between UI and API responses.

## 3. Application Overview

ParaBank is a demonstration banking application used to validate banking-related functionality, including:

- Customer authentication
- Account management
- Fund transfers
- Transaction history
- Customer and account APIs

FinTest automates selected application workflows through UI and API testing.

## 4. Scope of Testing

### 4.1 In Scope

**UI Functional Testing**
- Login with valid credentials.
- Login with invalid credentials.
- View account overview.
- View account details.
- View transaction history.
- Transfer funds between accounts.

**API Testing**
- Retrieve customer information.
- Authenticate customers through API.
- Create checking accounts.
- Validate API response status and body.
- Validate API response time.
- Validate invalid login behaviour.

**Integration Testing**
- Compare account balance displayed in the UI with the balance returned by the API.

### 4.2 Out of Scope

- Real banking transactions and payment gateway integration.
- Security penetration testing.
- Load and stress testing.
- Mobile application testing.
- Production banking infrastructure validation.
- Regulatory and compliance testing.

## 5. Testing Approach

FinTest follows a hybrid UI and API automation approach.

| Testing Layer | Technology | Testing Approach |
|---|---|---|
| UI Automation | Selenium WebDriver | Validate banking workflows through browser interactions |
| BDD | Cucumber | Define scenarios using Gherkin syntax |
| Test Execution | TestNG | Execute and manage automated tests |
| API Testing | REST Assured | Validate API requests and responses |
| Test Data | JSON and Excel | Manage structured test data |
| Reporting | Extent Reports | Consolidated UI and API reporting |
| Logging | Log4j2 | Capture execution information and errors |

### 5.1 UI Testing Approach

- Implement Page Object Model for maintainability.
- Use explicit waits for synchronization.
- Validate expected application behaviour using assertions.
- Maintain reusable browser interaction methods.
- Capture screenshots for relevant failures.

### 5.2 API Testing Approach

- Use REST Assured for API requests.
- Maintain reusable request and response specifications.
- Validate HTTP status codes and response payloads.
- Validate response time against configured thresholds.
- Cover positive and negative authentication scenarios.

### 5.3 Integration Testing Approach

Validate consistency between UI and API layers by comparing account balance values obtained from both sources.

## 6. Test Environment

| Component | Configuration |
|---|---|
| Operating System | Windows 11 |
| Programming Language | Java 21 |
| Build Tool | Maven 3.9.10 |
| Browser | Google Chrome |
| Application | ParaBank |
| Local Environment | Docker-based ParaBank |
| CI Environment | GitHub Actions |
| Automation Framework | FinTest |

### Application Environments

**Local Environment**

`http://localhost:8080/parabank`

**Hosted Environment**

`https://parabank.parasoft.com/parabank`

Environment selection and browser configuration are maintained through external configuration properties.

## 7. Test Data Management

- Store structured test data in JSON files.
- Support Excel-based test data through Apache POI.
- Use Java POJOs for structured data representation.
- Maintain reusable test data across scenarios where appropriate.
- Avoid committing actual credentials to version control.
- Keep environment-specific configuration outside the repository.

## 8. Entry Criteria

Testing can begin when:

- Application environment is accessible.
- Required test accounts and data are available.
- Java and Maven are configured.
- Required dependencies are installed.
- Automation framework is configured.
- Test scenarios are reviewed and ready for execution.

## 9. Exit Criteria

Testing can be considered complete when:

- Planned executable test scenarios have been executed.
- Critical failures are resolved or documented.
- Test execution results are reviewed.
- Automation reports are generated.
- Known limitations and outstanding issues are documented.

## 10. Risks and Mitigation

| Risk | Impact | Mitigation |
|---|---|---|
| Application downtime | Test execution failure | Verify application availability before execution |
| Test data changes | Inconsistent results | Maintain controlled test data |
| UI locator changes | UI automation failures | Centralize locators using Page Objects |
| Browser compatibility | Selenium execution issues | Maintain compatible browser and Selenium versions |
| Shared application state | Unpredictable test results | Manage test data and account state carefully |
| CI environment instability | Inconsistent pipeline results | Investigate environment-specific failures separately |

## 11. Test Deliverables

- Test Plan
- Test Scenarios and Test Cases
- Requirements Traceability Matrix
- Automated UI test scripts
- Automated API test scripts
- Test data files
- Automation execution reports
- Defect reports
- Framework architecture documentation

## 12. Assumptions and Dependencies

- ParaBank is used as a demonstration banking application.
- Test accounts and transactions are non-production data.
- Application behaviour may differ between local and hosted environments.
- Test execution depends on application availability.
- API behaviour depends on the application version and environment.
- Test results may be affected by persistent application data.

## 13. References

- FinTest GitHub Repository
- Framework README
- Framework Architecture Documentation
- Test Coverage Documentation