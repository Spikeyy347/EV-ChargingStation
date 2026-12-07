Feature: E02 - Manage Charge Points
  As Owner, I want to manage the Charge Points of my Charging Stations,
  so that Customers can charge their Vehicles at my Charging Stations.

  Rule: US05 - create Charge Point (AC or DC)
    As Owner, I want to create a Charge Point with Charging Mode AC or DC at a Charging Station,
    so that Customers can charge their Vehicles there with the required Charging Mode.

    Scenario Outline: Owner creates a Charge Point with Charging Mode <charging mode>
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      When the Owner creates the Charge Point "CP-1" with Charging Mode <charging mode> at the Charging Station "Vienna Central"
      Then the Charging Station "Vienna Central" has 1 Charge Point
      And the Charging Station "Vienna Central" has the Charge Point "CP-1" with Charging Mode <charging mode>
      And the Charge Point "CP-1" is available

      Examples:
        | charging mode |
        | AC            |
        | DC            |

    Scenario: Owner creates several Charge Points at one Charging Station
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      When the Owner creates the following Charge Points at the Charging Station "Vienna Central":
        | charge point | charging mode |
        | CP-1         | AC            |
        | CP-2         | AC            |
        | CP-3         | DC            |
      Then the Charging Station "Vienna Central" has 3 Charge Points
      And the Charging Station "Vienna Central" has the Charge Point "CP-3" with Charging Mode DC

    Scenario: Charge Points are unique within the Charging Network
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      And the Owner has created the Charging Station "Graz Hauptplatz" with address "Hauptplatz 1, 8010 Graz"
      And the Owner has created the Charge Point "CP-1" with Charging Mode AC at the Charging Station "Vienna Central"
      When the Owner creates the Charge Point "CP-1" with Charging Mode DC at the Charging Station "Graz Hauptplatz"
      Then the Charge Point is not created because "A Charge Point with the ID 'CP-1' already exists"
      And the Charging Station "Graz Hauptplatz" has 0 Charge Points

    Scenario: A Charge Point can only be created at an existing Charging Station
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      When the Owner creates the Charge Point "CP-1" with Charging Mode AC at the Charging Station "Salzburg Mitte"
      Then the Charge Point is not created because "The Charging Station 'Salzburg Mitte' does not exist"

    Scenario: A Charging Station has at most 5 Charge Points
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      And the Owner has created the following Charge Points at the Charging Station "Vienna Central":
        | charge point | charging mode |
        | CP-1         | AC            |
        | CP-2         | AC            |
        | CP-3         | AC            |
        | CP-4         | DC            |
        | CP-5         | DC            |
      When the Owner creates the Charge Point "CP-6" with Charging Mode DC at the Charging Station "Vienna Central"
      Then the Charge Point is not created because "The Charging Station 'Vienna Central' already has the maximum of 5 Charge Points"
      And the Charging Station "Vienna Central" has 5 Charge Points

  Rule: US06 - read Charge Points of a Charging Station
    As Owner, I want to read the Charge Points of a Charging Station,
    so that I know how many Charge Points and which Charging Modes each Charging Station offers.

    Scenario: Owner reads the Charge Points of a Charging Station
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      And the Owner has created the following Charge Points at the Charging Station "Vienna Central":
        | charge point | charging mode |
        | CP-1         | AC            |
        | CP-2         | AC            |
        | CP-3         | DC            |
      When the Owner reads the Charge Points of the Charging Station "Vienna Central"
      Then the Owner sees the following Charge Points:
        | charge point | charging mode |
        | CP-1         | AC            |
        | CP-2         | AC            |
        | CP-3         | DC            |

    Scenario: Owner sees how many Charge Points of each Charging Mode a Charging Station offers
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      And the Owner has created the following Charge Points at the Charging Station "Vienna Central":
        | charge point | charging mode |
        | CP-1         | AC            |
        | CP-2         | AC            |
        | CP-3         | DC            |
      When the Owner reads the Charge Points of the Charging Station "Vienna Central"
      Then the Owner sees 3 Charge Points
      And the Charging Station "Vienna Central" offers 2 Charge Points with Charging Mode AC
      And the Charging Station "Vienna Central" offers 1 Charge Point with Charging Mode DC

    Scenario: Owner only sees the Charge Points of the selected Charging Station
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      And the Owner has created the Charging Station "Graz Hauptplatz" with address "Hauptplatz 1, 8010 Graz"
      And the Owner has created the Charge Point "VIE-1" with Charging Mode AC at the Charging Station "Vienna Central"
      And the Owner has created the Charge Point "GRZ-1" with Charging Mode DC at the Charging Station "Graz Hauptplatz"
      When the Owner reads the Charge Points of the Charging Station "Graz Hauptplatz"
      Then the Owner sees the following Charge Points:
        | charge point | charging mode |
        | GRZ-1        | DC            |

    Scenario: Owner reads the Charge Points of a Charging Station without Charge Points
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      When the Owner reads the Charge Points of the Charging Station "Vienna Central"
      Then the Owner sees no Charge Points

    Scenario: Owner can only read the Charge Points of an existing Charging Station
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      When the Owner reads the Charge Points of the Charging Station "Salzburg Mitte"
      Then the Charge Points are not shown because "The Charging Station 'Salzburg Mitte' does not exist"
