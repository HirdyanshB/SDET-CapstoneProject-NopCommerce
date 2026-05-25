Feature: Logout Module

Scenario: Verify logout functionality

Given User logs into TutorialsNinja application
When User clicks logout button
Then User should logout successfully
And Logout confirmation page should display