# language: en

@web @saucedemo
Feature: SauceDemo Web Application

  As a QA Automation Engineer
  I want to validate the main user flows on SauceDemo
  So that I can ensure the web application works as expected

  Background:
    Given I access the SauceDemo login page

  @smoke @login
  Scenario: Validate successful login
    When I login with username "standard_user" and password "secret_sauce"
    Then I should be redirected to the products page
    And I should see the products page title "Products"

  @negative @login
  Scenario: Validate login with invalid credentials
    When I login with username "invalid_user" and password "invalid_password"
    Then I should see the login error message "Epic sadface: Username and password do not match any user in this service"

  @regression @products
  Scenario: Validate products list
    When I login with username "standard_user" and password "secret_sauce"
    Then I should see the products page
    And I should see at least one product listed

  @regression @cart
  Scenario: Validate adding a product to the cart
    When I login with username "standard_user" and password "secret_sauce"
    And I add the backpack product to the cart
    Then the cart badge should show "1"

  @regression @cart
  Scenario: Validate removing a product from the cart
    When I login with username "standard_user" and password "secret_sauce"
    And I add the backpack product to the cart
    And I remove the backpack product from the cart
    Then the cart badge should not be displayed

  @smoke @checkout
  Scenario: Validate complete checkout flow
    When I login with username "standard_user" and password "secret_sauce"
    And I add the backpack product to the cart
    And I access the shopping cart
    And I proceed to checkout
    And I fill checkout information with first name "Kauany", last name "Cardoso" and postal code "13300-000"
    And I finish the checkout
    Then I should see the checkout success message "Thank you for your order!"

  @negative @login
  Scenario: Validate locked out user login
    When I login with username "locked_out_user" and password "secret_sauce"
    Then I should see the login error message "Epic sadface: Sorry, this user has been locked out."

  @regression @cart
  Scenario: Validate cart product details
    When I login with username "standard_user" and password "secret_sauce"
    And I add the backpack product to the cart
    And I access the shopping cart
    Then I should see the product "Sauce Labs Backpack" in the cart

  @negative @checkout
  Scenario: Validate checkout without required customer information
    When I login with username "standard_user" and password "secret_sauce"
    And I add the backpack product to the cart
    And I access the shopping cart
    And I proceed to checkout
    And I continue checkout without filling customer information
    Then I should see the checkout error message "Error: First Name is required"