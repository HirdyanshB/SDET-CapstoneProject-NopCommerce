Feature: Registration Module

Scenario: Verify user registration with valid details
Given User launches TutorialsNinja application
When User navigates to register page
And User enters valid registration details
Then User account should get created

Scenario: Verify registration with existing email
Given User launches TutorialsNinja application
When User navigates to register page
And User enters existing email details
Then Warning message should display

Scenario: Verify mandatory field validation

Given User launches TutorialsNinja application
When User navigates to register page
And User clicks continue without entering fields
Then Mandatory field warnings should display

Scenario: Verify successful registration message

Given User launches TutorialsNinja application
When User navigates to register page
And User enters valid registration details
Then Successful registration message should display