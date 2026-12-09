Feature: E07 - Review Transaction History (Owner)
  As a Owner, I want to review the Transaction History of every Customer,
  so that I can verify the billing and answer Customer enquiries.

  Background:
    Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
    And the Owner has created the Charge Point "VIE-1" with Charging Mode AC at the Charging Station "Vienna Central"
    And the Owner has created the Charge Point "VIE-2" with Charging Mode DC at the Charging Station "Vienna Central"
    And the Owner has set the Prices of the Charging Station "Vienna Central" to 0.45, 0.65, 0.05, 0.10
    And the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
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


    Rule: US17 - read Transaction History of a Customer
      As Owner, I want to read the Transaction History of a Customer,
      so that I can check all Top-ups and Charging Sessions including their Charging Session Costs, sorted by date.

      Scenario: Owner reads the Transaction History of a Customer
        Given the Customer "anna.berger@mail.at" has topped up 50.00 EUR at 2026-12-01 09:00
        And the Customer "anna.berger@mail.at" has charged 20 kWh at the Charge Point "VIE-1" from 2026-12-03 10:00 to 2026-12-03 11:00
        When the Owner reads the Transaction History of the Customer "anna.berger@mail.at"
        Then the Owner sees the following Transactions:
          | date             | transaction type | amount |
          | 2026-12-01 09:00 | Top-up           | 50.00  |
          | 2026-12-03 11:00 | Charging Session | -12.00 |
        And the Transaction History shows a Balance of 38.00 EUR

      Scenario: Owner reads the Transaction Histories of different Customers
        Given the Customer "anna.berger@mail.at" has topped up 50.00 EUR at 2026-12-01 09:00
        And the Customer "anna.berger@mail.at" has topped up 5.00 EUR at 2026-12-02 09:00
        And the Customer "max.huber@mail.at" has topped up 10.00 EUR at 2026-12-01 10:00
        When the Owner reads the Transaction History of the Customer "anna.berger@mail.at"
        Then the Owner sees 2 Transactions
        When the Owner reads the Transaction History of the Customer "max.huber@mail.at"
        Then the Owner sees 1 Transaction

      Scenario: Owner cannot read the Transaction History of an unknown Customer
        When the Owner reads the Transaction History of the Customer "lisa.gruber@mail.at"
        Then the Transaction History is not shown because "No Customer Account with the email address 'lisa.gruber@mail.at' exists"
