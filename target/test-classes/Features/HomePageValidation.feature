Feature: Home page validations
  @SmokeTest
  Scenario Outline:
    Given User navigates to the "env.qa" env of bookcart website
    Given user logins using the "<username>"
    Then validate the user navigated to "Home" page of bookcart website
    Then Read the "books.csvfile" csv file

    Examples:
    |username|
    | Pushpalatha R |