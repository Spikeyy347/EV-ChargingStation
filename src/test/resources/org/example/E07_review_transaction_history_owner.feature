Feature: E07 - Review Transaction History (Owner)
  As a Owner, I want to review the Transaction History of every Customer,
  so that I can verify the billing and answer Customer enquiries.

  Background:
    Given the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
    And the person "Max Huber" has registered with email "max.huber@mail.at" and Password "Passw0rd!"

    Rule: US18 - read Balance of a Customer
      As Owner, I want to read the Balance of a Customer,
      so that I know the prepaid amount currently available on the Customer Account.

      Scenario: Owner reads the Balance of a new Customer
        When the Owner reads the Balance of the Customer "anna.berger@mail.at"
        Then the Owner sees the Balance 0.00 EUR

      Scenario: Owner reads the Balance of a Customer after a Top-up
        Given the Customer "anna.berger@mail.at" has topped up 25.00 EUR
        When the Owner reads the Balance of the Customer "anna.berger@mail.at"
        Then the Owner sees the Balance 25.00 EUR

      Scenario:  Owner reads the Balance of the right Customer
        Given the Customer "anna.berger@mail.at" has topped up 50.00 EUR
        And the Customer "max.huber@mail.at" has topped up 10.00 EUR
        When the Owner reads the Balance of the Customer "max.huber@mail.at"
        Then the Owner sees the Balance 10.00 EUR

      Scenario: Owner can only read the Balance of a regsitered Customer
        When the Owner reads the Balance of the Customer "lisa.gruber@mail.at"
        Then the Owner cannot read the Balance because "No Customer Account with the email address 'lisa.gruber@mail.at' exists"