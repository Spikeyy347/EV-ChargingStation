Feature: E05 - Manage Operating Status
  As Owner, I want to manage the Operating Status of my Charge Points,
  so that the Network Status List reflects reality and Customers do not try to use defective Charge Points.

  Background:
    Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
    And the Owner has created the Charging Station "Graz Hauptplatz" with address "Hauptplatz 1, 8010 Graz"
    And the Owner has created the Charge Point "VIC-1" with Charging Mode AC at the Charging Station "Vienna Central"
    And the Owner has created the Charge Point "VIC-2" with Charging Mode DC at the Charging Station "Vienna Central"
    And the Owner has created the Charge Point "GRZ-1" with Charging Mode AC at the Charging Station "Graz Hauptplatz"

  Rule: US13 - set Charge Point state
  As Owner, I want to set the Operating Status of a Charge Point (available, occupied, out of order),
  so that e.g. a defective Charge Point is shown as out of order.

    Scenario: A new Charge Point is available
      Then the Charge Point "VIC-1" has the Operating Status "available"

    Scenario Outline: Owner sets the Operating Status of a Charge Point to <operating status>
      When the Owner sets the Operating Status of the Charge Point "VIC-2" to "<operating status>"
      Then the Charge Point "VIC-2" has the Operating Status "<operating status>"

      Examples:
        | operating status |
        | occupied         |
        | out of order     |
        | available        |

    Scenario: A repaired Charge Point becomes available again
      Given the Owner has set the Operating Status of the Charge Point "GRZ-1" to "out of order"
      When the Owner sets the Operating Status of the Charge Point "GRZ-1" to "available"
      Then the Charge Point "GRZ-1" has the Operating Status "available"

    Scenario: Changing the Operating Status of one Charge Point does not change the others
      When the Owner sets the Operating Status of the Charge Point "VIC-1" to "out of order"
      Then the Charge Point "VIC-1" has the Operating Status "out of order"
      And the Charge Point "VIC-2" has the Operating Status "available"

    Scenario: The Operating Status can only be set for an existing Charge Point
      When the Owner sets the Operating Status of the Charge Point "XYZ-9" to "occupied"
      Then the Operating Status is not changed because "The Charge Point 'XYZ-9' does not exist"