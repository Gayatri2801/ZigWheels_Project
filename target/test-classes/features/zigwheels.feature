Feature: ZigWheels Automation
  
  Scenario: Validate bike details and login error
    Given user launches ZigWheels
    When user navigates to upcoming bikes
    And filters Honda bikes
    And lists bikes below 4 lakh
    And navigates to used cars and selects city
    And attempts invalid Google login
    Then error message should be displayed