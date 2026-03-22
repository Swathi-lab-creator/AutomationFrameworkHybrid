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

Feature: Products To Order
  @CartTest @Cleancart
  Scenario Outline: Add a book
  	Given User clicks the login link
    Then User enters "<Username>" and "<password>" and login
    When user finds the existing cart value
    And User search for a "<book>" and click add to cart
    Then The cart badge should get updated

    Examples: 
      | Username      | password | book    |
      | Pushpalatha R | Mukesh@1 | Roomies |
      | Mukesh S      | Latha@12 | HP5     |
  	