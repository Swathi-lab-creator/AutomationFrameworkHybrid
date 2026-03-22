#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template

Feature: User Authentication
  Background: 
    Given User clicks the login link
     And Username password login fields should be present

  Scenario Outline: Login pass
    When User enters Username as "<PUserName>"
    And User enters password as "<PPassWord>"
    And User clicks login button
    Then Login should be successfull

    Examples: 
      | PUserName     | PPassWord |
      | Pushpalatha R | Mukesh@1  |

  Scenario Outline: Login fail
    When User enters Username as "<FUserName>"
    And User enters password as "<FPassWord>"
    And User clicks login button
    But Login fails

    Examples: 
      | FUserName | FPassWord |
      | Pushpala  | Mukesh@1  |