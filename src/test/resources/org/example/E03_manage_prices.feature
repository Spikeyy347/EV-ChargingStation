Feature: E03 - Manage Prices
  As Owner, I want to manage the Prices of each Charging Station,
  so that I can control my revenue and react to market conditions.

  The four Prices are always given in this order:
  Energy Price AC (EUR per kWh), Energy Price DC (EUR per kWh),
  Parking Price AC (EUR per minute), Parking Price DC (EUR per minute).

  Background:
    Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
    And the Owner has created the Charging Station "Graz Hauptplatz" with address "Hauptplatz 1, 8010 Graz"

  Rule: US09 - set Prices of a Charging Station
  As Owner, I want to set and change at any time the Prices (Energy Price AC, Energy Price DC, Parking Price AC,
  Parking Price DC) of a Charging Station, so that they apply to all Charge Points of the Charging Station
  and every Charging Session is billed with the Prices valid at its start.

    Scenario: Owner sets the Prices of a Charging Station
      When the Owner sets the Prices of the Charging Station "Vienna Central" to 0.45, 0.65, 0.05, 0.10
      Then the Charging Station "Vienna Central" has the Prices 0.45, 0.65, 0.05, 0.10

    Scenario: Owner changes the Prices of a Charging Station at any time
      Given the Owner has set the Prices of the Charging Station "Vienna Central" to 0.45, 0.65, 0.05, 0.10
      When the Owner sets the Prices of the Charging Station "Vienna Central" to 0.50, 0.70, 0.06, 0.12
      Then the Charging Station "Vienna Central" has the Prices 0.50, 0.70, 0.06, 0.12

    Scenario: Different Charging Stations can have different Prices at the same time
      When the Owner sets the Prices of the Charging Station "Vienna Central" to 0.45, 0.65, 0.05, 0.10
      And the Owner sets the Prices of the Charging Station "Graz Hauptplatz" to 0.40, 0.60, 0.04, 0.08
      Then the Charging Station "Vienna Central" has the Prices 0.45, 0.65, 0.05, 0.10
      And the Charging Station "Graz Hauptplatz" has the Prices 0.40, 0.60, 0.04, 0.08

    Scenario: Prices can only be set for an existing Charging Station
      When the Owner sets the Prices of the Charging Station "Salzburg Mitte" to 0.45, 0.65, 0.05, 0.10
      Then the Prices are not set because "The Charging Station 'Salzburg Mitte' does not exist"

    Scenario: A Price must not be negative
      Given the Owner has set the Prices of the Charging Station "Vienna Central" to 0.45, 0.65, 0.05, 0.10
      When the Owner sets the Prices of the Charging Station "Vienna Central" to -0.10, 0.65, 0.05, 0.10
      Then the Prices are not set because "A Price must not be negative"
      And the Charging Station "Vienna Central" has the Prices 0.45, 0.65, 0.05, 0.10