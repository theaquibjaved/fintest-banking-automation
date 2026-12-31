Feature: Banking Operations

   @login
  Scenario: Successful login with valid credentials
    Given user is on the ParaBank login page
    When user logs in with valid credentials
    Then user should be redirected to the dashboard

    @accountOverview
  Scenario: View account overview
    Given user is logged in
    When user opens account overview
    Then account overview page should be displayed
    And account details should be displayed
    And account balance should match configured test data

    @accountDetails
  Scenario: Open account details
    Given user is logged in
    When user opens the configured account
    Then account details page should be displayed
    And account details should match configured test data

    @transactionHistory
  Scenario: View account transaction history
    Given user is logged in
    When user opens the configured account
    Then account details page should be displayed
    And transaction history should be displayed
    And transaction history should contain at least one transaction

    @transferFunds
  Scenario: Successfully transfer funds between accounts
    Given user is logged in
    When user opens the transfer funds page
    And user transfers the configured amount between accounts
    Then transfer should be completed successfully
    And account balances should reflect the configured transfer

    @jsonTestDataLogin
  Scenario: Login using JSON test data
    Given user is on the ParaBank login page
    When user logs in using JSON data for "aquib"
    Then user should be redirected to the dashboard

   @excelTestDataLogin
  Scenario: Login using Excel test data
    Given user is on the ParaBank login page
    When user logs in using Excel data for "aquib"
    Then user should be redirected to the dashboard
