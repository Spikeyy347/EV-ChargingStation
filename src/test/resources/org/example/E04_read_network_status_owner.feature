Feature: E04 - Read Network Status (Owner)
  As Owner, I want to read the Network Status,
  so that I always know the current Prices and Operating Status in my Charging Network.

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

  Rule: US11 - read Network Status List
    As Owner, I want to read the Network Status List,
    so that I see the currently valid Prices of each Charging Station
    and the Operating Status of each of its Charge Points.

    Scenario: Owner sees the currently valid Prices of each Charging Station
      When the Owner reads the Network Status List
      Then the Network Status List shows 2 Charging Stations
      And the Network Status List shows the Prices 0.45, 0.65, 0.05, 0.10 for the Charging Station "Vienna Central"
      And the Network Status List shows the Prices 0.40, 0.60, 0.04, 0.08 for the Charging Station "Graz Hauptplatz"

    Scenario: Owner sees the Operating Status of each Charge Point
      Given the Owner has set the Operating Status of the Charge Point "VIE-2" to "out of order"
      And the Owner has set the Operating Status of the Charge Point "GRZ-1" to "occupied"
      When the Owner reads the Network Status List
      Then the Network Status List shows the following Charge Points for the Charging Station "Vienna Central":
        | charge point | charging mode | operating status |
        | VIE-1        | AC            | available        |
        | VIE-2        | DC            | out of order     |
      And the Network Status List shows the following Charge Points for the Charging Station "Graz Hauptplatz":
        | charge point | charging mode | operating status |
        | GRZ-1        | AC            | occupied         |

    Scenario: The Network Status List always shows the Prices that are valid now
      Given the Owner has set the Prices of the Charging Station "Vienna Central" to 0.50, 0.70, 0.06, 0.12
      When the Owner reads the Network Status List
      Then the Network Status List shows the Prices 0.50, 0.70, 0.06, 0.12 for the Charging Station "Vienna Central"
      And the Network Status List shows the Prices 0.40, 0.60, 0.04, 0.08 for the Charging Station "Graz Hauptplatz"

    Scenario: A Charging Station without Charge Points is also shown
      Given the Owner has created the Charging Station "Linz Donau" with address "Untere Donaulände 7, 4020 Linz"
      When the Owner reads the Network Status List
      Then the Network Status List shows 3 Charging Stations
      And the Network Status List shows no Charge Points for the Charging Station "Linz Donau"
