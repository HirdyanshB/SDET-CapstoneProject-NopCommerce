Feature: Login Module

Scenario: Login with valid credentials
Given User opens login page
When User enters valid email and password
Then User should login

Scenario: Login with invalid credentials
Given User opens login page
When User enters invalid credentials
Then Proper login warning should display

Scenario: Verify forgot password functionality
Given User opens login page
When User clicks forgot password link
Then Forgot password page should open