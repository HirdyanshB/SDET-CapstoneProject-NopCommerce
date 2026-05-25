Feature: Search Module

Scenario: Search product with valid keyword
Given User opens TutorialsNinja website
When User searches for MacBook
Then MacBook product should display

Scenario: Search product with invalid keyword
Given User opens TutorialsNinja website
When User searches invalid product
Then No product message should display

Scenario: Verify product details page
Given User opens TutorialsNinja website
When User opens product details page
Then Product details should display