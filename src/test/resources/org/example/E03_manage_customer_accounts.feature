Feature: E03 - Manage Customer Accounts
  As Customer, I want to manage my Customer Account,
  so that I can use the Charging Network.

  Rule: US20 - register as Customer
    As Customer, I want to register a Customer Account,
    so that I become a Customer and am allowed to charge my Vehicle in the Charging Network.

    Scenario: A person registers a Customer Account
      Given the Charging Network has no Customer Accounts
      When the person "Anna Berger" registers with email "anna.berger@mail.at" and Password "Secret123"
      Then the Charging Network contains 1 Customer Account
      And "anna.berger@mail.at" is a Customer and is allowed to charge
      And the Customer Account "anna.berger@mail.at" belongs to "Anna Berger"

    Scenario: A new Customer Account starts with a Balance of 0
      Given the Charging Network has no Customer Accounts
      When the person "Anna Berger" registers with email "anna.berger@mail.at" and Password "Secret123"
      Then the Balance of the Customer Account "anna.berger@mail.at" is 0.00 EUR

    Scenario: A person without a Customer Account is not a Customer
      Given the Charging Network has no Customer Accounts
      Then "max.huber@mail.at" is not a Customer and is not allowed to charge

    Scenario: Several persons register Customer Accounts
      Given the Charging Network has no Customer Accounts
      When the following persons register:
        | name        | email               | password  |
        | Anna Berger | anna.berger@mail.at | Secret123 |
        | Max Huber   | max.huber@mail.at   | Passw0rd! |
      Then the Charging Network contains 2 Customer Accounts
      And "max.huber@mail.at" is a Customer and is allowed to charge

    Scenario: The email address of a Customer Account is unique
      Given the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
      When the person "Anna Müller" registers with email "anna.berger@mail.at" and Password "Other456"
      Then the Customer Account is not registered because "A Customer Account with the email address 'anna.berger@mail.at' already exists"
      And the Charging Network contains 1 Customer Account

    Scenario Outline: A Customer Account needs a name, a valid email address and a Password
      Given the Charging Network has no Customer Accounts
      When the person "<name>" registers with email "<email>" and Password "<password>"
      Then the Customer Account is not registered because "<reason>"
      And the Charging Network contains 0 Customer Accounts

      Examples:
        | name        | email               | password  | reason                                               |
        |             | anna.berger@mail.at | Secret123 | The name of a Customer is missing                    |
        | Anna Berger |                     | Secret123 | The email address of a Customer is missing           |
        | Anna Berger | anna.berger.mail.at | Secret123 | The email address 'anna.berger.mail.at' is not valid |
        | Anna Berger | anna.berger@mail.at |           | The Password of a Customer Account is missing        |

    Scenario: 5 persons register Customer Accounts
      Given the Charging Network has no Customer Accounts
      When the following persons register:
        | name          | email                 | password  |
        | Anna Berger   | anna.berger@mail.at   | Secret123 |
        | Max Huber     | max.huber@mail.at     | Passw0rd! |
        | Sophie Wagner | sophie.wagner@mail.at | Sunny2026 |
        | David Gruber  | david.gruber@mail.at  | Charge#77 |
        | Mia Bauer     | mia.bauer@mail.at     | Volt4Mia! |
      Then the Charging Network contains 5 Customer Accounts
      And "mia.bauer@mail.at" is a Customer and is allowed to charge
      And the Customer Account "david.gruber@mail.at" belongs to "David Gruber"

  Rule: US21 - read Customer Account
    As Customer, I want to read my Customer Account,
    so that I can verify that my registration data is correct.

    Scenario: Customer reads the registration data of the Customer Account
      Given the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
      When the Customer "anna.berger@mail.at" reads the Customer Account
      Then the Customer sees the following registration data:
        | name  | Anna Berger         |
        | email | anna.berger@mail.at |
      And the Customer sees a Balance of 0.00 EUR

    Scenario: The Password is not shown in plain text
      Given the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
      When the Customer "anna.berger@mail.at" reads the Customer Account
      Then the Customer sees the Password as "********"
      And the Customer Account does not show the Password "Secret123"

    Scenario: Customer only sees the own Customer Account
      Given the following persons have registered:
        | name        | email               | password  |
        | Anna Berger | anna.berger@mail.at | Secret123 |
        | Max Huber   | max.huber@mail.at   | Passw0rd! |
      When the Customer "max.huber@mail.at" reads the Customer Account
      Then the Customer sees the following registration data:
        | name  | Max Huber         |
        | email | max.huber@mail.at |

    Scenario: The email address is not case-sensitive when reading a Customer Account
      Given the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
      When the Customer "Anna.Berger@Mail.at" reads the Customer Account
      Then the Customer sees the following registration data:
        | name  | Anna Berger         |
        | email | anna.berger@mail.at |

    Scenario: A person without a Customer Account cannot read a Customer Account
      Given the Charging Network has no Customer Accounts
      When the person "max.huber@mail.at" reads the Customer Account
      Then the Customer Account cannot be read because "No Customer Account with the email address 'max.huber@mail.at' exists"

  Rule: US15 - read Customer Accounts
     As Owner, I want to read all Customer Accounts,
     so that I have an overview of all registered Customers.

    Scenario: Owner reads all Customer Accounts
      Given the following persons have registered:
        | name        | email               | password  |
        | Anna Berger | anna.berger@mail.at | Secret123 |
        | Max Huber   | max.huber@mail.at   | Passw0rd! |
      When the Owner reads all Customer Accounts
      Then the Owner sees the following Customer Accounts:
        | name        | email               | balance |
        | Anna Berger | anna.berger@mail.at | 0.00    |
        | Max Huber   | max.huber@mail.at   | 0.00    |

    Scenario: Owner sees the current Balance of every Customer Account
      Given the following persons have registered:
        | name        | email               | password  |
        | Anna Berger | anna.berger@mail.at | Secret123 |
        | Max Huber   | max.huber@mail.at   | Passw0rd! |
      And the Customer "anna.berger@mail.at" has topped up 50.00 EUR
      When the Owner reads all Customer Accounts
      Then the Owner sees the following Customer Accounts:
        | name        | email               | balance |
        | Anna Berger | anna.berger@mail.at | 50.00   |
        | Max Huber   | max.huber@mail.at   | 0.00    |

    Scenario: Owner reads the Customer Accounts when no Customer is registered
      Given the Charging Network has no Customer Accounts
      When the Owner reads all Customer Accounts
      Then the Owner sees 0 Customer Accounts

    Scenario: A newly registered Customer appears in the overview
      Given the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
      And the person "Max Huber" has registered with email "max.huber@mail.at" and Password "Passw0rd!"
      When the Owner reads all Customer Accounts
      Then the Owner sees 2 Customer Accounts
      And the overview of Customer Accounts contains "max.huber@mail.at"

    Scenario: The overview of Customer Accounts does not show Passwords
      Given the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
      When the Owner reads all Customer Accounts
      Then the overview of Customer Accounts does not show the Password "Secret123"