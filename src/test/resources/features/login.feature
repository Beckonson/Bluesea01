Feature: Login functionality

@smoke
  Scenario: Invalid user login
    //Given user is navigated to cashout application
    When user click on login
    And user enter invalid email number and password
    And user click on login button
    Then user log is unsuccessful