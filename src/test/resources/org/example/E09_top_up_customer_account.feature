Feature: E09 - Top up customer Account
  As a Customer, I want to top up my Customer Account,
  so that I always have enough Balance to pay for my Charging Sessions (prepaid).

  Background:
    Given the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
    And the person "Max Huber" has registered with email "max.huber@mail.at" and Password "Passw0rd!"

    Rule: US24 . top up Balance (prepaid)
    As Customer, I want to top up my Balance in advance,
    so that I have a positive Balance and can start a Charging Session.

      Scenario: Customer tops up the Balance
        When the Customer "anna.berger@mail.at" tops up 20.00 EUR
        Then the Balance of the Customer Account "anna.berger@mail.at" is 20.00 EUR

      Scenario: Several Top-ups are added to the Balance
        Given the Customer "anna.berger@mail.at" has topped up 20.00 EUR
        When the Customer "anna.berger@mail.at" tops up 15.50 EUR
        Then the Balance of the Customer Account "anna.berger@mail.at" is 35.50 EUR

      Scenario: A Top-up only changes the Balance of the own Customer Account
        When the Customer "anna.berger@mail.at" tops up 50.00 EUR
        Then the Balance of the Customer Account "anna.berger@mail.at" is 50.00 EUR
        And the Balance of the Customer Account "max.huber@mail.at" is 0.00 EUR

      Scenario: A Top-up of 0 EUR is not possible
        When the Customer "anna.berger@mail.at" tops up 0 EUR
        Then the Top-up is rejected because "The Top-up amount must be greater than 0"
        And the Balance of the Customer Account "anna.berger@mail.at" is 0.00 EUR

      Scenario: A negative Top-up is not possible
        Given the Customer "anna.berger@mail.at" has topped up 20.00 EUR
        When the Customer "anna.berger@mail.at" tops up -10.00 EUR
        Then the Top-up is rejected because "The Top-up amount must be greater than 0"
        And the Balance of the Customer Account "anna.berger@mail.at" is 20.00 EUR

      Scenario: Only a registered Customer can top up
        When the Customer "lisa.gruber@mail.at" tops up 20.00 EUR
        Then the Top-up is rejected because "No Customer Account with the email address 'lisa.gruber@mail.at' exists"