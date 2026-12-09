Feature: E11 - Charge Vehicle
  As Customer, I want to charge my Vehicle at a Charge Point of the Charging Network,
  so that my Vehicle has enough energy to continue my journey.

  The four Prices are always given in this order:
  Energy Price AC (EUR per kWh), Energy Price DC (EUR per kWh),
  Parking Price AC (EUR per minute), Parking Price DC (EUR per minute).

  Charging Session Costs = Charged Energy x Energy Price + Charging Time x Parking Price
  (with the Prices of the Charging Mode of the Charge Point, valid at the start of the Charging Session).

  Background:
    Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
    And the Owner has created the Charge Point "VIE-1" with Charging Mode AC at the Charging Station "Vienna Central"
    And the Owner has created the Charge Point "VIE-2" with Charging Mode DC at the Charging Station "Vienna Central"
    And the Owner has set the Prices of the Charging Station "Vienna Central" to 0.45, 0.65, 0.05, 0.10
    And the person "Anna Berger" has registered with email "anna.berger@mail.at" and Password "Secret123"
    And the person "Max Huber" has registered with email "max.huber@mail.at" and Password "Passw0rd!"
    And the Customer "anna.berger@mail.at" has topped up 50.00 EUR

  Rule: US29 - start and end a Charging Session
  As Customer, I want to start and end a Charging Session at an available Charge Point,
  so that my Vehicle is charged and the Charging Session Costs are deducted from my Balance.

    Scenario: Customer starts a Charging Session at an available Charge Point
      When the Customer "anna.berger@mail.at" starts a Charging Session at the Charge Point "VIE-1" at 2026-12-09 10:00
      Then the Charging Session is running
      And the Charge Point "VIE-1" has the Operating Status "occupied"

    Scenario: The Balance is not changed while the Charging Session is running
      When the Customer "anna.berger@mail.at" starts a Charging Session at the Charge Point "VIE-1" at 2026-12-09 10:00
      Then the Balance of the Customer Account "anna.berger@mail.at" is 50.00 EUR

    Scenario Outline: Customer ends a Charging Session with Charging Mode <charging mode> and the Charging Session Costs are deducted
      Given the Customer "anna.berger@mail.at" has started a Charging Session at the Charge Point "<charge point>" at 2026-12-09 10:00
      When the Customer ends the Charging Session at 2026-12-09 11:00 with 20 kWh Charged Energy
      Then the Charging Session has ended
      And the Charge Point "<charge point>" has the Operating Status "available"
      And the Balance of the Customer Account "anna.berger@mail.at" is <balance> EUR

      Examples:
        | charge point | charging mode | balance |
        | VIE-1        | AC            | 38.00   |
        | VIE-2        | DC            | 31.00   |

    Scenario: A Charging Session cannot be started at an occupied Charge Point
      Given the Customer "max.huber@mail.at" has topped up 20.00 EUR
      And the Customer "anna.berger@mail.at" has started a Charging Session at the Charge Point "VIE-1" at 2026-12-09 10:00
      When the Customer "max.huber@mail.at" starts a Charging Session at the Charge Point "VIE-1" at 2026-12-09 10:15
      Then the Charging Session is not started because "The Charge Point 'VIE-1' is not available"

    Scenario: A Charging Session cannot be started at a Charge Point that is out of order
      Given the Owner has set the Operating Status of the Charge Point "VIE-2" to "out of order"
      When the Customer "anna.berger@mail.at" starts a Charging Session at the Charge Point "VIE-2" at 2026-12-09 10:00
      Then the Charging Session is not started because "The Charge Point 'VIE-2' is not available"

    Scenario: A Charging Session can only be started with a positive Balance
      When the Customer "max.huber@mail.at" starts a Charging Session at the Charge Point "VIE-1" at 2026-12-09 10:00
      Then the Charging Session is not started because "The Balance of the Customer Account 'max.huber@mail.at' must be positive to start a Charging Session"
      And the Charge Point "VIE-1" has the Operating Status "available"

    Scenario: A Charging Session can only be ended once
      Given the Customer "anna.berger@mail.at" has charged 20 kWh at the Charge Point "VIE-1" from 2026-12-09 10:00 to 2026-12-09 11:00
      When the Customer ends the Charging Session at 2026-12-09 11:30 with 5 kWh Charged Energy
      Then the Charging Session is not ended because "The Charging Session 'SESSION-1' has already ended"
      And the Balance of the Customer Account "anna.berger@mail.at" is 38.00 EUR

  Rule: US30 - read Charging Session Costs
    As Customer, I want to read the Charging Session Costs of my Charging Session,
    so that I know how much I paid based on Charging Mode, Charged Energy, Charging Time
    and the Prices valid at the start.

    Scenario Outline: Charging Session Costs for <charged energy> kWh in <charging time> minutes with Charging Mode <charging mode>
      Given the Customer "anna.berger@mail.at" has charged <charged energy> kWh at the Charge Point "<charge point>" from 2026-12-09 10:00 to <end>
      When the Customer "anna.berger@mail.at" reads the Charging Session Costs
      Then the Charging Session Costs are <costs> EUR

      Examples:
        | charge point | charging mode | charged energy | charging time | end              | costs |
        | VIE-1        | AC            | 20             | 60            | 2026-12-09 11:00 | 12.00 |
        | VIE-2        | DC            | 20             | 60            | 2026-12-09 11:00 | 19.00 |
        | VIE-1        | AC            | 10             | 60            | 2026-12-09 11:00 | 7.50  |
        | VIE-1        | AC            | 20             | 30            | 2026-12-09 10:30 | 10.50 |

    Scenario: Customer sees how the Charging Session Costs are calculated
      Given the Customer "anna.berger@mail.at" has charged 40 kWh at the Charge Point "VIE-2" from 2026-12-09 10:00 to 2026-12-09 10:30
      When the Customer "anna.berger@mail.at" reads the Charging Session Costs
      Then the Customer sees the following Charging Session Costs:
        | charging mode                     | DC    |
        | charged energy (kWh)              | 40    |
        | charging time (minutes)           | 30    |
        | energy price (EUR per kWh)        | 0.65  |
        | parking price (EUR per minute)    | 0.10  |
        | energy costs (EUR)                | 26.00 |
        | parking costs (EUR)               | 3.00  |
        | charging session costs (EUR)      | 29.00 |

    Scenario: The Prices valid at the start of the Charging Session are applied
      Given the Customer "anna.berger@mail.at" has started a Charging Session at the Charge Point "VIE-1" at 2026-12-09 10:00
      And the Owner has set the Prices of the Charging Station "Vienna Central" to 0.60, 0.80, 0.08, 0.15
      And the Charging Session has ended at 2026-12-09 11:00 with 20 kWh Charged Energy
      When the Customer "anna.berger@mail.at" reads the Charging Session Costs
      Then the Charging Session Costs are 12.00 EUR

    Scenario: A Customer can only read the Charging Session Costs of the own Charging Session
      Given the Customer "anna.berger@mail.at" has charged 20 kWh at the Charge Point "VIE-1" from 2026-12-09 10:00 to 2026-12-09 11:00
      When the Customer "max.huber@mail.at" reads the Charging Session Costs
      Then the Charging Session Costs are not shown because "The Charging Session does not belong to the Customer 'max.huber@mail.at'"

    Scenario: Charging Session Costs can only be read after the Charging Session has ended
      Given the Customer "anna.berger@mail.at" has started a Charging Session at the Charge Point "VIE-1" at 2026-12-09 10:00
      When the Customer "anna.berger@mail.at" reads the Charging Session Costs
      Then the Charging Session Costs are not shown because "The Charging Session has not ended yet"

