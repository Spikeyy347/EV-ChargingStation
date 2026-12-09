Feature: E12 - Review Transaction history (Customer)
  As a customer, I want to review my Transaction History,
  so that I keep control of my expenses and my Balance.

  Background:
    Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
    And the Owner has created the Charge Point "VIE-1" with Charging Mode AC at the Charging Station "Vienna Central"
    And the Owner has created the Charge Point "VIE-2" with Charging Mode DC at the Charging Station "Vienna Central"
    And the Owner has set the Prices of the Charging Station "Vienna Central" to 0.45, 0.65, 0.05, 0.10
    And the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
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

    Rule: US32 - read Transaction History
    As Customer, I want to read my Transaction History,
    so that I see all my Top-ups and Charging Sessions with their costs, sorted by date.
    The Prices of "Vienna Central" are 0.45 / 0.65 EUR per kWh (AC / DC) and 0.05 / 0.10 EUR per minute (AC / DC).

      Scenario: A new Customer has an empty Transaction History
        When the Customer "anna.berger@mail.at" reads the Transaction History
        Then the Transaction History is empty
        And the Transaction History shows a Balance of 0.00 EUR

      Scenario: Customer sees Top-ups and Charging Sessions sorted by date
        Given the Customer "anna.berger@mail.at" has topped up 50.00 EUR at 2026-12-01 09:00
        And the Customer "anna.berger@mail.at" has charged 20 kWh at the Charge Point "VIE-1" from 2026-12-03 10:00 to 2026-12-03 11:00
        And the Customer "anna.berger@mail.at" has topped up 20.00 EUR at 2026-12-02 18:00
        When the Customer "anna.berger@mail.at" reads the Transaction History
        Then the Customer sees the following Transactions:
          | date             | transaction type | amount |
          | 2026-12-01 09:00 | Top-up           | 50.00  |
          | 2026-12-02 18:00 | Top-up           | 20.00  |
          | 2026-12-03 11:00 | Charging Session | -12.00 |
        And the Transaction History shows a Balance of 58.00 EUR

      Scenario: Customer sees the details of a Charging Session in the Transaction History
        Given the Customer "anna.berger@mail.at" has topped up 30.00 EUR at 2026-12-01 09:00
        And the Customer "anna.berger@mail.at" has charged 10 kWh at the Charge Point "VIE-2" from 2026-12-02 10:00 to 2026-12-02 10:30
        When the Customer "anna.berger@mail.at" reads the Transaction History
        Then the Charging Session in the Transaction History shows:
          | charging station        | Vienna Central |
          | charge point            | VIE-2          |
          | charging mode           | DC             |
          | charging time (minutes) | 30             |
          | charged energy (kWh)    | 10             |
          | costs (EUR)             | 9.50           |

      Scenario: Customer only sees the own Transactions
        Given the Customer "anna.berger@mail.at" has topped up 50.00 EUR at 2026-12-01 09:00
        And the Customer "max.huber@mail.at" has topped up 10.00 EUR at 2026-12-01 10:00
        When the Customer "max.huber@mail.at" reads the Transaction History
        Then the Customer sees the following Transactions:
          | date             | transaction type | amount |
          | 2026-12-01 10:00 | Top-up           | 10.00  |

      Scenario: A rejected Top-up is not part of the Transaction History
        Given the Customer "anna.berger@mail.at" has topped up 0 EUR at 2026-12-01 09:00
        When the Customer "anna.berger@mail.at" reads the Transaction History
        Then the Transaction History is empty

      Scenario: Only a registered Customer has a Transaction History
        When the Customer "lisa.gruber@mail.at" reads the Transaction History
        Then the Transaction History is not shown because "No Customer Account with the email address 'lisa.gruber@mail.at' exists"
