Feature: Cart Module

Scenario: Add product to cart
Given User searches cart item
When User adds item into cart
Then Cart should update successfully

Scenario: Update quantity in cart
Given User adds product for quantity update
When User updates product quantity
Then Cart quantity should update

Scenario: Remove item from cart
Given User adds product for cart removal
When User removes cart item
Then Cart item should remove successfully

Scenario: Verify cart total
Given User adds product for cart total
Then Cart total should display