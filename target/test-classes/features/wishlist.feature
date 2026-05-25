Feature: Wishlist Module

Scenario: Add product to wishlist
Given User logs into TutorialsNinja
When User searches and adds product to wishlist
Then Wishlist should get updated

Scenario: Remove product from wishlist
Given User already added product into wishlist
When User removes wishlist product
Then Wishlist should remove item successfully

Scenario: Verify wishlist page
Given User opens wishlist page after login
Then Wishlist page should display