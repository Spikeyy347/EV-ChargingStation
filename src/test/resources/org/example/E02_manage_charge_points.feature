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

    Scenario: Owner equips all 10 Charging Stations with 2 to 5 Charge Points
      Given the Owner has created the following Charging Stations:
        | name                 | address                                      |
        | Vienna Central       | Mariahilfer Straße 1, 1060 Vienna            |
        | Vienna Prater        | Praterstern 1, 1020 Vienna                   |
        | Graz Hauptplatz      | Hauptplatz 1, 8010 Graz                      |
        | Linz Donau           | Untere Donaulände 7, 4020 Linz               |
        | Salzburg Mirabell    | Mirabellplatz 4, 5020 Salzburg               |
        | Innsbruck Altstadt   | Herzog-Friedrich-Straße 3, 6020 Innsbruck    |
        | Klagenfurt Lindwurm  | Neuer Platz 1, 9020 Klagenfurt               |
        | St. Pölten Rathaus   | Rathausplatz 1, 3100 St. Pölten              |
        | Bregenz Seebühne     | Platz der Wiener Symphoniker 1, 6900 Bregenz |
        | Eisenstadt Esterházy | Esterházyplatz 1, 7000 Eisenstadt            |
      When the Owner creates the following Charge Points at the Charging Station "Vienna Central":
        | charge point | charging mode |
        | VIC-1        | AC            |
        | VIC-2        | AC            |
        | VIC-3        | AC            |
        | VIC-4        | DC            |
        | VIC-5        | DC            |
      And the Owner creates the following Charge Points at the Charging Station "Vienna Prater":
        | charge point | charging mode |
        | VIP-1        | AC            |
        | VIP-2        | DC            |
      And the Owner creates the following Charge Points at the Charging Station "Graz Hauptplatz":
        | charge point | charging mode |
        | GRZ-1        | AC            |
        | GRZ-2        | AC            |
        | GRZ-3        | DC            |
        | GRZ-4        | DC            |
      And the Owner creates the following Charge Points at the Charging Station "Linz Donau":
        | charge point | charging mode |
        | LNZ-1        | AC            |
        | LNZ-2        | AC            |
        | LNZ-3        | DC            |
      And the Owner creates the following Charge Points at the Charging Station "Salzburg Mirabell":
        | charge point | charging mode |
        | SBG-1        | AC            |
        | SBG-2        | DC            |
      And the Owner creates the following Charge Points at the Charging Station "Innsbruck Altstadt":
        | charge point | charging mode |
        | IBK-1        | AC            |
        | IBK-2        | DC            |
        | IBK-3        | DC            |
      And the Owner creates the following Charge Points at the Charging Station "Klagenfurt Lindwurm":
        | charge point | charging mode |
        | KLU-1        | AC            |
        | KLU-2        | AC            |
      And the Owner creates the following Charge Points at the Charging Station "St. Pölten Rathaus":
        | charge point | charging mode |
        | STP-1        | AC            |
        | STP-2        | DC            |
      And the Owner creates the following Charge Points at the Charging Station "Bregenz Seebühne":
        | charge point | charging mode |
        | BRG-1        | AC            |
        | BRG-2        | AC            |
        | BRG-3        | DC            |
      And the Owner creates the following Charge Points at the Charging Station "Eisenstadt Esterházy":
        | charge point | charging mode |
        | EIS-1        | AC            |
        | EIS-2        | AC            |
        | EIS-3        | DC            |
        | EIS-4        | DC            |
      Then the Charging Station "Vienna Central" has 5 Charge Points
      And the Charging Station "Vienna Prater" has 2 Charge Points
      And the Charging Station "Graz Hauptplatz" has 4 Charge Points
      And the Charging Station "Linz Donau" has 3 Charge Points
      And the Charging Station "Salzburg Mirabell" has 2 Charge Points
      And the Charging Station "Innsbruck Altstadt" has 3 Charge Points
      And the Charging Station "Klagenfurt Lindwurm" has 2 Charge Points
      And the Charging Station "St. Pölten Rathaus" has 2 Charge Points
      And the Charging Station "Bregenz Seebühne" has 3 Charge Points
      And the Charging Station "Eisenstadt Esterházy" has 4 Charge Points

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
