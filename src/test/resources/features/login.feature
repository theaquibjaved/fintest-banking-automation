Feature: User Login

  Scenario: Successful login with valid credentials
    Given user is on the ParaBank login page
    When user logs in with valid credentials
    Then user should be redirected to the dashboard

  Scenario: View account overview
    Given user is logged in
    When user opens account overview
    Then account overview page should be displayed