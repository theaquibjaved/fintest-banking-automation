# FinTest – Test Coverage

## 1. UI Automation (Selenium + Cucumber)

| Area | Test Scenario | Validation |
|---|---|---|
| Authentication | Login with valid credentials | User successfully logs in |
| Account Overview | View account overview | Account details are displayed |
| Account Details | Open account details | Correct account information is displayed |
| Transaction History | View transaction history | Transaction records are displayed |
| Fund Transfer | Transfer funds | Transfer operation is completed |
| Account Balance | Validate account balance | UI balance matches API balance |

## 2. API Automation (REST Assured)

| Area | Test Scenario | Validation |
|---|---|---|
| Customer | Get customer details | HTTP response and customer data |
| Authentication | Login through API | Customer ID is returned |
| Account | Create checking account | Account creation response |
| Performance | Validate response time | Response time stays within configured limit |
| Authentication | Invalid login | Appropriate error response |
| Authentication | Missing authentication | Disabled / not currently enforced by the application |

## 3. UI and API Integration

FinTest includes a cross-layer validation that compares the account balance displayed in the UI with the balance returned by the API.

This validates consistency between the application's UI and API layers.

## 4. Test Execution Summary

Latest confirmed local execution:

| Metric | Result |
|---|---:|
| Total tests | 11 |
| Passed | 11 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build status | SUCCESS |

Command:

```bash
mvn clean test
```

*Note: This is the result of the confirmed local execution on 31 December 2026, not a guarantee of future execution results.*

## 5. Current Limitations

- Missing-authentication behaviour is not enforced by the tested ParaBank endpoint.
- Parallel execution support exists, but actual Cucumber parallel execution is not enabled in the current runner configuration.
- CI test failures remain pending investigation.
- Account creation can modify application state between repeated executions.

## 6. Future Improvements

- Improve test-data isolation and cleanup.
- Add negative and boundary-value scenarios.
- Expand API validation and authentication coverage.
- Stabilize CI execution.
- Enable and validate parallel scenario execution.
