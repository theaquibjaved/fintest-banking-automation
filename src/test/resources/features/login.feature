Feature: User Login

  Scenario: Successful login with valid credentials
    Given user is on the ParaBank login page
    When user logs in with valid credentials
    Then user should be redirected to the dashboard

  Scenario: View account overview
    Given user is logged in
    When user opens account overview
    Then account overview page should be displayed
    Then account details should be displayed
    Then account balance should be "$515.50"

  Scenario: Open account details
    Given user is logged in
    When user opens account "13566"
    Then account details page should be displayed
    Then account details should show account number "13566"

  Scenario: View account transaction history
    Given user is logged in
    When user opens account "13566"
    Then account details page should be displayed
    And transaction history should be displayed
    And transaction history should contain at least one transaction

  Scenario: Successfully transfer funds between accounts
    Given user is logged in
    When user opens the transfer funds page
    And user transfers "100" between accounts
    Then transfer should be completed successfully
    And account balances should reflect the transfer of "100"

  @smoke
  Scenario: Login using JSON test data
    Given user is on the ParaBank login page
    When user logs in using JSON data for "aquib"
    Then user should be redirected to the dashboard

  @smoke
  Scenario: Login using Excel test data
    Given user is on the ParaBank login page
    When user logs in using Excel data for "aquib"
    Then user should be redirected to the dashboard