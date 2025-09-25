Feature: Login

  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user enters valid credentials
    Then the user should be redirected to the homepage


  Scenario: Number of results shows up at the top when user types "smartphone" into the search bar and clicks search button.
    Given the user types "smartphone" into the search bar
    When the user clicks the search button
    Then a list of matching products is displayed
    And results is shown at the top

  Scenario: Retrieving User Data from an API.
    Given api call to fetch details
    When user id is 456
    And request is successful
    Then API returns user's name as "Alice."

  Scenario: Creating new user through web form and REST api
    Given user is on the website
    When the user enters valid details
    Then the user submits data