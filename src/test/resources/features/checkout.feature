Feature: Checkout Module

Scenario: Proceed to checkout

Given User adds product for checkout
When User proceeds to checkout page
Then Checkout page should display

Scenario: Enter billing details

Given User proceeds to checkout page directly
When User enters billing details
Then Billing details should save successfully

Scenario: Select payment method

Given User enters checkout billing details
When User selects payment method
Then Payment method should select successfully

Scenario: Confirm order successfully

Given User selects payment method in checkout
When User confirms order
Then Order should confirm successfully