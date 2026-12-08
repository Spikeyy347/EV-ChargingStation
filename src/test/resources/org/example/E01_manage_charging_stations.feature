Feature: E01 - Manage Charging Stations
  As Owner, I want to manage Charging Stations,
  so that I can build up and maintain my Charging Network.

  Rule: US01 - create Charging Station
    As Owner, I want to create a Charging Station,
    so that it becomes part of the Charging Network and can be used by Customers.

    Scenario: Owner creates a Charging Station
      Given the Charging Network has no Charging Stations
      When the Owner creates the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      Then the Charging Network contains 1 Charging Station
      And the Charging Network contains the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"

    Scenario: Owner creates several Charging Stations
      Given the Charging Network has no Charging Stations
      When the Owner creates the following Charging Stations:
        | name            | address                           |
        | Vienna Central  | Mariahilfer Straße 1, 1060 Vienna |
        | Graz Hauptplatz | Hauptplatz 1, 8010 Graz           |
        | Linz Donau      | Untere Donaulände 7, 4020 Linz    |
      Then the Charging Network contains 3 Charging Stations
      And the Charging Network contains the Charging Station "Graz Hauptplatz" with address "Hauptplatz 1, 8010 Graz"

    Scenario: Charging Station names are unique within the Charging Network
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      When the Owner creates the Charging Station "Vienna Central" with address "Praterstern 1, 1020 Vienna"
      Then the Charging Station is not created because "A Charging Station with the name 'Vienna Central' already exists"
      And the Charging Network contains 1 Charging Station

    Scenario Outline: A Charging Station needs a name and an address
      Given the Charging Network has no Charging Stations
      When the Owner creates the Charging Station "<name>" with address "<address>"
      Then the Charging Station is not created because "<reason>"
      And the Charging Network contains 0 Charging Stations

      Examples:
        | name           | address                           | reason                                       |
        |                | Mariahilfer Straße 1, 1060 Vienna | The name of a Charging Station is missing    |
        | Vienna Central |                                   | The address of a Charging Station is missing |

  Rule: US02 - read Charging Stations
    As Owner, I want to read all Charging Stations,
    so that I have an overview of all Charging Stations of my Charging Network.

    Scenario: Owner reads all Charging Stations
      Given the Owner has created the following Charging Stations:
        | name            | address                           |
        | Vienna Central  | Mariahilfer Straße 1, 1060 Vienna |
        | Graz Hauptplatz | Hauptplatz 1, 8010 Graz           |
        | Linz Donau      | Untere Donaulände 7, 4020 Linz    |
      When the Owner reads all Charging Stations
      Then the Owner sees the following Charging Stations:
        | name            | address                           |
        | Vienna Central  | Mariahilfer Straße 1, 1060 Vienna |
        | Graz Hauptplatz | Hauptplatz 1, 8010 Graz           |
        | Linz Donau      | Untere Donaulände 7, 4020 Linz    |

    Scenario: Owner reads the Charging Stations of an empty Charging Network
      Given the Charging Network has no Charging Stations
      When the Owner reads all Charging Stations
      Then the Owner sees no Charging Stations

    Scenario: A newly created Charging Station appears in the overview
      Given the Owner has created the Charging Station "Vienna Central" with address "Mariahilfer Straße 1, 1060 Vienna"
      And the Owner has created the Charging Station "Graz Hauptplatz" with address "Hauptplatz 1, 8010 Graz"
      When the Owner creates the Charging Station "Linz Donau" with address "Untere Donaulände 7, 4020 Linz"
      And the Owner reads all Charging Stations
      Then the Owner sees 3 Charging Stations
      And the Owner sees the Charging Station "Linz Donau" with address "Untere Donaulände 7, 4020 Linz"


    Scenario: Owner reads the 10 Charging Stations of the Charging Network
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
      When the Owner reads all Charging Stations
      Then the Owner sees 10 Charging Stations
      And the Owner sees the Charging Station "Eisenstadt Esterházy" with address "Esterházyplatz 1, 7000 Eisenstadt"
