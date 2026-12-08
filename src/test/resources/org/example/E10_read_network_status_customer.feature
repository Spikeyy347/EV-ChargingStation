Feature: E10 - Read Network Status (Customer)
  As Customer, I want to read the Network Status,
  so that I can find a suitable Charge Point and know the Prices before I charge.

  The four Prices are always given in this order:
  Energy Price AC (EUR per kWh), Energy Price DC (EUR per kWh),
  Parking Price AC (EUR per minute), Parking Price DC (EUR per minute).

  Background:
    Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
    And the Owner has created the Charging Station "Graz Hauptplatz" with address "Hauptplatz 1, 8010 Graz"
    And the Owner has created the Charge Point "VIE-1" with Charging Mode AC at the Charging Station "Vienna Central"
    And the Owner has created the Charge Point "VIE-2" with Charging Mode DC at the Charging Station "Vienna Central"
    And the Owner has created the Charge Point "GRZ-1" with Charging Mode AC at the Charging Station "Graz Hauptplatz"
    And the Owner has set the Prices of the Charging Station "Vienna Central" to 0.45, 0.65, 0.05, 0.10
    And the Owner has set the Prices of the Charging Station "Graz Hauptplatz" to 0.40, 0.60, 0.04, 0.08

  Rule: US26 - read Network Status List
    As Customer, I want to read the Network Status List,
    so that I see the current Prices of each Charging Station and which Charge Points are available.

    Scenario: Customer sees the current Prices of each Charging Station
      When the Customer reads the Network Status List
      Then the Network Status List shows 2 Charging Stations
      And the Network Status List shows the Prices 0.45, 0.65, 0.05, 0.10 for the Charging Station "Vienna Central"
      And the Network Status List shows the Prices 0.40, 0.60, 0.04, 0.08 for the Charging Station "Graz Hauptplatz"

    Scenario: Customer sees which Charge Points are available
      Given the Owner has set the Operating Status of the Charge Point "VIE-2" to "out of order"
      And the Owner has set the Operating Status of the Charge Point "GRZ-1" to "occupied"
      When the Customer reads the Network Status List
      Then the Network Status List shows the following available Charge Points for the Charging Station "Vienna Central":
        | charge point | charging mode |
        | VIE-1        | AC            |
      And the Network Status List shows no available Charge Points for the Charging Station "Graz Hauptplatz"

    Scenario: A repaired Charge Point is shown as available again
      Given the Owner has set the Operating Status of the Charge Point "GRZ-1" to "out of order"
      And the Owner has set the Operating Status of the Charge Point "GRZ-1" to "available"
      When the Customer reads the Network Status List
      Then the Network Status List shows the following available Charge Points for the Charging Station "Graz Hauptplatz":
        | charge point | charging mode |
        | GRZ-1        | AC            |
