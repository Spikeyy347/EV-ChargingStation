Feature: E12 - Review Transaction history (Customer)
  As a customer, I want to review my Transaction History,
  so that I keep control of my expenses and my Balance.

  Background:
    Given the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
    And the person "Max Huber" has registered with email "max.huber@mail.at" and Password "Passw0rd!"

    Rule: US33 - read Balance
    As a Customer, I want to read my Balance,
    so that I know whether I need a Top-up before my next Charging Session.

      Scenario: A new Customer has a Balance of 0 EUR
        When the Customer "anna.berger@mail.at" reads the Balance
        Then the Customer sees the Balance 0.00 EUR

      Scenario: Customer reads the Balance after a Top-up
        Given the Customer "anna.berger@mail.at" has topped up 20.00 EUR
        When the Customer "anna.berger@mail.at" reads the Balance
        Then the Customer sees the Balance 20.00 EUR

      Scenario: Customer reads the Balance after several Top-ups
        Given the Customer "anna.berger@mail.at" has topped up 20.00 EUR
        And the Customer "anna.berger@mail.at" has topped up 15.50 EUR
        When the Customer "anna.berger@mail.at" reads the Balance
        Then the Customer sees the Balance 35.50 EUR

      Scenario: Customer only sees the own Balance
        Given the Customer "anna.berger@mail.at" has topped up 50.00 EUR
        When the Customer "max.huber@mail.at" reads the Balance
        Then the Customer sees the Balance 0.00 EUR

      Scenario: Only a registered Customer can read a Balance
        When the Customer "lisa.gruber@mail.at" reads the Balance
        Then the Balance cannot be read because "No Customer Account with the email address 'lisa.gruber@mail.at' exists"


